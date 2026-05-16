package com.capgemini.ip.mavuno.persistence.interfaces.impl;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.criterion.Criterion;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.springframework.stereotype.Repository;

import com.capgemini.ip.mavuno.persistence.entity.Execution;
import com.capgemini.ip.mavuno.persistence.entity.TestCaseDetails;
import com.capgemini.ip.mavuno.persistence.interfaces.BaseHibernateDAOSupport;
import com.capgemini.ip.mavuno.persistence.interfaces.TestCaseDAO;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.utilities.DateUtility;

@Repository("testCaseDAO")
public class TestCaseDAOImpl extends BaseHibernateDAOSupport implements TestCaseDAO {

	@Override
	public boolean insertTestCaseDetails(final List<TestCaseDetails> testCaseDetailList) {
		try {
			for (final TestCaseDetails testCaseDetail : testCaseDetailList) {
				getHibernateTemplate().save(testCaseDetail);
			}
			getHibernateTemplate().flush();
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
			return false;
		}
		return true;
	}

	@Override
	@SuppressWarnings("unchecked")
	public List<TestCaseDetails> getTestCaseList(final int batchId) {
		final Session session = getSessionFactory().openSession();
		List<TestCaseDetails> executionList = new ArrayList<TestCaseDetails>();
		try {
			executionList = session.createCriteria(TestCaseDetails.class).add(Restrictions.eq("batch.batchId", batchId)).list();
			return executionList;
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
			return executionList;
		} finally {
			closeSession(session);
		}
	}

