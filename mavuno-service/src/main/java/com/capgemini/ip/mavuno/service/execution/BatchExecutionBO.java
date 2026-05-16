package com.capgemini.ip.mavuno.service.execution;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.io.FileUtils;
import org.apache.log4j.Logger;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import com.capgemini.ip.mavuno.persistence.entity.Batch;
import com.capgemini.ip.mavuno.persistence.entity.Devices;
import com.capgemini.ip.mavuno.persistence.entity.Execution;
import com.capgemini.ip.mavuno.persistence.entity.ExecutionDetails;
import com.capgemini.ip.mavuno.persistence.entity.StepDOM;
import com.capgemini.ip.mavuno.persistence.entity.TestCaseDetails;
import com.capgemini.ip.mavuno.persistence.entity.User;
import com.capgemini.ip.mavuno.persistence.interfaces.BatchDAO;
import com.capgemini.ip.mavuno.persistence.service.DeviceService;
import com.capgemini.ip.mavuno.persistence.service.SubOrganizationService;
import com.capgemini.ip.mavuno.service.bean.BatchResultVO;
import com.capgemini.ip.mavuno.service.bean.ExecutionResultVO;
import com.capgemini.ip.mavuno.service.bean.GridBrowserVO;
import com.capgemini.ip.mavuno.service.bean.GridMachineVO;
import com.capgemini.ip.mavuno.service.bean.TestCaseResultVO;
import com.capgemini.ip.mavuno.service.bean.UserProfileVO;
import com.capgemini.ip.mavuno.service.bean.executor.BenchMarkBatchBean;
import com.capgemini.ip.mavuno.service.bean.executor.BenchMarkExecutionDetailBean;
import com.capgemini.ip.mavuno.service.bean.executor.BenchMarkStepUIComaprisonBean;
import com.capgemini.ip.mavuno.service.bean.executor.BenchMarkTestCaseBean;
import com.capgemini.ip.mavuno.service.bean.executor.BenchmarkExecutionBean;
import com.capgemini.ip.mavuno.service.bean.executor.ExecutionBean;
import com.capgemini.ip.mavuno.service.bean.executor.PageResultBean;
import com.capgemini.ip.mavuno.service.bean.executor.SelectedBrowserOS;
import com.capgemini.ip.mavuno.service.bean.executor.SingleThreadExecutionBean;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.service.enums.ExecutorTypeEnum;
import com.capgemini.ip.mavuno.utilities.ApplicationContextProvider;
import com.capgemini.ip.mavuno.utilities.DateUtility;
import com.capgemini.ip.mavuno.utilities.ExcelReader;
import com.x5.template.Chunk;
import com.x5.template.Theme;

@Service("batchExecutionBO")
public class BatchExecutionBO {

	private static final Logger logger = Logger.getLogger(BatchExecutionBO.class);

	@Autowired
	private ApplicationContextProvider applicationContextProvider;

	/** The excel reader. */
	@Autowired
	private ExcelReader excelReader;

	/** The batch dao. */
	@Autowired
	private BatchDAO batchDao;

	/** The device service. */
	@Autowired
	DeviceService deviceService;

	/** The sub organization service. */
	@Autowired
	private SubOrganizationService subOrganizationService;

	/** The execution details bo. */
	@Autowired
	private ExecutionDetailsBO executionDetailsBO;

	/** The test case bo. */
	@Autowired
	private TestCaseBO testCaseBO;

	/**
	 * Insert batch details.
	 *
	 * @param executionBean
	 *            the execution bean
	 * @param testScriptType
	 *            the test script type
	 * @return the int
	 */
	public int insertBatchDetails(final ExecutionBean executionBean, final String testScriptType) {
		final Batch batch = new Batch();

		try {
			batch.setBatchStatus(KeyConstants.EXECUTION_STARTED);
			batch.setBatchType(testScriptType);
			batch.setUserName(executionBean.getUserName());
			batch.setBatchName(executionBean.getBatchName());
			batch.setStartDtm(DateUtility.getCurrentDBTimeStamp());
			batch.setBatchActive(true);
			batch.setGridUrl(executionBean.getHost());

			try {
				if (executionBean.getIsAlmSynced() != null && executionBean.getIsAlmSynced().equalsIgnoreCase("Y")) {
					batch.setIsAlmSynced("Y");
					final String almTestSetIdStr = executionBean.getAlmTestSetId();
					final long almTestSetId = Long.parseLong(almTestSetIdStr);
					batch.setAlmTestSetId(almTestSetId);
				} else {
					batch.setIsAlmSynced("N");
					batch.setAlmTestSetId(0);
				}
			} catch (final Exception e) {
				batch.setIsAlmSynced("N");
				batch.setAlmTestSetId(0);
			}


			final Set<Execution> testExecutionSet = new HashSet<Execution>();
			for (final String testCaseName : executionBean.getTestCaseList()) {

				final String excelSheetName = testCaseName.split("---ENS---")[0];
				final String actTestCaseName = testCaseName.split("---ENS---")[1];
				final List<String> selectedRefComboList = executionBean.getReferenceBrowserVersionComboList();
				if (selectedRefComboList != null) {
					for (final String combo : selectedRefComboList) {
						if (combo.split("---RBVC---")[0].equals(actTestCaseName)) {
							executionBean.setReferenceBrowserVersionCombo(combo.split("---RBVC---")[1]);
						}
					}
				}
				ExecutionBean executionBeanTemp = executionBean;
				if (!testScriptType.equals(KeyConstants.TEST_SCRIPT_TYPE_UI)) {
					executionBeanTemp = excelReader.buildExecutionBean(executionBean, executionBean.getUserName(),
						executionBean.getUploadPath(), actTestCaseName, excelSheetName);
				}

				Execution execution = new Execution();
				execution.setTestScriptName(actTestCaseName);
				execution.setExeStatus(KeyConstants.EXECUTION_NOT_STARTED);
				execution.setExcelSheetName(excelSheetName);
				execution.setBatchTestDetail(batch);
				if (executionBeanTemp.getReferenceBrowserVersion() == 0
					&& !executionBeanTemp.getReferenceBrowser().equals("Select")) {
					execution.setBrowser(executionBeanTemp.getReferenceBrowser());
					execution.setOs(executionBeanTemp.getReferenceOS() + "-MOBILEDEVICE-" + executionBeanTemp.getDeviceName());
				} else {
					if (executionBeanTemp.getReferenceBrowser().equals("Select")) {
						execution.setBrowser("Firefox-37");
						execution.setOs(executionBeanTemp.getReferenceOS());
					} else {
						execution.setBrowser(executionBeanTemp.getReferenceBrowser() + "-"
							+ executionBeanTemp.getReferenceBrowserVersion());
						execution.setOs(executionBeanTemp.getReferenceOS());
					}
				}
				execution.setFormFactor(executionBeanTemp.getFormFatcor());
				execution.setRefExeInd(true);
				testExecutionSet.add(execution);

				for (final Iterator<SelectedBrowserOS> iterator = executionBean.getExecutionMatrixForEachTest().iterator(); iterator
					.hasNext();) {
					final SelectedBrowserOS selectedBrowserOS = iterator.next();
					execution = new Execution();

					if (selectedBrowserOS.getParentExecutionId() > 0) {
						final Execution executionReturned = batchDao.getExecution(selectedBrowserOS.getParentExecutionId());
						if (executionReturned.getTestScriptName().equals(actTestCaseName)) {
							execution.setTestScriptName(actTestCaseName);
							execution.setExeStatus(KeyConstants.EXECUTION_NOT_STARTED);
							execution.setBatchTestDetail(batch);
							execution.setBrowser(executionReturned.getBrowser());
							execution.setOs(executionReturned.getOs());
							execution.setFormFactor(executionReturned.getFormFactor());
							execution.setBrowserSequence(executionReturned.getBrowserSequence());
							execution.setExcelSheetName(executionReturned.getExcelSheetName());
							execution.setUdid(executionReturned.getUdid());
							execution.setParentExecutionId(selectedBrowserOS.getParentExecutionId());

							testExecutionSet.add(execution);
						}
					} else {
						execution.setTestScriptName(actTestCaseName);
						execution.setExeStatus(KeyConstants.EXECUTION_NOT_STARTED);
						execution.setBatchTestDetail(batch);
						if (selectedBrowserOS.getBroswerVersion().equals("0")) {
							execution.setBrowser(selectedBrowserOS.getSelectedBroswer());
						} else {
							execution.setBrowser(selectedBrowserOS.getSelectedBroswer() + "-"
								+ selectedBrowserOS.getBroswerVersion());
						}
						execution.setOs(selectedBrowserOS.getOperatingSystem());
						execution.setFormFactor(executionBeanTemp.getFormFatcor());
						execution.setBrowserSequence(selectedBrowserOS.getBrowserCount());
						execution.setExcelSheetName(excelSheetName);
						execution.setUdid(selectedBrowserOS.getUdid());
						execution.setParentExecutionId(0);
						testExecutionSet.add(execution);
					}
				}
			}
			batch.setBatchTest(testExecutionSet);
			batch.setIsreferenceRequired(executionBean.isReferenceExecutionRequired());
			batch.setAutoRerunCount(executionBean.getAutoExecuteLimitCount());
			batch.setRootBatchName(executionBean.getRootBatchName());
			batchDao.insertBatchTestScriptDetails(batch);
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		}
		return batch.getBatchId();
	}

