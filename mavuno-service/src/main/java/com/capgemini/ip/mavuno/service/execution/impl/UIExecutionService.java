package com.capgemini.ip.mavuno.service.execution.impl;

import java.io.File;
import java.io.IOException;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

import org.apache.log4j.Logger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.io.Resource;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.AsyncResult;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.stereotype.Service;

import com.capgemini.ip.mavuno.persistence.entity.Batch;
import com.capgemini.ip.mavuno.persistence.entity.Execution;
import com.capgemini.ip.mavuno.persistence.entity.TestCaseDetails;
import com.capgemini.ip.mavuno.persistence.entity.User;
import com.capgemini.ip.mavuno.persistence.interfaces.UserDAO;
import com.capgemini.ip.mavuno.persistence.interfaces.WaittimeConfigDAO;
import com.capgemini.ip.mavuno.service.bean.executor.ExecutionBean;
import com.capgemini.ip.mavuno.service.bean.executor.SelectedBrowserOS;
import com.capgemini.ip.mavuno.service.bean.executor.SingleThreadExecutionBean;
import com.capgemini.ip.mavuno.service.bean.executor.UITestCaseSuit;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.service.dom.DomSanitizer;
import com.capgemini.ip.mavuno.service.email.EmailNotificationService;
import com.capgemini.ip.mavuno.service.execution.BatchExecutionBO;
import com.capgemini.ip.mavuno.service.execution.ExecutionService;
import com.capgemini.ip.mavuno.service.execution.TestCaseBO;
import com.capgemini.ip.mavuno.service.executor.Executor;
import com.capgemini.ip.mavuno.service.executor.ExecutorFactory;
import com.capgemini.ip.mavuno.utilities.ApplicationContextProvider;
import com.capgemini.ip.mavuno.utilities.DateUtility;
import com.capgemini.ip.mavuno.utilities.UIExcelUrlsReader;
import com.capgemini.ip.mavuno.utilities.UIHTMLReportWriter;
import com.capgemini.ip.mavuno.utilities.XPathFinder;
import com.google.common.base.Charsets;
import com.google.common.io.Files;

/**
 * The Class UIExecutionService.
 */
@Service("uiExecutionService")
public class UIExecutionService implements ExecutionService {

	/** The logger. */
	private static final Logger logger = Logger.getLogger(UIExecutionService.class);

	/** The executor factory. */
	@Autowired
	private ExecutorFactory executorFactory;

	/** The dom sanitizer. */
	@Autowired
	private DomSanitizer domSanitizer;

	/** The ui excel reader. */
	@Autowired
	private UIExcelUrlsReader uiExcelReader;

	/** The selected browser os. */
	@Autowired
	private SelectedBrowserOS selectedBrowserOS;

	/** The application context provider. */
	@Autowired
	private ApplicationContextProvider applicationContextProvider;

	/** The batch execution bo. */
	@Autowired
	private BatchExecutionBO batchExecutionBO;

	/** The task executor. */
	@Autowired
	private ThreadPoolTaskExecutor taskExecutor;

	/** The xpath finder. */
	@Autowired
	private XPathFinder xpathFinder;

	/** The user dao. */
	@Autowired
	private UserDAO userDAO;

	/** The waittime config dao. */
	@Autowired
	WaittimeConfigDAO waittimeConfigDAO;

	@Autowired
	@Qualifier("emailNotificationService")
	EmailNotificationService emailNotificationService;

	// @Autowired
	// @Qualifier("almIntegrationService")
	// ALMIntegrationService almIntegrationService;

	@Autowired
	TestCaseBO testCaseBO;

	public void setUserDAO(final UserDAO userDAO) {
		this.userDAO = userDAO;
	}

	public void setWaittimeConfigDAO(final WaittimeConfigDAO waittimeConfigDAO) {
		this.waittimeConfigDAO = waittimeConfigDAO;
	}

	public void setEmailNotificationService(final EmailNotificationService emailNotificationService) {
		this.emailNotificationService = emailNotificationService;
	}

