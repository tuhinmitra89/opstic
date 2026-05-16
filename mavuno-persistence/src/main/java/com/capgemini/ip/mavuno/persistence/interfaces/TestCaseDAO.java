package com.capgemini.ip.mavuno.persistence.interfaces;

import java.util.List;

import com.capgemini.ip.mavuno.persistence.entity.TestCaseDetails;

public interface TestCaseDAO {

	/**
	 * Insert test case details in database.
	 *
	 * @param testCaseDetailsList
	 * @return void
	 */
	public boolean insertTestCaseDetails(final List<TestCaseDetails> testCaseDetailsList);

	/**
	 * Retrieve test case list for given batch-id.s
	 *
	 * @param batchId
	 * @return List<TestCaseDetails>
	 */
	public List<TestCaseDetails> getTestCaseList(final int batchId);


	/**
	 * This method returns the TestCaseDetails object for the corresponding
	 * batch id and test case name.
	 *
	 * @param batchId
	 * @param testCaseName
	 * @return TestCaseDetails
	 */
	public TestCaseDetails getTestCaseDetails(int batchId, String testCaseName);

	/**
	 * Gets the test case names.
	 *
	 * @param batchId
	 *            the batch id
	 * @return the test case names
	 */
	public List<String> getTestCaseNames(final int batchId);

	/**
	 * Updates test case status in database, during execution.
	 *
	 * @param testCaseName
	 * @param batchId
	 * @param testCaseStatus
	 * @param scriptType
	 * @return boolean
	 */
	public boolean updateTestCaseStatus(final String testCaseName, final int batchId, final String testCaseStatus,
		final String scriptType);

	public boolean updateTestCaseStatus(final String testCaseName, final int batchId, final String testCaseStatus,
		final String scriptType, final String excelSheetName);

	/**
	 * Updates test case status in database, during execution.
	 *
	 * @param testCaseName
	 * @param batchId
	 * @param testCaseStatus
	 * @param scriptType
	 * @return boolean
	 */
	public boolean updateTestCaseStatusForBatch(final int batchId, final String status);

	/**
	 * This method updates the status of all the test cases for the
	 * corresponding batch-id.
	 *
	 * @param testCaseName
	 * @param batchId
	 * @return String
	 */
	public String updateTestCaseStatus(final String testCaseName, final int batchId);

	/**
	 * This method updates test instance id.
	 *
	 * @param testCaseDetailsId
	 * @param testInstanceId
	 * @param runId
	 * @return
	 */
	public boolean updateTestInstanceIdAndTestConfigId(final long testCaseDetailsId, final long testInstanceId, final long configId);
}
