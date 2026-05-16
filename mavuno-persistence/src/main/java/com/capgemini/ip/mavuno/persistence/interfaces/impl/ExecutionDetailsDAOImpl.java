package com.capgemini.ip.mavuno.persistence.interfaces.impl;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Hibernate;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.criterion.Restrictions;
import org.springframework.stereotype.Repository;

import com.capgemini.ip.mavuno.persistence.entity.Execution;
import com.capgemini.ip.mavuno.persistence.entity.ExecutionDetails;
import com.capgemini.ip.mavuno.persistence.interfaces.BaseHibernateDAOSupport;
import com.capgemini.ip.mavuno.persistence.interfaces.ExecutionDetailsDAO;


/**
 * The Class ExecutionDetailsDAOImpl.
 */
@Repository("executionDetailsDAO")
public class ExecutionDetailsDAOImpl extends BaseHibernateDAOSupport implements ExecutionDetailsDAO {

	/*
	 * (non-Javadoc)
	 *
	 * @see com.capgemini.ip.mavuno.persistence.interfaces.ExecutionDetailsDAO#
	 * insertExecutionDetails
	 * (com.capgemini.ip.mavuno.persistence.entity.ExecutionDetails)
	 */
	@Override
	public void insertExecutionDetails(final ExecutionDetails executionDetails) {
		getHibernateTemplate().save(executionDetails);
		getHibernateTemplate().flush();
	}