	/*
	 * (non-Javadoc)
	 *
	 * @see
	 * com.capgemini.ip.mavuno.service.execution.ExecutionService#executeBatchTest
	 * (com.capgemini.ip.mavuno.service.bean.executor.ExecutionBean)
	 */
	@Override
	@Async
	public Future<String> executeBatchTest(final ExecutionBean executionBean) throws IOException, JSONException,
	InterruptedException {
		int batchId = 0;
		try {
			final List<String> selectedUrlsValuesList = new ArrayList<String>();
			final String selectedUrlsValues[] = executionBean.getSelectedURLMapValues().split(",");
			for (int counter = 0; counter < selectedUrlsValues.length; counter++) {
				final String selectedUrlValueAndExcel = selectedUrlsValues[counter];
				final String selectedUrlValue = selectedUrlValueAndExcel.split("###")[1];
				selectedUrlsValuesList.add(selectedUrlValue);
			}


			Executor executor = null;

			if (!selectedUrlsValuesList.isEmpty()) {
				UIHTMLReportWriter htmlReportWriter = new UIHTMLReportWriter();
				final String batchStartTime = DateUtility.getCurrentTimeVal();
				executionBean.setTestCaseList(createTestCaseList(executionBean));
				batchId = batchExecutionBO.insertBatchDetails(executionBean, KeyConstants.TEST_SCRIPT_TYPE_UI);

				// Insert test case details in database for the corresponding
				// batch.
				insertTestCaseDetails(executionBean, batchId);

				final Resource template = applicationContextProvider.getApplicationContext().getResource(
					"classpath:com/capgemini/ip/mavuno/scripts/domExtractor.js");
				final String injectionScript = Files.toString(template.getFile(), Charsets.UTF_8);

				final Resource resTemplatePath = applicationContextProvider.getApplicationContext().getResource(
					"classpath:com/capgemini/ip/mavuno/templates");
				final String resultTemplatePath = resTemplatePath.getFile().getAbsolutePath();

				final Resource templateScroll = applicationContextProvider.getApplicationContext().getResource(
					"classpath:com/capgemini/ip/mavuno/scripts/disableScrollBars.js");
				final String scrollScript = Files.toString(templateScroll.getFile(), Charsets.UTF_8);
				final List<UITestCaseSuit> uITestCaseSuitList = executionBean.getuITestCaseSuitList();
				final Map<Integer, UITestCaseSuit> createUITestCaseSuitMap = executionBean.getCreateUITestCaseSuitMap();

				for (int i = 0; i < selectedUrlsValuesList.size(); i++) {
					final String testCaseListStr = executionBean.getTestCaseList().get(i);
					final String stepCount = testCaseListStr.split("---ENS---")[1];

					// String testCaseName = "";
					// testCaseName = testCaseName +
					// uITestCaseSuitList.get(Integer.parseInt(stepCount) -
					// 1).getId();

					try {
						final long startTime = System.currentTimeMillis();
						final String url = selectedUrlsValuesList.get(i);
						final String waitTime = createUITestCaseSuitMap.get(Integer.parseInt(stepCount)).getWaitTime();
						final String testDescription = createUITestCaseSuitMap.get(Integer.parseInt(stepCount))
							.getTestDescription();
						batchExecutionBO.updateStatusForTargetTestScript(batchId, stepCount, KeyConstants.EXECUTION_INITIALIZED);


						// Prior to beginning the execution of reference
						// browser, for UI execution, the status of all the
						// test cases for the corresponding batch needs to
						// updated as INITIALIZED, irrespective of the test
						// case names (therefore DUMMY_TESTCASE_NAME constant
						// is used).
						testCaseBO.updateTestCaseStatus(stepCount, batchId, KeyConstants.EXECUTION_INITIALIZED,
							KeyConstants.TEST_SCRIPT_TYPE_UI);


						// Sanitize the list across referenced version.
						final JSONObject referenceJson = domSanitizer.getReferenceDOM(
							executionBean.getHost(),
							executionBean.getReferenceBrowser(),
							"UI",
							url,
							waitTime,
							executionBean.getReferenceOS(),
							executionBean.getWidth(),
							executionBean.getHeight(),
							executionBean.getReferenceBrowserVersion() != -1 ? String.valueOf(executionBean
								.getReferenceBrowserVersion()) : null, executionBean.getUploadPath(), executionBean.getUserName(),
								stepCount, injectionScript, executionBean.getBatchName(), scrollScript, batchId, executionBean
								.getDeviceList());


						final JSONArray domList = (JSONArray) referenceJson.get("referenceList");
						final JSONArray lstMatched = (JSONArray) referenceJson.get("LstDomMatch");

						final List<String> finalRefPaths = new ArrayList<String>();

						for (int j = 0; j < lstMatched.length(); j++) {
							finalRefPaths.add(lstMatched.get(j).toString());
						}

						final Batch batch = batchExecutionBO.getBatchTestScriptDetail(batchId);
						final List<SelectedBrowserOS> selectBrowserOsList = getBrowserOsList(batch, stepCount);
						executionBean.setExecutionMatrixForEachTest(selectBrowserOsList);

						final List<Future<Object>> callableList = new ArrayList<Future<Object>>();
						for (int k = 0; k < executionBean.getExecutionMatrixForEachTest().size(); k++) {

							final SingleThreadExecutionBean singleThreadExecutionBean = buildExecutionBean(executionBean,
								stepCount, batchId, url, waitTime, testDescription);
							singleThreadExecutionBean.setBrowser(executionBean.getExecutionMatrixForEachTest().get(k)
								.getSelectedBroswer());
							singleThreadExecutionBean.setVersion(executionBean.getExecutionMatrixForEachTest().get(k)
								.getBroswerVersion());
							singleThreadExecutionBean.setOs(executionBean.getExecutionMatrixForEachTest().get(k)
								.getOperatingSystem());
							singleThreadExecutionBean.setBatchId(batchId);
							singleThreadExecutionBean.setExecutionId(executionBean.getExecutionMatrixForEachTest().get(k)
								.getExecutionId());
							singleThreadExecutionBean.setDeviceList(executionBean.getDeviceList());

							executor = executorFactory.getExecutor(KeyConstants.TEST_SCRIPT_TYPE_UI, singleThreadExecutionBean,
								injectionScript, resultTemplatePath);
							executor.setFinalRefPaths(finalRefPaths);
							executor.setRefDomList(domList);
							executor.setStepCount(stepCount);
							executor.setScrollScript(scrollScript);
							executor.setReferenceBrowser(executionBean.getReferenceBrowser());
							executor.setReferenceOS(executionBean.getReferenceOS());
							executor.setReferenceVersion(executionBean.getReferenceBrowserVersion() != -1 ? String
								.valueOf(executionBean.getReferenceBrowserVersion()) : "");
							executor.setDeviceList(executionBean.getDeviceList());

							// Making status to "Queued UP" for
							// testScriptDettails
							batchExecutionBO.updateTestScriptStatus(singleThreadExecutionBean, KeyConstants.EXECUTION_QUEUED_UP);
							final Future<Object> future = (Future<Object>) taskExecutor.submit(executor);
							callableList.add(future);
						}

						for (final Future<Object> obj : callableList) {
							try {
								obj.get();
							} catch (final ExecutionException e) {
								logger.error(e.getMessage(), e);
							}
						}

						final long endTime = System.currentTimeMillis();
						final String pageUpload = executionBean.getUploadPath() + File.separator + executionBean.getUserName()
							+ File.separator + executionBean.getBatchName();

						htmlReportWriter = new UIHTMLReportWriter();
						htmlReportWriter.writeHTMLReport(stepCount.toString(), executionBean.getExecutionMatrixForEachTest(),
							startTime, endTime, resultTemplatePath, executionBean.getUploadPath(), executionBean.getUserName(),
							executionBean.getReferenceBrowser() + executionBean.getReferenceBrowserVersion(),
							executionBean.getReferenceOS(), "UIResults", pageUpload, executionBean.getBatchName(), url,
							executionBean.getFormFatcor(), testDescription);


						// After completion of execution of target browser for
						// UI comparison of the test case, the status of
						// the test case
						// is updated as COMPLETED in database.
						testCaseBO.updateTestCaseStatus(stepCount, batchId, KeyConstants.EXECUTION_COMPLETED,
							KeyConstants.TEST_SCRIPT_TYPE_UI);


					} catch (final Throwable e) {
						logger.error(e.getMessage(), e);
						batchExecutionBO.updateStatusForTargetTestScript(batchId, stepCount, KeyConstants.EXECUTION_EXCEPTION);

						// If the execution of the target fails, the
						// corresponding status in the database is updated as
						// FAILED.
						testCaseBO.updateTestCaseStatus(stepCount, batchId, KeyConstants.EXECUTION_EXCEPTION,
							KeyConstants.TEST_SCRIPT_TYPE_UI);

						final String filePath = executionBean.getUploadPath() + File.separator + executionBean.getUserName()
							+ File.separator + executionBean.getBatchName() + File.separator + "Error.log";
						errorLogBuilder(filePath, e);
					} finally {
						testCaseBO.updateTestCaseStatus(stepCount, batchId);
					}
				}
				final String batchEndTime = DateUtility.getCurrentTimeVal();
				final String batchStatus = batchExecutionBO.updateBatchTestDetailStatus(batchId, KeyConstants.EXECUTION_COMPLETED,
					false);
				htmlReportWriter.writeUIBatchSummary(uITestCaseSuitList, batchStatus, selectedUrlsValuesList, resultTemplatePath,
					batchStartTime, batchEndTime, executionBean);
			}
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
			batchExecutionBO.updateBatchTestDetailStatus(batchId, KeyConstants.EXECUTION_EXCEPTION, true);

			// On failing of completion of execution, the status of all the
			// test cases
			// is updated as FAILED in database .
			testCaseBO.updateTestCaseStatus(KeyConstants.DUMMY_TESTCASE_NAME, batchId, KeyConstants.EXECUTION_EXCEPTION,
				KeyConstants.TEST_SCRIPT_TYPE_UI);

			final String filePath = executionBean.getUploadPath() + File.separator + executionBean.getUserName() + File.separator
				+ executionBean.getBatchName() + File.separator + "Error.log";
			errorLogBuilder(filePath, e);
		} finally {
			// getting Admin user by username
			final String userName = executionBean.getUserName();
			final User user = userDAO.getUserByUsername(userName);
			final User adminUser = userDAO.getAdminUser(user);
			final Long adminUserId = adminUser.getId();
			final boolean isEmailNotify = waittimeConfigDAO.getWaittimeConfig(adminUserId).isEmailIndicator();
			// if admin user of firm have email enabled.
			if (isEmailNotify) {
				// send email notification with batch details based on batchId
				// emailNotificationService.sendEmail(batchId);
			}
		}
		return new AsyncResult<String>("Complete");
	}