	/**
	 * Insert batch details for bench mark execution.
	 *
	 * @param executionBean
	 *            the execution bean
	 * @return the int
	 */
	public int insertBatchDetailsForBenchMarkExecution(final ExecutionBean executionBean) {
		final Batch batch = new Batch();

		try {
			batch.setBatchStatus(KeyConstants.EXECUTION_STARTED);
			batch.setBatchType(ExecutorTypeEnum.TEST_SCRIPT_TYPE_BENCHMRK.getValue());
			batch.setUserName(executionBean.getUserName());
			batch.setBatchName(executionBean.getBatchName());
			batch.setStartDtm(DateUtility.getCurrentDBTimeStamp());
			batch.setBatchActive(true);
			batch.setGridUrl(executionBean.getHost());

			// ALM TEST SET ID SETTING CODE SNIPPET.
			if (executionBean.getAlmTestSetId() != null && executionBean.getAlmTestSetId().length() != 0) {
				try {
					final String almTestSetIdStr = executionBean.getAlmTestSetId();
					final long almTestSetId = Long.parseLong(almTestSetIdStr);
					batch.setAlmTestSetId(almTestSetId);
				} catch (final Exception e) {
					batch.setAlmTestSetId(0);
				}
			}

			final Set<Execution> testExecutionSet = new HashSet<Execution>();
			for (final String testCaseName : executionBean.getTestCaseList()) {

				final String excelSheetName = testCaseName.split("---ENS---")[0];
				final String actTestCaseName = testCaseName.split("---ENS---")[1];
				final List<String> selectedRefComboList = executionBean.getReferenceBrowserVersionComboList();
				if (selectedRefComboList != null) {
					for (final String combo : selectedRefComboList) {
						if (combo.split("---RBVC---")[0].equals(actTestCaseName)) {
							executionBean.setReferenceBrowserVersionCombo(combo.split("---RBVC---")[1]);
						}
					}
				}
				/*
				 * final ExecutionBean executionBeanTemp = executionBean;
				 * Execution execution = new Execution();
				 * execution.setTestScriptName(actTestCaseName);
				 * execution.setExeStatus(KeyConstants.EXECUTION_NOT_STARTED);
				 * execution.setExcelSheetName(excelSheetName);
				 * execution.setBatchTestDetail(batch); if
				 * (executionBeanTemp.getReferenceBrowserVersion() == 0 &&
				 * !executionBeanTemp.getReferenceBrowser().equals("Select")) {
				 * execution
				 * .setBrowser(executionBeanTemp.getReferenceBrowser());
				 * execution.setOs(executionBeanTemp.getReferenceOS() +
				 * "-MOBILEDEVICE-" + executionBeanTemp.getDeviceName()); } else
				 * { if
				 * (executionBeanTemp.getReferenceBrowser().equals("Select")) {
				 * execution.setBrowser("Firefox-37");
				 * execution.setOs(executionBeanTemp.getReferenceOS()); } else {
				 * execution.setBrowser(executionBeanTemp.getReferenceBrowser()
				 * + "-" + executionBeanTemp.getReferenceBrowserVersion());
				 * execution.setOs(executionBeanTemp.getReferenceOS()); } }
				 * execution.setFormFactor(executionBeanTemp.getFormFatcor());
				 * execution.setRefExeInd(true);
				 * testExecutionSet.add(execution);
				 */

				Execution execution = new Execution();
				for (final Iterator<SelectedBrowserOS> iterator = executionBean.getExecutionMatrixForEachTest().iterator(); iterator
					.hasNext();) {
					final SelectedBrowserOS selectedBrowserOS = iterator.next();
					execution = new Execution();
					execution.setTestScriptName(actTestCaseName);
					execution.setExeStatus(KeyConstants.EXECUTION_NOT_STARTED);
					execution.setBatchTestDetail(batch);
					if (selectedBrowserOS.getBroswerVersion().equals("0")) {
						execution.setBrowser(selectedBrowserOS.getSelectedBroswer());
					} else {
						execution.setBrowser(selectedBrowserOS.getSelectedBroswer() + "-" + selectedBrowserOS.getBroswerVersion());
					}
					execution.setOs(selectedBrowserOS.getOperatingSystem());
					execution.setFormFactor(executionBean.getFormFatcor());
					execution.setBrowserSequence(selectedBrowserOS.getBrowserCount());
					execution.setExcelSheetName(excelSheetName);
					execution.setUdid(selectedBrowserOS.getUdid());
					execution.setRefExeInd(true);
					execution.setParentExecutionId(selectedBrowserOS.getParentExecutionId());
					testExecutionSet.add(execution);
				}
				testExecutionSet.add(execution);
			}
			batch.setBatchTest(testExecutionSet);
			batch.setIsreferenceRequired(executionBean.isReferenceExecutionRequired());
			batch.setAutoRerunCount(executionBean.getAutoExecuteLimitCount());
			batch.setRootBatchName(executionBean.getRootBatchName());
			batchDao.insertBatchTestScriptDetails(batch);
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		}
		return batch.getBatchId();
	}

	/**
	 * Update status for target test script.
	 *
	 * @param batchId
	 *            the batch id
	 * @param testCaseName
	 *            the test case name
	 * @param exeStatus
	 *            the exe status
	 * @return true, if successful
	 */
	public boolean updateStatusForTargetTestScript(final int batchId, final String testCaseName, final String exeStatus) {

		final Execution testScriptDetail = new Execution();
		final Batch batch = new Batch();
		batch.setBatchId(batchId);
		testScriptDetail.setBatchTestDetail(batch);
		testScriptDetail.setTestScriptName(testCaseName);
		testScriptDetail.setExeStatus(exeStatus);
		batchDao.updateStatusForTargetTestScript(testScriptDetail);
		return true;
	}

	/**
	 * Update test script status.
	 *
	 * @param singleThreadExecutionBean
	 *            the single thread execution bean
	 * @param exeStatus
	 *            the exe status
	 * @return true, if successful
	 */
	public boolean updateTestScriptStatus(final SingleThreadExecutionBean singleThreadExecutionBean, final String exeStatus) {

		final Execution testScriptExeDetail = new Execution();
		testScriptExeDetail.setTestScriptName(singleThreadExecutionBean.getTestName());
		testScriptExeDetail.setBrowser(singleThreadExecutionBean.getBrowser() + "-" + singleThreadExecutionBean.getVersion());
		testScriptExeDetail.setOs(singleThreadExecutionBean.getOs());
		testScriptExeDetail.setExeStatus(exeStatus);

		final Batch batch = new Batch();
		batch.setBatchId(singleThreadExecutionBean.getBatchId());
		testScriptExeDetail.setBatchTestDetail(batch);
		testScriptExeDetail.setExecutionId(singleThreadExecutionBean.getExecutionId());
		batchDao.updateTestScriptStatus(testScriptExeDetail);
		return true;
	}

	/**
	 * Update batch test detail status.
	 *
	 * @param batchTestScriptId
	 *            the batch test script id
	 * @param execStatus
	 *            the exec status
	 * @param isReferenceFailed
	 *            the is reference failed
	 * @return the string
	 */
	public String updateBatchTestDetailStatus(final int batchTestScriptId, final String execStatus, final boolean isReferenceFailed) {
		final String executionStatus = batchDao.updateBatchTestDetailStatus(batchTestScriptId, execStatus, isReferenceFailed);
		return executionStatus;
	}

	/**
	 * Gets the batch test script list.
	 *
	 * @param batchStatus
	 *            the batch status
	 * @param userName
	 *            the user name
	 * @param pageNumber
	 *            the page number
	 * @return the batch test script list
	 */
	public PageResultBean getBatchTestScriptList(final String batchStatus, final String userName, final int pageNumber) {
		return batchDao.getBatchTestScriptList(batchStatus, userName, pageNumber);
	}

