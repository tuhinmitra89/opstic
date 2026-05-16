package com.capgemini.ip.mavuno.service.execution.impl;

import java.io.File;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.phantomjs.PhantomJSDriverService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.capgemini.ip.mavuno.event.handler.BaseURLHandler;
import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.persistence.entity.Execution;
import com.capgemini.ip.mavuno.persistence.entity.StepDOM;
import com.capgemini.ip.mavuno.service.bean.executor.ExecutionBean;
import com.capgemini.ip.mavuno.service.bean.executor.MavunoWebDriver;
import com.capgemini.ip.mavuno.service.bean.executor.SingleThreadExecutionBean;
import com.capgemini.ip.mavuno.service.bean.node.TestStep;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.service.driver.DriverCreator;
import com.capgemini.ip.mavuno.service.enums.ExecutionOriginatorEnum;
import com.capgemini.ip.mavuno.service.enums.ExecutorTypeEnum;
import com.capgemini.ip.mavuno.service.execution.BatchExecutionBO;
import com.capgemini.ip.mavuno.service.execution.TestCaseBO;
import com.capgemini.ip.mavuno.service.keyword.RefKeyWordExecutionService;
import com.capgemini.ip.mavuno.utilities.ExcelReader;
import com.capgemini.ip.mavuno.utilities.MavunoUtilities;
import com.capgemini.ip.mavuno.utilities.ObjectUtility;

/**
 * The Class ReferenceExecutionService.
 */
@Service("referenceExecutionService")
public class ReferenceExecutionService {

	/** The logger. */
	private static final Logger logger = Logger.getLogger(ReferenceExecutionService.class);
	/** The excel reader. */
	@Autowired
	private ExcelReader excelReader;

	/** The batch execution bo. */
	@Autowired
	private BatchExecutionBO batchExecutionBO;

	/** The ref keyword execution service. */
	@Autowired
	@Qualifier("keyWordExecutionService")
	private RefKeyWordExecutionService refKeywordExecutionService;

	/** The base url handler. */
	@Autowired
	@Qualifier("baseURLHandler")
	private BaseURLHandler baseURLHandler;

	/** The driver creator impl. */
	@Autowired
	private DriverCreator driverCreatorImpl;

	/** The mavuno utilities. */
	@Autowired
	private MavunoUtilities mavunoUtilities;

	@Autowired
	private TestCaseBO testCaseBO;