	/**
	 * Gets the browser os list.
	 *
	 * @param batch
	 *            the batch
	 * @param testCaseName
	 *            the test case name
	 * @return the browser os list
	 */
	private List<SelectedBrowserOS> getBrowserOsList(final Batch batch, final String testCaseName) {

		final List<SelectedBrowserOS> selBrowserOsList = new ArrayList<SelectedBrowserOS>();
		// HashSet<Execution> executionSet = (HashSet<Execution>)
		// batch.getBatchTest();

		final HashSet<Execution> executionSet = new HashSet<Execution>(batch.getBatchTest());

		final Iterator iterator = executionSet.iterator();

		while (iterator.hasNext()) {

			final Execution executionObj = (Execution) iterator.next();

			if (!executionObj.isRefExeInd() && executionObj.getTestScriptName().equals(testCaseName)) {
				final SelectedBrowserOS selBrowserOsObj = new SelectedBrowserOS();

				final String browser = executionObj.getBrowser();
				final String[] browserComp = browser.split("-");
				final String browserName = browserComp[0];
				final String browserVersion = browserComp[1];

				selBrowserOsObj.setBroswerVersion(browserVersion);
				selBrowserOsObj.setOperatingSystem(executionObj.getOs());
				selBrowserOsObj.setSelectedBroswer(browserName);
				selBrowserOsObj.setExecutionId(executionObj.getExecutionId());
				selBrowserOsList.add(selBrowserOsObj);
			}
		}
		return selBrowserOsList;
	}

