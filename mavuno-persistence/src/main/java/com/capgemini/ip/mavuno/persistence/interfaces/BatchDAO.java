package com.capgemini.ip.mavuno.persistence.interfaces;

import java.util.List;

import com.capgemini.ip.mavuno.persistence.entity.Batch;
import com.capgemini.ip.mavuno.persistence.entity.Execution;
import com.capgemini.ip.mavuno.persistence.entity.StepDOM;
import com.capgemini.ip.mavuno.persistence.entity.User;
import com.capgemini.ip.mavuno.service.bean.TestCaseDTO;
import com.capgemini.ip.mavuno.service.bean.executor.PageResultBean;

/**
 * The Interface BatchDAO.
 */
public interface BatchDAO {

	/**
	 * Insert batch test script details.
	 *
	 * @param userBatchDetail
	 *            the user batch detail
	 * @return true, if successful
	 */
	public boolean insertBatchTestScriptDetails(final Batch userBatchDetail);

	/**
	 * Gets the batch test script list.
	 *
	 * @param batch_status
	 *            the batch_status
	 * @param userName
	 *            the user name
	 * @param currentPageNumber
	 *            the current page number
	 * @return the batch test script list
	 */
	public PageResultBean getBatchTestScriptList(final String batchStatus, final String userName, final int currentPageNumber);

	/**
	 * Gets the batch test script list.
	 *
	 * @param batchStatus
	 *            the batchStatus
	 * @param currentPageNumber
	 *            the current page number
	 * @param userNameList
	 *            the user name list
	 * @return the batch test script list
	 */
	public PageResultBean getBatchTestScriptList(final String batchStatus, final int currentPageNumber,
		final List<String> userNameList);

	/**
	 * Gets the batch test script detail.
	 *
	 * @param batch_id
	 *            the batch_id
	 * @return the batch test script detail
	 */
	public Batch getBatchTestScriptDetail(int batchId);

	public Batch getBatchTestScriptDetailForParent(int batchId);

	/**
	 * Gets the batch test script detail.
	 *
	 * @param batch_id
	 *            the batch_id
	 * @return the batch test script detail
	 */
	public Batch getBatchTestScriptDetail(String batchName);


	/**
	 * Gets the test script list.
	 *
	 * @param batch_test_script_id
	 *            the batch_test_script_id
	 * @param currentPageNumber
	 *            the current page number
	 * @param isReference
	 *            the is reference
	 * @return the test script list
	 */
	public PageResultBean getTestScriptList(final int batchTestScriptId, final int currentPageNumber, final boolean isReference);

	/**
	 * Gets the test script list.
	 *
	 * @param batchId
	 *            the batchId
	 * @return the test script list
	 */
	public List<Execution> getTestScriptList(final int batchId);

	/**
	 * Gets the test script list.
	 *
	 * @param batchId
	 *            the batchId
	 * @param pageNumber
	 *            the page number
	 * @param test_script_name
	 *            the test_script_name
	 * @return the test script list
	 */
	public PageResultBean getTestScriptList(final int batchId, final int pageNumber, final String testScriptName);

	/**
	 * Update test script status.
	 *
	 * @param testScriptDetail
	 *            the test script detail
	 * @return true, if successful
	 */
	public boolean updateTestScriptStatus(final Execution testScriptDetail);

	/**
	 * Update batch test detail status.
	 *
	 * @param batchTestScriptId
	 *            the batchTestScriptId
	 * @param exe_status
	 *            the exe_status
	 * @param isReferenceFailed
	 *            the is reference failed
	 * @return the string
	 */
	public String updateBatchTestDetailStatus(final int batchTestScriptId, final String exeStatus, final boolean isReferenceFailed);

	/**
	 * Update status for target test script.
	 *
	 * @param testScriptDetail
	 *            the test script detail
	 * @return true, if successful
	 */
	public boolean updateStatusForTargetTestScript(final Execution testScriptDetail);

	/**
	 * Save dom.
	 *
	 * @param stepDom
	 *            the step dom
	 * @return the boolean
	 */
	public Boolean saveDom(final StepDOM stepDom);

	/**
	 * Delete dom.
	 *
	 * @param key
	 *            the key
	 * @return true, if successful
	 */
	public boolean deleteDom(final String key);

	/**
	 * Gets the dom.
	 *
	 * @param key
	 *            the key
	 * @return the dom
	 */
	public StepDOM getDom(final String key);

	/**
	 * Delete batch entry.
	 *
	 * @param batchList
	 *            the batch list
	 * @return true, if successful
	 */
	public boolean deleteBatchEntry(List<String> batchList);

	/**
	 * Soft delete batch entry.
	 *
	 * @param batchNameList
	 *            the batch name list
	 * @return true, if successful
	 */
	public boolean softDeleteBatchEntry(String[] batchNameList);

	/**
	 * Gets the execution list.
	 *
	 * @param batchId
	 *            the batch id
	 * @return the execution list
	 */
	public List<Execution> getExecutionList(int batchId);

	/**
	 * Gets the target test script.
	 *
	 * @param batchId
	 *            the batchId
	 * @param pageNumber
	 *            the page number
	 * @param test_script_name
	 *            the test_script_name
	 * @return the target test script
	 */
	public List<Execution> getTargetTestScript(final int batchId, final int pageNumber, final String testScriptName);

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
	public Execution getBatchTestScriptDetail(final int batchId, boolean refExeInd, String testCaseName);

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
	 *            the excelsheet name
	 * @return the batch test script detail
	 */
	public Execution getBatchTestScriptDetail(final int batchId, boolean refExeInd, String testCaseName, String excelSheetName);