	@Override
	public TestCaseDetails getTestCaseDetails(final int batchId, final String testCaseName) {
		final Session session = getSessionFactory().openSession();
		TestCaseDetails testCaseDetails = new TestCaseDetails();
		try {
			testCaseDetails = (TestCaseDetails) session.createCriteria(TestCaseDetails.class)
				.add(Restrictions.eq("testCaseName", testCaseName)).add(Restrictions.eq("batch.batchId", batchId)).uniqueResult();
			return testCaseDetails;
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		} finally {
			closeSession(session);
		}
		return testCaseDetails;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.capgemini.ip.mavuno.persistence.interfaces.BatchDAO#getTestCaseNames
	 * (int)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public List<String> getTestCaseNames(final int batchId) {
		final Session session = getSessionFactory().openSession();
		final List<String> testCaseNames = new ArrayList<String>();

		try {

			final Criteria criteria = session.createCriteria(TestCaseDetails.class);
			final Criterion criterionOne = Restrictions.eq("batch.batchId", batchId);
			criteria.add(criterionOne);
			final List<TestCaseDetails> executionList = criteria.addOrder(Order.desc("startDtm")).list();

			for (final TestCaseDetails testCaseDetails : executionList) {
				testCaseNames.add(testCaseDetails.getTestCaseName());
			}
			return testCaseNames;
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		} finally {
			closeSession(session);
		}
		return null;
	}

	@Override
	@SuppressWarnings("unchecked")
	public boolean updateTestCaseStatus(final String testCaseName, final int batchId, String testCaseStatus,
		final String updateTestCaseStatus, final String excelSheetName) {
		final Session session = getSessionFactory().openSession();
		try {

			// In case of UI execution, when the reference execution
			// begins,
			// the status of all the test cases needs to be updated
			// irrespective of the test name.To handle the situation, this
			// If-else block
			// is used.
			if (testCaseName.equals(KeyConstants.DUMMY_TESTCASE_NAME)
				&& updateTestCaseStatus.equals(KeyConstants.TEST_SCRIPT_TYPE_UI)) {
				final String sqlQuery = "UPDATE TestCaseDetails SET testCaseStatus=:testCaseStr WHERE batch.batchId=:batchId";
				final Query updateQuery = session.createQuery(sqlQuery);
				updateQuery.setString("testCaseStatusStr", testCaseStatus);
				updateQuery.setInteger("batchId", batchId);
				updateQuery.executeUpdate();
			} else {
				if (testCaseStatus.equals(KeyConstants.EXECUTION_RUNNING)
					|| testCaseStatus.equals(KeyConstants.EXECUTION_INITIALIZED)) {

					final Timestamp startDate = DateUtility.getCurrentDBTimeStamp();
					final String slqQuery = "UPDATE TestCaseDetails SET testCaseStatus=:testCaseStatusStr,startDtm=:startDate WHERE testCaseName=:testCaseName and excelSheetName=:excelSheetName and batch.batchId=:batchId";
					final Query updateQuery = session.createQuery(slqQuery);
					updateQuery.setTimestamp("startDate", startDate);
					updateQuery.setString("testCaseName", testCaseName);
					updateQuery.setString("excelSheetName", excelSheetName);
					updateQuery.setString("testCaseStatusStr", testCaseStatus);
					updateQuery.setInteger("batchId", batchId);
					updateQuery.executeUpdate();

				} else if (testCaseStatus.equals(KeyConstants.EXECUTION_COMPLETED)
					|| testCaseStatus.equals(KeyConstants.EXECUTION_EXCEPTION)
					|| testCaseStatus.equals(KeyConstants.EXECUTION_KILLED)
					|| testCaseStatus.equals(KeyConstants.EXECUTION_KILLING)) {

					if (testCaseStatus.equals(KeyConstants.EXECUTION_COMPLETED)) {
						final List<Execution> executionList = session.createCriteria(Execution.class)
							.add(Restrictions.eq("batch.batchId", batchId)).add(Restrictions.eq("testScriptName", testCaseName))
							.add(Restrictions.eq("excelSheetName", excelSheetName)).list();

						for (final Execution execution : executionList) {
							if (execution.getExeStatus().equals(KeyConstants.EXECUTION_COMPLETED_EXCEPTION)) {
								testCaseStatus = KeyConstants.EXECUTION_COMPLETED_EXCEPTION;
							}
						}
					}

					final List<String> killStatusList = new ArrayList<String>();
					killStatusList.add(KeyConstants.EXECUTION_KILLED);
					killStatusList.add(KeyConstants.EXECUTION_KILLING);

					final Timestamp endDate = DateUtility.getCurrentDBTimeStamp();

					if (testCaseStatus.equals(KeyConstants.EXECUTION_COMPLETED)
						|| testCaseStatus.equals(KeyConstants.EXECUTION_EXCEPTION)) {

						final String slqQuery = "UPDATE TestCaseDetails SET testCaseStatus=:testCaseStatusStr,endDtm=:endDtm WHERE testCaseName=:testCaseName and excelSheetName=:excelSheetName and batch.batchId=:batchId and testCaseStatus NOT IN (:killStatusListParam)";
						final Query updateQuery = session.createQuery(slqQuery);
						updateQuery.setTimestamp("endDtm", endDate);
						updateQuery.setString("testCaseName", testCaseName);
						updateQuery.setString("excelSheetName", excelSheetName);
						updateQuery.setString("testCaseStatusStr", testCaseStatus);
						updateQuery.setInteger("batchId", batchId);
						updateQuery.setParameterList("killStatusListParam", killStatusList);
						updateQuery.executeUpdate();

					} else if (testCaseStatus.equals(KeyConstants.EXECUTION_KILLED)
						|| testCaseStatus.equals(KeyConstants.EXECUTION_KILLING)) {

						final String slqQuery = "UPDATE TestCaseDetails SET testCaseStatus=:testCaseStatusStr,endDtm=:endDtm WHERE testCaseName=:testCaseName and excelSheetName=:excelSheetName and batch.batchId=:batchId";
						final Query updateQuery = session.createQuery(slqQuery);
						updateQuery.setTimestamp("endDtm", endDate);
						updateQuery.setString("testCaseName", testCaseName);
						updateQuery.setString("excelSheetName", excelSheetName);
						updateQuery.setString("testCaseStatusStr", testCaseStatus);
						updateQuery.setInteger("batchId", batchId);
						updateQuery.executeUpdate();
					}

				} else {
					final String slqQuery = "UPDATE TestCaseDetails SET testCaseStatus=:testCaseStatusStr WHERE testCaseName=:testCaseName and excelSheetName=:excelSheetName and batch.batchId=:batchId";
					final Query updateQuery = session.createQuery(slqQuery);
					updateQuery.setString("testCaseName", testCaseName);
					updateQuery.setString("excelSheetName", excelSheetName);
					updateQuery.setString("testCaseStatusStr", testCaseStatus);
					updateQuery.setInteger("batchId", batchId);
					updateQuery.executeUpdate();
				}
				return true;
			}
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
			return false;
		} finally {
			closeSession(session);
		}
		return true;
	}


	@Override
	@SuppressWarnings("unchecked")
	public boolean updateTestCaseStatus(final String testCaseName, final int batchId, String testCaseStatus,
		final String updateTestCaseStatus) {
		final Session session = getSessionFactory().openSession();
		try {

			// In case of UI execution, when the reference execution
			// begins,
			// the status of all the test cases needs to be updated
			// irrespective of the test name.To handle the situation, this
			// If-else block
			// is used.
			if (testCaseName.equals(KeyConstants.DUMMY_TESTCASE_NAME)
				&& updateTestCaseStatus.equals(KeyConstants.TEST_SCRIPT_TYPE_UI)) {
				final String sqlQuery = "UPDATE TestCaseDetails SET testCaseStatus=:testCaseStr WHERE batch.batchId=:batchId";
				final Query updateQuery = session.createQuery(sqlQuery);
				updateQuery.setString("testCaseName", testCaseName);
				updateQuery.setString("testCaseStatusStr", testCaseStatus);
				updateQuery.setInteger("batchId", batchId);
				updateQuery.executeUpdate();
			} else {
				if (testCaseStatus.equals(KeyConstants.EXECUTION_RUNNING)
					|| testCaseStatus.equals(KeyConstants.EXECUTION_INITIALIZED)) {

					final Timestamp startDate = DateUtility.getCurrentDBTimeStamp();
					final String slqQuery = "UPDATE TestCaseDetails SET testCaseStatus=:testCaseStatusStr,startDtm=:startDate WHERE testCaseName=:testCaseName and batch.batchId=:batchId";
					final Query updateQuery = session.createQuery(slqQuery);
					updateQuery.setTimestamp("startDate", startDate);
					updateQuery.setString("testCaseName", testCaseName);
					updateQuery.setString("testCaseStatusStr", testCaseStatus);
					updateQuery.setInteger("batchId", batchId);
					updateQuery.executeUpdate();

				} else if (testCaseStatus.equals(KeyConstants.EXECUTION_COMPLETED)
					|| testCaseStatus.equals(KeyConstants.EXECUTION_EXCEPTION)
					|| testCaseStatus.equals(KeyConstants.EXECUTION_KILLED)
					|| testCaseStatus.equals(KeyConstants.EXECUTION_KILLING)) {

					if (testCaseStatus.equals(KeyConstants.EXECUTION_COMPLETED)) {
						final List<Execution> executionList = session.createCriteria(Execution.class)
							.add(Restrictions.eq("batch.batchId", batchId)).add(Restrictions.eq("testScriptName", testCaseName))
							.list();

						for (final Execution execution : executionList) {
							if (execution.getExeStatus().equals(KeyConstants.EXECUTION_COMPLETED_EXCEPTION)) {
								testCaseStatus = KeyConstants.EXECUTION_COMPLETED_EXCEPTION;
							}
						}
					}

					final List<String> killStatusList = new ArrayList<String>();
					killStatusList.add(KeyConstants.EXECUTION_KILLED);
					killStatusList.add(KeyConstants.EXECUTION_KILLING);

					final Timestamp endDate = DateUtility.getCurrentDBTimeStamp();

					if (testCaseStatus.equals(KeyConstants.EXECUTION_COMPLETED)
						|| testCaseStatus.equals(KeyConstants.EXECUTION_EXCEPTION)) {

						final String slqQuery = "UPDATE TestCaseDetails SET testCaseStatus=:testCaseStatusStr,endDtm=:endDtm WHERE testCaseName=:testCaseName and batch.batchId=:batchId and testCaseStatus NOT IN (:killStatusListParam)";
						final Query updateQuery = session.createQuery(slqQuery);
						updateQuery.setTimestamp("endDtm", endDate);
						updateQuery.setString("testCaseName", testCaseName);
						updateQuery.setString("testCaseStatusStr", testCaseStatus);
						updateQuery.setInteger("batchId", batchId);
						updateQuery.setParameterList("killStatusListParam", killStatusList);
						updateQuery.executeUpdate();

					} else if (testCaseStatus.equals(KeyConstants.EXECUTION_KILLED)
						|| testCaseStatus.equals(KeyConstants.EXECUTION_KILLING)) {

						final String slqQuery = "UPDATE TestCaseDetails SET testCaseStatus=:testCaseStatusStr,endDtm=:endDtm WHERE testCaseName=:testCaseName and batch.batchId=:batchId";
						final Query updateQuery = session.createQuery(slqQuery);
						updateQuery.setTimestamp("endDtm", endDate);
						updateQuery.setString("testCaseName", testCaseName);
						updateQuery.setString("testCaseStatusStr", testCaseStatus);
						updateQuery.setInteger("batchId", batchId);
						updateQuery.executeUpdate();
					}

				} else {
					final String slqQuery = "UPDATE TestCaseDetails SET testCaseStatus=:testCaseStatusStr WHERE testCaseName=:testCaseName and batch.batchId=:batchId";
					final Query updateQuery = session.createQuery(slqQuery);
					updateQuery.setString("testCaseName", testCaseName);
					updateQuery.setString("testCaseStatusStr", testCaseStatus);
					updateQuery.setInteger("batchId", batchId);
					updateQuery.executeUpdate();
				}
				return true;
			}
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
			return false;
		} finally {
			closeSession(session);
		}
		return true;
	}


	/**
	 * Update batch test case status.
	 *
	 * @param batchId
	 * @param status
	 * @return
	 */
	@Override
	public boolean updateTestCaseStatusForBatch(final int batchId, final String status) {
		final Session session = getSessionFactory().openSession();
		try {
			final String slqQuery = "UPDATE TestCaseDetails SET testCaseStatus=:testCaseStatusStr,endDtm=:endDtm WHERE batch.batchId=:batchId";
			final Query updateQuery = session.createQuery(slqQuery);
			updateQuery.setString("testCaseStatusStr", status);
			updateQuery.setTimestamp("endDtm", DateUtility.getCurrentDBTimeStamp());
			updateQuery.setInteger("batchId", batchId);
			updateQuery.executeUpdate();
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
			return false;
		} finally {
			closeSession(session);
		}
		return true;
	}

	@Override
	@SuppressWarnings("unchecked")
	public String updateTestCaseStatus(final String testCaseName, final int batchId) {
		final Session session = getSessionFactory().openSession();

		String testCaseStatus = "";
		try {

			final List<Execution> executionList = session.createCriteria(Execution.class)
				.add(Restrictions.eq("batch.batchId", batchId)).add(Restrictions.eq("testScriptName", testCaseName))
				.add(Restrictions.eq("refExeInd", false)).list();

			int completedTarget = 0;
			int completedWithError = 0;
			int failedTarget = 0;

			for (final Execution execution : executionList) {
				if (execution.getExeStatus().equals(KeyConstants.EXECUTION_KILLED)) {
					completedTarget++;
				}
				if (execution.getExeStatus().equals(KeyConstants.EXECUTION_COMPLETED)) {
					completedTarget++;
				}
				if (execution.getExeStatus().equals(KeyConstants.EXECUTION_COMPLETED_EXCEPTION)) {
					completedWithError++;
				}
				if (execution.getExeStatus().equals(KeyConstants.EXECUTION_EXCEPTION)) {
					failedTarget++;
				}
			}

			if (failedTarget == executionList.size()) {
				testCaseStatus = KeyConstants.EXECUTION_EXCEPTION;
			}

			else if (failedTarget > 0) {
				testCaseStatus = KeyConstants.EXECUTION_COMPLETED_EXCEPTION;
			}

			else if (completedWithError > 0) {
				testCaseStatus = KeyConstants.EXECUTION_COMPLETED_EXCEPTION;
			}

			else if (completedTarget == executionList.size()) {
				testCaseStatus = KeyConstants.EXECUTION_COMPLETED;
			}

			final String sqlQuery = "UPDATE TestCaseDetails SET testCaseStatus=:testCaseStatus, endDtm=:endDtm WHERE testCaseName=:testCaseName and batch.batchId=:batchId";
			final Query updateQuery = session.createQuery(sqlQuery);
			updateQuery.setString("testCaseStatus", testCaseStatus);
			updateQuery.setString("testCaseName", testCaseName);
			updateQuery.setInteger("batchId", batchId);
			updateQuery.setTimestamp("endDtm", DateUtility.getCurrentDBTimeStamp());
			updateQuery.executeUpdate();

		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
			return testCaseStatus;
		} finally {
			closeSession(session);
		}
		return testCaseStatus;
	}

	/**
	 * Close session.
	 *
	 * @param session
	 *            the session
	 */
	private void closeSession(final Session session) {
		if (session != null) {
			try {
				session.close();
			} catch (final Exception e) {
				logger.error("An exception occured while closing session. The exception is " + e.getMessage());
			}
		}
	}

	@Override
	public boolean updateTestInstanceIdAndTestConfigId(final long testCaseDetailsId, final long testInstanceId,
		final long testConfigurationId) {
		final Session session = getSessionFactory().openSession();
		try {
			final String slqQuery = "UPDATE TestCaseDetails SET testInstanceId=:testInstanceId,testConfigurationId=:testConfigurationId WHERE testCaseDetailsId=:testCaseDetailsId";
			final Query updateQuery = session.createQuery(slqQuery);
			updateQuery.setLong("testCaseDetailsId", testCaseDetailsId);
			updateQuery.setLong("testInstanceId", testInstanceId);
			updateQuery.setLong("testConfigurationId", testConfigurationId);
			updateQuery.executeUpdate();
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
			return false;
		} finally {
			closeSession(session);
		}
		return true;
	}
}