	/**
	 * Build the execution Bean common properties. This will be used for
	 * execution by each of the threads being created.
	 *
	 * @param executionBean
	 *            the execution bean
	 * @param testCaseName
	 *            the test case name
	 * @param batch_id
	 *            the batch_id
	 * @param url
	 *            the url
	 * @param waitTime
	 *            the wait time
	 * @param testDescription
	 *            the test description
	 * @return the single thread execution bean
	 */
	private SingleThreadExecutionBean buildExecutionBean(final ExecutionBean executionBean, final String testCaseName,
		final int batchId, final String url, final String waitTime, final String testDescription) {
		final SingleThreadExecutionBean singleThreadExecutionBean = new SingleThreadExecutionBean();
		singleThreadExecutionBean.setUserName(executionBean.getUserName());
		singleThreadExecutionBean.setHeight(executionBean.getHeight());
		singleThreadExecutionBean.setWidth(executionBean.getWidth());
		singleThreadExecutionBean.setHost(executionBean.getHost());
		singleThreadExecutionBean.setUrl(url);
		singleThreadExecutionBean.setTestName(testCaseName);
		singleThreadExecutionBean.setUploadPath(executionBean.getUploadPath());
		singleThreadExecutionBean.setBatchId(batchId);
		singleThreadExecutionBean.setBatchName(executionBean.getBatchName());
		singleThreadExecutionBean.setWaitTime(waitTime);
		singleThreadExecutionBean.setUiTestDescription(testDescription);
		singleThreadExecutionBean.setFormFactor(executionBean.getFormFatcor());
		return singleThreadExecutionBean;
	}