	/**
	 * Gets the batch test script list.
	 *
	 * @param batchStatus
	 *            the batch status
	 * @param pageNumber
	 *            the page number
	 * @param subOrganization
	 *            the sub organization
	 * @return the batch test script list
	 */
	public PageResultBean getBatchTestScriptList(final String batchStatus, final int pageNumber, final String subOrganization) {
		final List<String> userNameList = subOrganizationService.getAllUserNames(subOrganization);
		return batchDao.getBatchTestScriptList(batchStatus, pageNumber, userNameList);
	}

	/**
	 * Gets the batch test script detail.
	 *
	 * @param batchId
	 *            the batch id
	 * @return the batch test script detail
	 */
	public Batch getBatchTestScriptDetail(final int batchId) {
		return batchDao.getBatchTestScriptDetail(batchId);
	}

	/**
	 * Gets the batch test script detail.
	 *
	 * @param batchName
	 *            the batch name
	 * @return the batch test script detail
	 */
	public Batch getBatchTestScriptDetail(final String batchName) {
		return batchDao.getBatchTestScriptDetail(batchName);
	}

	/**
	 * Gets the batch test script detail.
	 *
	 * @param batchId
	 *            the batch id
	 * @param refExeInd
	 *            the ref exe ind
	 * @param testCaseName
	 *            the test case name
	 * @return the batch test script detail
	 */
	public Execution getBatchTestScriptDetail(final int batchId, final boolean refExeInd, final String testCaseName) {
		return batchDao.getBatchTestScriptDetail(batchId, refExeInd, testCaseName);
	}

	/**
	 * Gets the batch test script detail.
	 *
	 * @param batchId
	 *            the batch id
	 * @param refExeInd
	 *            the ref exe ind
	 * @param testCaseName
	 *            the test case name
	 * @param excelSheetName
	 *            the excel sheet name
	 * @return the batch test script detail
	 */
	public Execution getBatchTestScriptDetail(final int batchId, final boolean refExeInd, final String testCaseName,
		final String excelSheetName) {
		return batchDao.getBatchTestScriptDetail(batchId, refExeInd, testCaseName, excelSheetName);
	}

	/**
	 * Gets the batch test script detail.
	 *
	 * @param batchId
	 *            the batch id
	 * @param refExeInd
	 *            the ref exe ind
	 * @param testCaseName
	 *            the test case name
	 * @param excelSheetName
	 *            the excel sheet name
	 * @return the batch test script detail
	 */
	public List<Execution> getBatchTestScriptDetailForParent(final int batchId, final boolean refExeInd, final String testCaseName,
		final String excelSheetName) {
		return batchDao.getBatchTestScriptDetailForParent(batchId, refExeInd, testCaseName, excelSheetName);
	}


	/**
	 * Gets the test script list.
	 *
	 * @param batchTestScriptId
	 *            the batch test script id
	 * @param pageNumber
	 *            the page number
	 * @param isReference
	 *            the is reference
	 * @return the test script list
	 */
	public PageResultBean getTestScriptList(final int batchTestScriptId, final int pageNumber, final boolean isReference) {
		final PageResultBean pageResultBean = batchDao.getTestScriptList(batchTestScriptId, pageNumber, isReference);
		return pageResultBean;
	}

	/**
	 * Gets the test script list.
	 *
	 * @param batchTestScriptId
	 *            the batch test script id
	 * @return the test script list
	 */
	public List<Execution> getTestScriptList(final int batchTestScriptId) {
		final List<Execution> testExecutionList = batchDao.getTestScriptList(batchTestScriptId);
		return testExecutionList;
	}

	/**
	 * Soft delete batch entry.
	 *
	 * @param batchNameList
	 *            the batch name list
	 * @return true, if successful
	 */
	public boolean softDeleteBatchEntry(final String[] batchNameList) {
		final boolean result = batchDao.softDeleteBatchEntry(batchNameList);
		return result;
	}

	/**
	 * Gets the test script list.
	 *
	 * @param batchTestScriptId
	 *            the batch test script id
	 * @param pageNumber
	 *            the page number
	 * @param testScriptName
	 *            the test script name
	 * @return the test script list
	 */
	public PageResultBean getTestScriptList(final int batchTestScriptId, final int pageNumber, final String testScriptName) {
		final PageResultBean pageResultBean = batchDao.getTestScriptList(batchTestScriptId, pageNumber, testScriptName);
		return pageResultBean;
	}

	/**
	 * Save dom.
	 *
	 * @param stepDom
	 *            the step dom
	 */
	public void saveDom(final StepDOM stepDom) {
		batchDao.saveDom(stepDom);
	}

	/**
	 * Delete dom.
	 *
	 * @param key
	 *            the key
	 */
	public void deleteDom(final String key) {
		batchDao.deleteDom(key);
	}

	/**
	 * Gets the dom.
	 *
	 * @param key
	 *            the key
	 * @return the dom
	 */
	public synchronized StepDOM getDom(final String key) {
		final StepDOM dom = batchDao.getDom(key);
		return dom;
	}

	/**
	 * Gets the batch name.
	 *
	 * @param userid
	 *            the userid
	 * @param testType
	 *            the test type
	 * @return the batch name
	 */
	public synchronized String getBatchName(final String userid, final String testType) {
		final String timestamp = DateUtility.getCurrentDBTimeStamp().toString().replaceAll("[^\\d]", "");
		return (userid + testType + timestamp).toUpperCase();
	}

	/**
	 * Gets the batch name.
	 *
	 * @param batchName
	 *            the batch name
	 * @param count
	 *            the count
	 * @return the batch name
	 */
	public synchronized String getBatchName(final String batchName, final long count, final int testCaseCount) {
		return batchName + "_" + count + "_" + testCaseCount;
	}

	/**
	 * Gets the execution list.
	 *
	 * @param batchId
	 *            the batch id
	 * @return the execution list
	 */
	public List<Execution> getExecutionList(final int batchId) {
		final List<Execution> executionList = batchDao.getExecutionList(batchId);
		return executionList;
	}

	public List<Execution> getFailedExecutionList(final int batchId, final String testCaseName) {
		final List<Execution> executionList = batchDao.getFailedExecutionList(batchId, testCaseName);
		return executionList;
	}

	/**
	 * Gets the execution list.
	 *
	 * @param batchIdNo
	 *            the batch id no
	 * @param testCaseName
	 *            the test case name
	 * @return the execution list
	 */
	public List<Execution> getExecutionList(final int batchIdNo, final String testCaseName) {
		final List<Execution> executionList = batchDao.getExecutionList(batchIdNo, testCaseName);
		return executionList;
	}

	/**
	 * Gets the execution.
	 *
	 * @param executionId
	 *            the execution id
	 * @return the execution
	 */
	public Execution getExecution(final int executionId) {
		final Execution executionObject = batchDao.getExecution(executionId);
		return executionObject;

	}

	/**
	 * Gets the target test script.
	 *
	 * @param batchId
	 *            the batch id
	 * @param currentPageNumber
	 *            the current page number
	 * @param testScriptName
	 *            the test script name
	 * @return the target test script
	 */
	public List<Execution> getTargetTestScript(final int batchId, final int currentPageNumber, final String testScriptName) {
		return batchDao.getTargetTestScript(batchId, currentPageNumber, testScriptName);
	}

	/**
	 * Update execution status.
	 *
	 * @param executionId
	 *            the execution id
	 * @param status
	 *            the status
	 * @return true, if successful
	 */
	public boolean updateExecutionStatus(final int executionId, final String status) {
		return batchDao.updateExecutionStatus(executionId, status);
	}

	/**
	 * Update batch status.
	 *
	 * @param batchId
	 *            the batch id
	 * @param status
	 *            the status
	 * @return true, if successful
	 */
	public boolean updateBatchStatus(final int batchId, final String status) {
		return batchDao.updateBatchStatus(batchId, status);
	}

	/**
	 * Update execution status to killed.
	 *
	 * @param executionList
	 *            the execution list
	 * @param status
	 *            the status
	 * @return true, if successful
	 */
	public boolean updateExecutionStatusToKilled(final List<Execution> executionList, final String status) {
		return batchDao.updateExecutionStatusToKilled(executionList, status);
	}

