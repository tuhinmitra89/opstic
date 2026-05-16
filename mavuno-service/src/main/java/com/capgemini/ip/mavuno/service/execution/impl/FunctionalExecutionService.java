package com.capgemini.ip.mavuno.service.execution.impl;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Future;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import jxl.read.biff.BiffException;

import org.apache.commons.io.FileUtils;
import org.apache.log4j.Logger;
import org.json.JSONException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.io.Resource;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.AsyncResult;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.stereotype.Service;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import com.capgemini.ip.mavuno.alm.ALMIntegrationService;
import com.capgemini.ip.mavuno.alm.vo.ALMEntityVO;
import com.capgemini.ip.mavuno.persistence.entity.Batch;
import com.capgemini.ip.mavuno.persistence.entity.Devices;
import com.capgemini.ip.mavuno.persistence.entity.Execution;
import com.capgemini.ip.mavuno.persistence.entity.ExecutionDetails;
import com.capgemini.ip.mavuno.persistence.entity.Grid;
import com.capgemini.ip.mavuno.persistence.entity.TestCaseDetails;
import com.capgemini.ip.mavuno.persistence.entity.User;
import com.capgemini.ip.mavuno.persistence.interfaces.UserDAO;
import com.capgemini.ip.mavuno.persistence.interfaces.WaittimeConfigDAO;
import com.capgemini.ip.mavuno.persistence.service.DeviceService;
import com.capgemini.ip.mavuno.persistence.service.GridService;
import com.capgemini.ip.mavuno.persistence.service.SubOrganizationService;
import com.capgemini.ip.mavuno.persistence.service.UserService;
import com.capgemini.ip.mavuno.service.bean.executor.ExecutionBean;
import com.capgemini.ip.mavuno.service.bean.executor.SelectedBrowserOS;
import com.capgemini.ip.mavuno.service.bean.executor.SingleThreadExecutionBean;
import com.capgemini.ip.mavuno.service.bean.executor.TestCaseSuit;
import com.capgemini.ip.mavuno.service.bean.executor.TestCaseSuitHolder;
import com.capgemini.ip.mavuno.service.bean.form.DeviceConfigForm;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.bean.node.TestStep;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.service.email.EmailNotificationService;
import com.capgemini.ip.mavuno.service.enums.BrowserNameEnum;
import com.capgemini.ip.mavuno.service.enums.EventEnum;
import com.capgemini.ip.mavuno.service.enums.ExecutorTypeEnum;
import com.capgemini.ip.mavuno.service.execution.AlmSettingBO;
import com.capgemini.ip.mavuno.service.execution.BatchExecutionBO;
import com.capgemini.ip.mavuno.service.execution.ExecutionDetailsBO;
import com.capgemini.ip.mavuno.service.execution.ExecutionService;
import com.capgemini.ip.mavuno.service.execution.TestCaseBO;
import com.capgemini.ip.mavuno.service.executor.Executor;
import com.capgemini.ip.mavuno.service.executor.ExecutorFactory;
import com.capgemini.ip.mavuno.service.mapbean.DriverInstanceCache;
import com.capgemini.ip.mavuno.utilities.ApplicationContextProvider;
import com.capgemini.ip.mavuno.utilities.DateUtility;
import com.capgemini.ip.mavuno.utilities.ExcelReader;
import com.capgemini.ip.mavuno.utilities.ExcelReportWriter;
import com.capgemini.ip.mavuno.utilities.HTMLReportWriter;
import com.capgemini.ip.mavuno.utilities.MavunoBeanProvider;
import com.capgemini.ip.mavuno.utilities.MavunoUtilities;
import com.capgemini.ip.mavuno.utilities.TestSuiteReader;
import com.google.common.base.Charsets;
import com.google.common.io.Files;

/**
 * The Class FunctionalExecutionService.
 */
/**
 * @author marathod
 *
 */
@Service("functionalExecutionService")
public class FunctionalExecutionService implements ExecutionService {

	/** The logger. */
	private static final Logger logger = Logger.getLogger(FunctionalExecutionService.class);

	/** The executor factory. */
	@Autowired
	private ExecutorFactory executorFactory;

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

	/** The excel reader. */
	@Autowired
	private ExcelReader excelReader;

	/** The reference execution service. */
	@Autowired
	private ReferenceExecutionService referenceExecutionService;

	/** The mavuno bean provider. */
	@Autowired
	private MavunoBeanProvider mavunoBeanProvider;

	/** The driver instance cache. */
	@Autowired
	private DriverInstanceCache driverInstanceCache;

	/** The mavuno utilities. */
	@Autowired
	private MavunoUtilities mavunoUtilities;

	/** The html report writer. */
	@Autowired
	private HTMLReportWriter htmlReportWriter;

	/** The email notification service. */
	@Autowired
	@Qualifier("emailNotificationService")
	EmailNotificationService emailNotificationService;

	/** The user service. */
	@Autowired
	UserService userService;

	/** The device service. */
	@Autowired
	DeviceService deviceService;

	/** The user dao. */
	@Autowired
	private UserDAO userDAO;

	/** The waittime config dao. */
	@Autowired
	WaittimeConfigDAO waittimeConfigDAO;

	/** The excel report writer. */
	@Autowired
	ExcelReportWriter excelReportWriter;

	/** The test case bo. */
	@Autowired
	TestCaseBO testCaseBO;

	/** The test suite reader. */
	@Autowired
	private TestSuiteReader testSuiteReader;

	/** The sub organization service. */
	@Autowired
	SubOrganizationService subOrganizationService;

	/** The alm integration service. */
	@Autowired
	ALMIntegrationService almIntegrationService;

	/** The grid service. */
	@Autowired
	GridService gridService;

	/** The alm setting bo. */
	@Autowired
	AlmSettingBO almSettingBO;

	/** The execution details bo. */
	@Autowired
	ExecutionDetailsBO executionDetailsBO;

	/**
	 * Sets the email notification service.
	 *
	 * @param emailNotificationService
	 *            the new email notification service
	 */
	public void setEmailNotificationService(final EmailNotificationService emailNotificationService) {
		this.emailNotificationService = emailNotificationService;
	}

	/**
	 * Sets the user dao.
	 *
	 * @param userDAO
	 *            the new user dao
	 */
	public void setUserDAO(final UserDAO userDAO) {
		this.userDAO = userDAO;
	}

	/**
	 * Sets the waittime config dao.
	 *
	 * @param waittimeConfigDAO
	 *            the new waittime config dao
	 */
	public void setWaittimeConfigDAO(final WaittimeConfigDAO waittimeConfigDAO) {
		this.waittimeConfigDAO = waittimeConfigDAO;
	}

	/**
	 * Sets the mavuno bean provider.
	 *
	 * @param mavunoBeanProvider
	 *            the mavunoBeanProvider to set
	 */
	public void setMavunoBeanProvider(final MavunoBeanProvider mavunoBeanProvider) {
		this.mavunoBeanProvider = mavunoBeanProvider;
	}

	/**
	 * Gets the selected browser os.
	 *
	 * @return the selectedBrowserOS
	 */
	public SelectedBrowserOS getSelectedBrowserOS() {
		return selectedBrowserOS;
	}

