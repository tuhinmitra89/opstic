package com.capgemini.ip.mavuno.alm;

import java.sql.Timestamp;
import java.util.List;
import java.util.Map;

import com.capgemini.ip.mavuno.alm.utils.RestConnector;
import com.capgemini.ip.mavuno.alm.vo.ALMEntityVO;
import com.capgemini.ip.mavuno.persistence.entity.DefectFields;
import com.capgemini.ip.mavuno.persistence.entity.Execution;
import com.capgemini.ip.mavuno.persistence.entity.ExecutionDetails;

/**
 * The Interface ALMIntegrationService.
 *
 * @author marathod
 */
public interface ALMIntegrationService {

	/**
	 * Login.
	 *
	 * @param userName
	 *            the user name
	 * @return true, if successful
	 * @throws Exception
	 *             the exception
	 */
	boolean login(final String userName) throws Exception;

	/**
	 * Login.
	 *
	 * @param serverUrl
	 *            the server url
	 * @param domain
	 *            the domain
	 * @param project
	 *            the project
	 * @param userName
	 *            the user name
	 * @param password
	 *            the password
	 * @return true, if successful
	 * @throws Exception
	 *             the exception
	 */
	boolean login(final String serverUrl, final String domain, final String project, final String userName, final String password)
		throws Exception;

	/**
	 * Logout.
	 *
	 * @param userName
	 *            the user name
	 * @return true, if successful
	 * @throws Exception
	 *             the exception
	 */
	boolean logout(final String userName) throws Exception;

	/**
	 * Creates the test instance and create new run.
	 *
	 * @param userName
	 *            the user name
	 * @param testId
	 *            the test id
	 * @param testSetId
	 *            the test set id
	 * @param browserName
	 *            the browser name
	 * @return the ALM entity vo
	 * @throws Exception
	 *             the exception
	 */
	ALMEntityVO createTestInstanceAndCreateNewRun(final String userName, final String testId, final String testSetId)
		throws Exception;

	/**
	 * Update run status for given test instance.
	 *
	 * @param userName
	 *            the user name
	 * @param testSetId
	 *            the test set id
	 * @param testInstanceId
	 *            the test instance id
	 * @param runStatus
	 *            the run status
	 * @return the ALM entity vo
	 * @throws Exception
	 *             the exception
	 */
	ALMEntityVO updateRunStatusForGivenTestInstance(final String userName, final String testSetId, final String testInstanceId,
		final String runStatus) throws Exception;

	/**
	 * Creates the new run for given test instance.
	 *
	 * @param userName
	 *            the user name
	 * @param testSetId
	 *            the test set id
	 * @param testInstanceId
	 *            the test instance id
	 * @return the ALM entity vo
	 * @throws Exception
	 *             the exception
	 */
	ALMEntityVO createNewRunForGivenTestInstance(final String userName, final String testSetId, final String testInstanceId)
		throws Exception;

	/**
	 * Update test set.
	 *
	 * @param userName
	 *            the user name
	 * @param testSetId
	 *            the test set id
	 * @param valueMap
	 *            the value map
	 * @return the ALM entity vo
	 * @throws Exception
	 *             the exception
	 */
	ALMEntityVO updateTestSet(final String userName, final String testSetId, Map<String, String> valueMap) throws Exception;

	/**
	 * Update run.
	 *
	 * @param userName
	 *            the user name
	 * @param runId
	 *            the run id
	 * @param valueMap
	 *            the value map
	 * @return the ALM entity vo
	 * @throws Exception
	 *             the exception
	 */
	ALMEntityVO updateRun(final String userName, final String runId, Map<String, String> valueMap) throws Exception;

	/**
	 * Creates the defect and link to run.
	 *
	 * @param userName
	 *            the user name
	 * @param severity
	 *            the severity
	 * @param description
	 *            the description
	 * @param runId
	 *            the run id
	 * @return the ALM entity vo
	 * @throws Exception
	 *             the exception
	 */
	ALMEntityVO createDefectAndLinkToRun(final String userName, final String severity, final String description,
		final String runId, final int executionId, final String stepNo, final List<DefectFields> defectFields) throws Exception;

	/**
	 * To get test case id.
	 *
	 * @param userName
	 * @param testCaseName
	 * @param folderName
	 * @return
	 */
	public long getTestCaseIdFromTestCaseName(final String userName, final String testCaseName, final String folderName);

	/**
	 * To update test-instance status.
	 *
	 * @param singleThreadExecutionBean
	 * @param testInstanceId
	 * @param status
	 * @param startTime
	 * @return
	 */
	public ALMEntityVO updateTestInstanceStatus(final String userName, long testInstanceId, final String status, Timestamp startTime);

	/**
	 * To Update run status.
	 *
	 * @param userName
	 * @param runId
	 * @return
	 */
	public String updateRunStatus(final String userName, final Execution execution, String status);

	/**
	 * To update run step status.
	 *
	 * @param userName
	 * @param executionDetails
	 * @return
	 */
	public String updateRunStepStatus(final String userName, final long runId, final List<ExecutionDetails> executionDetails);

	/**
	 * To create new run.
	 *
	 * @param userName
	 * @return boolean
	 */
	public String createNewRun(final String userName, final String testInstanceId, final String browserCombination,
		final String testName, final String testSetId, final String testId, final Timestamp timeStamp, final String testConfigId);

	/**
	 * To get config-id.
	 *
	 * @param restConnector
	 * @param testInstanceId
	 * @return
	 */
	public String getTestConfigIdForGivenTestInstance(final RestConnector restConnector, final String testInstanceId);

	/**
	 *
	 * @param userName
	 * @param severity
	 * @param description
	 * @param runId
	 * @param executionId
	 * @param stepNo
	 * @return
	 */
	public int createNewDefect(String executionDetailId, final String stepIdString, final String userName, String defectFields);

}