	/**
	 * Error log builder.
	 *
	 * @param filePath
	 *            the file path
	 * @param e
	 *            the e
	 */
	private void errorLogBuilder(final String filePath, final Throwable e) {
		try {
			final File fstream = new File(filePath);
			if (!fstream.getParentFile().exists()) {
				fstream.getParentFile().mkdirs();
			}
			e.printStackTrace(new PrintStream(fstream));
		} catch (final Exception e1) {
			logger.error("Error during exception logging");
			logger.error(e1.getMessage(), e1);
		}
	}

	/**
	 * Sets the batch execution bo.
	 *
	 * @param batchExecutionBO
	 *            the batchExecutionBO to set
	 */
	public void setBatchExecutionBO(final BatchExecutionBO batchExecutionBO) {
		this.batchExecutionBO = batchExecutionBO;
	}

	/**
	 * Sets the application context provider.
	 *
	 * @param applicationContextProvider
	 *            the applicationContextProvider to set
	 */
	public void setApplicationContextProvider(final ApplicationContextProvider applicationContextProvider) {
		this.applicationContextProvider = applicationContextProvider;
	}

	/**
	 * Sets the dom sanitizer.
	 *
	 * @param domSanitizer
	 *            the domSanitizer to set
	 */
	public void setDomSanitizer(final DomSanitizer domSanitizer) {
		this.domSanitizer = domSanitizer;
	}

	/**
	 * Sets the executor factory.
	 *
	 * @param executorFactory
	 *            the executorFactory to set
	 */
	public void setExecutorFactory(final ExecutorFactory executorFactory) {
		this.executorFactory = executorFactory;
	}

	/**
	 * Sets the task executor.
	 *
	 * @param taskExecutor
	 *            the taskExecutor to set
	 */
	public void setTaskExecutor(final ThreadPoolTaskExecutor taskExecutor) {
		this.taskExecutor = taskExecutor;
	}

	/*
	 * This method inserts the test case details of the corresponding batch.
	 */
	private boolean insertTestCaseDetails(final ExecutionBean executionBean, final int batchId) {
		final List<TestCaseDetails> testCaseDetailsList = new ArrayList<TestCaseDetails>();
		final Batch batch = batchExecutionBO.getBatchTestScriptDetail(batchId);

		final String selectedURLTestCaseIds = executionBean.getSelectedURLMapKeys();
		final String[] selectedURLMapKeyArr = selectedURLTestCaseIds.split(",");
		final List<String> testCaseNameList = Arrays.asList(selectedURLMapKeyArr);

		for (final String testCaseName : testCaseNameList) {

			final String excelsheetName = testCaseName.split("---ENS---")[0];
			final String testCaseNameActual = testCaseName.split("---ENS---")[1];

			final TestCaseDetails testCaseDetails = new TestCaseDetails();
			testCaseDetails.setTestCaseName(testCaseNameActual);
			testCaseDetails.setExcelSheetName(excelsheetName);
			testCaseDetails.setBatch(batch);
			testCaseDetails.setTestCaseStatus(KeyConstants.EXECUTION_NOT_STARTED);
			testCaseDetailsList.add(testCaseDetails);
		}
		final boolean isTestCaseDetailsInserted = testCaseBO.insertTestCaseDetails(testCaseDetailsList);
		return isTestCaseDetailsInserted;
	}

	private List<String> createTestCaseList(final ExecutionBean executionBean) {
		//
		final String testCaseListStr = executionBean.getSelectedURLMapKeys();
		final List<String> testCaseList = Arrays.asList(testCaseListStr.split(","));
		return testCaseList;
	}
}
