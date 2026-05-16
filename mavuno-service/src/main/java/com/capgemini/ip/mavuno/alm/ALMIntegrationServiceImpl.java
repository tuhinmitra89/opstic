package com.capgemini.ip.mavuno.alm;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.capgemini.ip.mavuno.alm.utils.Constants;
import com.capgemini.ip.mavuno.alm.utils.Entities;
import com.capgemini.ip.mavuno.alm.utils.Entities.Entity;
import com.capgemini.ip.mavuno.alm.utils.Entities.Entity.Fields;
import com.capgemini.ip.mavuno.alm.utils.Entities.Entity.Fields.Field;
import com.capgemini.ip.mavuno.alm.utils.EntityMarshallingUtils;
import com.capgemini.ip.mavuno.alm.utils.LatestEntityComparator;
import com.capgemini.ip.mavuno.alm.utils.Response;
import com.capgemini.ip.mavuno.alm.utils.RestConnector;
import com.capgemini.ip.mavuno.alm.utils.RestConnectorFactory;
import com.capgemini.ip.mavuno.alm.vo.ALMEntityVO;
import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.persistence.entity.DefectFields;
import com.capgemini.ip.mavuno.persistence.entity.Execution;
import com.capgemini.ip.mavuno.persistence.entity.ExecutionDetails;
import com.capgemini.ip.mavuno.persistence.entity.User;
import com.capgemini.ip.mavuno.persistence.interfaces.SubOrganizationDAO;
import com.capgemini.ip.mavuno.persistence.interfaces.UserDAO;
import com.capgemini.ip.mavuno.service.execution.BatchExecutionBO;
import com.capgemini.ip.mavuno.service.execution.ExecutionDetailsBO;
import com.capgemini.ip.mavuno.utilities.DateUtility;

/**
 * The Class ALMIntegrationServiceImpl.
 *
 * @author marathod
 */

@Service("almIntegrationService")
public class ALMIntegrationServiceImpl implements ALMIntegrationService {

	/** The Constant logger. */
	private static final Logger logger = Logger.getLogger(ALMIntegrationServiceImpl.class);


	/** The alm authentication service. */
	@Autowired
	@Qualifier("almAuthenticationService")
	ALMAuthenticationService almAuthenticationService;

	/** The rest connector factory. */
	@Autowired
	@Qualifier("restConnectorFactory")
	RestConnectorFactory restConnectorFactory;

	/** The alm entity service. */
	@Autowired
	@Qualifier("almEntityService")
	ALMEntityService almEntityService;

	@Autowired
	UserDAO userDao;

	@Autowired
	BatchExecutionBO batchExecutionBO;

	@Autowired
	SubOrganizationDAO subOrganizationDAO;