	/**
	 * Gets the complete execution list.
	 *
	 * @param batchIdNo
	 *            the batch id no
	 * @param testCaseName
	 *            the test case name
	 * @return the complete execution list
	 */
	public List<Execution> getCompleteExecutionList(final int batchIdNo, final String testCaseName) {
		final List<Execution> executionList = batchDao.getCompleteExecutionList(batchIdNo, testCaseName);
		return executionList;
	}

	/**
	 * Gets the latest screenshot.
	 *
	 * @param executionId
	 *            the execution id
	 * @return the latest screenshot
	 */
	public String getLatestScreenshot(final int executionId) {
		final String screenshotStr = batchDao.getLatestScreenshot(executionId);
		return screenshotStr;
	}

	/**
	 * Checks if is status running.
	 *
	 * @param executionId
	 *            the execution id
	 * @return true, if is status running
	 */
	public boolean isStatusRunning(final int executionId) {
		return batchDao.isStatusRunning(executionId);
	}

	/**
	 * RETURN BATCH WHOSE NAME IS PASSED.
	 *
	 * @param batchName
	 *            the batch name
	 * @return the batch details by name
	 */
	public Batch getBatchDetailsByName(final String batchName) {
		return batchDao.getBatchDetailsByName(batchName);
	}

	/**
	 * Return batch corresponding to teh execution id passed.
	 *
	 * @param executionId
	 *            the execution id
	 * @return the batch details by execution id
	 */
	public Batch getBatchDetailsByExecutionId(final int executionId) {
		return batchDao.getBatchDetailsByExecutionId(executionId);
	}

	/**
	 * Gets user details based on userName.
	 *
	 * @param userName
	 *            the user name
	 * @return userDtls
	 */
	public User getUserDetails(final String userName) {
		final User userDtls = batchDao.getUserDetails(userName);
		return userDtls;
	}


	/**
	 * Test instanceId is updated.
	 *
	 * @param executionId
	 *            the execution id
	 * @param testInstanceId
	 *            the test instance id
	 * @return boolean
	 */
	public boolean updateTestInstanceId(final int executionId, final long testInstanceId) {
		// batchDao.updateTestInstanceId(executionId, testInstanceId);
		return true;
	}


	/**
	 * Adds the reference mobile browser width.
	 *
	 * @param totalWidth
	 *            the total width
	 * @param batchId
	 *            the batch id
	 * @param testCaseName
	 *            the test case name
	 */
	public void addReferenceMobileBrowserWidth(final int totalWidth, final int batchId, final String testCaseName) {
		final Execution execution = getReferenceExecution(batchId, testCaseName);
		batchDao.addReferenceMobileBrowserWidth(execution, totalWidth);
	}

	/**
	 * Gets the reference mobile browser width.
	 *
	 * @param batchId
	 *            the batch id
	 * @param testCaseName
	 *            the test case name
	 * @return the reference mobile browser width
	 */
	public int getReferenceMobileBrowserWidth(final int batchId, final String testCaseName) {
		final Execution execution = getReferenceExecution(batchId, testCaseName);
		final int referenceMobileBrowserWidth = batchDao.getReferenceMobileBrowserWidth(execution);
		return referenceMobileBrowserWidth;
	}

	/**
	 * Gets the reference execution.
	 *
	 * @param batchId
	 *            the batch id
	 * @param testCaseName
	 *            the test case name
	 * @return the reference execution
	 */
	public Execution getReferenceExecution(final int batchId, final String testCaseName) {
		final List<Execution> executionList = batchDao.getCompleteExecutionList(batchId, testCaseName);
		Execution execution = new Execution();
		for (final Execution exe : executionList) {
			if (exe.isRefExeInd()) {
				execution = exe;
			}
		}
		return execution;
	}

	/**
	 * Gets the udid list.
	 *
	 * @param userName
	 *            the user name
	 * @param deviceName
	 *            the device name
	 * @return the udid list
	 */
	public List<String> getUdidList(final String userName, final String deviceName) {
		final List<Devices> deviceList = deviceService.getAllDevices(userName);
		final List<String> udidList = new ArrayList<String>();
		if (deviceList != null && deviceList.size() > 0) {
			for (final Devices devices : deviceList) {
				if (devices.getDeviceName().equals(deviceName)) {
					udidList.add(devices.getUdid());
				}
			}
		}
		return udidList;
	}

	/**
	 * Adds the target browser sequence.
	 *
	 * @param executionId
	 *            the execution id
	 * @param sequenceCount
	 *            the sequence count
	 */
	public void addTargetBrowserSequence(final int executionId, final int sequenceCount) {
		batchDao.addTargetBrowserSequence(executionId, sequenceCount);
	}