	/**
	 * Reference execution.
	 *
	 * @param executionBean
	 *            the execution bean
	 * @param testCaseName
	 *            the test case name
	 * @param injectionScript
	 *            the injection script
	 * @param batchId
	 *            the batch id
	 * @param scrollScript
	 *            the scroll script
	 * @param excelSheetName
	 *            the excel sheet name
	 * @return the object[]
	 * @throws Throwable
	 *             the throwable
	 */
	@SuppressWarnings("unchecked")
	public Object[] referenceExecution(ExecutionBean executionBean, final String testCaseName, final String injectionScript,
		final int batchId, final String scrollScript, final String excelSheetName) throws Throwable {
		Map<Integer, List<String>> stepMap = null;
		final List<String> domKeyList = new ArrayList<String>();
		final List<List<?>> returnObjArray = new ArrayList<List<?>>(2);
		final Object[] objArrayTarget = new Object[3];
		PhantomJSDriverService service = null;
		MavunoWebDriver driver = null;
		boolean isHeadlessBrowser = false;

		final Execution execution = batchExecutionBO.getBatchTestScriptDetail(batchId, true, testCaseName, excelSheetName);
		if (!checkIfReferenceExecutionKilled(execution)) {

			try {
				// To update the status of ReferenceExecution in database.
				batchExecutionBO.updateExecutionStatus(execution.getExecutionId(), KeyConstants.EXECUTION_RUNNING);

				// Update the status of TestCase execution to initialize in
				// database.
				testCaseBO.updateTestCaseStatus(testCaseName, batchId, KeyConstants.EXECUTION_INITIALIZED,
					KeyConstants.TEST_SCRIPT_TYPE_FUNCTIONAL, excelSheetName);


				HashMap<Integer, TestStep> testStepMap = new LinkedHashMap<Integer, TestStep>();
				Object[] objArrayReference = new Object[2];


				testStepMap = excelReader.buildCommanObjectFromExcelSheet(executionBean.getUserName(),
					executionBean.getUploadPath(), testCaseName, 0, executionBean, testStepMap,
					KeyConstants.TESTCASE_INFORMATIVE_TOTAL_ROWS + 1, false, excelSheetName);

				executionBean = excelReader.buildExecutionBean(executionBean, executionBean.getUserName(),
					executionBean.getUploadPath(), testCaseName, excelSheetName);

				final SingleThreadExecutionBean singleThreadExecutionBean = buildExecutionBean(executionBean, testCaseName, batchId);

				if (executionBean.getReferenceOS().equalsIgnoreCase("Headless")) {
					isHeadlessBrowser = true;
					final String phantomJsFilePath = executionBean.getUploadPath() + File.separator
						+ "PhantomDriver\\phantomjs-1.9.8.exe";
					service = new PhantomJSDriverService.Builder().usingPhantomJSExecutable(new File(phantomJsFilePath))
						.usingAnyFreePort().build();
					service.start();
					driver = driverCreatorImpl.getWebDriver(executionBean.getHost(), executionBean.getReferenceBrowser(),
						"Windows 7", String.valueOf(executionBean.getReferenceBrowserVersion()), executionBean.getWidth(),
						executionBean.getHeight(), batchId, execution.getExecutionId(), executionBean.getWaittimeConfigForm()
							.getDriverImplicitWaittime(), executionBean.getDeviceName(), executionBean.getDeviceList());
				} else {
					driver = driverCreatorImpl.getWebDriver(executionBean.getHost(), executionBean.getReferenceBrowser(),
						executionBean.getReferenceOS(), String.valueOf(executionBean.getReferenceBrowserVersion()), executionBean
						.getWidth(), executionBean.getHeight(), batchId, execution.getExecutionId(), executionBean
						.getWaittimeConfigForm().getDriverImplicitWaittime(), executionBean.getDeviceName(), executionBean
						.getDeviceList());
				}

				if (driver == null) {
					logger.error("Selenium webdriver could not be created.");
					throw new MavunoException("Selenium webdriver could not be created.");
				}

				// BASE URL HANDLING TASK
				baseURLHandler.handleEvent(executionBean.getUrl(), driver, ExecutionOriginatorEnum.MAVUNOEXECUTION, executionBean
					.getWaittimeConfigForm().getBaseurlWaittime(), 0);

				addReferenceMobileBrowserWidth(driver, batchId, testCaseName);

				final StringBuilder screenShotPath = new StringBuilder();
				if (executionBean.getExecutorTypeEnum().equals(ExecutorTypeEnum.TEST_SCRIPT_TYPE_FUNCTIONAL_UI)
					|| executionBean.getExecutorTypeEnum().equals(ExecutorTypeEnum.TEST_SCRIPT_TYPE_BENCHMRK)) {
					screenShotPath.append(executionBean.getUploadPath()).append(File.separator);
					screenShotPath.append(executionBean.getUserName()).append(File.separator);
					screenShotPath.append(executionBean.getBatchName()).append(File.separator);
					screenShotPath.append(testCaseName).append(File.separator);
					screenShotPath.append("Reference");
				}

				if (mavunoUtilities.isDrivrSessionValid(driver)) {
					objArrayReference = refKeywordExecutionService.executeSeries(executionBean, driver, testStepMap, testCaseName,
						injectionScript, singleThreadExecutionBean, screenShotPath.toString(), execution, isHeadlessBrowser);
					if (executionBean.getReferenceOS().equalsIgnoreCase("Headless") && service != null) {
						service.stop();
					}
					try {
						driver.quit();
					} catch (final Exception e) {
						logger.error("Exception occured. The exception is " + e.getMessage());
					}
				}


				stepMap = (Map<Integer, List<String>>) objArrayReference[0];

				String key = "";
				final Iterator<Integer> it = stepMap != null && stepMap.keySet() != null ? stepMap.keySet().iterator() : null;
				if (it != null) {
					while (it.hasNext()) {
						final Integer step = it.next();
						key = executionBean.getUserName() + "_" + executionBean.getBatchName() + "_" + testCaseName + "_"
							+ executionBean.getReferenceOS() + "_" + executionBean.getReferenceBrowser()
							+ executionBean.getReferenceBrowserVersion() + "_" + step.toString();
						final StepDOM stepDom = new StepDOM();
						stepDom.setId(key);
						stepDom.setDomList(ObjectUtility.getByteArrayObject(stepMap.get(step)));
						domKeyList.add(key);
						batchExecutionBO.saveDom(stepDom);
					}
				}
				returnObjArray.add(domKeyList);

				objArrayTarget[0] = returnObjArray;
				objArrayTarget[1] = objArrayReference[1];
				objArrayTarget[2] = testStepMap;

				batchExecutionBO.updateExecutionStatus(execution.getExecutionId(), KeyConstants.EXECUTION_COMPLETED);
				return objArrayTarget;
			} catch (final Throwable e) {
				logger.error("An Exception occured while running reference browser.", e);
				batchExecutionBO.updateExecutionStatus(execution.getExecutionId(), KeyConstants.EXECUTION_EXCEPTION);

				// If reference execution fails, test case status is updated as
				// failed.
				testCaseBO.updateTestCaseStatus(testCaseName, batchId, KeyConstants.EXECUTION_EXCEPTION,
					KeyConstants.TEST_SCRIPT_TYPE_FUNCTIONAL);

				final PrintWriter writer = mavunoUtilities.createErrorLog(executionBean, testCaseName, "Error_Reference.log", true);
				writer.println(e.getMessage());
				writer.close();
			}
		} else {
			logger.error("Reference execution was killed before it started.");
			return objArrayTarget;
		}
		return objArrayTarget;
	}