	@Autowired
	ExecutionDetailsBO executionDetailsBO;


	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.capgemini.ip.mavuno.alm.ALMIntegrationService#login(java.lang.String
	 * )
	 */
	/**
	 * Login.
	 *
	 * @param userName
	 *            the user name
	 * @return true, if successful
	 * @throws Exception
	 *             the exception
	 */
	@Override
	public boolean login(final String userName) throws Exception {
		final RestConnector connector = restConnectorFactory.getInstance(userName);
		boolean loginResponse = false;
		if (connector != null) {
			loginResponse = login(connector);
		}
		return loginResponse;
	}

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
	@Override
	public boolean login(final String serverUrl, final String domain, final String project, final String userName,
		final String password) throws Exception {
		final RestConnector connector = restConnectorFactory.getInstance(serverUrl, domain, project, userName, password);
		boolean loginResponse = false;
		if (connector != null) {
			loginResponse = login(connector);
		}
		return loginResponse;
	}

	/**
	 * Login.
	 *
	 * @param connector
	 *            the connector
	 * @return true, if successful
	 * @throws Exception
	 *             the exception
	 */
	private boolean login(final RestConnector connector) throws Exception {
		final boolean loginResponse = almAuthenticationService.login(connector);
		if (!loginResponse) {
			logger.error("Could not login to HP ALM for user: " + connector.getUserName());
		}

		return loginResponse;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.capgemini.ip.mavuno.alm.ALMIntegrationService#logout(java.lang.String
	 * )
	 */
	/**
	 * Logout.
	 *
	 * @param userName
	 *            the user name
	 * @return true, if successful
	 * @throws Exception
	 *             the exception
	 */
	@Override
	public boolean logout(final String userName) throws Exception {
		final RestConnector connector = restConnectorFactory.getInstance(userName);

		boolean logoutResponse = false;
		if (connector != null) {
			logoutResponse = almAuthenticationService.logout(connector);
			if (!logoutResponse) {
				logger.error("Could not logout from HP ALM for user: " + userName);
			}
		}
		return logoutResponse;
	}

	/*
	 * 
	 * @see com.capgemini.ip.mavuno.alm.ALMIntegrationService#
	 * createTestInstanceAndCreateNewRun(java.lang.String, java.lang.String,
	 * java.lang.String, java.lang.String) ,
	 */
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
	@Override
	public ALMEntityVO createTestInstanceAndCreateNewRun(final String userName, final String tesCaseIdOrtestId,
		final String testConfigId) throws Exception {
		final ALMEntityVO almEntityVO = new ALMEntityVO();
		String testInstanceId = "";
		try {

			final User user = userDao.getUserByUsername(userName);
			final User admin = userDao.getAdminUser(user);
			final String adminName = admin.getUsername();

			final RestConnector connector = restConnectorFactory.getInstance(adminName);
			almAuthenticationService.login(connector);
			if (connector != null && login(connector)) {
				final long existingTestInstanceId = getExistingTestInstanceId(connector, tesCaseIdOrtestId);
				if (existingTestInstanceId == 0) {
					final String testInstanceUrl = generateTestInstance(connector, tesCaseIdOrtestId, testConfigId);
					testInstanceId = Constants.getEntityIdFromUrl(testInstanceUrl);

					// NOT NEEDED TO FETCH, ITS SAME AS THE METHOD ARGUMENT
					// final String thisTestConfigId =
					// getTestConfigIdForGivenTestInstance(connector,
					// testInstanceId);
					almEntityVO.setTestConfigId(testConfigId);
				} else {
					testInstanceId = String.valueOf(existingTestInstanceId);

					// NOT NEEDED TO FETCH, ITS SAME AS THE METHOD ARGUMENT
					// final String thisTestConfigId =
					// getTestConfigIdForGivenTestInstance(connector,
					// testInstanceId);
					almEntityVO.setTestConfigId(testConfigId);
				}
				final String runUrl = getLatestRunUrl(connector, tesCaseIdOrtestId, testInstanceId);
				final String runId = Constants.getEntityIdFromUrl(runUrl);
				almEntityVO.setTestInstanceId(testInstanceId);
				almEntityVO.setRunId(runId);
			}
		} catch (final Exception e) {
			logger.error("Exception occured while creating TestInstance and creating new Run. " + e);
			throw new MavunoException(e);
		}
		return almEntityVO;
	}

	@Override
	public String createNewRun(final String userName, final String testInstanceId, final String browserCombination,
		final String testName, final String testSetId, final String testId, final Timestamp timeStamp, final String testConfigId) {
		String runId = "0";
		try {
			final String date = timeStamp.toString().split(" ")[0];

			final User user = userDao.getUserByUsername(userName);
			final User admin = userDao.getAdminUser(user);
			final String adminName = admin.getUsername();

			final RestConnector connector = restConnectorFactory.getInstance(adminName);
			almAuthenticationService.login(connector);
			final Map<String, String> fieldMap = new HashMap<String, String>();
			fieldMap.put("name", "RUN_" + date);

			fieldMap.put("testcycl-id", testInstanceId);

			// HARD CODED FOR CIA
			fieldMap.put("test-instance", "1");
			fieldMap.put("cycle-id", "10");
			fieldMap.put("subtype-id", "hp.qc.run.MANUAL");
			fieldMap.put("status", "Not Completed");
			fieldMap.put("owner", connector.getUserName());
			fieldMap.put("test-id", testId);
			fieldMap.put("os-name", browserCombination);
			try {
				final String newCreatedRunUrl = almEntityService.createEntity(connector,
					connector.buildEntityCollectionUrl(Constants.RUN), Constants.generateEntityXml(Constants.RUN, fieldMap));
				runId = Constants.getEntityIdFromUrl(newCreatedRunUrl);
			} catch (final Exception e) {
				logger.error("Exception occured while creating new Test Run. " + e);
				throw new MavunoException(e);
			}
		} catch (final Exception e) {
			logger.error("Exception occured while creating TestInstance and creating new Run. " + e);
		}
		return runId;
	}

	/*
	 * 
	 * @see com.capgemini.ip.mavuno.alm.ALMIntegrationService#
	 * kForGivenTestInstance(java.lang.String, java.lang.String,
	 * java.lang.String, java.lang.String)
	 */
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
	@Override
	public ALMEntityVO updateRunStatusForGivenTestInstance(final String userName, final String testSetId,
		final String testInstanceId, final String runStatus) throws Exception {
		final ALMEntityVO almEntityVO = new ALMEntityVO();
		try {

			final User user = userDao.getUserByUsername(userName);
			final User admin = userDao.getAdminUser(user);
			final String adminName = admin.getUsername();

			final RestConnector connector = restConnectorFactory.getInstance(adminName);
			almAuthenticationService.login(connector);
			if (connector != null) {
				final String runUrl = getLatestRunUrl(connector, testSetId, testInstanceId);
				updateRun(connector, runUrl, runStatus);
				logout(userName);
				almEntityVO.setRunId(Constants.getEntityIdFromUrl(runUrl));
				almEntityVO.setTestInstanceId(testInstanceId);
			}
		} catch (final Exception e) {
			logger.error("Exception occured while updating Run status for given Test-Instance Id: " + testInstanceId + ". " + e);
			throw new MavunoException(e);
		}

		return almEntityVO;
	}

	@Override
	public ALMEntityVO updateTestInstanceStatus(final String userName, final long testInstanceId, final String status,
		final Timestamp startTime) {
		final ALMEntityVO almEntityVO = new ALMEntityVO();
		try {

			final User user = userDao.getUserByUsername(userName);
			final User admin = userDao.getAdminUser(user);
			final String adminName = admin.getUsername();

			final RestConnector connector = restConnectorFactory.getInstance(adminName);
			almAuthenticationService.login(connector);
			if (connector != null) {

				final String testInstanceURL = connector.getServerUrl() + "/rest/domains/" + connector.getDomain() + "/projects/"
					+ connector.getProject() + "/test-instances/" + testInstanceId;
				final Map<String, String> fieldUpdateMap = new HashMap<String, String>();
				fieldUpdateMap.put("status", status);
				final String dateTimeStr = startTime.toString();
				final String execDate = dateTimeStr.split(" ")[0];
				final String execTime = dateTimeStr.split(" ")[1];
				fieldUpdateMap.put("exec-date", execDate);
				fieldUpdateMap.put("exec-time", execTime);
				updateEntity(connector, Constants.TEST_INSTANCE, testInstanceURL, fieldUpdateMap);
				logout(adminName);

				almEntityVO.setTestInstanceId(String.valueOf(testInstanceId));
			}
		} catch (final Exception e) {
			logger.error("Exception occured while updating status for given Test-Instance Id: " + testInstanceId + ". " + e);
		}
		return almEntityVO;
	}


	/*
	 * (non-Javadoc)
	 * 
	 * @see com.capgemini.ip.mavuno.alm.ALMIntegrationService#
	 * createNewRunForGivenTestInstance(java.lang.String, java.lang.String,
	 * java.lang.String)
	 */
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
	@Override
	public ALMEntityVO createNewRunForGivenTestInstance(final String userName, final String testSetId, final String testInstanceId)
		throws Exception {
		final ALMEntityVO almEntityVO = new ALMEntityVO();
		try {

			final User user = userDao.getUserByUsername(userName);
			final User admin = userDao.getAdminUser(user);
			final String adminName = admin.getUsername();

			final RestConnector connector = restConnectorFactory.getInstance(adminName);
			almAuthenticationService.login(connector);
			if (connector != null) {
				final String testInstanceUrl = connector.buildEntityUrl("test-instance", testInstanceId);

				updateTestInstance(connector, testInstanceUrl, "Not Completed");

				final String runUrl = getLatestRunUrl(connector, testSetId, testInstanceId);

				final String runId = Constants.getEntityIdFromUrl(runUrl);

				logout(userName);

				almEntityVO.setRunId(runId);
				almEntityVO.setTestInstanceId(testInstanceId);
			}
		} catch (final Exception e) {
			logger.error("Exception occured while creating new Run for given Test-Instance Id: " + testInstanceId + "." + e);
			throw new MavunoException(e);
		}

		return almEntityVO;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.capgemini.ip.mavuno.alm.ALMIntegrationService#updateTestSet(java
	 * .lang.String, java.lang.String, java.util.Map)
	 */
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
	@Override
	public ALMEntityVO updateTestSet(final String userName, final String testSetId, final Map<String, String> valueMap)
		throws Exception {
		final ALMEntityVO almEntityVO = new ALMEntityVO();
		try {

			final User user = userDao.getUserByUsername(userName);
			final User admin = userDao.getAdminUser(user);
			final String adminName = admin.getUsername();

			final RestConnector connector = restConnectorFactory.getInstance(adminName);
			almAuthenticationService.login(connector);
			if (connector != null) {
				final String testSetUrl = connector.buildEntityUrl("test-set", testSetId);
				updateEntity(connector, "test-set", testSetUrl, valueMap);
				logout(userName);
				almEntityVO.setTestSetId(testSetId);
			}
		} catch (final Exception e) {
			logger.error("Exception occured while updating Test-Set Id: " + testSetId + ". " + e);
			throw new MavunoException(e);
		}

		return almEntityVO;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.capgemini.ip.mavuno.alm.ALMIntegrationService#updateRun(java.lang
	 * .String, java.lang.String, java.util.Map)
	 */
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
	@Override
	public ALMEntityVO updateRun(final String userName, final String runId, final Map<String, String> valueMap) throws Exception {
		final ALMEntityVO almEntityVO = new ALMEntityVO();
		try {

			final User user = userDao.getUserByUsername(userName);
			final User admin = userDao.getAdminUser(user);
			final String adminName = admin.getUsername();

			final RestConnector connector = restConnectorFactory.getInstance(adminName);
			almAuthenticationService.login(connector);
			if (connector != null) {
				final String runUrl = connector.buildEntityUrl("run", runId);

				updateEntity(connector, "run", runUrl, valueMap);

				logout(userName);

				almEntityVO.setRunId(runId);
			}
		} catch (final Exception e) {
			logger.error("Exception occured while updating Run Id: " + runId + ". " + e);
			throw new MavunoException(e);
		}

		return almEntityVO;
	}


	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.capgemini.ip.mavuno.alm.ALMIntegrationService#createDefectAndLinkToRun
	 * (java.lang.String, java.lang.String, java.lang.String, java.lang.String)
	 */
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
	@Override
	public ALMEntityVO createDefectAndLinkToRun(final String userName, final String severity, final String description,
		final String runId, final int executionId, final String stepNo, final List<DefectFields> defectFields) throws Exception {
		final ALMEntityVO almEntityVO = new ALMEntityVO();
		try {
			final User user = userDao.getUserByUsername(userName);
			final User admin = userDao.getAdminUser(user);
			final String adminName = admin.getUsername();
			final RestConnector connector = restConnectorFactory.getInstance(adminName);
			almAuthenticationService.login(connector);
			if (connector != null && login(connector.getUserName())) {
				final String defectUrl = createNewDefect(connector, userName, severity, description, defectFields);
				final String defectId = Constants.getEntityIdFromUrl(defectUrl);
				final ExecutionDetails executionDetail = executionDetailsBO.getExecutionDetailByExecutionIdAndStepNo(executionId,
					Integer.parseInt(stepNo) + 8);
				executionDetailsBO.updateDefectId(executionDetail.getExecutionDetailsId(), defectId);

				// final String defectLinkUrl = linkDefectToRun(connector,
				// runId, defectId);

				logout(userName);
				almEntityVO.setRunId(runId);
				almEntityVO.setDefectId(defectId);
				// almEntityVO.setDefectLinkId(Constants.getEntityIdFromUrl(defectLinkUrl));
			}
		} catch (final Exception e) {
			logger.error("Exception occured while creating new Defect and linking to Run Id : " + runId + ".");
			throw new MavunoException(e);
		}

		return almEntityVO;
	}

	/**
	 * Link defect to run.
	 *
	 * @param connector
	 *            the connector
	 * @param runId
	 *            the run id
	 * @param defectId
	 *            the defect id
	 * @return the string
	 * @throws Exception
	 *             the exception
	 */
	private String linkDefectToRun(final RestConnector connector, final String runId, final String defectId) throws Exception {
		Map<String, String> fieldMap;
		almAuthenticationService.login(connector);
		fieldMap = new HashMap<String, String>();
		fieldMap.put("first-endpoint-id", defectId);
		fieldMap.put("second-endpoint-id", "83");
		fieldMap.put("second-endpoint-name", "Testing instance");
		fieldMap.put("second-endpoint-status", "Passed");
		fieldMap.put("second-endpoint-type", Constants.TEST_INSTANCE);
		final String defectLinkEntityXml = Constants.generateEntityXml(Constants.DEFECT, fieldMap);
		final String defectLinkCollectionUrl = connector.buildEntityCollectionUrl("defect-link");
		final String defectLinkUrl = almEntityService.createEntity(connector, defectLinkCollectionUrl, defectLinkEntityXml);
		return defectLinkUrl;
	}

	/**
	 * Creates the new defect.
	 *
	 * @param connector
	 *            the connector
	 * @param userName
	 *            the user name
	 * @param severity
	 *            the severity
	 * @param description
	 *            the description
	 * @return the string
	 * @throws Exception
	 *             the exception
	 */
	private String createNewDefect(final RestConnector connector, final String userName, final String severity,
		final String description, final List<DefectFields> defectFields) throws Exception {
		almAuthenticationService.login(connector);
		final Map<String, String> fieldMap = new HashMap<String, String>();
		fieldMap.put("detected-by", "vpeter");
		fieldMap.put("severity", severity);
		fieldMap.put("creation-time", DateUtility.getCurrentDate("yyyy-MM-dd"));
		fieldMap.put("name", "OPTIK-Defect");
		fieldMap.put("description", description);
		fieldMap.put("owner", "vpeter");
		// fieldMap.put("status", "New");

		for (final DefectFields defectFieldObj : defectFields) {
			fieldMap.put(defectFieldObj.getFieldName(), defectFieldObj.getFieldDescription());
		}
		final String postedEntityXml = Constants.generateEntityXml(Constants.DEFECT, fieldMap);
		final String collectionUrl = connector.buildEntityCollectionUrl(Constants.DEFECT);
		final String defectUrl = almEntityService.createEntity(connector, collectionUrl, postedEntityXml);
		return defectUrl;
	}

	/**
	 * Gets the latest run url.
	 *
	 * @param connector
	 *            the connector
	 * @param testSetId
	 *            the test set id
	 * @param testInstanceId
	 *            the test instance id
	 * @return the latest run url
	 * @throws Exception
	 *             the exception
	 */
	private String getLatestRunUrl(final RestConnector connector, final String testcaseIdorTestId, final String testInstanceId)
		throws Exception {
		almAuthenticationService.login(connector);
		String runUrl = "";
		try {
			final String testConfiguUrl = new StringBuilder(connector.buildEntityCollectionUrl("run")).append("?query={test-id[")
				.append(testcaseIdorTestId).append("]}").toString();

			final ALMEntityServiceImpl almEntityService = new ALMEntityServiceImpl();
			final Response response = almEntityService.readEntity(connector, testConfiguUrl);
			final Entities entities = EntityMarshallingUtils.marshal(Entities.class, response.toString());
			final List<Entities.Entity> entityList = new ArrayList<Entities.Entity>();
			for (final Entity entity : entities.getEntity()) {
				final Fields fields = entity.getFields();
				final List<Field> fieldList = fields.getField();
				for (final Field field : fieldList) {
					if (field.getName().equalsIgnoreCase("testcycl-id")) {
						if (field.getValue().get(0).equalsIgnoreCase(testInstanceId)) {
							entityList.add(entity);
						}
					}
				}
			}

			Collections.sort(entityList, new LatestEntityComparator());
			String runId = "";
			for (final Field field : entityList.get(0).getFields().getField()) {
				if (field.getName().equals("id")) {
					runId = field.getValue().get(0);
				}
			}

			runUrl = connector.buildEntityUrl("run", runId);
		} catch (final Exception e) {
			logger.error("Exception occured while getting latest Run URL " + e);
			throw new MavunoException(e);
		}

		return runUrl;
	}

	private String getRunStepDetails(final RestConnector connector, final String runId, final String runStepRetrieveUrl) {
		try {
			almAuthenticationService.login(connector);
			int stepCount = 0;
			final ALMEntityServiceImpl almEntityService = new ALMEntityServiceImpl();
			final Response response = almEntityService.readEntity(connector, runStepRetrieveUrl);
			final Entities entities = EntityMarshallingUtils.marshal(Entities.class, response.toString());
			final List<Entities.Entity> entityList = new ArrayList<Entities.Entity>();
			for (final Entity entity : entities.getEntity()) {
				final Fields fields = entity.getFields();
				final List<Field> fieldList = fields.getField();
				for (final Field field : fieldList) {
					if (field.getName().equalsIgnoreCase("id")) {
						final String runStepId = field.getValue().get(0);
						final String newStepUrl = "http://in-pnq-coe03:8081/qcbin/rest/domains/DEFAULT/projects/BETA_JIRA_SYNC/runs/"
							+ runId + "/run-steps/" + runStepId;
						updateRunStatus(connector, newStepUrl, "Optik Actual", stepCount);
						stepCount++;
					}
				}
			}
		} catch (final Exception e) {
			logger.error("Exception occured while getting latest Run URL " + e);
			return "Failed";
		}
		return "Successful";
	}

	/**
	 * Generate test instance.
	 *
	 * @param connector
	 *            the connector
	 * @param testId
	 *            the test id
	 * @param testSetId
	 *            the test set id
	 * @param browserName
	 *            the browser name
	 * @return the string
	 * @throws Exception
	 *             the exception
	 */
	private String generateTestInstance(final RestConnector connector, final String testCaseIdOrTestId, final String testConfigId)
		throws Exception {
		final Map<String, String> fieldMap = new HashMap<String, String>();
		fieldMap.put("test-id", testCaseIdOrTestId);

		// HARD CODED FOR CIA
		fieldMap.put("cycle-id", "10");

		fieldMap.put("order-id", "1");
		fieldMap.put("test-config-id", testConfigId);

		fieldMap.put("actual-tester", connector.getUserName());
		fieldMap.put("owner", connector.getUserName());
		fieldMap.put("subtype-id", "hp.qc.test-instance.MANUAL");
		// fieldMap.put("host-name", browserName);

		String testInstanceUrl = "";
		try {
			almAuthenticationService.login(connector);
			// create new test-instance
			testInstanceUrl = almEntityService.createEntity(connector, connector.buildEntityCollectionUrl(Constants.TEST_INSTANCE),
				Constants.generateEntityXml(Constants.TEST_INSTANCE, fieldMap));
		} catch (final Exception e) {
			logger.error("Exception occured while creating new Test Instance. " + e);
			throw new MavunoException(e);
		}

		if (!testInstanceUrl.isEmpty()) {
			// update test-instance status
			testInstanceUrl = updateTestInstance(connector, testInstanceUrl, "Not Completed");
		}
		return testInstanceUrl;
	}

	/**
	 * Generate test instance.
	 *
	 * @param connector
	 *            the connector
	 * @param testId
	 *            the test id
	 * @param testSetId
	 *            the test set id
	 * @param browserName
	 *            the browser name
	 * @return the string
	 * @throws Exception
	 *             the exception
	 */
	private String generateRunSteps(final RestConnector connector, final String runId, final String runUrlWithId, final int stepNo)
		throws Exception {


		final Map<String, String> fieldMap = new HashMap<String, String>();
		fieldMap.put("has-picture", "Y");
		fieldMap.put("description", "DESCRIPTION OF " + stepNo);
		fieldMap.put("name", "NAME" + stepNo);
		fieldMap.put("step-order", String.valueOf(stepNo));
		fieldMap.put("status", "Passed");
		fieldMap.put("test-id", String.valueOf(85826));
		fieldMap.put("parent-id", String.valueOf(runId));
		fieldMap.put("expected", "EXPECTED");
		fieldMap.put("actual", "ACTUAL");

		String testInstanceUrl = "";
		try {
			almAuthenticationService.login(connector);
			// create new test-instance
			testInstanceUrl = almEntityService.createEntity(connector, runUrlWithId,
				Constants.generateEntityXml(Constants.RUNSTEPS, fieldMap));
		} catch (final Exception e) {
			logger.error("Exception occured while creating new Test Instance. " + e);
			throw new MavunoException(e);
		}

		if (!testInstanceUrl.isEmpty()) {
			// update test-instance status
			// testInstanceUrl = updateTestInstance(connector, testInstanceUrl,
			// "Not Completed");
		}
		return testInstanceUrl;
	}

	/**
	 * Update test instance.
	 *
	 * @param connector
	 *            the connector
	 * @param testInstanceUrl
	 *            the test instance url
	 * @param testInstancestatus
	 *            the test instancestatus
	 * @return the string
	 * @throws Exception
	 *             the exception
	 */
	private String updateTestInstance(final RestConnector connector, final String testInstanceUrl, final String testInstancestatus)
		throws Exception {
		final Map<String, String> fieldUpdateMap = new HashMap<String, String>();
		fieldUpdateMap.put("status", testInstancestatus);
		updateEntity(connector, Constants.TEST_INSTANCE, testInstanceUrl, fieldUpdateMap);
		return testInstanceUrl;
	}

	private String updateRunStatus(final RestConnector connector, final String runStepUrl, final String status, final int StepNo)
		throws Exception {
		final Map<String, String> fieldUpdateMap = new HashMap<String, String>();
		fieldUpdateMap.put("status", "Not Completed");
		updateEntity(connector, Constants.RUN, runStepUrl, fieldUpdateMap);
		return runStepUrl;
	}

	/**
	 * Update entity.
	 *
	 * @param connector
	 *            the connector
	 * @param entityName
	 *            the entity name
	 * @param entityUrl
	 *            the entity url
	 * @param fieldUpdateMap
	 *            the field update map
	 * @return the string
	 */
	private String updateEntity(final RestConnector connector, final String entityName, final String entityUrl,
		final Map<String, String> fieldUpdateMap) {
		try {
			almAuthenticationService.login(connector);
			almEntityService.updateEntity(connector, entityUrl, Constants.generateEntityXml(entityName, fieldUpdateMap));
		} catch (final Exception e) {
			logger.error("Exception occured while updating " + entityName + ", URL : " + entityUrl + ". " + e);
			new MavunoException(e);
		}

		return entityUrl;
	}

	/**
	 * Update run.
	 *
	 * @param connector
	 *            the connector
	 * @param runUrl
	 *            the run url
	 * @param runStatus
	 *            the run status
	 * @return the string
	 * @throws Exception
	 *             the exception
	 */
	private String updateRun(final RestConnector connector, final String runUrl, final String runStatus) throws Exception {
		final Map<String, String> fieldUpdateMap = new HashMap<String, String>();
		fieldUpdateMap.put("status", runStatus);
		updateEntity(connector, Constants.RUN, runUrl, fieldUpdateMap);
		return runUrl;
	}

	@Override
	public long getTestCaseIdFromTestCaseName(final String userName, final String testCaseName, final String folderName) {
		long testCaseId = 0;
		long testCaseFolderId = 0;
		try {

			final User user = userDao.getUserByUsername(userName);
			final User admin = userDao.getAdminUser(user);
			final String adminName = admin.getUsername();

			final RestConnector connector = restConnectorFactory.getInstance(adminName);
			almAuthenticationService.login(connector);
			final String baseUrl = connector.getServerUrl();
			final String testCaseFolderUrl = baseUrl + "/rest/domains/" + connector.getDomain() + "/projects/"
				+ connector.getProject() + "/test-folders?query={name['" + folderName + "']}";
			final Response response = almEntityService.readEntity(connector, testCaseFolderUrl);
			final Entities entities = EntityMarshallingUtils.marshal(Entities.class, response.toString());
			for (final Entity entity : entities.getEntity()) {
				final Fields fields = entity.getFields();
				final List<Field> fieldList = fields.getField();
				for (final Field field : fieldList) {
					if (field.getName().equalsIgnoreCase("id")) {
						final String testCaseFolderIdString = field.getValue().get(0);
						if (testCaseFolderIdString != null && testCaseFolderIdString.length() != 0) {
							testCaseFolderId = Long.parseLong(testCaseFolderIdString);
						}
					}
				}
			}
			final String testCaseUrl = baseUrl + "/rest/domains/" + connector.getDomain() + "/projects/" + connector.getProject()
				+ "/tests?query={parent-id['" + testCaseFolderId + "']}";
			final Response responseOfTestCase = almEntityService.readEntity(connector, testCaseUrl);
			final Entities entitiesOfTestCase = EntityMarshallingUtils.marshal(Entities.class, responseOfTestCase.toString());
			for (final Entity entity : entitiesOfTestCase.getEntity()) {
				final Fields fields = entity.getFields();
				final List<Field> fieldList = fields.getField();
				String thisTestCaseName = "";
				String thisTestCaseId = "";
				for (final Field field : fieldList) {
					if (field.getName().equalsIgnoreCase("name")) {
						thisTestCaseName = field.getValue().get(0);
					}
					if (field.getName().equalsIgnoreCase("id")) {
						thisTestCaseId = field.getValue().get(0);
					}
				}
				if (thisTestCaseName.equals(testCaseName)) {
					if (thisTestCaseId != null && thisTestCaseId.length() != 0) {
						testCaseId = Long.parseLong(thisTestCaseId);
					}
				}
			}
		} catch (final Exception e) {
			logger.error("An error occurred in getTestCaseIdFromTestCaseName method : " + e.getMessage());
			return testCaseId;
		}
		return testCaseId;
	}

	private long getExistingTestInstanceId(final RestConnector restConnector, final String testId) {
		long testInstanceId = 0;
		try {

			final String baseUrl = restConnector.getServerUrl();
			final String testSetUrl = baseUrl + "/rest/domains/" + restConnector.getDomain() + "/projects/"
				+ restConnector.getProject() + "/test-instances";
			almAuthenticationService.login(restConnector);
			final Response responseOfTestSet = almEntityService.readEntity(restConnector, testSetUrl);
			final Entities entitiesOfTestSet = EntityMarshallingUtils.marshal(Entities.class, responseOfTestSet.toString());
			for (final Entity entity : entitiesOfTestSet.getEntity()) {
				final Fields fields = entity.getFields();
				final List<Field> fieldList = fields.getField();
				String testIdString = "";
				String testInstanceIdString = "";
				for (final Field field : fieldList) {
					if (field.getName().equalsIgnoreCase("id")) {
						testInstanceIdString = field.getValue().get(0);
					}
					if (field.getName().equalsIgnoreCase("test-id")) {
						testIdString = field.getValue().get(0);
					}
				}
				if (testInstanceIdString != null && testInstanceIdString.length() > 0 && testIdString.equals(testId)) {
					if (testInstanceIdString != null && testInstanceIdString.length() > 0) {
						testInstanceId = Long.parseLong(testInstanceIdString);
					}
				}
			}
		} catch (final Exception e) {
			logger.error("An error occurred in getExistingTestInstanceId method : " + e.getMessage());
			;
			return 0;
		}
		return testInstanceId;
	}

	@Override
	public String updateRunStatus(final String userName, final Execution execution, final String status) {
		try {

			final User user = userDao.getUserByUsername(userName);
			final User admin = userDao.getAdminUser(user);
			final String adminName = admin.getUsername();

			final RestConnector connector = restConnectorFactory.getInstance(adminName);
			almAuthenticationService.login(connector);
			final String baseUrl = connector.getServerUrl();
			final String runUrl = baseUrl + "/rest/domains/" + connector.getDomain() + "/projects/" + connector.getProject()
				+ "/runs/" + execution.getRunId();
			final Map<String, String> fieldUpdateMap = new HashMap<String, String>();
			final String dateTimeStr = execution.getStartDtm().toString();
			final String date = dateTimeStr.split(" ")[0];
			final String time = dateTimeStr.split(" ")[1];
			fieldUpdateMap.put("execution-date", date);
			fieldUpdateMap.put("execution-time", time);
			fieldUpdateMap.put("status", status);
			updateEntity(connector, Constants.RUN, runUrl, fieldUpdateMap);
		} catch (final Exception e) {
			logger.error("Exception occured updateRunStatus method : " + e);
			return "Failed";
		}
		return "Successful";
	}

	@Override
	public String updateRunStepStatus(final String userName, final long runId, final List<ExecutionDetails> executionDetailList) {
		try {

			final User user = userDao.getUserByUsername(userName);
			final User admin = userDao.getAdminUser(user);
			final String adminName = admin.getUsername();

			final RestConnector connector = restConnectorFactory.getInstance(adminName);
			almAuthenticationService.login(connector);
			final String baseRunRetrieveUrl = connector.buildEntityUrlForRun(String.valueOf(runId));
			final String runStepRetrieveUrl = connector.buildEntityUrlForRun(String.valueOf(runId)) + "/run-steps";
			int stepCount = 0;
			final ALMEntityServiceImpl almEntityService = new ALMEntityServiceImpl();
			final Response response = almEntityService.readEntity(connector, runStepRetrieveUrl);
			final Entities entities = EntityMarshallingUtils.marshal(Entities.class, response.toString());
			for (final Entity entity : entities.getEntity()) {
				final Fields fields = entity.getFields();
				final List<Field> fieldList = fields.getField();
				for (final Field field : fieldList) {
					if (field.getName().equalsIgnoreCase("id")) {
						final String runStepId = field.getValue().get(0);
						final String runStepUrl = baseRunRetrieveUrl + "/run-steps/" + runStepId;
						final ExecutionDetails executionDetails = executionDetailList.get(stepCount);
						final Map<String, String> fieldUpdateMap = new HashMap<String, String>();
						fieldUpdateMap.put("expected", executionDetails.getStepDescription());
						fieldUpdateMap.put("description", executionDetails.getStepDescription());
						if (executionDetails.getStepStatus().equals("Pass")) {
							fieldUpdateMap.put("actual", "Event Successful.");
							fieldUpdateMap.put("status", "Passed");
						} else {
							fieldUpdateMap.put("actual", "Event Unsuccessful");
							if (executionDetails.getStepStatus().equals("Fail")) {
								fieldUpdateMap.put("status", "Failed");
							} else {
								fieldUpdateMap.put("status", "Not Completed");
							}
						}
						updateEntity(connector, Constants.RUNSTEPS, runStepUrl, fieldUpdateMap);
						executionDetailsBO.updateRunStepId(executionDetails.getExecutionDetailsId(), runStepId);
						stepCount++;
					}
				}
			}
		} catch (final Exception e) {
			logger.error("Exception occured in updateRunStepStatus method :  " + e);
			return "Failed";
		}
		return "Successful";
	}

	@Override
	public String getTestConfigIdForGivenTestInstance(final RestConnector restConnector, final String testInstanceId) {
		String testConfigId = "0";
		try {
			final String baseUrl = restConnector.getServerUrl();
			final String testSetUrl = baseUrl + "/rest/domains/" + restConnector.getDomain() + "/projects/"
				+ restConnector.getProject() + "/test-instances";
			almAuthenticationService.login(restConnector);
			final Response responseOfTestInstance = almEntityService.readEntity(restConnector, testSetUrl);
			final Entities entitiesOfTestInstance = EntityMarshallingUtils.marshal(Entities.class,
				responseOfTestInstance.toString());
			for (final Entity entity : entitiesOfTestInstance.getEntity()) {
				final Fields fields = entity.getFields();
				final List<Field> fieldList = fields.getField();
				String thistestConfigId = "0";
				String thisTestInstanceId = "0";
				for (final Field field : fieldList) {
					if (field.getName().equalsIgnoreCase("id")) {
						thisTestInstanceId = field.getValue().get(0);
					}
					if (field.getName().equalsIgnoreCase("test-config-id")) {
						thistestConfigId = field.getValue().get(0);
					}
					if (thisTestInstanceId.equals(testInstanceId)) {
						testConfigId = thistestConfigId;
					}
				}
			}
		} catch (final Exception e) {
			logger.error("An error occurred in getTestConfigIdForGivenTestInstance method : " + e.getMessage());
			return testConfigId;
		}
		return testConfigId;
	}

	@Override
	public int createNewDefect(final String executionIdString, final String stepIdString, final String userName,
		final String defectFields) {
		final List<DefectFields> defectFieldsList = new ArrayList<DefectFields>();

		try {
			final int executionId = Integer.parseInt(executionIdString);
			final Execution execution = batchExecutionBO.getExecution(executionId);
			final long runId = execution.getRunId();

			final List<String> defectFieldsStr = Arrays.asList(defectFields.split(","));
			for (final String strObj : defectFieldsStr) {
				final String fieldName = strObj.split(":")[0];
				final String fieldValue = strObj.split(":")[1];
				final DefectFields defectFieldObj = new DefectFields();
				defectFieldObj.setFieldName(fieldName);
				defectFieldObj.setFieldDescription(fieldValue);
				defectFieldsList.add(defectFieldObj);
			}

			final ALMEntityVO almEntityVO = createDefectAndLinkToRun(userName, "2-Medium", "Execution ID: " + executionId
				+ "IN Step No :" + stepIdString, String.valueOf(runId), execution.getExecutionId(), stepIdString, defectFieldsList);
			return Integer.parseInt(almEntityVO.getDefectId());
		} catch (final Exception e) {
			logger.error(e.getMessage());
		}
		return 0;
	}
}