	/**
	 * Gets the bench mark execution comparison details.
	 *
	 * @param batchId
	 *            the batch id
	 * @return the bench mark execution comparison details
	 */
	public BenchMarkBatchBean getBenchMarkExecutionComparisonDetails(final int batchId) {
		final BenchMarkBatchBean currentBenchMarkBatchBean = new BenchMarkBatchBean();
		currentBenchMarkBatchBean.setIsParentNeeded("Yes");
		try {

			final List<String> testCaseNameList = batchDao.getTestCaseNames(batchId);
			final SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			final Batch batchCurrent = batchDao.getBatchDetailsByExecutionIdForBench(batchId);
			final Batch parentBatch = batchDao.getBatchDetailsByNameForBench(batchCurrent.getRootBatchName());

			currentBenchMarkBatchBean.setBatchName(batchCurrent.getBatchName());
			currentBenchMarkBatchBean.setHost(batchCurrent.getGridUrl());
			currentBenchMarkBatchBean.setUserName(batchCurrent.getUserName());
			currentBenchMarkBatchBean.setBatchStatus(batchCurrent.getBatchStatus());
			currentBenchMarkBatchBean.setStartTime(format.format(format.parse(batchCurrent.getStartDtm().toString())).toString());
			if (batchCurrent.getEndDtm() != null && batchCurrent.getEndDtm().toString().trim().length() > 0) {
				currentBenchMarkBatchBean.setEndTime(format.format(format.parse(batchCurrent.getEndDtm().toString())).toString());
			} else {
				currentBenchMarkBatchBean.setEndTime("");
			}
			currentBenchMarkBatchBean.setParentBatchName(parentBatch.getBatchName());
			currentBenchMarkBatchBean.setParentHost(parentBatch.getGridUrl());
			currentBenchMarkBatchBean.setParentUserName(parentBatch.getUserName());
			currentBenchMarkBatchBean.setParentBatchStatus(parentBatch.getBatchStatus());
			currentBenchMarkBatchBean.setParentStartTime(format.format(format.parse(parentBatch.getStartDtm().toString()))
				.toString());
			currentBenchMarkBatchBean.setParentEndTime(format.format(format.parse(parentBatch.getEndDtm().toString())).toString());
			currentBenchMarkBatchBean.setTestCaseNameList(testCaseNameList);


			final Set<Execution> executionSet = batchCurrent.getBatchTest();
			final Set<Execution> parentExecutionSet = parentBatch.getBatchTest();

			final List<BenchMarkTestCaseBean> benchMarkTestCaseBeanList = new ArrayList<BenchMarkTestCaseBean>();

			for (final String testCaseName : testCaseNameList) {

				final Iterator<Execution> iterator = executionSet.iterator();
				final Iterator<Execution> iteratorOfParent = parentExecutionSet.iterator();

				final BenchMarkTestCaseBean benchMarkTestCaseBean = new BenchMarkTestCaseBean();
				benchMarkTestCaseBean.setTestCaseName(testCaseName);

				final List<BenchmarkExecutionBean> benchMarkExecutionList = new ArrayList<BenchmarkExecutionBean>();
				while (iterator.hasNext()) {
					final Execution execution = iterator.next();

					if (execution.getTestScriptName().equals(testCaseName) && !execution.isRefExeInd()) {

						final BenchmarkExecutionBean benchmarkExecutionBean = new BenchmarkExecutionBean();
						benchmarkExecutionBean.setExecutionId(execution.getExecutionId());
						benchmarkExecutionBean.setTestScriptName(execution.getTestScriptName());
						benchmarkExecutionBean.setOs(execution.getOs());
						benchmarkExecutionBean.setBrowser(execution.getBrowser());
						benchmarkExecutionBean.setFormFactor(execution.getFormFactor());
						benchmarkExecutionBean.setRefExeInd(execution.isRefExeInd());
						benchmarkExecutionBean.setExeStatus(execution.getExeStatus());
						benchmarkExecutionBean.setStartDtm(execution.getStartDtm());
						benchmarkExecutionBean.setEndDtm(execution.getEndDtm());
						benchmarkExecutionBean.setExcelSheetName(execution.getExcelSheetName());
						benchmarkExecutionBean.setBrowserWidth(execution.getBrowserWidth());

						final List<BenchMarkExecutionDetailBean> benchMarkExecutionDetailBeanList = new ArrayList<BenchMarkExecutionDetailBean>();

						final List<ExecutionDetails> executionDetailsList = executionDetailsBO.getExecutionDetailsList(execution
							.getExecutionId());

						final List<ExecutionDetails> parentExecutionDetailsList = executionDetailsBO
							.getExecutionDetailsList((int) execution.getParentExecutionId());

						int exeDetailCounter = 0;
						if (executionDetailsList != null) {
							for (final ExecutionDetails executionDetails : executionDetailsList) {
								final BenchMarkExecutionDetailBean benchMarkExeDetailBean = new BenchMarkExecutionDetailBean();
								benchMarkExeDetailBean.setDomDifferences(executionDetails.getDomDifferences());
								benchMarkExeDetailBean.setEnvironmentalError(executionDetails.getEnvironmentalError());
								benchMarkExeDetailBean.setKeyWord(executionDetails.getKeyWord());
								benchMarkExeDetailBean.setExecutionDetailsId(executionDetails.getExecutionDetailsId());
								benchMarkExeDetailBean.setScreenShotPath(executionDetails.getScreenShotPath());
								benchMarkExeDetailBean.setStepCount(executionDetails.getStepCount());
								benchMarkExeDetailBean.setStepDescription(executionDetails.getStepDescription());
								benchMarkExeDetailBean.setStepMessage(executionDetails.getStepMessage());
								benchMarkExeDetailBean.setStepStatus(executionDetails.getStepStatus());
								benchMarkExeDetailBean.setTotalSteps(executionDetails.getTotalSteps());
								benchMarkExeDetailBean.setTransitionDifferencePercentage(executionDetails
									.getTransitionDifferencePercentage());
								benchMarkExeDetailBean.setXrayDifferencePercentage(executionDetails.getXrayDifferencePercentage());

								final ExecutionDetails parentExecutionDetails = parentExecutionDetailsList.get(exeDetailCounter);

								final BenchMarkExecutionDetailBean benchMarkExeDetailBeanForParent = new BenchMarkExecutionDetailBean();
								benchMarkExeDetailBeanForParent.setDomDifferences(parentExecutionDetails.getDomDifferences());
								benchMarkExeDetailBeanForParent.setEnvironmentalError(parentExecutionDetails
									.getEnvironmentalError());
								benchMarkExeDetailBeanForParent.setKeyWord(parentExecutionDetails.getKeyWord());
								benchMarkExeDetailBeanForParent.setExecutionDetailsId(parentExecutionDetails
									.getExecutionDetailsId());
								benchMarkExeDetailBeanForParent.setScreenShotPath(parentExecutionDetails.getScreenShotPath());
								benchMarkExeDetailBeanForParent.setStepCount(parentExecutionDetails.getStepCount());
								benchMarkExeDetailBeanForParent.setStepDescription(parentExecutionDetails.getStepDescription());
								benchMarkExeDetailBeanForParent.setStepMessage(parentExecutionDetails.getStepMessage());
								benchMarkExeDetailBeanForParent.setStepStatus(parentExecutionDetails.getStepStatus());
								benchMarkExeDetailBeanForParent.setTotalSteps(parentExecutionDetails.getTotalSteps());
								benchMarkExeDetailBeanForParent.setTransitionDifferencePercentage(executionDetails
									.getTransitionDifferencePercentage());
								benchMarkExeDetailBeanForParent.setXrayDifferencePercentage(executionDetails
									.getXrayDifferencePercentage());
								benchMarkExeDetailBean.setBenchMarkExecutionDetailBeanForParent(benchMarkExeDetailBeanForParent);
								benchMarkExecutionDetailBeanList.add(benchMarkExeDetailBean);
							}

							exeDetailCounter++;
						}

						benchmarkExecutionBean.setBenchMarkExeDetailList(benchMarkExecutionDetailBeanList);
						while (iteratorOfParent.hasNext()) {
							final Execution parExecutionObj = iteratorOfParent.next();
							if (parExecutionObj.equals(execution)) {
								final BenchmarkExecutionBean benchmarkParentExecutionBean = new BenchmarkExecutionBean();
								benchmarkParentExecutionBean.setExecutionId(parExecutionObj.getExecutionId());
								benchmarkParentExecutionBean.setTestScriptName(parExecutionObj.getTestScriptName());
								benchmarkParentExecutionBean.setOs(parExecutionObj.getOs());
								benchmarkParentExecutionBean.setBrowser(parExecutionObj.getBrowser());
								benchmarkParentExecutionBean.setFormFactor(parExecutionObj.getFormFactor());
								benchmarkParentExecutionBean.setRefExeInd(parExecutionObj.isRefExeInd());
								benchmarkParentExecutionBean.setExeStatus(parExecutionObj.getExeStatus());
								benchmarkParentExecutionBean.setStartDtm(parExecutionObj.getStartDtm());
								benchmarkParentExecutionBean.setEndDtm(parExecutionObj.getEndDtm());
								benchmarkParentExecutionBean.setExcelSheetName(parExecutionObj.getExcelSheetName());
								benchmarkParentExecutionBean.setBrowserWidth(parExecutionObj.getBrowserWidth());

								final List<BenchMarkExecutionDetailBean> benchMarkExecutionDetailBeanListOfParent = new ArrayList<BenchMarkExecutionDetailBean>();
								benchmarkParentExecutionBean.setBenchMarkExeDetailList(benchMarkExecutionDetailBeanListOfParent);
								benchmarkExecutionBean.setBenchmarkParentExecutionBean(benchmarkParentExecutionBean);
							}
						}
						benchMarkExecutionList.add(benchmarkExecutionBean);
					}
				}
				benchMarkTestCaseBean.setBenchmarkExecutionBeans(benchMarkExecutionList);
				benchMarkTestCaseBeanList.add(benchMarkTestCaseBean);
			}
			currentBenchMarkBatchBean.setBenchMarkTestCaseBeanList(benchMarkTestCaseBeanList);
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		}
		return currentBenchMarkBatchBean;
	}

	/**
	 * Gets the execution list for bench.
	 *
	 * @param batchId
	 *            the batch id
	 * @return the execution list for bench
	 */
	public List<Execution> getExecutionListForBench(final int batchId) {
		return batchDao.getExecutionListForBench(batchId);
	}