	/**
	 * Adds the reference mobile browser width.
	 *
	 * @param driver
	 *            the driver
	 * @param batchId
	 *            the batch id
	 * @param testCaseName
	 *            the test case name
	 */
	private void addReferenceMobileBrowserWidth(final WebDriver driver, final int batchId, final String testCaseName) {
		final int totalWidth = ((Long) ((JavascriptExecutor) driver).executeScript("return document.body.scrollWidth")).intValue();
		batchExecutionBO.addReferenceMobileBrowserWidth(totalWidth, batchId, testCaseName);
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
	 * @return the single thread execution bean
	 */
	public SingleThreadExecutionBean buildExecutionBean(final ExecutionBean executionBean, final String testCaseName,
		final int batchId) {
		final SingleThreadExecutionBean singleThreadExecutionBean = new SingleThreadExecutionBean();
		singleThreadExecutionBean.setUserName(executionBean.getUserName());
		singleThreadExecutionBean.setHeight(executionBean.getHeight());
		singleThreadExecutionBean.setWidth(executionBean.getWidth());
		singleThreadExecutionBean.setHost(executionBean.getHost());
		singleThreadExecutionBean.setUrl(executionBean.getUrl());
		singleThreadExecutionBean.setTestName(testCaseName);
		singleThreadExecutionBean.setUploadPath(executionBean.getUploadPath());
		singleThreadExecutionBean.setBatchId(batchId);
		singleThreadExecutionBean.setBatchName(executionBean.getBatchName());
		singleThreadExecutionBean.setTestScriptType(executionBean.getExecutorTypeEnum().getValue());
		singleThreadExecutionBean.setFormFactor(executionBean.getFormFatcor());
		singleThreadExecutionBean.setDeviceList(executionBean.getDeviceList());
		if (executionBean.isHasBenchMarkReference()) {
			singleThreadExecutionBean.setHasBenchMarkReference(executionBean.isHasBenchMarkReference());
			singleThreadExecutionBean.setBenchMarkReferenceName(executionBean.getBenchMarkReferenceName());
		}
		return singleThreadExecutionBean;
	}

	/**
	 * Check if reference execution killed.
	 *
	 * @param execution
	 *            the execution
	 * @return true, if successful
	 */
	private boolean checkIfReferenceExecutionKilled(final Execution execution) {

		boolean isKilled = false;
		if (execution != null) {
			if (execution.getExeStatus().equals(KeyConstants.EXECUTION_KILLED)) {
				isKilled = true;
			}
		}
		return isKilled;
	}

	/**
	 * Gets the ref keyword execution service.
	 *
	 * @return the refKeywordExecutionService
	 */
	public RefKeyWordExecutionService getRefKeywordExecutionService() {
		return refKeywordExecutionService;
	}

	/**
	 * Sets the ref keyword execution service.
	 *
	 * @param refKeywordExecutionService
	 *            the refKeywordExecutionService to set
	 */
	public void setRefKeywordExecutionService(final RefKeyWordExecutionService refKeywordExecutionService) {
		this.refKeywordExecutionService = refKeywordExecutionService;
	}

	/**
	 * Gets the excel reader.
	 *
	 * @return the excelReader
	 */
	public ExcelReader getExcelReader() {
		return excelReader;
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
	 * Gets the base url handler.
	 *
	 * @return the baseURLHandler
	 */
	public BaseURLHandler getBaseURLHandler() {
		return baseURLHandler;
	}

	/**
	 * Sets the base url handler.
	 *
	 * @param baseURLHandler
	 *            the baseURLHandler to set
	 */
	public void setBaseURLHandler(final BaseURLHandler baseURLHandler) {
		this.baseURLHandler = baseURLHandler;
	}

	/**
	 * Gets the batch execution bo.
	 *
	 * @return the batchExecutionBO
	 */
	public BatchExecutionBO getBatchExecutionBO() {
		return batchExecutionBO;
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
	 * Sets the mavuno utilities.
	 *
	 * @param mavunoUtilities
	 *            the mavunoUtilities to set
	 */
	public void setMavunoUtilities(final MavunoUtilities mavunoUtilities) {
		this.mavunoUtilities = mavunoUtilities;
	}

	/**
	 * Gets the driver creator impl.
	 *
	 * @return the driverCreatorImpl
	 */
	public DriverCreator getDriverCreatorImpl() {
		return driverCreatorImpl;
	}

	/**
	 * Sets the driver creator impl.
	 *
	 * @param driverCreatorImpl
	 *            the driverCreatorImpl to set
	 */
	public void setDriverCreatorImpl(final DriverCreator driverCreatorImpl) {
		this.driverCreatorImpl = driverCreatorImpl;
	}

}
