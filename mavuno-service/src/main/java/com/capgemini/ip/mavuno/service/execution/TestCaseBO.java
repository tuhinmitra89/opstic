package com.capgemini.ip.mavuno.service.execution;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.capgemini.ip.mavuno.persistence.entity.TestCaseDetails;
import com.capgemini.ip.mavuno.persistence.interfaces.TestCaseDAO;

@Service("testCaseBO")
public class TestCaseBO {

	@Autowired
	TestCaseDAO testCaseDao;

	/**
	 * Insert test case details in database.
	 *
	 * @param testCaseDetailsList
	 * @return
	 */
	public boolean insertTestCaseDetails(final List<TestCaseDetails> testCaseDetailsList) {
		return testCaseDao.insertTestCaseDetails(testCaseDetailsList);
	}

	/**
	 * Get test case for given batch id.
	 *
	 * @param batchId
	 * @return
	 */
	public List<TestCaseDetails> getTestCaseList(final int batchId) {
		return testCaseDao.getTestCaseList(batchId);
	}

	/**
	 * Get test case details of given test case name.
	 *
	 * @param testCaseName
	 * @return
	 */
	public TestCaseDetails getTestCaseDetails(final int batchId, final String testCaseName) {
		return testCaseDao.getTestCaseDetails(batchId, testCaseName);
	}

	/**
	 * Gets the test case names.
	 *
	 * @param batchId
	 *            the batch id
	 * @return the test case names
	 */
	public List<String> getTestCaseNames(final int batchId) {
		return testCaseDao.getTestCaseNames(batchId);
	}

	/**
	 * Update test case status in database.
	 *
	 * @param testCaseName
	 * @param batchId
	 * @param testCaseStatus
	 * @param scriptType
	 * @return
	 */
	public boolean updateTestCaseStatus(final String testCaseName, final int batchId, final String testCaseStatus,
		final String scriptType) {
		final boolean isTestCaseUpdated = testCaseDao.updateTestCaseStatus(testCaseName, batchId, testCaseStatus, scriptType);
		return isTestCaseUpdated;
	}

	public boolean updateTestCaseStatus(final String testCaseName, final int batchId, final String testCaseStatus,
		final String scriptType, final String excelsheetName) {
		final boolean isTestCaseUpdated = testCaseDao.updateTestCaseStatus(testCaseName, batchId, testCaseStatus, scriptType,
			excelsheetName);
		return isTestCaseUpdated;
	}

	/**
	 * Update test case status in database for batchId passed.
	 *
	 * @param testCaseName
	 * @param batchId
	 * @param testCaseStatus
	 * @param scriptType
	 * @return
	 */
	public boolean updateTestCaseStatusForBatch(final int batchId, final String status) {
		final boolean isTestCaseUpdated = testCaseDao.updateTestCaseStatusForBatch(batchId, status);
		return isTestCaseUpdated;
	}

	public String updateTestCaseStatus(final String testCaseName, final int batchId) {
		final String status = testCaseDao.updateTestCaseStatus(testCaseName, batchId);
		return status;
	}

	/**
	 * Test instanceId is updated
	 *
	 * @param executionId
	 * @param testInstanceId
	 * @return boolean
	 */
	public boolean updateTestInstanceIdAndTestConfigId(final long testCaseDetailsId, final long testInstanceId,
		final long testConfigId) {
		testCaseDao.updateTestInstanceIdAndTestConfigId(testCaseDetailsId, testInstanceId, testConfigId);
		return true;
	}

}