	/**
	 * Gets the bench mark step ui comaprison bean.
	 *
	 * @param executionDetailsId
	 *            the execution details id
	 * @return the bench mark step ui comaprison bean
	 */
	public BenchMarkStepUIComaprisonBean getBenchMarkStepUIComaprisonBean(final int executionDetailsId) {

		final BenchMarkStepUIComaprisonBean benchMarkStepUIComaprisonBean = new BenchMarkStepUIComaprisonBean();

		final ExecutionDetails executionDetails = executionDetailsBO.getExecutionDetail(executionDetailsId);
		final Execution execution = executionDetails.getExecution();
		final int parentExecutionId = (int) execution.getParentExecutionId();
		String parentScrnshotPath = "";
		if (parentExecutionId != 0) {
			final ExecutionDetails executionDetailsForParent = executionDetailsBO.getExecutionDetailByExecutionIdAndStepNo(
				parentExecutionId, executionDetails.getStepCount());
			parentScrnshotPath = executionDetailsForParent.getScreenShotPath();
		} else {
			final String[] browserVersionCombo = execution.getBrowser().split("-");
			final String targetExecutionFolderName = execution.getOs() + "_" + browserVersionCombo[0] + "_"
				+ browserVersionCombo[1] + "_" + execution.getExecutionId();
			final String[] screenShotpathStartString = executionDetails.getScreenShotPath().split(targetExecutionFolderName);
			parentScrnshotPath = screenShotpathStartString[0] + "Reference" + screenShotpathStartString[1];
		}
		final ExecutionDetails executionDetailsForParent = executionDetailsBO.getExecutionDetailByExecutionIdAndStepNo(
			parentExecutionId, executionDetails.getStepCount());

		final BenchMarkExecutionDetailBean benchMarkExecutionDetailBean = new BenchMarkExecutionDetailBean();
		benchMarkExecutionDetailBean.setStepMessage(executionDetails.getStepMessage());
		benchMarkExecutionDetailBean.setStepDescription(executionDetails.getStepDescription());
		benchMarkExecutionDetailBean.setStepStatus(executionDetails.getStepStatus());
		benchMarkExecutionDetailBean.setStepCount(executionDetails.getStepCount());
		benchMarkExecutionDetailBean.setDomDifferences(executionDetails.getDomDifferences());
		benchMarkExecutionDetailBean.setTransitionDifferencePercentage(executionDetails.getTransitionDifferencePercentage());
		benchMarkExecutionDetailBean.setXrayDifferencePercentage(executionDetails.getXrayDifferencePercentage());
		benchMarkStepUIComaprisonBean.setBenchMarkExecutionDetailBean(benchMarkExecutionDetailBean);

		final String currentScrnshotPath = executionDetails.getScreenShotPath();
		if (!currentScrnshotPath.equals("Not Available")) {
			final File currentScrnshot = new File(currentScrnshotPath);
			if (currentScrnshot.isFile()) {
				benchMarkStepUIComaprisonBean.setCurrentImage(imageEncoder(currentScrnshot));
			}
		} else {
			benchMarkStepUIComaprisonBean.setCurrentImage("N/A");
		}

		if (!parentScrnshotPath.equals("Not Available")) {
			final File parentScrnshot = new File(parentScrnshotPath);
			if (parentScrnshot.isFile()) {
				benchMarkStepUIComaprisonBean.setParentImage(imageEncoder(parentScrnshot));
			} else {
				benchMarkStepUIComaprisonBean.setParentImage("N/A");
			}
		} else {
			benchMarkStepUIComaprisonBean.setParentImage("N/A");
		}

		String domComparisonImageFilePath = currentScrnshotPath.split("results")[0];
		final int lastIndexOfBackSlash = currentScrnshotPath.lastIndexOf("/");
		final String domComparisonFileName = currentScrnshotPath.substring(lastIndexOfBackSlash + 1);
		domComparisonImageFilePath = domComparisonImageFilePath + "results/uiScreenShots/" + domComparisonFileName;
		benchMarkStepUIComaprisonBean.setDomImages(imageEncoder(new File(domComparisonImageFilePath)));

		String xrayImagePath = currentScrnshotPath.substring(0, lastIndexOfBackSlash);
		xrayImagePath = xrayImagePath + "/XScreenshots/XScreenshots_" + domComparisonFileName;
		benchMarkStepUIComaprisonBean.setXrayComparisonImage(imageEncoder(new File(xrayImagePath)));

		String transitionImagePath = currentScrnshotPath.substring(0, lastIndexOfBackSlash);
		transitionImagePath = transitionImagePath + "/TScreenshots";

		String fileName = domComparisonFileName;
		fileName = fileName.split(".png")[0];

		final List<String> transitionImagesList = new ArrayList<String>();
		for (int count = 1; count <= 5; count++) {
			final String thisFileName = fileName + "_" + count + ".png";
			final String newPath = transitionImagePath + "/TScreenshots_" + thisFileName;
			final File transitionImageFolderFile = new File(newPath);
			if (transitionImageFolderFile != null && transitionImageFolderFile.exists()) {
				transitionImagesList.add(imageEncoder(transitionImageFolderFile));
			}
		}
		benchMarkStepUIComaprisonBean.setTransitionCompImages(transitionImagesList);
		final String[] arr = {};

		return benchMarkStepUIComaprisonBean;
	}

	/**
	 * Image encoder.
	 *
	 * @param imageFile
	 *            the image file
	 * @return the string
	 */
	private String imageEncoder(final File imageFile) {
		try {
			if (imageFile != null) {
				final FileInputStream fileInputStream = new FileInputStream(imageFile);
				final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
				int b;
				final byte[] buffer = new byte[1024];
				while ((b = fileInputStream.read(buffer)) != -1) {
					byteArrayOutputStream.write(buffer, 0, b);
				}
				final byte[] fileBytes = byteArrayOutputStream.toByteArray();
				fileInputStream.close();
				byteArrayOutputStream.close();
				final byte[] encodedImage = Base64.encodeBase64(fileBytes);
				final String encodedImageString = new String(encodedImage);
				return encodedImageString;
			} else {
				return null;
			}
		} catch (final IOException ioException) {
			ioException.printStackTrace();
			return null;
		}
	}

	/**
	 * Gets the bench mark specific tab names.
	 *
	 * @param tabNameList
	 *            the tab name list
	 * @param parentReferencebatcName
	 *            the parent referencebatc name
	 * @return the bench mark specific tab names
	 */
	public List<String> getBenchMarkSpecificTabNames(final List<String> tabNameList, final String parentReferencebatcName) {
		final List<String> testCaseNameListRet = new ArrayList<String>();
		try {
			final Batch batch = batchDao.getBatchDetailsByName(parentReferencebatcName);
			final List<TestCaseDetails> testCaseList = testCaseBO.getTestCaseList(batch.getBatchId());
			for (final String testCaseName : tabNameList) {
				boolean isTestCasePresent = false;
				for (final TestCaseDetails testCaseDetails : testCaseList) {
					if (testCaseDetails.getTestCaseName().equals(testCaseName)) {
						isTestCasePresent = true;
					}
				}
				if (isTestCasePresent) {
					testCaseNameListRet.add(testCaseName);
				}
			}
			return testCaseNameListRet;
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		}
		return testCaseNameListRet;
	}

	/**
	 * Gets the batch name for bench re run.
	 *
	 * @param batchName
	 *            the batch name
	 * @return the batch name for bench re run
	 */
	public String getBatchNameForBenchReRun(final String batchName) {
		final int batchCount = batchDao.getBatchDetailListByName(batchName);
		return batchName + "_CBNCH" + batchCount;
	}

	public List<GridMachineVO> getGridMachines(final String host) {
		final String url = host + "/grid/console";
		final List<GridMachineVO> gridMachineVOList = new ArrayList<GridMachineVO>();
		try {
			final Document doc = Jsoup.connect(url).get();
			final List<Element> elements = doc.getElementsByClass("proxy");

			for (final Element element : elements) {
				final List<Element> proxyList = element.getElementsByClass("proxyid");
				final String conIdOs = proxyList.get(0).ownText();
				final String[] conIdOSSplit = conIdOs.split(",");
				final String ipAddr = conIdOSSplit[0];
				final String ip = ipAddr.split("id : ")[1];
				final String os = conIdOSSplit[1];
				final String osFinal = os.split(":")[1];
				final GridMachineVO gridMachineVO = new GridMachineVO();
				gridMachineVO.setIpAddr(ip);
				if (osFinal.trim().equals("VISTA")) {
					gridMachineVO.setOs("WIN7");
				} else {
					gridMachineVO.setOs(osFinal);
				}
				final Element browserContent = element.getElementsByClass("content_detail").get(0);
				final List<Element> browserList = browserContent.getElementsByTag("p");
				final List<Element> finalBrowserList = new ArrayList<Element>();

				for (final Element elementObj : browserList) {
					if (!elementObj.attr("class").equals("protocol")) {
						finalBrowserList.add(elementObj);
					}
				}
				final List<GridBrowserVO> gridList = new ArrayList<GridBrowserVO>();
				for (final Element elementTwo : finalBrowserList) {
					final List<Element> browsersList = elementTwo.getElementsByTag("img");
					for (final Element browser : browsersList) {
						final GridBrowserVO gridBrowserVO = new GridBrowserVO();
						final String title = browser.attr("title");
						if (!title.contains("POST")) {
							final String[] values = title.split(",");
							final String browserName = values[2].split("=")[1];
							final String versionNo = values[4].split("=")[1];
							gridBrowserVO.setBrowserName(browserName);
							gridBrowserVO.setBrowserVersion(versionNo.split("}")[0]);
							gridList.add(gridBrowserVO);
						}
					}
				}
				gridMachineVO.setGridBrowserVOList(gridList);
				gridMachineVOList.add(gridMachineVO);
			}
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
			return new ArrayList<GridMachineVO>();
		}
		return gridMachineVOList;
	}