	/**
	 * Sets the selected browser os.
	 *
	 * @param selectedBrowserOS
	 *            the selectedBrowserOS to set
	 */
	public void setSelectedBrowserOS(final SelectedBrowserOS selectedBrowserOS) {
		this.selectedBrowserOS = selectedBrowserOS;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.capgemini.ip.mavuno.service.execution.ExecutionService#executeBatchTest
	 * (com.capgemini.ip.mavuno.service.bean.executor.ExecutionBean)
	 */
	@SuppressWarnings({ "finally" })
	@Override
	@Async
	public Future<String> executeBatchTest(ExecutionBean executionBean) throws IOException, JSONException, InterruptedException {
		int batchId = 0;
		boolean executionStatus = false;
		final String startTimeVal = DateUtility.getCurrentTimeVal();
		String resultTemplatePath = "";
		boolean isTechnicalExceptionOccured = false;
		try {
			// Insert batch details of the corresponding Batch in database.
			batchId = batchExecutionBO.insertBatchDetails(executionBean, executionBean.getExecutorTypeEnum().getValue());

			// Insert Test Case Details of the corresponding Batch in database.
			insertTestCaseDetails(executionBean, batchId, executionBean.getBatchName());

			final Resource template = applicationContextProvider.getApplicationContext().getResource(
				"classpath:com/capgemini/ip/mavuno/scripts/domExtractor.js");
			final String injectionScript = Files.toString(template.getFile(), Charsets.UTF_8);
			final Resource resTemplatePath = applicationContextProvider.getApplicationContext().getResource(
				"classpath:com/capgemini/ip/mavuno/templates");
			resultTemplatePath = resTemplatePath.getFile().getAbsolutePath();
			final Resource template_Scroll = applicationContextProvider.getApplicationContext().getResource(
				"classpath:com/capgemini/ip/mavuno/scripts/disableScrollBars.js");
			final String scrollScript = Files.toString(template_Scroll.getFile(), Charsets.UTF_8);

			if (executionBean.isScheduledForLater()) {
				Thread.sleep(executionBean.getScheduledNanoSec());
			}
			final int testCasesNumber = executionBean.getTestCaseList().size();
			for (final String testCaseName : executionBean.getTestCaseList()) {

				final String actualTestCaseName = testCaseName.split("---ENS---")[1];
				final String excelSheetName = testCaseName.split("---ENS---")[0];
				final List<String> selectedRefComboList = executionBean.getReferenceBrowserVersionComboList();
				for (final String combo : selectedRefComboList) {
					if (combo.split("---RBVC---")[0].equals(actualTestCaseName)) {
						executionBean.setReferenceBrowserVersionCombo(combo.split("---RBVC---")[1]);
					}
				}

				final Execution execution = batchExecutionBO.getBatchTestScriptDetail(batchId, true, actualTestCaseName,
					excelSheetName);

				// Check if the whole Batch is killed then don't execute
				// anything.
				final Batch batch = batchExecutionBO.getBatchTestScriptDetail(batchId);
				if (batch.getBatchStatus().equals(KeyConstants.EXECUTION_KILLED)) {
					break;
				}

				// Check if the Test Case is killed then continue to
				// execute other Test Cases.
				final List<Execution> executionList = batchExecutionBO.getExecutionList(batchId, actualTestCaseName);
				if (isTestCaseStatusKilled(executionList)) {
					continue;
				}

				final boolean stepsFailedFlag = false;
				executionBean = excelReader.buildExecutionBean(executionBean, executionBean.getUserName(),
					executionBean.getUploadPath(), actualTestCaseName, excelSheetName);

				batchExecutionBO.updateStatusForTargetTestScript(batchId, actualTestCaseName, KeyConstants.EXECUTION_INITIALIZED);

				final String gridDetails = executionBean.getGridType();
				String gridType = gridDetails.split(":")[1];
				gridType = gridType.trim();

				final User user = userService.getUserByUsername(executionBean.getUserName());
				final long subOrgId = user.getSubOrganization().getId();

				String perfectoUserName = "";
				String perfectoPassword = "";

				final List<Grid> gridList = gridService.getGridDetailsBySubOrgId(subOrgId);
				for (final Grid grid : gridList) {
					if (grid.getGridType().equals(gridType)) {
						perfectoUserName = grid.getUserName();
						perfectoPassword = grid.getPassword();
					}
				}
				if (executionBean.isExecuteParallelTestcases()) {
					final ExecutionBean executionBeanT = executionBean;
					final int batchIdT = batchId;
					final String perfectoUserNameT = perfectoUserName;
					final String perfectoPasswordT = perfectoPassword;
					final String resultTemplatePathT = resultTemplatePath;
					final Execution executionT = execution;
					final Thread t = new Thread(new Runnable() {
						@Override
						public void run() {
							try {
								testCaseExecution(executionBeanT, actualTestCaseName, injectionScript, batchIdT, scrollScript,
									excelSheetName, perfectoUserNameT, perfectoPasswordT, resultTemplatePathT, stepsFailedFlag,
									executionT);
							} catch (final IOException e) {
								logger.error("IO Exception occured during parallel execution");
							}
						}
					});
					t.start();
				} else {
					testCaseExecution(executionBean, actualTestCaseName, injectionScript, batchId, scrollScript, excelSheetName,
						perfectoUserName, perfectoPassword, resultTemplatePath, stepsFailedFlag, execution);
				}
			}
			if (executionBean.isExecuteParallelTestcases()) {
				while (true) {
					int completedCount = 0;
					final List<TestCaseDetails> testCaseDetailList = testCaseBO.getTestCaseList(batchId);
					for (final TestCaseDetails testCaseDetails : testCaseDetailList) {
						if (testCaseDetails.getTestCaseStatus().equals(KeyConstants.EXECUTION_COMPLETED)
							|| testCaseDetails.getTestCaseStatus().equals(KeyConstants.EXECUTION_COMPLETED_EXCEPTION)
							|| testCaseDetails.getTestCaseStatus().equals(KeyConstants.EXECUTION_EXCEPTION)
							|| testCaseDetails.getTestCaseStatus().equals(KeyConstants.EXECUTION_KILLED)) {
							completedCount++;
						}
					}
					if (testCasesNumber == completedCount) {
						break;
					}
					Thread.sleep(10000);
				}
			}
			executionStatus = true;
		} catch (final Exception e) {
			for (final String testCaseName : executionBean.getTestCaseList()) {
				final PrintWriter writer = mavunoUtilities.createErrorLog(executionBean, testCaseName, "Error_Technical.log", true);
				writer.println(stackTraceToString(e));
				writer.close();
				batchExecutionBO.updateStatusForTargetTestScript(batchId, testCaseName, KeyConstants.EXECUTION_EXCEPTION);
				testCaseBO.updateTestCaseStatus(testCaseName, batchId, KeyConstants.EXECUTION_EXCEPTION,
					KeyConstants.TEST_SCRIPT_TYPE_FUNCTIONAL);
				isTechnicalExceptionOccured = true;
			}
		} finally {
			final List<Execution> testExecutionSet = batchExecutionBO.getTestScriptList(batchId);
			final Batch batch = batchExecutionBO.getBatchTestScriptDetail(batchId);
			if (batch.getBatchStatus().equalsIgnoreCase(KeyConstants.EXECUTION_KILLED)) {
				executionBean.setBatchStatus(KeyConstants.EXECUTION_KILLED);
			} else {
				if (executionStatus) {
					final String executionStatusText = batchExecutionBO.updateBatchTestDetailStatus(batchId,
						KeyConstants.EXECUTION_COMPLETED, false);
					executionBean.setBatchStatus(executionStatusText);
				} else if (isTechnicalExceptionOccured) {
					final String executionStatusText = batchExecutionBO.updateBatchTestDetailStatus(batchId,
						KeyConstants.EXECUTION_EXCEPTION, true);
					executionBean.setBatchStatus(executionStatusText);
				}
			}
			if (testExecutionSet != null && !testExecutionSet.isEmpty()) {
				htmlReportWriter.buildHtmlChunk(resultTemplatePath, batchId, startTimeVal, executionBean, testExecutionSet);
			}
			logger.info("Batch Execution Complted for BatchId " + batchId + " Batchname " + executionBean.getBatchName());
			if (executionBean.isAutoExecuteFailedTestcases()) {
				if (executionBean.getAutoExecuteLimitCount() > 0) {
					autoExecuteBatch(executionBean, batchId);
				}
			}
			createFailureXMLReportsForCIA(batchId);
			return new AsyncResult<String>("Complete");
		}
	}

	/**
	 * Creates the failure xml reports for cia.
	 *
	 * @param batchId
	 *            the batch id
	 * @return true, if successful
	 */
	private boolean createFailureXMLReportsForCIA(final int batchId) {
		try {

			final Batch batch = batchExecutionBO.getBatchTestScriptDetail(batchId);
			final List<TestCaseDetails> testCaseDetailsList = testCaseBO.getTestCaseList(batchId);
			int testCaseCounter = 1;
			for (final TestCaseDetails testCaseDetails : testCaseDetailsList) {
				final List<Execution> executionList = batchExecutionBO.getFailedExecutionList(batchId,
					testCaseDetails.getTestCaseName());
				for (final Execution execution : executionList) {

					final DocumentBuilderFactory docFactory = DocumentBuilderFactory.newInstance();
					final DocumentBuilder docBuilder = docFactory.newDocumentBuilder();
					final Document doc = docBuilder.newDocument();

					final Element rootElement = doc.createElement("CAFEReport");
					doc.appendChild(rootElement);

					final Element exeReportSummaryRoot = doc.createElement("Exec_Report_Summary");

					final Element releaseNo = doc.createElement("ReleaseNo");
					releaseNo.appendChild(doc.createTextNode("1"));
					exeReportSummaryRoot.appendChild(releaseNo);
					final Element iterationNo = doc.createElement("IterationNo");
					iterationNo.appendChild(doc.createTextNode("1"));
					exeReportSummaryRoot.appendChild(iterationNo);
					final Element demandStoryNo = doc.createElement("DemandStoryNo_Or_Feature");
					demandStoryNo.appendChild(doc.createTextNode("1234"));
					exeReportSummaryRoot.appendChild(demandStoryNo);
					final Element environment = doc.createElement("Environment");
					environment.appendChild(doc.createTextNode("QA"));
					exeReportSummaryRoot.appendChild(environment);
					final Element host = doc.createElement("Host");
					host.appendChild(doc.createTextNode(batch.getGridUrl()));
					exeReportSummaryRoot.appendChild(host);
					final Element os = doc.createElement("OS");
					os.appendChild(doc.createTextNode(execution.getOs()));
					exeReportSummaryRoot.appendChild(os);
					final Element browser = doc.createElement("Browser");
					browser.appendChild(doc.createTextNode(execution.getBrowser()));
					exeReportSummaryRoot.appendChild(browser);
					final Element user = doc.createElement("User");
					user.appendChild(doc.createTextNode(batch.getUserName()));
					exeReportSummaryRoot.appendChild(user);
					final Element exeDate = doc.createElement("OverallExe_Date");
					exeDate.appendChild(doc.createTextNode(execution.getStartDtm().toString().split(" ")[0]));
					exeReportSummaryRoot.appendChild(exeDate);

					rootElement.appendChild(exeReportSummaryRoot);

					final Element testCaseRoot = doc.createElement("TestCases");
					final Element testCase = doc.createElement("TestCase");

					final Element testCaseNo = doc.createElement("TC_Number");
					testCaseNo.appendChild(doc.createTextNode(String.valueOf(testCaseCounter)));
					testCase.appendChild(testCaseNo);

					final Element testCaseDescr = doc.createElement("TC_Description");
					testCaseDescr.appendChild(doc.createTextNode(testCaseDetails.getTestCaseName()));
					testCase.appendChild(testCaseDescr);

					final Element testExeStatus = doc.createElement("TC_Exec_Status");
					testExeStatus.appendChild(doc.createTextNode(testCaseDetails.getTestCaseStatus()));
					testCase.appendChild(testExeStatus);

					final Element approved = doc.createElement("Approved");
					approved.appendChild(doc.createTextNode("N"));
					testCase.appendChild(approved);

					final Element defectLogged = doc.createElement("IsDefectLogged");
					defectLogged.appendChild(doc.createTextNode("N"));
					testCase.appendChild(defectLogged);

					final List<ExecutionDetails> executionDetailsList = executionDetailsBO.getExecutionDetailsList(execution
						.getExecutionId());

					for (final ExecutionDetails executionDetails : executionDetailsList) {

						if (!executionDetails.getStepStatus().equals("Pass")) {

							final Element testCaseStep = doc.createElement("TC_Step");
							final Element testCaseStepNumber = doc.createElement("TC_Step_Number");
							testCaseStepNumber.appendChild(doc.createTextNode(String.valueOf(executionDetails.getStepCount())));
							testCaseStep.appendChild(testCaseStepNumber);

							final Element testCaseStepDescription = doc.createElement("TC_Step_Description");
							testCaseStepDescription.appendChild(doc.createTextNode(String.valueOf(executionDetails
								.getStepDescription())));
							testCaseStep.appendChild(testCaseStepDescription);

							final Element testCaseStepExpected = doc.createElement("Expected_Details");
							testCaseStepExpected.appendChild(doc.createTextNode(String.valueOf(executionDetails
								.getStepDescription())));
							testCaseStep.appendChild(testCaseStepExpected);

							final Element testCaseStepActual = doc.createElement("Actual_Details");
							if (executionDetails.getStepStatus().equals("Pass")) {
								testCaseStepActual.appendChild(doc.createTextNode("AS EXPECTED"));
							} else {
								testCaseStepActual.appendChild(doc.createTextNode("NOT AS EXPECTED"));
							}
							testCaseStep.appendChild(testCaseStepActual);

							final Element testStepResult = doc.createElement("Step_Result");
							testStepResult.appendChild(doc.createTextNode(executionDetails.getStepStatus()));
							testCaseStep.appendChild(testStepResult);

							final Element screenshotPath = doc.createElement("Step_Screnshot_FilePath");
							screenshotPath.appendChild(doc.createTextNode(executionDetails.getScreenShotPath()));
							testCaseStep.appendChild(screenshotPath);

							final Element exceptionMsgLog = doc.createElement("step_exception_msglog");
							exceptionMsgLog.appendChild(doc.createTextNode("N/A"));
							testCaseStep.appendChild(exceptionMsgLog);

							testCase.appendChild(testCaseStep);
							break;
						}
					}

					testCaseRoot.appendChild(testCase);
					rootElement.appendChild(testCaseRoot);

					final TransformerFactory transformerFactory = TransformerFactory.newInstance();
					final Transformer transformer = transformerFactory.newTransformer();
					final DOMSource source = new DOMSource(doc);

					final String fileName = "MasterReport_OPTIK_" + execution.getExecutionId() + "_fail.xml";
					final StreamResult result = new StreamResult(new File(
						"\\\\in-pnq-coe13\\ALMServices_AutoHub\\ALMRootFolder\\Projects\\OPTIK\\XML\\" + fileName));
					transformer.transform(source, result);
				}
				testCaseCounter++;
			}
			return true;
		} catch (final Exception e) {
			logger.error("Exception in createFailureXMLReportsForCIA method in FunctionalExecutionService class");
			return false;
		}
	}

	/**
	 * Delet dom.
	 *
	 * @param returnObjList
	 *            the return obj list
	 */
	@SuppressWarnings("unchecked")
	private void deletDom(final List<List<?>> returnObjList) {
		if (!returnObjList.isEmpty()) {
			final List<String> domKeyList = (List<String>) returnObjList.get(0);
			for (final String key : domKeyList) {
				batchExecutionBO.deleteDom(key);
			}
		}
	}

	/**
	 * Execute target.
	 *
	 * @param executionBean
	 *            the execution bean
	 * @param testCaseName
	 *            the test case name
	 * @param batchId
	 *            the batchId
	 * @param resultTemplatePath
	 *            the result template path
	 * @param injectionScript
	 *            the injection script
	 * @param excelSheetName
	 *            the excel sheet name
	 * @param perfectoUserName
	 *            the perfecto user name
	 * @param perfectoPassword
	 *            the perfecto password
	 * @throws Exception
	 *             the exception
	 */
	private void executeTarget(final ExecutionBean executionBean, final String testCaseName, final int batchId,
		final String resultTemplatePath, final String injectionScript, final String excelSheetName, final String perfectoUserName,
		final String perfectoPassword) throws Exception {
		excelReportWriter.createExcel(executionBean, testCaseName);
		final List<SelectedBrowserOS> browsersExecutionList = new ArrayList<SelectedBrowserOS>();
		final List<SelectedBrowserOS> ieBrowsersExecutionList = new ArrayList<SelectedBrowserOS>();
		final Batch batch = batchExecutionBO.getBatchTestScriptDetail(batchId);
		final List<SelectedBrowserOS> selectBrowserOsList = getBrowserOsList(batch, testCaseName);
		executionBean.setExecutionMatrixForEachTest(selectBrowserOsList);
		if (executionBean.getWaittimeConfigForm().isParallelExecutionIndicator()) {
			for (final SelectedBrowserOS selectedBrowserOS : executionBean.getExecutionMatrixForEachTest()) {
				browsersExecutionList.add(selectedBrowserOS);
			}
		} else {
			for (final SelectedBrowserOS selectedBrowserOS : executionBean.getExecutionMatrixForEachTest()) {
				if (selectedBrowserOS.getSelectedBroswer().equalsIgnoreCase(BrowserNameEnum.IE.name())) {
					ieBrowsersExecutionList.add(selectedBrowserOS);
				} else {
					browsersExecutionList.add(selectedBrowserOS);
				}
			}
		}
		int counter = 1;

		if (executionBean.getExecutorTypeEnum().getValue().equals(ExecutorTypeEnum.TEST_SCRIPT_TYPE_BENCHMRK.getValue())) {
			testCaseBO.updateTestCaseStatus(testCaseName, batchId, KeyConstants.EXECUTION_RUNNING,
				KeyConstants.TEST_SCRIPT_TYPE_BENCHMRK);
		} else {
			// Update test case as running
			testCaseBO.updateTestCaseStatus(testCaseName, batchId, KeyConstants.EXECUTION_RUNNING,
				KeyConstants.TEST_SCRIPT_TYPE_FUNCTIONAL);
		}

		if (executionBean.getWaittimeConfigForm().isParallelExecutionIndicator()) {
			// PARALLEL EXECUTION OF all BROWSERS
			counter = executeTargetInParallel(browsersExecutionList, executionBean, testCaseName, batchId, resultTemplatePath,
				injectionScript, counter, excelSheetName, perfectoUserName, perfectoPassword);
		} else {
			// PARALLEL EXECUTION OF Chrome, Firefox, Safari BROWSERS
			counter = executeTargetInParallel(browsersExecutionList, executionBean, testCaseName, batchId, resultTemplatePath,
				injectionScript, counter, excelSheetName, perfectoUserName, perfectoPassword);

			// PARALLEL EXECUTION OF Internet Explorer BROWSERS
			executeTargetInParallel(ieBrowsersExecutionList, executionBean, testCaseName, batchId, resultTemplatePath,
				injectionScript, counter, excelSheetName, perfectoUserName, perfectoPassword);
		}
	}

	/**
	 * Execute target parallely.
	 *
	 * @param parallelExecutionList
	 *            the parallel execution list
	 * @param executionBean
	 *            the execution bean
	 * @param testCaseName
	 *            the test case name
	 * @param batchId
	 *            the batch id
	 * @param resultTemplatePath
	 *            the result template path
	 * @param injectionScript
	 *            the injection script
	 * @param counter
	 *            the counter
	 * @param excelSheetName
	 *            the excel sheet name
	 * @param perfectoUserName
	 *            the perfecto user name
	 * @param perfectoPassword
	 *            the perfecto password
	 * @return the int
	 * @throws Exception
	 *             the exception
	 */
	@SuppressWarnings("unchecked")
	private int executeTargetInParallel(final List<SelectedBrowserOS> parallelExecutionList, final ExecutionBean executionBean,
		final String testCaseName, final int batchId, final String resultTemplatePath, final String injectionScript, int counter,
		final String excelSheetName, final String perfectoUserName, final String perfectoPassword) throws Exception {
		final List<Future<Object>> callableList = new ArrayList<Future<Object>>();
		for (final SelectedBrowserOS selectedBrowserOS : parallelExecutionList) {
			logger.info("PARALLEL BROWSER : " + selectedBrowserOS.getSelectedBroswer() + "-"
				+ selectedBrowserOS.getBroswerVersion());
			final Executor executor = buildExecutor(selectedBrowserOS, executionBean, testCaseName, batchId, resultTemplatePath,
				injectionScript, counter++, excelSheetName, perfectoUserName, perfectoPassword);
			final Future<Object> future = (Future<Object>) taskExecutor.submit(executor);
			callableList.add(future);
		}

		for (final Future<Object> obj : callableList) {
			try {
				obj.get();
			} catch (Exception e) {
				logger.error(e.getMessage(), e);
			}
		}
		return counter;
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
	@SuppressWarnings("rawtypes")
	private List<SelectedBrowserOS> getBrowserOsList(final Batch batch, final String testCaseName) {

		final List<SelectedBrowserOS> selBrowserOsList = new ArrayList<SelectedBrowserOS>();
		final HashSet<Execution> executionSet = new HashSet<Execution>(batch.getBatchTest());

		final Iterator iterator = executionSet.iterator();

		while (iterator.hasNext()) {
			final Execution executionObj = (Execution) iterator.next();

			if (!executionObj.isRefExeInd() && executionObj.getTestScriptName().equals(testCaseName)) {
				final SelectedBrowserOS selBrowserOsObj = new SelectedBrowserOS();

				final String browser = executionObj.getBrowser();
				String browserName = "";
				String browserVersion = "";
				if (browser.contains("-")) {
					final String[] browserComp = browser.split("-");
					browserName = browserComp[0];
					browserVersion = browserComp[1];
				} else {
					browserName = browser;
					browserVersion = "0";
				}
				selBrowserOsObj.setBroswerVersion(browserVersion);
				selBrowserOsObj.setOperatingSystem(executionObj.getOs());
				selBrowserOsObj.setSelectedBroswer(browserName);
				selBrowserOsObj.setExecutionId(executionObj.getExecutionId());
				selBrowserOsObj.setUdid(executionObj.getUdid());
				selBrowserOsObj.setBrowserCount(executionObj.getBrowserSequence());
				selBrowserOsObj.setParentExecutionId((int) executionObj.getParentExecutionId());
				selBrowserOsList.add(selBrowserOsObj);
			}
		}
		return selBrowserOsList;
	}

	/**
	 * Builds the executor.
	 *
	 * @param executionCase
	 *            the execution case
	 * @param executionBean
	 *            the execution bean
	 * @param testCaseName
	 *            the test case name
	 * @param batchId
	 *            the batchId
	 * @param resultTemplatePath
	 *            the result template path
	 * @param injectionScript
	 *            the injection script
	 * @param counter
	 *            the counter
	 * @param excelSheetName
	 *            the excel sheet name
	 * @return the executor
	 * @throws Exception
	 *             the exception
	 */
	public Executor buildExecutor(final SelectedBrowserOS executionCase, final ExecutionBean executionBean,
		final String testCaseName, final int batchId, final String resultTemplatePath, final String injectionScript,
		final int counter, final String excelSheetName) throws Exception {
		final SingleThreadExecutionBean singleThreadExecutionBean = referenceExecutionService.buildExecutionBean(executionBean,
			testCaseName, batchId);
		HashMap<Integer, TestStep> testStepMap = new LinkedHashMap<Integer, TestStep>();
		final int browserSequence = executionCase.getBrowserCount() == 0 ? counter : executionCase.getBrowserCount();
		testStepMap = excelReader.buildCommanObjectFromExcelSheet(executionBean.getUserName(), executionBean.getUploadPath(),
			testCaseName, executionBean.isReferenceExecutionRequired() ? browserSequence : browserSequence - 1, executionBean,
			testStepMap, KeyConstants.TESTCASE_INFORMATIVE_TOTAL_ROWS + 1, false, excelSheetName);
		batchExecutionBO.addTargetBrowserSequence(executionCase.getExecutionId(), browserSequence);
		singleThreadExecutionBean.setBrowser(executionCase.getSelectedBroswer());
		singleThreadExecutionBean.setVersion(executionCase.getBroswerVersion());
		if (executionCase.getOperatingSystem().contains("-MOBILEDEVICE-")) {
			final String[] mobileDevice = executionCase.getOperatingSystem().split("-MOBILEDEVICE-");
			singleThreadExecutionBean.setOs(mobileDevice[0]);
			singleThreadExecutionBean.setTargetDevice(mobileDevice[1]);
		} else {
			singleThreadExecutionBean.setOs(executionCase.getOperatingSystem());
		}
		singleThreadExecutionBean.setExecutionId(executionCase.getExecutionId());
		singleThreadExecutionBean.setRefBrowser(executionBean.getReferenceBrowser());
		singleThreadExecutionBean.setRefVersion(executionBean.getReferenceBrowserVersion());
		singleThreadExecutionBean.setRefOs(executionBean.getReferenceOS());
		singleThreadExecutionBean.setRefDevice(executionBean.getDeviceName());
		singleThreadExecutionBean.setExcelSheetName(excelSheetName);
		singleThreadExecutionBean.setDeviceList(executionBean.getDeviceList());
		singleThreadExecutionBean.setParentExecutionId(executionCase.getParentExecutionId());
		excelReportWriter.createSheet(executionBean, executionCase.getSelectedBroswer(), executionCase.getBroswerVersion(),
			executionCase.getOperatingSystem(), testCaseName, executionCase.getExecutionId());

		final Executor executor = executorFactory.getExecutor(KeyConstants.TEST_SCRIPT_TYPE_FUNCTIONAL, singleThreadExecutionBean,
			injectionScript, resultTemplatePath);
		executor.setReferenceRequired(executionBean.isReferenceExecutionRequired());
		executor.setWaittimeConfigForm(executionBean.getWaittimeConfigForm());
		executor.setTestStepMap(testStepMap);
		executor.setReferenceBrowser(executionBean.getReferenceBrowser());
		executor.setReferenceOS(executionBean.getReferenceOS());
		executor.setRefDevice(executionBean.getDeviceName());
		executor.setDeviceList(executionBean.getDeviceList());
		if (executionBean.getReferenceBrowserVersion() != -1 && executionBean.getReferenceBrowserVersion() != 0) {
			executor.setReferenceVersion(String.valueOf(executionBean.getReferenceBrowserVersion()));
		} else {
			executor.setReferenceVersion("");
		}
		executor.setTestStepMap(testStepMap);

		// Making status to "Queued UP" for testScriptDettails
		batchExecutionBO.updateTestScriptStatus(singleThreadExecutionBean, KeyConstants.EXECUTION_QUEUED_UP);
		return executor;
	}

	/**
	 * Builds the executor.
	 *
	 * @param executionCase
	 *            the execution case
	 * @param executionBean
	 *            the execution bean
	 * @param testCaseName
	 *            the test case name
	 * @param batchId
	 *            the batch id
	 * @param resultTemplatePath
	 *            the result template path
	 * @param injectionScript
	 *            the injection script
	 * @param counter
	 *            the counter
	 * @param excelSheetName
	 *            the excel sheet name
	 * @param perfectoUser
	 *            the perfecto user
	 * @param perfectoPassword
	 *            the perfecto password
	 * @return the executor
	 * @throws Exception
	 *             the exception
	 */
	public Executor buildExecutor(final SelectedBrowserOS executionCase, final ExecutionBean executionBean,
		final String testCaseName, final int batchId, final String resultTemplatePath, final String injectionScript,
		final int counter, final String excelSheetName, final String perfectoUser, final String perfectoPassword) throws Exception {
		final SingleThreadExecutionBean singleThreadExecutionBean = referenceExecutionService.buildExecutionBean(executionBean,
			testCaseName, batchId);
		HashMap<Integer, TestStep> testStepMap = new LinkedHashMap<Integer, TestStep>();
		final int browserSequence = executionCase.getBrowserCount() == 0 ? counter : executionCase.getBrowserCount();
		testStepMap = excelReader.buildCommanObjectFromExcelSheet(executionBean.getUserName(), executionBean.getUploadPath(),
			testCaseName, executionBean.isReferenceExecutionRequired() ? browserSequence : browserSequence - 1, executionBean,
			testStepMap, KeyConstants.TESTCASE_INFORMATIVE_TOTAL_ROWS + 1, false, excelSheetName);
		batchExecutionBO.addTargetBrowserSequence(executionCase.getExecutionId(), browserSequence);
		singleThreadExecutionBean.setBrowser(executionCase.getSelectedBroswer());
		singleThreadExecutionBean.setVersion(executionCase.getBroswerVersion());
		if (executionCase.getOperatingSystem().contains("-MOBILEDEVICE-")) {
			final String[] mobileDevice = executionCase.getOperatingSystem().split("-MOBILEDEVICE-");
			singleThreadExecutionBean.setOs(mobileDevice[0]);
			singleThreadExecutionBean.setTargetDevice(mobileDevice[1]);
		} else {
			singleThreadExecutionBean.setOs(executionCase.getOperatingSystem());
		}
		singleThreadExecutionBean.setExecutionId(executionCase.getExecutionId());
		singleThreadExecutionBean.setRefBrowser(executionBean.getReferenceBrowser());
		singleThreadExecutionBean.setRefVersion(executionBean.getReferenceBrowserVersion());
		singleThreadExecutionBean.setRefOs(executionBean.getReferenceOS());
		singleThreadExecutionBean.setRefDevice(executionBean.getDeviceName());
		singleThreadExecutionBean.setExcelSheetName(excelSheetName);
		singleThreadExecutionBean.setDeviceList(executionBean.getDeviceList());
		singleThreadExecutionBean.setParentExecutionId(executionCase.getParentExecutionId());
		excelReportWriter.createSheet(executionBean, executionCase.getSelectedBroswer(), executionCase.getBroswerVersion(),
			executionCase.getOperatingSystem(), testCaseName, executionCase.getExecutionId());

		final Executor executor = executorFactory.getExecutor(KeyConstants.TEST_SCRIPT_TYPE_FUNCTIONAL, singleThreadExecutionBean,
			injectionScript, resultTemplatePath);
		executor.setReferenceRequired(executionBean.isReferenceExecutionRequired());
		executor.setWaittimeConfigForm(executionBean.getWaittimeConfigForm());
		executor.setTestStepMap(testStepMap);
		executor.setReferenceBrowser(executionBean.getReferenceBrowser());
		executor.setReferenceOS(executionBean.getReferenceOS());
		executor.setRefDevice(executionBean.getDeviceName());
		executor.setDeviceList(executionBean.getDeviceList());
		executor.setPerfectoUserName(perfectoUser);
		executor.setPerfectoPassword(perfectoPassword);
		executor.setDeviceUdid(executionCase.getUdid());
		executor.setBrowserSequence(executionBean.isReferenceExecutionRequired() ? browserSequence : browserSequence - 1);
		if (executionBean.getReferenceBrowserVersion() != -1 && executionBean.getReferenceBrowserVersion() != 0) {
			executor.setReferenceVersion(String.valueOf(executionBean.getReferenceBrowserVersion()));
		} else {
			executor.setReferenceVersion("");
		}
		executor.setTestStepMap(testStepMap);

		// Making status to "Queued UP" for testScriptDettails
		batchExecutionBO.updateTestScriptStatus(singleThreadExecutionBean, KeyConstants.EXECUTION_QUEUED_UP);
		return executor;
	}

	/**
	 * Check for if.
	 *
	 * @param resultMap
	 *            the result map
	 * @param i
	 *            the i
	 * @return true, if successful
	 */
	private boolean checkForIf(final Map<Integer, TestStep> resultMap, final Integer i) {
		if (resultMap.get(i - 1) != null) {
			if (resultMap.get(i - 1).getKeyWord().equalsIgnoreCase(EventEnum.startif.toString())) {
				return false;
			}
		}
		return true;
	}

	/**
	 * Checks if is reference step failed.
	 *
	 * @param resultMap
	 *            the result map
	 * @param stepsFailedFlag
	 *            the steps failed flag
	 * @param testSteps
	 *            the test steps
	 * @param executionBean
	 *            the execution bean
	 * @param testCaseName
	 *            the test case name
	 * @param batchId
	 *            the batch id
	 * @param execution
	 *            the execution
	 * @return true, if is reference step failed
	 * @throws FileNotFoundException
	 *             the file not found exception
	 */
	private boolean isReferenceStepFailed(final Map<Integer, Result> resultMap, boolean stepsFailedFlag,
		final Map<Integer, TestStep> testSteps, final ExecutionBean executionBean, final String testCaseName, final int batchId,
		final Execution execution) throws FileNotFoundException {
		final Iterator<Integer> itr = resultMap.keySet() != null ? resultMap.keySet().iterator() : null;
		if (itr != null) {
			while (itr.hasNext()) {
				final Integer i = itr.next();
				final Result res = resultMap.get(i);
				if (!res.getStatus().equalsIgnoreCase("Pass") && checkForIf(testSteps, i)) {
					stepsFailedFlag = true;
					break;
				}
			}
		}
		if (stepsFailedFlag) {
			final PrintWriter writer = mavunoUtilities.createErrorLog(executionBean, testCaseName, "Error_Reference.log", true);
			mavunoUtilities.writeErrorLog(resultMap, writer);
			batchExecutionBO.updateStatusForTargetTestScript(batchId, testCaseName, KeyConstants.EXECUTION_EXCEPTION);
			batchExecutionBO.updateExecutionStatus(execution.getExecutionId(), KeyConstants.EXECUTION_EXCEPTION);
			writer.close();
		}
		return stepsFailedFlag;
	}

	/**
	 * Checks if is test case status killed.
	 *
	 * @param executionList
	 *            the execution list
	 * @return true, if is test case status killed
	 */
	private boolean isTestCaseStatusKilled(final List<Execution> executionList) {
		final int totalRecords = executionList.size();
		int totalKilledRecords = 0;

		for (final Execution execution : executionList) {
			if (execution.getExeStatus().equals(KeyConstants.EXECUTION_KILLED)) {
				totalKilledRecords++;
			}
		}
		if (totalKilledRecords == totalRecords) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * Stack trace to string.
	 *
	 * @param e
	 *            the e
	 * @return the string
	 */
	private String stackTraceToString(final Throwable e) {
		final StringBuilder sb = new StringBuilder();
		sb.append(e.getMessage());
		for (final StackTraceElement element : e.getStackTrace()) {
			sb.append(element.toString());
			sb.append("\n");
		}
		return sb.toString();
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
	 * Sets the html report writer.
	 *
	 * @param htmlReportWriter
	 *            the htmlReportWriter to set
	 */
	public void setHtmlReportWriter(final HTMLReportWriter htmlReportWriter) {
		this.htmlReportWriter = htmlReportWriter;
	}

	/**
	 * Sets the excel reader.
	 *
	 * @param excelReader
	 *            the excelReader to set
	 */
	public void setExcelReader(final ExcelReader excelReader) {
		this.excelReader = excelReader;
	}

	/**
	 * Sets the reference execution service.
	 *
	 * @param referenceExecutionService
	 *            the referenceExecutionService to set
	 */
	public void setReferenceExecutionService(final ReferenceExecutionService referenceExecutionService) {
		this.referenceExecutionService = referenceExecutionService;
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
	/**
	 * Insert test case details.
	 *
	 * @param executionBean
	 *            the execution bean
	 * @param batchId
	 *            the batch id
	 * @param batchName
	 *            the batch name
	 * @return true, if successful
	 */
	private boolean insertTestCaseDetails(final ExecutionBean executionBean, final int batchId, final String batchName) {
		final List<TestCaseDetails> testCaseDetailsList = new ArrayList<TestCaseDetails>();
		final Batch batchRes = batchExecutionBO.getBatchTestScriptDetail(batchId);

		try {
			for (final String testCaseName : executionBean.getTestCaseList()) {
				final TestCaseDetails testCaseDetails = new TestCaseDetails();

				final String modifiedTestCaseName = testCaseName.split("---ENS---")[1];
				final String excelSheetName = testCaseName.split("---ENS---")[0];
				testCaseDetails.setTestCaseName(modifiedTestCaseName);
				testCaseDetails.setBatch(batchRes);
				testCaseDetails.setTestCaseStatus(KeyConstants.EXECUTION_NOT_STARTED);
				testCaseDetails.setExcelSheetName(excelSheetName);

				long testCaseId = 0;
				if (executionBean.getIsAlmSynced() != null && executionBean.getIsAlmSynced().equalsIgnoreCase("Y")) {
					final String testCaseFolderName = executionBean.getTestCaseFolderName();
					testCaseId = almIntegrationService.getTestCaseIdFromTestCaseName(executionBean.getUserName(),
						modifiedTestCaseName, testCaseFolderName);
					if (testCaseId != 0) {
						testCaseDetails.setTestCaseFolder(executionBean.getTestCaseFolderName());
					} else {
						batchExecutionBO.updateAlmFlagOfBatch(batchId, "N");
					}
				} else {
					testCaseDetails.setTestCaseFolder(null);
				}
				testCaseDetails.setTestCaseId(testCaseId);

				testCaseDetailsList.add(testCaseDetails);
			}
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		}
		final boolean isTestCaseDetailsInserted = testCaseBO.insertTestCaseDetails(testCaseDetailsList);
		return isTestCaseDetailsInserted;
	}

	/**
	 * Auto execute batch.
	 *
	 * @param executionBean
	 *            the execution bean
	 * @param batchId
	 *            the batch id
	 */
	@Async
	private void autoExecuteBatch(final ExecutionBean executionBean, final int batchId) {
		try {
			final Batch bat = batchExecutionBO.getBatchTestScriptDetail(batchId);
			final ExecutionBean reRunExecutionBean = new ExecutionBean();
			final String userName = executionBean.getUserName();
			final String uploadPath = executionBean.getUploadPath();
			reRunExecutionBean.setUserName(userName);
			reRunExecutionBean.setUploadPath(uploadPath);
			reRunExecutionBean.setHost(bat.getGridUrl());
			reRunExecutionBean.setAutoExecuteFailedTestcases(executionBean.isAutoExecuteFailedTestcases());
			reRunExecutionBean.setWaittimeConfigForm(executionBean.getWaittimeConfigForm());
			reRunExecutionBean.setExcelFileName(executionBean.getExcelFileName());
			reRunExecutionBean.setExcel_File_Name(executionBean.getExcel_File_Name());
			reRunExecutionBean.setReferenceExecutionRequired(executionBean.isReferenceExecutionRequired());
			reRunExecutionBean.setAutoExecuteLimitCount(executionBean.getAutoExecuteLimitCount() - 1);
			reRunExecutionBean.setRootBatchName(bat.getRootBatchName());
			reRunExecutionBean.setMasterReferenceBrowserVersionCombo(executionBean.getMasterReferenceBrowserVersionCombo());
			reRunExecutionBean.setReferenceBrowserVersionComboList(executionBean.getReferenceBrowserVersionComboList());
			final String SOURCE_FOLDER = uploadPath + File.separator + userName + File.separator + bat.getBatchName();
			final File sourceFolder = new File(SOURCE_FOLDER);
			if (reRunExecutionBean.getHost().contains("perfecto")) {
				reRunExecutionBean.setGridType(":" + "Perfecto");
			} else {
				reRunExecutionBean.setGridType(":" + "Selenium");
			}
			final List<DeviceConfigForm> perfectoDevices = new ArrayList<DeviceConfigForm>();

			if (reRunExecutionBean.getGridType().equals("Perfecto")) {
				final List<Devices> devicesList = deviceService.getAllDevices(userName);
				for (final Devices devices : devicesList) {
					if (devices.getGridType().equals(reRunExecutionBean.getGridType())) {
						perfectoDevices.add(new DeviceConfigForm(devices.getDeviceName(), devices.getUdid(), devices.getGridType(),
							devices.getDeviceOs()));
					}
				}
			}

			reRunExecutionBean.setPerfectoDeviceList(perfectoDevices);
			if (sourceFolder.isDirectory()) {
				autoRerunBatch(batchExecutionBO, bat, reRunExecutionBean, batchId, sourceFolder, uploadPath);
			}
		} catch (final Exception e) {
			logger.error(e.getMessage());
		}
	}


	/**
	 * Creates the batch for auto rerun.
	 *
	 * @param sourceFolder
	 *            the source folder
	 * @param executionBean
	 *            the execution bean
	 * @param batchExecutionBO
	 *            the batch execution bo
	 * @param bat
	 *            the bat
	 * @param uploadPath
	 *            the upload path
	 * @param testCaseName
	 *            the test case name
	 * @return the execution bean
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 */
	private ExecutionBean createBatchForAutoRerun(final File sourceFolder, final ExecutionBean executionBean,
		final BatchExecutionBO batchExecutionBO, final Batch bat, final String uploadPath, final String testCaseName)
		throws IOException {

		final Batch rootBatch = batchExecutionBO.getBatchTestScriptDetail(executionBean.getRootBatchName());
		final File[] matchingFiles = sourceFolder.listFiles(new FilenameFilter() {
			@Override
			public boolean accept(final File dir, final String name) {
				return name.endsWith(".xls");
			}
		});

		if (matchingFiles[0].isFile()) {
			executionBean
			.setExecutorTypeEnum(KeyConstants.TEST_SCRIPT_TYPE_FUNCTIONAL.equals(bat.getBatchType()) ? ExecutorTypeEnum.TEST_SCRIPT_TYPE_FUNCTIONAL
				: ExecutorTypeEnum.TEST_SCRIPT_TYPE_FUNCTIONAL_UI);
			final int batchId = batchExecutionBO.getBatchTestScriptDetail(executionBean.getRootBatchName()).getBatchId();
			final List<String> testCasenameList = testCaseBO.getTestCaseNames(batchId);
			Collections.reverse(testCasenameList);
			int testCaseCount = 1;
			for (final String testCase : testCasenameList) {
				if (testCase.equals(testCaseName)) {
					break;
				}
				testCaseCount++;
			}
			executionBean.setBatchName(batchExecutionBO.getBatchName(executionBean.getRootBatchName(),
				Math.abs(executionBean.getAutoExecuteLimitCount() - rootBatch.getAutoRerunCount()), testCaseCount));
			final File dir = new File(uploadPath + File.separator + bat.getUserName() + File.separator
				+ executionBean.getBatchName());
			if (!dir.exists()) {
				dir.mkdirs();
			}
			// Create the file on specified context param location
			String fileNameCons = "";
			final List<File> excelFileList = Arrays.asList(matchingFiles);
			for (final File fileObject : excelFileList) {
				FileUtils.copyFileToDirectory(new File(sourceFolder + File.separator + fileObject.getName()), dir);
				fileNameCons = fileNameCons + fileObject.getName() + ",";
			}
			executionBean.setExcel_File_Name(fileNameCons);

		}
		return executionBean;
	}


	/**
	 * Auto rerun batch.
	 *
	 * @param batchExecutionBO
	 *            the batch execution bo
	 * @param bat
	 *            the bat
	 * @param executionBean
	 *            the execution bean
	 * @param batchId
	 *            the batch id
	 * @param sourceFolder
	 *            the source folder
	 * @param uploadPath
	 *            the upload path
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 * @throws JSONException
	 *             the JSON exception
	 * @throws InterruptedException
	 *             the interrupted exception
	 * @throws BiffException
	 *             the biff exception
	 */
	private void autoRerunBatch(final BatchExecutionBO batchExecutionBO, final Batch bat, final ExecutionBean executionBean,
		final int batchId, final File sourceFolder, final String uploadPath) throws IOException, JSONException,
		InterruptedException, BiffException {

		final List<Execution> testExecutionList = batchExecutionBO.getTestScriptList(batchId);
		final Set<String> testCaseSet = new HashSet<String>();
		final Map<String, Execution> testCaseExcelMap = new HashMap<String, Execution>();
		final List<String> testCaseList = new ArrayList<String>();
		for (final Execution e : testExecutionList) {
			if (e.getExeStatus().equals(KeyConstants.EXECUTION_EXCEPTION)
				|| e.getExeStatus().equals(KeyConstants.EXECUTION_COMPLETED_EXCEPTION)) {
				testCaseSet.add(e.getTestScriptName());
				testCaseExcelMap.put(e.getTestScriptName(), e);
			}
		}
		for (final String cases : testCaseSet) {
			testCaseList.add(cases);
		}

		if (testCaseList != null && testCaseList.size() > 0) {
			for (final String testCaseName : testCaseList) {
				final List<String> testCaseListMod = new ArrayList<String>();
				ExecutionBean rerunExecutionBean = executionBean;
				rerunExecutionBean = createBatchForAutoRerun(sourceFolder, rerunExecutionBean, batchExecutionBO, bat, uploadPath,
					testCaseName);
				final Execution execution = testCaseExcelMap.get(testCaseName);
				final String testCaseExcelMod = execution.getExcelSheetName() + "---ENS---" + testCaseName;
				testCaseListMod.add(testCaseExcelMod);
				rerunExecutionBean.setTestCaseList(testCaseListMod);
				rerunExecutionBean = buildExecution(testCaseName, rerunExecutionBean, batchId, batchExecutionBO);
				final List<TestCaseSuit> mainTestCaseSuitList = new ArrayList<TestCaseSuit>();
				final List<TestCaseSuitHolder> mainTestCaseSuitHolderList = new ArrayList<TestCaseSuitHolder>();
				final List<TestCaseSuit> testCaseSuitListForThisExcelObj = testSuiteReader.readTestSuite(
					rerunExecutionBean.getUserName(), rerunExecutionBean.getUploadPath(), rerunExecutionBean,
					execution.getExcelSheetName());
				final TestCaseSuitHolder testCaseHolder = getTestCaseSuitHolderList(testCaseSuitListForThisExcelObj,
					execution.getExcelSheetName());
				mainTestCaseSuitList.addAll(testCaseSuitListForThisExcelObj);
				mainTestCaseSuitHolderList.add(testCaseHolder);
				rerunExecutionBean.setTestSuitsCaseList(mainTestCaseSuitList);
				rerunExecutionBean.setTestCaseHolderList(mainTestCaseSuitHolderList);
				if (rerunExecutionBean != null) {
					try {
						executeBatchTest(rerunExecutionBean);
						Thread.sleep(2000);
					} catch (final Exception e) {
						logger.error(e.getMessage());
					}
				}
			}
		}
	}

	/**
	 * Builds the execution.
	 *
	 * @param testCaseSet
	 *            the test case set
	 * @param executionBean
	 *            the execution bean
	 * @param batchId
	 *            the batch id
	 * @param batchExecutionBO
	 *            the batch execution bo
	 * @return the execution bean
	 */
	private ExecutionBean buildExecution(final String testCaseSet, final ExecutionBean executionBean, final int batchId,
		final BatchExecutionBO batchExecutionBO) {
		try {
			final List<Execution> testExecutionList = batchExecutionBO.getCompleteExecutionList(batchId, testCaseSet);
			final List<SelectedBrowserOS> selectedBrowserOSList = new LinkedList<SelectedBrowserOS>();
			final List<Execution> targetExecutionList = new ArrayList<Execution>();

			for (final Execution exe : testExecutionList) {
				if (!exe.isRefExeInd()) {
					targetExecutionList.add(exe);
				}
			}

			for (final Execution exe : targetExecutionList) {
				if (exe.getExeStatus().equals(KeyConstants.EXECUTION_EXCEPTION)
					|| exe.getExeStatus().equals(KeyConstants.EXECUTION_COMPLETED_EXCEPTION)) {
					final SelectedBrowserOS ob = new SelectedBrowserOS();
					final String browserVersionArray[] = exe.getBrowser().split("-");
					ob.setBroswerVersion(browserVersionArray[1]);
					ob.setSelectedBroswer(browserVersionArray[0]);
					ob.setOperatingSystem(exe.getOs());
					ob.setBrowserCount(exe.getBrowserSequence());
					ob.setUdid(exe.getUdid());
					selectedBrowserOSList.add(ob);
				}
			}
			executionBean.setExecutionMatrixForEachTest(selectedBrowserOSList);
		} catch (final Exception e) {
			logger.error(e.getMessage());
		}
		return executionBean;
	}

	/**
	 * Gets the test case suit holder list.
	 *
	 * @param testCaseSuitList
	 *            the test case suit list
	 * @param excelSheetName
	 *            the excel sheet name
	 * @return the test case suit holder list
	 */
	private TestCaseSuitHolder getTestCaseSuitHolderList(final List<TestCaseSuit> testCaseSuitList, final String excelSheetName) {
		final TestCaseSuitHolder testCaseSuitHolder = new TestCaseSuitHolder();
		testCaseSuitHolder.setTestCaseSuitList(testCaseSuitList);
		testCaseSuitHolder.setExcelSheet(excelSheetName);
		return testCaseSuitHolder;
	}

	/**
	 * Test case execution.
	 *
	 * @param executionBean
	 *            the execution bean
	 * @param actualTestCaseName
	 *            the actual test case name
	 * @param injectionScript
	 *            the injection script
	 * @param batchId
	 *            the batch id
	 * @param scrollScript
	 *            the scroll script
	 * @param excelSheetName
	 *            the excel sheet name
	 * @param perfectoUserName
	 *            the perfecto user name
	 * @param perfectoPassword
	 *            the perfecto password
	 * @param resultTemplatePath
	 *            the result template path
	 * @param stepsFailedFlag
	 *            the steps failed flag
	 * @param execution
	 *            the execution
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 */
	@SuppressWarnings("unchecked")
	private void testCaseExecution(final ExecutionBean executionBean, final String actualTestCaseName,
		final String injectionScript, final int batchId, final String scrollScript, final String excelSheetName,
		final String perfectoUserName, final String perfectoPassword, final String resultTemplatePath, boolean stepsFailedFlag,
		final Execution execution) throws IOException {
		try {
			// objArray contains list of domkeys in position 0,
			// resultMap in position 1 and testStepMap in position
			// 2.
			/** Dodgy - Dead store to local variable **/
			Object[] objArray = new Object[2];
			if (executionBean.isReferenceExecutionRequired()
				&& !executionBean.getExecutorTypeEnum().getValue().equals(ExecutorTypeEnum.TEST_SCRIPT_TYPE_BENCHMRK.getValue())) {

				objArray = referenceExecutionService.referenceExecution(executionBean, actualTestCaseName, injectionScript,
					batchId, scrollScript, excelSheetName);

				final Map<Integer, Result> resultMap = (Map<Integer, Result>) objArray[1];

				// isReferenceStepFailed checks if any step has failed
				// during reference execution.
				stepsFailedFlag = isReferenceStepFailed(resultMap, stepsFailedFlag, (Map<Integer, TestStep>) objArray[2],
					executionBean, actualTestCaseName, batchId, execution);
			}

			// if all steps have passed then only execute target.
			if (!stepsFailedFlag) {
				final Batch batchResult = batchExecutionBO.getBatchTestScriptDetail(batchId);

				// Test Set Id Is USED as CONFIG-ID actually.
				final long testConfigId = batchResult.getAlmTestSetId();
				if (testConfigId != 0) {
					final TestCaseDetails testCaseDetail = testCaseBO.getTestCaseDetails(batchId, actualTestCaseName);
					final ALMEntityVO almEntityVO = almIntegrationService.createTestInstanceAndCreateNewRun(
						executionBean.getUserName(), String.valueOf(testCaseDetail.getTestCaseId()), String.valueOf(testConfigId));
					final long testInstanceId = new Long(almEntityVO.getTestInstanceId());
					testCaseBO.updateTestInstanceIdAndTestConfigId(testCaseDetail.getTestCaseDetailsId(), testInstanceId, new Long(
						almEntityVO.getTestConfigId()));
				}
				executeTarget(executionBean, actualTestCaseName, batchId, resultTemplatePath, injectionScript, excelSheetName,
					perfectoUserName, perfectoPassword);
			}
			if (executionBean.isReferenceExecutionRequired()
				&& !executionBean.getExecutorTypeEnum().getValue().equals(ExecutorTypeEnum.TEST_SCRIPT_TYPE_BENCHMRK.getValue())) {
				deletDom((List<List<?>>) objArray[0]);
			}
			testCaseBO.updateTestCaseStatus(actualTestCaseName, batchId, KeyConstants.EXECUTION_COMPLETED,
				KeyConstants.TEST_SCRIPT_TYPE_FUNCTIONAL);
			final TestCaseDetails testCaseDetails = testCaseBO.getTestCaseDetails(batchId, actualTestCaseName);
			if (batchExecutionBO.getBatchTestScriptDetail(batchId).getAlmTestSetId() != 0) {
				almIntegrationService.updateTestInstanceStatus(executionBean.getUserName(), testCaseDetails.getTestInstanceId(),
					"Passed", testCaseDetails.getStartDtm());
			}
		} catch (final Throwable et) {
			final PrintWriter writer = mavunoUtilities.createErrorLog(executionBean, actualTestCaseName, "Error_Technical.log",
				true);
			writer.println(stackTraceToString(et));
			batchExecutionBO.updateStatusForTargetTestScript(batchId, actualTestCaseName, KeyConstants.EXECUTION_EXCEPTION);
			batchExecutionBO.updateExecutionStatus(execution.getExecutionId(), KeyConstants.EXECUTION_EXCEPTION);

			// If execution fails in this block.
			testCaseBO.updateTestCaseStatus(actualTestCaseName, batchId, KeyConstants.EXECUTION_EXCEPTION,
				KeyConstants.TEST_SCRIPT_TYPE_FUNCTIONAL);
			final TestCaseDetails testCaseDetails = testCaseBO.getTestCaseDetails(batchId, actualTestCaseName);
			if (batchExecutionBO.getBatchTestScriptDetail(batchId).getAlmTestSetId() != 0) {
				almIntegrationService.updateTestInstanceStatus(executionBean.getUserName(), execution.getTestInstanceId(),
					"Failed", testCaseDetails.getStartDtm());
			}
			writer.close();
		}
		testCaseBO.updateTestCaseStatus(actualTestCaseName, batchId);
	}

}