	/*
	 * (non-Javadoc)
	 *
	 * @see com.capgemini.ip.mavuno.persistence.interfaces.ExecutionDetailsDAO#
	 * getExecutionDetailsList(int)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public List<ExecutionDetails> getExecutionDetailsList(final int executionId) {
		final String str = "from ExecutionDetails where execution.executionId = ?";
		final List<Object> queryParam = new ArrayList<Object>();
		queryParam.add(executionId);
		final List<ExecutionDetails> executionDetailsList = (List<ExecutionDetails>) getHibernateTemplate().find(str, queryParam.toArray());
		if (executionDetailsList != null && executionDetailsList.size() > 0) {
			return executionDetailsList;
		} else {
			return null;
		}
	}

	/*
	 * (non-Javadoc)
	 *
	 * @see com.capgemini.ip.mavuno.persistence.interfaces.ExecutionDetailsDAO#
	 * isExecutionDetailsPresent(int, int)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public boolean isExecutionDetailsPresent(final int executionId, final int stepCount) {
		final String str = "from ExecutionDetails where execution.executionId = ? and stepCount = ?";
		final List<Object> queryParam = new ArrayList<Object>();
		queryParam.add(executionId);
		queryParam.add(stepCount);
		final List<ExecutionDetails> executionDetailsList = (List<ExecutionDetails>) getHibernateTemplate().find(str, queryParam.toArray());
		if (executionDetailsList != null && executionDetailsList.size() > 0) {
			return true;
		} else {
			return false;
		}
	}


	/*
	 * (non-Javadoc)
	 *
	 * @see com.capgemini.ip.mavuno.persistence.interfaces.ExecutionDetailsDAO#
	 * getLatestScreenShot(java.util.List)
	 */
	@Override
	@SuppressWarnings("unchecked")
	public List<ExecutionDetails> getLatestScreenShot(final List<String> executionScrnList) {
		final Session session = getSessionFactory().openSession();
		final List<ExecutionDetails> executionDetailsList = new ArrayList<ExecutionDetails>();
		try {
			for (final String executionIdStr : executionScrnList) {

				final int executionId = Integer.parseInt(executionIdStr);
				final List<ExecutionDetails> executionList = session.createCriteria(ExecutionDetails.class)
					.add(Restrictions.eq("execution.executionId", executionId)).list();

				if (executionList.size() >= 1) {

					final int listCount = executionList.size() - 1;
					final ExecutionDetails executionDetails = executionList.get(listCount);
					Hibernate.initialize(executionDetails.getExecution());
					executionDetailsList.add(executionDetails);

				} else {
					final ExecutionDetails executionDetails = new ExecutionDetails();
					final Execution execution = new Execution();
					execution.setExecutionId(executionId);
					executionDetails.setExecution(execution);
					executionDetailsList.add(executionDetails);
				}
			}
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		} finally {
			closeSession(session);
		}
		return executionDetailsList;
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

	/*
	 * (non-Javadoc)
	 *
	 * @see com.capgemini.ip.mavuno.persistence.interfaces.ExecutionDetailsDAO#
	 * getExecutedStepList(int)
	 */
	@Override
	@SuppressWarnings("unchecked")
	public List<ExecutionDetails> getExecutedStepList(final int executionId) {
		final Session session = getSessionFactory().openSession();
		List<ExecutionDetails> exeDetList = new ArrayList<ExecutionDetails>();

		try {
			exeDetList = session.createCriteria(ExecutionDetails.class).add(Restrictions.eq("execution.executionId", executionId))
				.list();
			return exeDetList;
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		} finally {
			closeSession(session);
		}
		return exeDetList;
	}

	/*
	 * (non-Javadoc)
	 *
	 * @see com.capgemini.ip.mavuno.persistence.interfaces.ExecutionDetailsDAO#
	 * updateTransitionPercentage(int, int, int, int, int)
	 */
	@Override
	public boolean updateTransitionPercentage(final int executionId, final int stepCount, final int transitionDifferencePercentage,
		final int xrayDifferencePercentage, final int domDifferences) {
		final Session session = getSessionFactory().openSession();
		try {
			final String sql = "UPDATE ExecutionDetails SET transitionDifferencePercentage=:transitionDifferencePercentage, xrayDifferencePercentage=:xrayDifferencePercentage, domDifferences=:domDifferences WHERE execution.executionId=:executionId AND stepCount=:stepCount";
			final Query updateQuery = session.createQuery(sql);
			updateQuery.setInteger("transitionDifferencePercentage", transitionDifferencePercentage);
			updateQuery.setInteger("xrayDifferencePercentage", xrayDifferencePercentage);
			updateQuery.setInteger("domDifferences", domDifferences);
			updateQuery.setInteger("executionId", executionId);
			updateQuery.setInteger("stepCount", stepCount);
			updateQuery.executeUpdate();
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		} finally {
			closeSession(session);
		}
		return true;
	}

	/*
	 * (non-Javadoc)
	 *
	 * @see com.capgemini.ip.mavuno.persistence.interfaces.ExecutionDetailsDAO#
	 * getExecutionDetail(int, int)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public ExecutionDetails getExecutionDetail(final int executionId, final int stepCount) {
		final String str = "from ExecutionDetails where execution.executionId = ? and stepCount = ?";
		final List<Object> queryParam = new ArrayList<Object>();
		queryParam.add(executionId);
		queryParam.add(stepCount);
		final List<ExecutionDetails> executionDetailsList = (List<ExecutionDetails>) getHibernateTemplate().find(str, queryParam.toArray());
		if (executionDetailsList != null && executionDetailsList.size() > 0) {
			return executionDetailsList.get(0);
		} else {
			return null;
		}
	}

	@Override
	public ExecutionDetails getExecutionDetail(final int executionDetailsId) {
		final Session session = getSessionFactory().openSession();
		ExecutionDetails executionDetails = new ExecutionDetails();
		try {
			executionDetails = (ExecutionDetails) session.createCriteria(ExecutionDetails.class)
				.add(Restrictions.eq("executionDetailsId", executionDetailsId)).uniqueResult();
			System.out.println(executionDetails.getExecution());
			Hibernate.initialize(executionDetails.getExecution());
			return executionDetails;
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		} finally {
			closeSession(session);
		}
		return executionDetails;
	}

	@Override
	public ExecutionDetails getExecutionDetailByExecutionIdAndStepNo(final int executionId, final int stepCount) {
		final Session session = getSessionFactory().openSession();
		ExecutionDetails executionDetails = new ExecutionDetails();
		try {
			executionDetails = (ExecutionDetails) session.createCriteria(ExecutionDetails.class)
				.add(Restrictions.eq("execution.executionId", executionId)).add(Restrictions.eq("stepCount", stepCount))
				.uniqueResult();
			Hibernate.initialize(executionDetails.getExecution());
			return executionDetails;
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		} finally {
			closeSession(session);
		}
		return executionDetails;
	}

	@Override
	public boolean updateRunStepId(final int executionDetailsId, final String runStepId) {
		final Session session = getSessionFactory().openSession();
		try {
			final String sql = "UPDATE ExecutionDetails SET runStepId=:runStepId WHERE executionDetailsId=:executionDetailsId";
			final Query updateQuery = session.createQuery(sql);
			updateQuery.setLong("runStepId", new Long(runStepId));
			updateQuery.setInteger("executionDetailsId", executionDetailsId);
			updateQuery.executeUpdate();
			return true;
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		} finally {
			closeSession(session);
		}
		return false;
	}

	@Override
	public boolean updateDefectId(final int executionDetailsId, final String defectId) {
		final Session session = getSessionFactory().openSession();
		try {
			final String sql = "UPDATE ExecutionDetails SET defectId=:defectId WHERE executionDetailsId=:executionDetailsId";
			final Query updateQuery = session.createQuery(sql);
			updateQuery.setLong("defectId", new Long(defectId));
			updateQuery.setInteger("executionDetailsId", executionDetailsId);
			updateQuery.executeUpdate();
			return true;
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		} finally {
			closeSession(session);
		}
		return false;
	}
}