	public List<GridBrowserVO> getRefreshGridBrowsers(final String host, String hubUrl) {
		hubUrl = "http://" + hubUrl + "/grid/console";
		final List<GridBrowserVO> gridList = new ArrayList<GridBrowserVO>();
		try {
			final Document doc = Jsoup.connect(hubUrl).get();
			final List<Element> elements = doc.getElementsByClass("proxy");

			for (final Element element : elements) {
				final List<Element> proxyList = element.getElementsByClass("proxyid");
				final String conIdOs = proxyList.get(0).ownText();
				final String[] conIdOSSplit = conIdOs.split(",");
				final String ipAddrOfThisObj = conIdOSSplit[0];
				final String ip = ipAddrOfThisObj.split("id : ")[1];

				if (ip.contains(host)) {
					final Element browserContent = element.getElementsByClass("content_detail").get(0);
					final List<Element> browserList = browserContent.getElementsByTag("p");
					final List<Element> finalBrowserList = new ArrayList<Element>();

					for (final Element elementObj : browserList) {
						if (!elementObj.attr("class").equals("protocol")) {
							finalBrowserList.add(elementObj);
						}
					}

					for (final Element elementTwo : finalBrowserList) {
						final List<Element> browsersList = elementTwo.getElementsByTag("img");
						for (final Element browser : browsersList) {
							final GridBrowserVO gridBrowserVO = new GridBrowserVO();
							final String title = browser.attr("title");
							if (!title.contains("POST")) {
								final String[] values = title.split(",");
								final String browserName = values[2].split("=")[1];
								final String versionNo = values[4].split("=")[1];
								gridBrowserVO.setBrowserName(browserName);
								gridBrowserVO.setBrowserVersion(versionNo.split("}")[0]);
								gridList.add(gridBrowserVO);
							}
						}
					}
				}
			}
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
			return new ArrayList<GridBrowserVO>();
		}
		return gridList;
	}

	public boolean updateRunIdForExecution(final int executionId, final long runId) {
		return batchDao.updateRunIdForExecution(executionId, runId);
	}

	/**
	 * Gets the FUI execution comparison details.
	 *
	 * @param batchId
	 *            the batch id
	 * @return the FUI execution comparison details
	 */
	public BenchMarkBatchBean getFUIExecutionComparisonDetails(final int batchId) {
		final BenchMarkBatchBean currentBenchMarkBatchBean = new BenchMarkBatchBean();
		currentBenchMarkBatchBean.setIsParentNeeded("No");
		try {

			final List<String> testCaseNameList = batchDao.getTestCaseNames(batchId);
			final Batch batchCurrent = batchDao.getBatchDetailsByExecutionIdForBench(batchId);
			final SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			currentBenchMarkBatchBean.setBatchName(batchCurrent.getBatchName());
			currentBenchMarkBatchBean.setHost(batchCurrent.getGridUrl());
			currentBenchMarkBatchBean.setUserName(batchCurrent.getUserName());
			currentBenchMarkBatchBean.setBatchStatus(batchCurrent.getBatchStatus());
			currentBenchMarkBatchBean.setStartTime(format.format(format.parse(batchCurrent.getStartDtm().toString())));
			if (batchCurrent.getEndDtm() != null && batchCurrent.getEndDtm().toString().trim().length() > 0) {
				currentBenchMarkBatchBean.setEndTime(format.format(format.parse(batchCurrent.getEndDtm().toString())));
			} else {
				currentBenchMarkBatchBean.setEndTime("");
			}

			final Set<Execution> executionSet = batchCurrent.getBatchTest();

			final List<BenchMarkTestCaseBean> benchMarkTestCaseBeanList = new ArrayList<BenchMarkTestCaseBean>();

			for (final String testCaseName : testCaseNameList) {
				final Iterator<Execution> iterator = executionSet.iterator();
				final BenchMarkTestCaseBean benchMarkTestCaseBean = new BenchMarkTestCaseBean();
				benchMarkTestCaseBean.setTestCaseName(testCaseName);
				final List<BenchmarkExecutionBean> benchMarkExecutionList = new ArrayList<BenchmarkExecutionBean>();

				while (iterator.hasNext()) {
					final Execution execution = iterator.next();
					if (execution.getTestScriptName().equals(testCaseName) && !execution.isRefExeInd()) {
						final BenchmarkExecutionBean benchmarkExecutionBean = new BenchmarkExecutionBean();
						benchmarkExecutionBean.setExecutionId(execution.getExecutionId());
						benchmarkExecutionBean.setTestScriptName(execution.getTestScriptName());
						benchmarkExecutionBean.setOs(execution.getOs());
						benchmarkExecutionBean.setBrowser(execution.getBrowser());
						benchmarkExecutionBean.setFormFactor(execution.getFormFactor());
						benchmarkExecutionBean.setRefExeInd(execution.isRefExeInd());
						benchmarkExecutionBean.setExeStatus(execution.getExeStatus());
						benchmarkExecutionBean.setStartDtm(execution.getStartDtm());
						benchmarkExecutionBean.setEndDtm(execution.getEndDtm());
						benchmarkExecutionBean.setExcelSheetName(execution.getExcelSheetName());
						benchmarkExecutionBean.setBrowserWidth(execution.getBrowserWidth());
						final List<BenchMarkExecutionDetailBean> benchMarkExecutionDetailBeanList = new ArrayList<BenchMarkExecutionDetailBean>();
						final List<ExecutionDetails> executionDetailsList = executionDetailsBO.getExecutionDetailsList(execution
							.getExecutionId());
						if (executionDetailsList != null) {
							for (final ExecutionDetails executionDetails : executionDetailsList) {
								final BenchMarkExecutionDetailBean benchMarkExeDetailBean = new BenchMarkExecutionDetailBean();
								benchMarkExeDetailBean.setDomDifferences(executionDetails.getDomDifferences());
								benchMarkExeDetailBean.setEnvironmentalError(executionDetails.getEnvironmentalError());
								benchMarkExeDetailBean.setKeyWord(executionDetails.getKeyWord());
								benchMarkExeDetailBean.setExecutionDetailsId(executionDetails.getExecutionDetailsId());
								if (!executionDetails.getScreenShotPath().equals("Not Available")) {
									final String[] browserVersionCombo = execution.getBrowser().split("-");
									final String targetExecutionFolderName = execution.getOs() + "_" + browserVersionCombo[0] + "_"
										+ browserVersionCombo[1] + "_" + execution.getExecutionId();
									final String[] screenShotpathStartString = executionDetails.getScreenShotPath().split(
										targetExecutionFolderName);
									final String parentScrnshotPath = screenShotpathStartString[0] + "Reference"
										+ screenShotpathStartString[1];
									if (new File(parentScrnshotPath).isFile()) {
										benchMarkExeDetailBean.setScreenShotPath(executionDetails.getScreenShotPath());
									} else {
										benchMarkExeDetailBean.setScreenShotPath("Not Available");
									}
								} else {
									benchMarkExeDetailBean.setScreenShotPath(executionDetails.getScreenShotPath());
								}
								benchMarkExeDetailBean.setStepCount(executionDetails.getStepCount());
								benchMarkExeDetailBean.setStepDescription(executionDetails.getStepDescription());
								benchMarkExeDetailBean.setStepMessage(executionDetails.getStepMessage());
								benchMarkExeDetailBean.setStepStatus(executionDetails.getStepStatus());
								benchMarkExeDetailBean.setTotalSteps(executionDetails.getTotalSteps());
								benchMarkExeDetailBean.setTransitionDifferencePercentage(executionDetails
									.getTransitionDifferencePercentage());
								benchMarkExeDetailBean.setXrayDifferencePercentage(executionDetails.getXrayDifferencePercentage());
								benchMarkExecutionDetailBeanList.add(benchMarkExeDetailBean);
							}
						}
						benchmarkExecutionBean.setBenchMarkExeDetailList(benchMarkExecutionDetailBeanList);
						benchMarkExecutionList.add(benchmarkExecutionBean);
					}
				}
				benchMarkTestCaseBean.setBenchmarkExecutionBeans(benchMarkExecutionList);
				benchMarkTestCaseBeanList.add(benchMarkTestCaseBean);
			}
			currentBenchMarkBatchBean.setBenchMarkTestCaseBeanList(benchMarkTestCaseBeanList);
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		}
		return currentBenchMarkBatchBean;
	}

	public boolean updateAlmFlagOfBatch(final int batchId, final String isAlmSynced) {
		return batchDao.updateAlmFlagOfBatch(batchId, isAlmSynced);
	}

	public List<Batch> getConsolidatedBatches(final String userName) {
		List<Batch> batchList = new ArrayList<Batch>();
		try {
			batchList = batchDao.getConsolidatedBatches(userName);
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
			return batchList;
		}
		return batchList;
	}