	public List<Execution> getBatchTestScriptDetailForParent(final int batchId, final boolean refExeInd, final String testCaseName,
		final String excelSheetName);

	/**
	 * Gets the execution.
	 *
	 * @param executionId
	 *            the execution id
	 * @return the execution
	 */
	public Execution getExecution(int executionId);

	/**
	 * Update batch status.
	 *
	 * @param batchId
	 *            the batch id
	 * @param status
	 *            the status
	 * @return true, if successful
	 */
	public boolean updateBatchStatus(int batchId, String status);

	/**
	 * Update execution status.
	 *
	 * @param executionId
	 *            the execution id
	 * @param status
	 *            the status
	 * @return true, if successful
	 */
	public boolean updateExecutionStatus(int executionId, String status);

	/**
	 * Gets the execution list.
	 *
	 * @param batchIdNo
	 *            the batch id no
	 * @param testCaseName
	 *            the test case name
	 * @return the execution list
	 */
	public List<Execution> getExecutionList(int batchIdNo, String testCaseName);

	/**
	 * Gets the failed execution list.
	 *
	 * @param batchIdNo
	 *            the batch id no
	 * @param testCaseName
	 *            the test case name
	 * @return the execution list
	 */
	public List<Execution> getFailedExecutionList(int batchIdNo, String testCaseName);


	/**
	 * Update execution status to killed.
	 *
	 * @param executionList
	 *            the execution list
	 * @param status
	 *            the status
	 * @return true, if successful
	 */
	public boolean updateExecutionStatusToKilled(final List<Execution> executionList, final String status);

	/**
	 * Gets the complete execution list.
	 *
	 * @param batchIdNo
	 *            the batch id no
	 * @param testCaseName
	 *            the test case name
	 * @return the complete execution list
	 */
	public List<Execution> getCompleteExecutionList(final int batchIdNo, final String testCaseName);

	/**
	 * Gets the latest screenshot.
	 *
	 * @param executionId
	 *            the execution id
	 * @return the latest screenshot
	 */
	public String getLatestScreenshot(final int executionId);

	/**
	 * Checks if is status running.
	 *
	 * @param executionId
	 *            the execution id
	 * @return true, if is status running
	 */
	public boolean isStatusRunning(final int executionId);

	/**
	 *
	 * @param userName
	 * @return Get User details based on username
	 */
	public User getUserDetails(final String userName);

	/**
	 * Return batch whose name is passed.
	 *
	 * @param batchName
	 * @return Batch
	 */
	public Batch getBatchDetailsByName(String batchName);

	/**
	 * Return batch corresponding to the execution id passed.
	 *
	 * @param executionId
	 * @return Batch
	 */
	public Batch getBatchDetailsByExecutionId(int executionId);

	/**
	 * Updates Instance Id in db.
	 *
	 * @param executionId
	 * @param testInstanceId
	 * @return boolean
	 */
	public boolean updateTestInstanceId(int executionId, long testInstanceId);

	/**
	 * Adds the reference mobile browser width.
	 *
	 * @param execution
	 *            the execution
	 * @param totalWidth
	 *            the total width
	 */
	public void addReferenceMobileBrowserWidth(Execution execution, int totalWidth);

	/**
	 * Gets the reference mobile browser width.
	 *
	 * @param batchId
	 *            the batch id
	 * @param testCaseName
	 *            the test case name
	 * @return the reference mobile browser width
	 */
	public int getReferenceMobileBrowserWidth(Execution execution);

	/**
	 * Adds the target browser sequence.
	 *
	 * @param executionId
	 *            the execution id
	 * @param sequenceCount
	 *            the sequence count
	 */
	public void addTargetBrowserSequence(final int executionId, final int sequenceCount);

	/**
	 * Get batch details.
	 *
	 * @param batchName
	 * @return
	 */
	public Batch getBatchDetailsByExecutionIdForBench(int batchId);

	public List<Execution> getExecutionListForBench(int batchId);

	public Batch getBatchDetailsByNameForBench(String batchName);

	public List<String> getTestCaseNames(int batchId);

	public int getBatchDetailListByName(String batchName);

	public boolean updateRunIdForExecution(int exeId, long runId);

	public boolean updateAlmFlagOfBatch(int batchId, String isAlmSynced);

	public List<Batch> getConsolidatedBatches(final String userName);

	public List<Batch> getRelatedBatches(final String batchName, final String userName);

	public int getBatchCounts(final String userName, String batchStatus);

	public List<TestCaseDTO> getTestCasesForUser(String userName);

	public List<Batch> searchBatchesByFieldValue(String userName, String fieldType, String fieldValue, String keywordLocation);

	public List<Batch> searchBatchesByDateValue(String userName, String fromDate, String toDate);

	public List<Batch> searchBatchesByStatusValue(String userName, String status);

	public List<Batch> searchBatchesByFieldAndDate(String userName, String fieldName, String fieldValue, String location,
		String frmDate, String toDate);

	public List<Batch> searchBatchesByFieldAndStatus(String userName, String fieldName, String fieldValue, String location,
		String status);

	public List<Batch> searchBatchesByDateAndStatus(String userName, String fromDate, String toDate, String status);

	public List<Batch> searchBatchesByAllField(String userName, String fieldName, String fieldValue, String location,
		String frmDate, String toDate, String status);
}