	@SuppressWarnings("rawtypes")
	public String createConsolidatedBatchFolder(final String batchName, final String userName, final String uploadPath) {
		try {
			final String batchPath = uploadPath + File.separator + userName + File.separator + batchName;
			final File file = new File(batchPath);
			if (!file.exists()) {
				file.mkdir();
			}

			final List<Batch> relatedBatches = batchDao.getRelatedBatches(batchName, userName);
			final Map<String, String> testCaseMap = new HashMap<String, String>();

			for (final Batch batchLObj : relatedBatches) {
				final String thisBatchPath = uploadPath + File.separator + userName + File.separator + batchLObj.getBatchName();
				final File sourceDestinationFile = new File(thisBatchPath);
				String testCaseName = "";

				final Iterator executionIterator = batchLObj.getBatchTest().iterator();
				while (executionIterator.hasNext()) {
					final Execution execution = (Execution) executionIterator.next();
					testCaseName = execution.getTestScriptName();
					testCaseMap.put(execution.getTestScriptName(), execution.getExcelSheetName());
				}
				final String thisBatchPathInsideParent = batchPath + File.separator + testCaseName;
				final File newFile = new File(thisBatchPathInsideParent);
				if (!newFile.exists()) {
					newFile.mkdir();
					FileUtils.copyDirectory(sourceDestinationFile, newFile);
				}
			}

			final String themeLayers = "";
			final Resource resTemplatePath = applicationContextProvider.getApplicationContext().getResource(
				"classpath:com/capgemini/ip/mavuno/templates");
			final String resultTemplatePath = resTemplatePath.getFile().getAbsolutePath();

			final StringBuilder builder = new StringBuilder();
			final Theme theme = new Theme(resultTemplatePath, themeLayers);
			final Chunk htmlChunk = theme.makeChunk("batchSummary#summaryChunk");
			final String[] htmlArray = new String[testCaseMap.size()];

			htmlChunk.set("batchName", batchName);
			htmlChunk.set("batchDate", "");
			htmlChunk.set("batchStartTime", relatedBatches.get(0).getStartDtm().toString());
			htmlChunk.set("batchEndTime", relatedBatches.get(0).getEndDtm().toString());
			htmlChunk.set("batchStatus", "COMPLETED");
			int i = 0;

			for (final Map.Entry<String, String> entry : testCaseMap.entrySet()) {
				final String testCaseName = entry.getKey();
				final String excelName = entry.getValue();

				builder.setLength(0);
				builder.append("<td>" + testCaseName + "</td>");
				builder.append("<td>" + excelName + "</td>");
				builder.append("<td>" + testCaseName + "</td>");
				builder.append("<td>" + "<a href='" + testCaseName + File.separator + testCaseName
					+ "/functionalSummary.html'>View Detail</a>" + "</td>");
				htmlArray[i] = builder.toString();
				i++;
			}

			htmlChunk.set("list", htmlArray);
			final File htmlFile = new File(batchPath + File.separator + "batchSummary.html");

			final FileOutputStream fs = new FileOutputStream(htmlFile);
			fs.write(htmlChunk.toString().getBytes());
			fs.close();

			final File srcFolder = new File(resultTemplatePath + File.separator + "resultBuilders");
			final File destFolder = new File(batchPath);
			copyFolder(srcFolder, destFolder);

			return batchPath;
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		}
		return null;
	}

	private void copyFolder(final File src, final File dest) throws IOException {
		if (src.isDirectory()) {
			if (!dest.exists()) {
				dest.mkdir();
			}
			final String files[] = src.list();
			for (final String file : files) {
				final File srcFile = new File(src, file);
				final File destFile = new File(dest, file);
				copyFolder(srcFile, destFile);
			}
		} else {
			final InputStream in = new FileInputStream(src);
			final OutputStream out = new FileOutputStream(dest);
			final byte[] buffer = new byte[1024];
			int length;
			while ((length = in.read(buffer)) > 0) {
				out.write(buffer, 0, length);
			}
			in.close();
			out.close();
		}
	}

	public List<BatchResultVO> searchBatchesForUser(final String userName, final UserProfileVO userProfileVO) {
		List<Batch> batchList = new ArrayList<Batch>();
		List<BatchResultVO> resultBatchList = new ArrayList<BatchResultVO>();
		try {
			if (userProfileVO.getSearchByFieldCheckbox() != null && userProfileVO.getSearchByDateCheckbox() == null
				&& userProfileVO.getSearchByStatusCheckbox() == null) {
				batchList = this.batchDao.searchBatchesByFieldValue(userName, userProfileVO.getFieldName(),
					userProfileVO.getFieldValue(), userProfileVO.getKeywordLocation());
			} else if (userProfileVO.getSearchByFieldCheckbox() == null && userProfileVO.getSearchByDateCheckbox() != null
				&& userProfileVO.getSearchByStatusCheckbox() == null) {
				batchList = this.batchDao
					.searchBatchesByDateValue(userName, userProfileVO.getFromDate(), userProfileVO.getToDate());
			} else if (userProfileVO.getSearchByFieldCheckbox() == null && userProfileVO.getSearchByDateCheckbox() == null
				&& userProfileVO.getSearchByStatusCheckbox() != null) {
				batchList = this.batchDao.searchBatchesByStatusValue(userName, userProfileVO.getStatus());
			} else if (userProfileVO.getSearchByFieldCheckbox() != null && userProfileVO.getSearchByDateCheckbox() != null
				&& userProfileVO.getSearchByStatusCheckbox() == null) {
				batchList = this.batchDao.searchBatchesByFieldAndDate(userName, userProfileVO.getFieldName(),
					userProfileVO.getFieldValue(), userProfileVO.getKeywordLocation(), userProfileVO.getFromDate(),
					userProfileVO.getToDate());
			} else if (userProfileVO.getSearchByFieldCheckbox() != null && userProfileVO.getSearchByDateCheckbox() == null
				&& userProfileVO.getSearchByStatusCheckbox() != null) {
				batchList = this.batchDao.searchBatchesByFieldAndStatus(userName, userProfileVO.getFieldName(),
					userProfileVO.getFieldValue(), userProfileVO.getKeywordLocation(), userProfileVO.getStatus());
			} else if (userProfileVO.getSearchByFieldCheckbox() != null && userProfileVO.getSearchByDateCheckbox() == null
				&& userProfileVO.getSearchByStatusCheckbox() != null) {
				batchList = this.batchDao.searchBatchesByDateAndStatus(userName, userProfileVO.getFromDate(),
					userProfileVO.getToDate(), userProfileVO.getStatus());
			} else {
				batchList = this.batchDao.searchBatchesByAllField(userName, userProfileVO.getFieldName(),
					userProfileVO.getFieldValue(), userProfileVO.getKeywordLocation(), userProfileVO.getFromDate(),
					userProfileVO.getToDate(), userProfileVO.getStatus());
			}

			resultBatchList = mapBatchListIntoBatchVOList(batchList);
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		}
		return resultBatchList;
	}

	private List<BatchResultVO> mapBatchListIntoBatchVOList(final List<Batch> batchList) {
		final List<BatchResultVO> resultBatchList = new ArrayList<BatchResultVO>();
		try {
			for (final Batch batch : batchList) {
				final BatchResultVO batchResultVO = new BatchResultVO();
				batchResultVO.setBatchName(batch.getBatchName());
				batchResultVO.setExecuteionDate(batch.getStartDtm().toString());
				batchResultVO.setStatus(batch.getBatchStatus());
				batchResultVO.setUserName(batch.getUserName());

				final List<TestCaseResultVO> testCaseResultList = new ArrayList<TestCaseResultVO>();
				final List<TestCaseDetails> testCaseDetails = this.testCaseBO.getTestCaseList(batch.getBatchId());
				for (final TestCaseDetails testCaseDetail : testCaseDetails) {
					final TestCaseResultVO testCaseVO = new TestCaseResultVO();
					testCaseVO.setExcel(testCaseDetail.getExcelSheetName());
					testCaseVO.setStatus(testCaseDetail.getTestCaseStatus());
					testCaseVO.setTestCaseName(testCaseDetail.getTestCaseName());
					testCaseResultList.add(testCaseVO);
				}
				batchResultVO.setTestCaseList(testCaseResultList);

				final List<ExecutionResultVO> executionVOList = new ArrayList<ExecutionResultVO>();
				final List<Execution> executionList = this.batchDao.getTestScriptList(batch.getBatchId());
				for (final Execution execution : executionList) {
					final ExecutionResultVO executionVO = new ExecutionResultVO();
					executionVO.setBrowserName(execution.getBrowser());
					executionVO.setExecutionStatus(execution.getExeStatus());
					executionVO.setOsName(execution.getOs());
					executionVO.setTestCaseName(execution.getTestScriptName());
					executionVOList.add(executionVO);

				}
				batchResultVO.setExecutionList(executionVOList);
				resultBatchList.add(batchResultVO);
			}
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		}
		return resultBatchList;
	}

}
