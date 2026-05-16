package com.capgemini.ip.mavuno.persistence.interfaces.impl;

import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Criteria;
import org.hibernate.Hibernate;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.criterion.Criterion;
import org.hibernate.criterion.MatchMode;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.transform.Transformers;
import org.springframework.stereotype.Repository;

import com.capgemini.ip.mavuno.persistence.entity.Batch;
import com.capgemini.ip.mavuno.persistence.entity.Execution;
import com.capgemini.ip.mavuno.persistence.entity.ExecutionDetails;
import com.capgemini.ip.mavuno.persistence.entity.StepDOM;
import com.capgemini.ip.mavuno.persistence.entity.TestCaseDetails;
import com.capgemini.ip.mavuno.persistence.entity.User;
import com.capgemini.ip.mavuno.persistence.interfaces.BaseHibernateDAOSupport;
import com.capgemini.ip.mavuno.persistence.interfaces.BatchDAO;
import com.capgemini.ip.mavuno.service.bean.TestCaseDTO;
import com.capgemini.ip.mavuno.service.bean.executor.PageResultBean;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.utilities.DateUtility;


/**
 * The Class BatchDAOImpl.
 */
@Repository("batchDao")
public class BatchDAOImpl extends BaseHibernateDAOSupport implements BatchDAO {

	/** The Constant logger. */
	private static final Logger logger = Logger.getLogger(BatchDAOImpl.class);

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.capgemini.ip.mavuno.persistence.interfaces.BatchDAO#
	 * insertBatchTestScriptDetails
	 * (com.capgemini.ip.mavuno.persistence.entity.Batch)
	 */
	@Override
	public boolean insertBatchTestScriptDetails(final Batch userBatchDetail) {
		try {
			getHibernateTemplate().save(userBatchDetail);
			getHibernateTemplate().flush();
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		}
		return true;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.capgemini.ip.mavuno.persistence.interfaces.BatchDAO#
	 * updateTestScriptStatus
	 * (com.capgemini.ip.mavuno.persistence.entity.Execution)
	 */
	@Override
	public boolean updateTestScriptStatus(final Execution testScriptDetail) {
		final Session session = getSessionFactory().openSession();
		try {

			String slqQuery = "UPDATE Execution SET exeStatus=:exeStatus ";
			if (KeyConstants.EXECUTION_RUNNING.equals(testScriptDetail.getExeStatus())) {
				slqQuery += ", startDtm=:startDtm ";
			}
			if (KeyConstants.EXECUTION_COMPLETED.equals(testScriptDetail.getExeStatus())
				|| KeyConstants.EXECUTION_COMPLETED_EXCEPTION.equals(testScriptDetail.getExeStatus())
				|| KeyConstants.EXECUTION_EXCEPTION.equals(testScriptDetail.getExeStatus())) {
				slqQuery += ", endDtm=:endDtm ";
			}

			final List<String> killStatusList = new ArrayList<String>();
			killStatusList.add(KeyConstants.EXECUTION_KILLED);
			killStatusList.add(KeyConstants.EXECUTION_KILLING);

			slqQuery += "WHERE executionId =:executionId AND exeStatus NOT IN (:killStatusListParam)";

			final Query updateQuery = session.createQuery(slqQuery);

			updateQuery.setString("exeStatus", testScriptDetail.getExeStatus());
			updateQuery.setInteger("executionId", testScriptDetail.getExecutionId());
			updateQuery.setParameterList("killStatusListParam", killStatusList);

			if (KeyConstants.EXECUTION_RUNNING.equals(testScriptDetail.getExeStatus())) {
				updateQuery.setTimestamp("startDtm", DateUtility.getCurrentDBTimeStamp());
			}

			if (KeyConstants.EXECUTION_COMPLETED.equals(testScriptDetail.getExeStatus())
				|| KeyConstants.EXECUTION_COMPLETED_EXCEPTION.equals(testScriptDetail.getExeStatus())
				|| KeyConstants.EXECUTION_EXCEPTION.equals(testScriptDetail.getExeStatus())) {
				updateQuery.setTimestamp("endDtm", DateUtility.getCurrentDBTimeStamp());
			}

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
	 * @see com.capgemini.ip.mavuno.persistence.interfaces.BatchDAO#
	 * updateStatusForTargetTestScript
	 * (com.capgemini.ip.mavuno.persistence.entity.Execution)
	 */
	@Override
	public boolean updateStatusForTargetTestScript(final Execution testScriptDetail) {
		final Session session = getSessionFactory().openSession();
		try {

			final List<String> killStatusList = new ArrayList<String>();
			killStatusList.add(KeyConstants.EXECUTION_KILLED);

			String sql = "UPDATE Execution SET exeStatus=:exeStatus WHERE batch.batchId=:batchId AND refExeInd=:refExeInd AND testScriptName=:testScriptName AND exeStatus NOT IN (:killStatusList)";
			Query updateQuery = session.createQuery(sql);
			updateQuery.setString("exeStatus", testScriptDetail.getExeStatus());
			updateQuery.setInteger("batchId", testScriptDetail.getBatchTestDetail().getBatchId());
			updateQuery.setBoolean("refExeInd", false);
			updateQuery.setString("testScriptName", testScriptDetail.getTestScriptName());
			updateQuery.setParameterList("killStatusList", killStatusList);
			updateQuery.executeUpdate();

			if (testScriptDetail.getExeStatus().equals(KeyConstants.EXECUTION_INITIALIZED)) {
				sql = "UPDATE Execution SET startDtm=:startDtm WHERE batch.batchId=:batchId AND refExeInd=:refExeInd AND testScriptName=:testScriptName";
				updateQuery = session.createQuery(sql);
				updateQuery.setTimestamp("startDtm", DateUtility.getCurrentDBTimeStamp());
				updateQuery.setInteger("batchId", testScriptDetail.getBatchTestDetail().getBatchId());
				updateQuery.setBoolean("refExeInd", true);
				updateQuery.setString("testScriptName", testScriptDetail.getTestScriptName());
				updateQuery.executeUpdate();
			}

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
	 * @see com.capgemini.ip.mavuno.persistence.interfaces.BatchDAO#
	 * updateBatchTestDetailStatus(int, java.lang.String, boolean)
	 */
	@Override
	public String updateBatchTestDetailStatus(final int batchId, String exeStatus, final boolean isReferenceFailed) {
		final Session session = getSessionFactory().openSession();
		try {

			exeStatus = KeyConstants.EXECUTION_EXCEPTION;
			if (isReferenceFailed) {
				final String sql = "UPDATE Execution SET exeStatus=:exeStatus WHERE batch.batchId=:batchId AND refExeInd=:refExeInd AND exeStatus =:notStartedExeStatus";
				final Query updateQuery = session.createQuery(sql);
				updateQuery.setString("exeStatus", exeStatus);
				updateQuery.setInteger("batchId", batchId);
				updateQuery.setBoolean("refExeInd", false);
				updateQuery.setString("notStartedExeStatus", KeyConstants.EXECUTION_INITIALIZED);
				updateQuery.executeUpdate();
			} else {

				long completedRecords = (Long) session.createCriteria(Execution.class)
					.add(Restrictions.eq("exeStatus", KeyConstants.EXECUTION_COMPLETED)).setProjection(Projections.rowCount())
					.add(Restrictions.eq("batch.batchId", batchId)).add(Restrictions.eq("refExeInd", false)).uniqueResult();

				final long failedRecords = (Long) session.createCriteria(Execution.class)
					.add(Restrictions.eq("exeStatus", KeyConstants.EXECUTION_EXCEPTION)).setProjection(Projections.rowCount())
					.add(Restrictions.eq("batch.batchId", batchId)).add(Restrictions.eq("refExeInd", false)).uniqueResult();

				final long completedWithError = (Long) session.createCriteria(Execution.class)
					.add(Restrictions.eq("exeStatus", KeyConstants.EXECUTION_COMPLETED_EXCEPTION))
					.setProjection(Projections.rowCount()).add(Restrictions.eq("batch.batchId", batchId))
					.add(Restrictions.eq("refExeInd", false)).uniqueResult();

				final long killedRecords = (Long) session.createCriteria(Execution.class)
					.add(Restrictions.eq("exeStatus", KeyConstants.EXECUTION_KILLED)).setProjection(Projections.rowCount())
					.add(Restrictions.eq("batch.batchId", batchId)).add(Restrictions.eq("refExeInd", false)).uniqueResult();

				completedRecords = completedRecords + killedRecords;

				if (completedWithError > 0 || completedRecords > 0 && failedRecords > 0) {
					exeStatus = KeyConstants.EXECUTION_COMPLETED_EXCEPTION;
				} else if (failedRecords == 0 && completedWithError == 0) {
					exeStatus = KeyConstants.EXECUTION_COMPLETED;
				} else if (completedWithError == 0 && completedRecords == 0) {
					exeStatus = KeyConstants.EXECUTION_EXCEPTION;
				}
			}

			final List<String> killStatusList = new ArrayList<String>();
			killStatusList.add(KeyConstants.EXECUTION_KILLED);

			final Batch batch = new Batch();
			batch.setBatchId(batchId);

			final String sql = "UPDATE Batch SET batchStatus=:exeStatus, endDtm=:endDtm WHERE batchId=:batchId AND batchStatus NOT IN (:killStatusListParam)";
			final Query updateQuery = session.createQuery(sql);
			updateQuery.setString("exeStatus", exeStatus);
			updateQuery.setTimestamp("endDtm", DateUtility.getCurrentDBTimeStamp());
			updateQuery.setInteger("batchId", batchId);
			updateQuery.setParameterList("killStatusListParam", killStatusList);
			updateQuery.executeUpdate();

		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		} finally {
			closeSession(session);
		}
		return exeStatus;
	}


	/*
	 * (non-Javadoc)
	 * 
	 * @see com.capgemini.ip.mavuno.persistence.interfaces.BatchDAO#
	 * getBatchTestScriptList(java.lang.String, java.lang.String, int)
	 */
	@Override
	@SuppressWarnings("unchecked")
	public PageResultBean getBatchTestScriptList(final String batchStatus, final String userName, final int currentPageNumber) {
		final Session session = getSessionFactory().openSession();
		final PageResultBean pageResultBean = new PageResultBean();

		final boolean batchActive = true;

		try {

			final List<String> batchStatusList = new ArrayList<String>();
			batchStatusList.add(batchStatus);
			if (KeyConstants.EXECUTION_COMPLETED.equals(batchStatus)) {
				batchStatusList.add(KeyConstants.EXECUTION_COMPLETED_EXCEPTION);
				batchStatusList.add(KeyConstants.EXECUTION_EXCEPTION);
				batchStatusList.add(KeyConstants.EXECUTION_KILLED);
			} else {
				batchStatusList.add("KILLING");
			}

			final long totalRecords = (Long) session.createCriteria(Batch.class)
				.add(batchStatus == null ? Restrictions.isNotNull("batchStatus") : Restrictions.in("batchStatus", batchStatusList))
				.add(Restrictions.eq("batchActive", batchActive))
				.add(userName == null ? Restrictions.isNotNull("userName") : Restrictions.eq("userName", userName))
				.setProjection(Projections.rowCount()).uniqueResult();

			final List<Batch> batchTestScriptList = session.createCriteria(Batch.class)
				.setFirstResult(currentPageNumber * KeyConstants.MAX_RECORDS_ON_PAGE)
				.setMaxResults(KeyConstants.MAX_RECORDS_ON_PAGE)
				.add(batchStatus == null ? Restrictions.isNotNull("batchStatus") : Restrictions.in("batchStatus", batchStatusList))
				.add(Restrictions.eq("batchActive", batchActive))
				.add(userName == null ? Restrictions.isNotNull("userName") : Restrictions.eq("userName", userName))
				.addOrder(Order.desc("startDtm")).list();

			if (totalRecords > KeyConstants.MAX_RECORDS_ON_PAGE) {
				pageResultBean.setTotal((int) Math.ceil((float) totalRecords / KeyConstants.MAX_RECORDS_ON_PAGE));
				pageResultBean.setPage(currentPageNumber + 1);
			} else {
				pageResultBean.setPage(1);
				pageResultBean.setTotal(1);
			}
			pageResultBean.setRows(batchTestScriptList);
			pageResultBean.setRecords(totalRecords);

		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		} finally {
			closeSession(session);
		}
		return pageResultBean;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.capgemini.ip.mavuno.persistence.interfaces.BatchDAO#getTestScriptList
	 * (int, int, boolean)
	 */
	@Override
	@SuppressWarnings("unchecked")
	public PageResultBean getTestScriptList(final int batchTestScriptId, final int currentPageNumber, final boolean isReference) {
		final Session session = getSessionFactory().openSession();
		List<Execution> testScriptList = null;
		final PageResultBean pageResultBean = new PageResultBean();
		try {

			final long totalRecords = (Long) session.createCriteria(Execution.class)
				.add(Restrictions.eq("batch.batchId", batchTestScriptId)).add(Restrictions.eq("refExeInd", isReference))
				.setProjection(Projections.rowCount()).uniqueResult();

			testScriptList = session.createCriteria(Execution.class).add(Restrictions.eq("batch.batchId", batchTestScriptId))
				.addOrder(Order.asc("startDtm")).add(Restrictions.eq("refExeInd", isReference))
				.setFirstResult(currentPageNumber * KeyConstants.MAX_RECORDS_ON_PAGE)
				.setMaxResults(KeyConstants.MAX_RECORDS_ON_PAGE).list();

			if (totalRecords > KeyConstants.MAX_RECORDS_ON_PAGE) {
				pageResultBean.setTotal((int) Math.ceil((float) totalRecords / KeyConstants.MAX_RECORDS_ON_PAGE));
				pageResultBean.setPage(currentPageNumber + 1);
			} else {
				pageResultBean.setPage(1);
				pageResultBean.setTotal(1);
			}
			pageResultBean.setRows(testScriptList);
			pageResultBean.setRecords(totalRecords);

		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		} finally {
			closeSession(session);
		}
		return pageResultBean;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.capgemini.ip.mavuno.persistence.interfaces.BatchDAO#getTestScriptList
	 * (int, int, java.lang.String)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public PageResultBean getTestScriptList(final int batchId, final int currentPageNumber, String testScriptName) {
		final Session session = getSessionFactory().openSession();
		List<Execution> testScriptList = null;
		final PageResultBean pageResultBean = new PageResultBean();

		try {

			if (testScriptName == null) {
				testScriptName = "";
			}

			final long totalRecords = (Long) session.createCriteria(Execution.class).add(Restrictions.eq("batch.batchId", batchId))
				.add(Restrictions.eq("refExeInd", false)).setProjection(Projections.rowCount()).uniqueResult();

			testScriptList = session.createCriteria(Execution.class).add(Restrictions.eq("batch.batchId", batchId))
				.addOrder(Order.asc("startDtm")).setFirstResult(currentPageNumber * KeyConstants.MAX_RECORDS_ON_PAGE)
				.setMaxResults(KeyConstants.MAX_RECORDS_ON_PAGE).add(Restrictions.eq("testScriptName", testScriptName))
				.add(Restrictions.eq("refExeInd", false)).list();

			if (totalRecords > KeyConstants.MAX_RECORDS_ON_PAGE) {
				pageResultBean.setTotal((int) Math.ceil((float) totalRecords / KeyConstants.MAX_RECORDS_ON_PAGE));
				pageResultBean.setPage(currentPageNumber + 1);
			} else {
				pageResultBean.setPage(1);
				pageResultBean.setTotal(1);
			}
			pageResultBean.setRows(testScriptList);
			pageResultBean.setRecords(totalRecords);

		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		} finally {
			closeSession(session);
		}
		return pageResultBean;
	}


	/*
	 * (non-Javadoc)
	 * 
	 * @see com.capgemini.ip.mavuno.persistence.interfaces.BatchDAO#saveDom(com.
	 * capgemini.ip.mavuno.persistence.entity.StepDOM)
	 */
	@Override
	public Boolean saveDom(final StepDOM stepDom) {
		try {

			// this.logger.error(stepDom.getId());
			getHibernateTemplate().save(stepDom);
			getHibernateTemplate().flush();
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		}
		return true;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.capgemini.ip.mavuno.persistence.interfaces.BatchDAO#deleteDom(java
	 * .lang.String)
	 */
	@Override
	public boolean deleteDom(final String key) {
		final Session session = getSessionFactory().openSession();
		try {
			final String sql = "DELETE StepDOM WHERE id=:key ";

			final Query deleteQuery = session.createQuery(sql);
			deleteQuery.setString("key", key);
			deleteQuery.executeUpdate();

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
	 * @see com.capgemini.ip.mavuno.persistence.interfaces.BatchDAO#getDom(java.
	 * lang.String)
	 */
	@Override
	public StepDOM getDom(final String key) {
		final Session session = getSessionFactory().openSession();
		StepDOM dom = null;
		try {
			dom = (StepDOM) session.createCriteria(StepDOM.class).add(Restrictions.eq("id", key)).uniqueResult();

		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		} finally {
			closeSession(session);
		}
		return dom;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.capgemini.ip.mavuno.dao.IBatchDAO#getTestScriptList(int)
	 */
	@Override
	public Batch getBatchTestScriptDetail(final int batchId) {
		final Session session = getSessionFactory().openSession();
		Batch batch = null;
		try {


			batch = (Batch) session.createCriteria(Batch.class).add(Restrictions.eq("batchId", batchId))
				.addOrder(Order.desc("startDtm")).uniqueResult();
			Hibernate.initialize(batch.getBatchTest());

		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		} finally {
			closeSession(session);
		}
		return batch;
	}


	/*
	 * (non-Javadoc)
	 * 
	 * @see com.capgemini.ip.mavuno.dao.IBatchDAO#getTestScriptList(int)
	 */
	@Override
	public Batch getBatchTestScriptDetail(final String batchName) {
		final Session session = getSessionFactory().openSession();
		Batch batch = null;
		try {
			batch = (Batch) session.createCriteria(Batch.class).add(Restrictions.eq("batchName", batchName))
				.addOrder(Order.desc("startDtm")).uniqueResult();
			Hibernate.initialize(batch.getBatchTest());

		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		} finally {
			closeSession(session);
		}
		return batch;
	}


	/*
	 * (non-Javadoc)
	 * 
	 * @see com.capgemini.ip.mavuno.persistence.interfaces.BatchDAO#
	 * getBatchTestScriptDetail(int, boolean, java.lang.String)
	 */
	@Override
	@SuppressWarnings("unchecked")
	public Execution getBatchTestScriptDetail(final int batchId, final boolean refExeInd, final String testCaseName) {
		final Session session = getSessionFactory().openSession();
		try {


			final Batch batch = new Batch();
			batch.setBatchId(batchId);

			final List<Execution> executionList = session.createCriteria(Execution.class).add(Restrictions.eq("batch", batch))
				.add(Restrictions.eq("testScriptName", testCaseName)).list();

			if (executionList.size() > 0) {
				for (final Execution execution : executionList) {
					if (execution.isRefExeInd()) {
						return execution;
					}
				}
			}

		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		} finally {
			closeSession(session);
		}
		return null;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.capgemini.ip.mavuno.persistence.interfaces.BatchDAO#
	 * getBatchTestScriptDetail(int, boolean, java.lang.String,
	 * java.lang.String)
	 */
	@Override
	@SuppressWarnings("unchecked")
	public Execution getBatchTestScriptDetail(final int batchId, final boolean refExeInd, final String testCaseName,
		final String excelSheetName) {
		final Session session = getSessionFactory().openSession();
		try {


			final Batch batch = new Batch();
			batch.setBatchId(batchId);

			final List<Execution> executionList = session.createCriteria(Execution.class).add(Restrictions.eq("batch", batch))
				.add(Restrictions.eq("testScriptName", testCaseName)).list();

			if (executionList.size() > 0) {
				for (final Execution execution : executionList) {
					if (execution.isRefExeInd() && execution.getExcelSheetName().trim().equals(excelSheetName)) {
						return execution;
					}
				}
			}

		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		} finally {
			closeSession(session);
		}
		return null;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.capgemini.ip.mavuno.dao.IBatchDAO#getTestScriptList(int)
	 */
	@Override
	@SuppressWarnings("unchecked")
	public List<Execution> getTestScriptList(final int batchId) {
		final Session session = getSessionFactory().openSession();
		List<Execution> testScriptList = null;
		try {
			testScriptList = session.createCriteria(Execution.class).add(Restrictions.eq("batch.batchId", batchId))
				.addOrder(Order.asc("startDtm")).list();

		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		} finally {
			closeSession(session);
		}
		return testScriptList;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.capgemini.ip.mavuno.persistance.service.BatchDAO#getBatchTestScriptList
	 * (java.lang.String, int, java.lang.String)
	 */
	@Override
	@SuppressWarnings("unchecked")
	public PageResultBean getBatchTestScriptList(final String batchStatus, final int currentPageNumber,
		final List<String> userNameList) {
		final Session session = getSessionFactory().openSession();
		final PageResultBean pageResultBean = new PageResultBean();

		final boolean batchActive = true;

		try {

			// if role == user then show user specific records
			// else if role is 'admin' then show subroganisation spcific.

			final List<String> batchStatusList = new ArrayList<String>();
			batchStatusList.add(batchStatus);
			if (KeyConstants.EXECUTION_COMPLETED.equals(batchStatus)) {
				batchStatusList.add(KeyConstants.EXECUTION_COMPLETED_EXCEPTION);
				batchStatusList.add(KeyConstants.EXECUTION_EXCEPTION);
			}

			final long totalRecords = (Long) session.createCriteria(Batch.class)
				.add(batchStatus == null ? Restrictions.isNotNull("batchStatus") : Restrictions.in("batchStatus", batchStatusList))
				.add(Restrictions.eq("batchActive", batchActive)).add(Restrictions.in("userName", userNameList))
				.setProjection(Projections.rowCount()).uniqueResult();

			final List<Batch> batchTestScriptList = session.createCriteria(Batch.class)
				.setFirstResult(currentPageNumber * KeyConstants.MAX_RECORDS_ON_PAGE)
				.setMaxResults(KeyConstants.MAX_RECORDS_ON_PAGE)
				.add(batchStatus == null ? Restrictions.isNotNull("batchStatus") : Restrictions.in("batchStatus", batchStatusList))
				.add(Restrictions.eq("batchActive", batchActive)).add(Restrictions.in("userName", userNameList))
				.addOrder(Order.desc("startDtm")).list();

			if (totalRecords > KeyConstants.MAX_RECORDS_ON_PAGE) {
				pageResultBean.setTotal((int) Math.ceil((float) totalRecords / KeyConstants.MAX_RECORDS_ON_PAGE));
				pageResultBean.setPage(currentPageNumber + 1);
			} else {
				pageResultBean.setPage(1);
				pageResultBean.setTotal(1);
			}
			pageResultBean.setRows(batchTestScriptList);
			pageResultBean.setRecords(totalRecords);

		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		} finally {
			closeSession(session);
		}

		return pageResultBean;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.capgemini.ip.mavuno.persistence.interfaces.BatchDAO#deleteBatchEntry
	 * (java.util.List)
	 */
	@Override
	@SuppressWarnings("unchecked")
	public boolean deleteBatchEntry(final List<String> batchNumberList) {
		boolean deletedSuccessfully = false;
		final Session session = getSessionFactory().openSession();

		try {

			List<Execution> excutionList;
			final List<Batch> batchList = session.createCriteria(Batch.class).add(Restrictions.in("batchName", batchNumberList))
				.list();

			if (batchList != null && !batchList.isEmpty()) {
				excutionList = session.createCriteria(Execution.class).add(Restrictions.in("batch", batchList)).list();

				session.beginTransaction();
				if (excutionList != null && !excutionList.isEmpty()) {
					for (final Iterator<Execution> iterator = excutionList.iterator(); iterator.hasNext();) {
						final Execution execution = iterator.next();
						session.delete(execution);
						deletedSuccessfully = true;
					}
				}

				for (final Iterator<Batch> iterator = batchList.iterator(); iterator.hasNext();) {
					final Batch batch = iterator.next();
					session.delete(batch);
					deletedSuccessfully = true;
				}

			}
			if (deletedSuccessfully) {
				session.getTransaction().commit();
			}

			deletedSuccessfully = true;
		} catch (final Exception e) {
			deletedSuccessfully = false;
			logger.error(e.getMessage(), e);
		} finally {
			closeSession(session);
		}
		return deletedSuccessfully;
	}


	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.capgemini.ip.mavuno.persistence.interfaces.BatchDAO#softDeleteBatchEntry
	 * (java.lang.String[])
	 */
	@Override
	public boolean softDeleteBatchEntry(final String[] batchNameList) {

		boolean deletedSuccessfully = false;
		final Session session = getSessionFactory().openSession();

		try {

			for (int count = 0; count < batchNameList.length; count++) {
				final String slqQuery = "UPDATE Batch SET batchActive=:batchActiveStatus WHERE batchName=:batchNameStr";

				final Query updateQuery = session.createQuery(slqQuery);
				updateQuery.setBoolean("batchActiveStatus", false);
				updateQuery.setString("batchNameStr", batchNameList[count]);
				updateQuery.executeUpdate();
			}

			deletedSuccessfully = true;

		} catch (final Exception e) {
			deletedSuccessfully = false;
			logger.error(e.getMessage(), e);
		} finally {
			closeSession(session);
		}
		return deletedSuccessfully;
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
	 * @see
	 * com.capgemini.ip.mavuno.persistence.interfaces.BatchDAO#getTargetTestScript
	 * (int, int, java.lang.String)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public List<Execution> getTargetTestScript(final int batchId, final int currentPageNumber, String testScriptName) {
		final Session session = getSessionFactory().openSession();
		List<Execution> testScriptList = null;
		try {
			if (testScriptName == null) {
				testScriptName = "";
			}
			testScriptList = session.createCriteria(Execution.class).add(Restrictions.eq("batch.batchId", batchId))
				.addOrder(Order.asc("startDtm")).setFirstResult(currentPageNumber * KeyConstants.MAX_RECORDS_ON_PAGE)
				.setMaxResults(KeyConstants.MAX_RECORDS_ON_PAGE).add(Restrictions.eq("testScriptName", testScriptName))
				.add(Restrictions.eq("refExeInd", false)).list();
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		} finally {
			closeSession(session);
		}
		return testScriptList;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.capgemini.ip.mavuno.persistence.interfaces.BatchDAO#getExecution
	 * (int)
	 */
	@Override
	public Execution getExecution(final int executionId) {
		final Session session = getSessionFactory().openSession();
		Execution execution;
		try {
			execution = (Execution) session.createCriteria(Execution.class).add(Restrictions.eq("executionId", executionId))
				.uniqueResult();
			Hibernate.initialize(execution.getBatchTestDetail());
			return execution;

		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		} finally {
			closeSession(session);
		}
		return null;
	}

	/*
	 * 
	 * This method updates the status of a batch in database for KILLED status.
	 * 
	 * 
	 * @see
	 * com.capgemini.ip.mavuno.persistence.interfaces.BatchDAO#updateBatchStatus
	 * (int, java.lang.String)
	 */
	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.capgemini.ip.mavuno.persistence.interfaces.BatchDAO#updateBatchStatus
	 * (int, java.lang.String)
	 */
	@Override
	public boolean updateBatchStatus(final int batchId, final String status) {
		final Session session = getSessionFactory().openSession();

		try {

			final Batch batch = new Batch();
			batch.setBatchId(batchId);

			final String sql = "UPDATE Batch SET batchStatus=:batchStatus, endDtm=:endDtm WHERE batchId=:batchId";
			final Query updateQuery = session.createQuery(sql);
			updateQuery.setString("batchStatus", status);
			updateQuery.setTimestamp("endDtm", DateUtility.getCurrentDBTimeStamp());
			updateQuery.setInteger("batchId", batchId);
			updateQuery.executeUpdate();

			final String sqlQuerySecond = "UPDATE Execution SET exeStatus=:exeStatus, endDtm=:endDtm WHERE batch.batchId=:batchId";
			final Query updateQuerySecond = session.createQuery(sqlQuerySecond);
			updateQuerySecond.setString("exeStatus", status);
			updateQuerySecond.setTimestamp("endDtm", DateUtility.getCurrentDBTimeStamp());
			updateQuerySecond.setInteger("batchId", batchId);
			updateQuerySecond.executeUpdate();

		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
			return false;
		} finally {
			closeSession(session);
		}
		return true;
	}

	/*
	 * This method updates the status of Execution in database for KILLED
	 * status.
	 * 
	 * @see com.capgemini.ip.mavuno.persistence.interfaces.BatchDAO#
	 * updateExecutionStatus(int, java.lang.String)
	 */
	/*
	 * (non-Javadoc)
	 * 
	 * @see com.capgemini.ip.mavuno.persistence.interfaces.BatchDAO#
	 * updateExecutionStatus(int, java.lang.String)
	 */
	@Override
	public boolean updateExecutionStatus(final int executionId, final String status) {
		final Session session = getSessionFactory().openSession();

		try {

			final String sql = "UPDATE Execution SET exeStatus=:exeStatus,endDtm=:endDtm WHERE executionId=:executionId";

			final Query updateQuery = session.createQuery(sql);
			updateQuery.setString("exeStatus", status);
			updateQuery.setTimestamp("endDtm", DateUtility.getCurrentDBTimeStamp());
			updateQuery.setInteger("executionId", executionId);
			updateQuery.executeUpdate();

		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
			return false;
		} finally {
			closeSession(session);
		}
		return true;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.capgemini.ip.mavuno.persistence.interfaces.BatchDAO#getExecutionList
	 * (int)
	 */
	@Override
	@SuppressWarnings("unchecked")
	public List<Execution> getExecutionList(final int batchId) {
		final Session session = getSessionFactory().openSession();

		final List<String> statusList = new ArrayList<String>();
		statusList.add(KeyConstants.EXECUTION_COMPLETED);
		statusList.add(KeyConstants.EXECUTION_COMPLETED_EXCEPTION);
		statusList.add(KeyConstants.EXECUTION_EXCEPTION);

		final Batch batch = new Batch();
		batch.setBatchId(batchId);

		try {

			final Criteria criteria = session.createCriteria(Execution.class);
			final Criterion criterionOne = Restrictions.eq("batch", batch);
			final Criterion criterionTwo = Restrictions.not(Restrictions.in("exeStatus", statusList));

			criteria.add(criterionOne);
			criteria.add(criterionTwo);

			final List<Execution> executionList = criteria.list();

			return executionList;

		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		} finally {
			closeSession(session);
		}
		return null;
	}


	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.capgemini.ip.mavuno.persistence.interfaces.BatchDAO#getExecutionList
	 * (int, java.lang.String)
	 */
	@Override
	@SuppressWarnings("unchecked")
	public List<Execution> getExecutionList(final int batchIdNo, final String testCaseName) {
		final Session session = getSessionFactory().openSession();
		final List<String> statusList = new ArrayList<String>();
		statusList.add(KeyConstants.EXECUTION_COMPLETED);
		statusList.add(KeyConstants.EXECUTION_COMPLETED_EXCEPTION);
		statusList.add(KeyConstants.EXECUTION_EXCEPTION);

		try {

			final List<Execution> executionList = session.createCriteria(Execution.class)
				.add(Restrictions.eq("batch.batchId", batchIdNo)).add(Restrictions.eq("testScriptName", testCaseName))
				.add(Restrictions.not(Restrictions.in("exeStatus", statusList))).list();

			return executionList;
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		} finally {
			closeSession(session);
		}
		return null;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.capgemini.ip.mavuno.persistence.interfaces.BatchDAO#
	 * updateExecutionStatusToKilled(java.util.List, java.lang.String)
	 */
	@Override
	public boolean updateExecutionStatusToKilled(final List<Execution> executionList, final String status) {
		final Session session = getSessionFactory().openSession();
		try {

			for (final Execution execution : executionList) {
				final String slqQuery = "UPDATE Execution SET exeStatus=:exeStatusStr,endDtm=:endDtm WHERE executionId=:executionId";
				final Query updateQuery = session.createQuery(slqQuery);
				final Timestamp endDtm = DateUtility.getCurrentDBTimeStamp();
				updateQuery.setTimestamp("endDtm", endDtm);
				updateQuery.setString("exeStatusStr", status);
				updateQuery.setInteger("executionId", execution.getExecutionId());
				updateQuery.executeUpdate();
			}
			return true;

		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
			return false;
		} finally {
			closeSession(session);
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.capgemini.ip.mavuno.persistence.interfaces.BatchDAO#
	 * getCompleteExecutionList(int, java.lang.String)
	 */
	@Override
	@SuppressWarnings("unchecked")
	public List<Execution> getCompleteExecutionList(final int batchIdNo, final String testCaseName) {
		final Session session = getSessionFactory().openSession();
		try {
			final List<Execution> executionList = session.createCriteria(Execution.class)
				.add(Restrictions.eq("batch.batchId", batchIdNo)).add(Restrictions.eq("testScriptName", testCaseName)).list();
			return executionList;
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		} finally {
			closeSession(session);
		}
		return null;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.capgemini.ip.mavuno.persistence.interfaces.BatchDAO#getLatestScreenshot
	 * (int)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public String getLatestScreenshot(final int executionId) {
		final Session session = getSessionFactory().openSession();
		try {

			final List<ExecutionDetails> executionList = session.createCriteria(ExecutionDetails.class)
				.add(Restrictions.eq("execution.executionId", executionId)).addOrder(Order.asc("executionDetailsId")).list();
			if (executionList != null && executionList.size() > 0) {
				final int listCount = executionList.size() - 1;
				return executionList.get(listCount).getScreenShotPath();
			}
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		} finally {
			closeSession(session);
		}
		return null;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.capgemini.ip.mavuno.persistence.interfaces.BatchDAO#isStatusRunning
	 */
	@Override
	public boolean isStatusRunning(final int executionId) {
		final Session session = getSessionFactory().openSession();
		String status;
		try {
			final List<Object> queryParam = new ArrayList<Object>();
			queryParam.add(executionId);
			status = ((Execution) session.createCriteria(Execution.class).add(Restrictions.eq("executionId", executionId))
				.uniqueResult()).getExeStatus();
			if (status.equals(KeyConstants.EXECUTION_RUNNING)) {
				return true;
			} else {
				return false;
			}
		} finally {
			closeSession(session);
		}

	}

	/*
	 * @see
	 * com.capgemini.ip.mavuno.persistence.interfaces.BatchDAO#getUserDetails
	 * (java.lang.String) Method to get user details based on username.
	 */
	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.capgemini.ip.mavuno.persistence.interfaces.BatchDAO#getUserDetails
	 * (java.lang.String)
	 */
	@Override
	public User getUserDetails(final String userName) {
		final Session session = getSessionFactory().openSession();
		final User userDetails;
		try {
			final List<Object> queryParam = new ArrayList<Object>();
			queryParam.add(userName);
			userDetails = (User) session.createCriteria(User.class).add(Restrictions.eq("username", userName)).uniqueResult();

			return userDetails;
		} finally {
			closeSession(session);
		}
	}

	/**
	 * Update batch test case status.
	 *
	 * @param batchId
	 *            the batch id
	 * @param status
	 *            the status
	 * @return true, if successful
	 */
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

	/**
	 * Gets the test case list.
	 *
	 * @param batchId
	 *            the batch id
	 * @return the test case list
	 */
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

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.capgemini.ip.mavuno.persistence.interfaces.BatchDAO#getBatchDetailsByName
	 * (java.lang.String)
	 */
	@Override
	public Batch getBatchDetailsByName(final String batchName) {
		final Session session = getSessionFactory().openSession();
		Batch batch = new Batch();
		try {
			batch = (Batch) session.createCriteria(Batch.class).add(Restrictions.eq("batchName", batchName)).uniqueResult();
			return batch;
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
			return batch;
		} finally {
			closeSession(session);
		}
	}

	@Override
	public Batch getBatchDetailsByExecutionIdForBench(final int batchId) {
		final Session session = getSessionFactory().openSession();
		Batch batch = new Batch();
		try {
			batch = (Batch) session.createCriteria(Batch.class).add(Restrictions.eq("batchId", batchId)).uniqueResult();
			Hibernate.initialize(batch.getBatchTest());
			return batch;
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
			return batch;
		} finally {
			closeSession(session);
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.capgemini.ip.mavuno.persistence.interfaces.BatchDAO#
	 * getBatchDetailsByExecutionId(int)
	 */
	@Override
	public Batch getBatchDetailsByExecutionId(final int executionId) {
		final Session session = getSessionFactory().openSession();
		Batch batch = new Batch();
		try {
			final Execution execution = (Execution) session.createCriteria(Execution.class)
				.add(Restrictions.eq("executionId", executionId)).uniqueResult();
			Hibernate.initialize(execution.getBatchTestDetail());
			batch = execution.getBatchTestDetail();
			return batch;
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
			return batch;
		} finally {
			closeSession(session);
		}
	}

	/**
	 * Gets the test case details.
	 *
	 * @param batchId
	 *            the batch id
	 * @param testCaseName
	 *            the test case name
	 * @return the test case details
	 */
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
	 * com.capgemini.ip.mavuno.persistence.interfaces.BatchDAO#updateTestInstanceId
	 * (int, long)
	 */
	@Override
	public boolean updateTestInstanceId(final int executionId, final long testInstanceId) {
		final Session session = getSessionFactory().openSession();
		try {
			final String slqQuery = "UPDATE Execution SET testInstanceId=:testInstanceId WHERE executionId=:executionId";
			final Query updateQuery = session.createQuery(slqQuery);
			updateQuery.setLong("testInstanceId", testInstanceId);
			updateQuery.setInteger("executionId", executionId);
			updateQuery.executeUpdate();
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
			return false;
		} finally {
			closeSession(session);
		}
		return true;
	}

	/*
	 * (non-Javadoc)
	 *
	 * @see com.capgemini.ip.mavuno.persistence.interfaces.BatchDAO#
	 * addReferenceMobileBrowserWidth
	 * (com.capgemini.ip.mavuno.persistence.entity.Execution, int)
	 */
	@Override
	public void addReferenceMobileBrowserWidth(final Execution execution, final int totalWidth) {
		final Session session = getSessionFactory().openSession();
		try {
			final String slqQuery = "UPDATE Execution SET browserWidth=:browserWidth WHERE executionId=:executionId";
			final Query updateQuery = session.createQuery(slqQuery);
			updateQuery.setLong("browserWidth", totalWidth);
			updateQuery.setInteger("executionId", execution.getExecutionId());
			updateQuery.executeUpdate();
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		} finally {
			closeSession(session);
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.capgemini.ip.mavuno.persistence.interfaces.BatchDAO#
	 * getReferenceMobileBrowserWidth(int, java.lang.String)
	 */
	@Override
	public int getReferenceMobileBrowserWidth(final Execution execution) {
		final Session session = getSessionFactory().openSession();
		int referenceMobileBrowserWidth = 0;
		try {
			referenceMobileBrowserWidth = ((Execution) session.createCriteria(Execution.class)
				.add(Restrictions.eq("executionId", execution.getExecutionId())).uniqueResult()).getBrowserWidth();
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		} finally {
			closeSession(session);
		}
		return referenceMobileBrowserWidth;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.capgemini.ip.mavuno.persistence.interfaces.BatchDAO#
	 * addTargetBrowserSequence(int, int)
	 */
	@Override
	public void addTargetBrowserSequence(final int executionId, final int sequenceCount) {
		final Session session = getSessionFactory().openSession();
		try {
			final String slqQuery = "UPDATE Execution SET browserSequence=:browserSequence WHERE executionId=:executionId";
			final Query updateQuery = session.createQuery(slqQuery);
			updateQuery.setLong("browserSequence", sequenceCount);
			updateQuery.setInteger("executionId", executionId);
			updateQuery.executeUpdate();
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		} finally {
			closeSession(session);
		}
	}

	@Override
	@SuppressWarnings("unchecked")
	public List<Execution> getExecutionListForBench(final int batchId) {
		final Session session = getSessionFactory().openSession();

		final Batch batch = new Batch();
		batch.setBatchId(batchId);

		try {

			final Criteria criteria = session.createCriteria(Execution.class);
			final Criterion criterionOne = Restrictions.eq("batch", batch);
			criteria.add(criterionOne);
			final List<Execution> executionList = criteria.list();
			return executionList;
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		} finally {
			closeSession(session);
		}
		return new ArrayList<Execution>();
	}

	@Override
	public Batch getBatchDetailsByNameForBench(final String batchName) {
		final Session session = getSessionFactory().openSession();
		Batch batch = new Batch();
		try {
			batch = (Batch) session.createCriteria(Batch.class).add(Restrictions.eq("batchName", batchName)).uniqueResult();
			Hibernate.initialize(batch.getBatchTest());
			return batch;
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
			return batch;
		} finally {
			closeSession(session);
		}
	}

	@Override
	public List<String> getTestCaseNames(final int batchId) {
		final Session session = getSessionFactory().openSession();
		List<TestCaseDetails> executionList = new ArrayList<TestCaseDetails>();
		final List<String> testCaseList = new ArrayList<String>();

		try {
			final String query = "from TestCaseDetails where batch.batchId = ?";
			final List<Object> queryParam = new ArrayList<Object>();
			queryParam.add(batchId);
			executionList = (List<TestCaseDetails>) getHibernateTemplate().find(query, queryParam.toArray());

			if (executionList != null) {
				for (final TestCaseDetails testCaseDetails : executionList) {
					testCaseList.add(testCaseDetails.getTestCaseName());

				}
			}
			return testCaseList;
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
			return testCaseList;
		} finally {
			closeSession(session);
		}
	}

	@Override
	public Batch getBatchTestScriptDetailForParent(final int batchId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Execution> getBatchTestScriptDetailForParent(final int batchId, final boolean refExeInd, final String testCaseName,
		final String excelSheetName) {
		final Session session = getSessionFactory().openSession();
		final List<Execution> executionListRet = new ArrayList<Execution>();
		try {


			final Batch batch = new Batch();
			batch.setBatchId(batchId);

			final List<Execution> executionList = session.createCriteria(Execution.class).add(Restrictions.eq("batch", batch))
				.add(Restrictions.eq("testScriptName", testCaseName)).list();

			if (executionList.size() > 0) {
				for (final Execution execution : executionList) {
					if (execution.isRefExeInd() && execution.getExcelSheetName().trim().equals(excelSheetName)) {
						executionListRet.add(execution);
					}
				}
			}

		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
			return new ArrayList<Execution>();
		} finally {
			closeSession(session);
		}
		return executionListRet;
	}

	@Override
	public int getBatchDetailListByName(final String batchName) {
		final Session session = getSessionFactory().openSession();
		List<Batch> batch = new ArrayList<Batch>();
		try {
			batch = session.createCriteria(Batch.class).add(Restrictions.like("batchName", batchName, MatchMode.ANYWHERE)).list();
			return batch.size();
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
			return batch.size();
		} finally {
			closeSession(session);
		}
	}

	@Override
	public List<Execution> getFailedExecutionList(final int batchIdNo, final String testCaseName) {
		final Session session = getSessionFactory().openSession();
		final List<String> statusList = new ArrayList<String>();
		statusList.add(KeyConstants.EXECUTION_COMPLETED_EXCEPTION);
		statusList.add(KeyConstants.EXECUTION_EXCEPTION);

		try {

			final List<Execution> executionList = session.createCriteria(Execution.class)
				.add(Restrictions.eq("batch.batchId", batchIdNo)).add(Restrictions.eq("testScriptName", testCaseName))
				.add(Restrictions.in("exeStatus", statusList)).list();

			return executionList;
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		} finally {
			closeSession(session);
		}
		return null;
	}

	@Override
	public boolean updateRunIdForExecution(final int executionId, final long runId) {
		final Session session = getSessionFactory().openSession();
		try {
			final String slqQuery = "UPDATE Execution SET runId=:runId WHERE executionId=:executionId";
			final Query updateQuery = session.createQuery(slqQuery);
			updateQuery.setInteger("executionId", executionId);
			updateQuery.setLong("runId", runId);
			updateQuery.executeUpdate();
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		} finally {
			closeSession(session);
		}
		return true;
	}

	@Override
	public boolean updateAlmFlagOfBatch(final int batchId, final String isAlmSynced) {
		final Session session = getSessionFactory().openSession();
		try {
			final String slqQuery = "UPDATE Batch SET isAlmSynced=:isAlmSynced WHERE batchId=:batchId";
			final Query updateQuery = session.createQuery(slqQuery);
			updateQuery.setString("isAlmSynced", isAlmSynced);
			updateQuery.setLong("batchId", batchId);
			updateQuery.executeUpdate();
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		} finally {
			closeSession(session);
		}
		return true;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<Batch> getConsolidatedBatches(final String userName) {
		final Session session = getSessionFactory().openSession();
		List<Batch> batchList = new ArrayList<Batch>();

		final List<String> statusList = new ArrayList<String>();
		statusList.add(KeyConstants.EXECUTION_COMPLETED_EXCEPTION);
		statusList.add(KeyConstants.EXECUTION_EXCEPTION);
		statusList.add(KeyConstants.EXECUTION_COMPLETED);
		statusList.add(KeyConstants.EXECUTION_KILLED);

		try {
			batchList = session.createCriteria(Batch.class).add(Restrictions.eq("userName", userName))
				.add(Restrictions.like("batchName", "SUF_", MatchMode.ANYWHERE)).add(Restrictions.in("batchStatus", statusList))
				.list();
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		} finally {
			closeSession(session);
		}
		return batchList;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<Batch> getRelatedBatches(final String batchName, final String userName) {
		final Session session = getSessionFactory().openSession();
		List<Batch> batchList = new ArrayList<Batch>();

		try {
			batchList = session.createCriteria(Batch.class).add(Restrictions.eq("userName", userName))
				.add(Restrictions.like("batchName", batchName, MatchMode.START)).list();

			for (final Batch batch : batchList) {
				Hibernate.initialize(batch.getBatchTest());
			}
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		} finally {
			closeSession(session);
		}
		return batchList;
	}

	// ADD DELETE INDICATOR CONDITION.
	@SuppressWarnings("unchecked")
	@Override
	public int getBatchCounts(final String userName, final String batchStatus) {
		final Session session = getSessionFactory().openSession();
		List<Batch> batchList = new ArrayList<Batch>();
		try {
			batchList = session.createCriteria(Batch.class).add(Restrictions.eq("userName", userName))
				.add(Restrictions.eq("batchStatus", batchStatus)).list();

		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		} finally {
			closeSession(session);
		}
		return batchList.size();
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<TestCaseDTO> getTestCasesForUser(final String userName) {
		final Session session = getSessionFactory().openSession();
		final List<TestCaseDTO> results = session
			.createCriteria(TestCaseDetails.class)
			.setProjection(
				Projections.projectionList().add(Projections.groupProperty("testCaseName"), "testCaseName")
					.add(Projections.rowCount(), "testCaseCount"))
			.setResultTransformer(Transformers.aliasToBean(TestCaseDTO.class)).list();

		return results;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<Batch> searchBatchesByDateValue(final String userName, final String fromDate, final String toDate) {
		final Session session = getSessionFactory().openSession();
		List<Batch> batchList = new ArrayList<Batch>();
		try {
			final Date startDate = getDate(fromDate);
			final Date endDate = getDate(toDate);
			batchList = session.createCriteria(Batch.class).add(Restrictions.eq("userName", userName))
				.add(Restrictions.between("startDtm", startDate, endDate)).list();
			return batchList;
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		}
		return batchList;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<Batch> searchBatchesByFieldValue(final String userName, final String fieldType, final String fieldValue,
		final String keywordLocation) {
		final Session session = getSessionFactory().openSession();
		List<Batch> batchList = new ArrayList<Batch>();
		try {
			if (fieldType.equals("batchName")) {
				if (keywordLocation.equals("startsWith")) {
					batchList = session.createCriteria(Batch.class).add(Restrictions.eq("userName", userName))
						.add(Restrictions.eq("userName", userName))
						.add(Restrictions.like("batchName", fieldValue, MatchMode.START)).list();
				} else if (keywordLocation.equals("endsWith")) {
					batchList = session.createCriteria(Batch.class).add(Restrictions.eq("userName", userName))
						.add(Restrictions.like("batchName", fieldValue, MatchMode.END)).list();
				} else {
					batchList = session.createCriteria(Batch.class).add(Restrictions.eq("userName", userName))
						.add(Restrictions.like("batchName", fieldValue, MatchMode.ANYWHERE)).list();
				}
			} else if (fieldType.equals("testCaseName")) {
				if (keywordLocation.equals("startsWith")) {
					batchList = session.createCriteria(TestCaseDetails.class).add(Restrictions.eq("userName", userName))
						.add(Restrictions.like("testCaseName", fieldValue, MatchMode.START)).list();
				} else if (keywordLocation.equals("endsWith")) {
					batchList = session.createCriteria(Batch.class).add(Restrictions.eq("userName", userName))
						.add(Restrictions.like("testCaseName", fieldValue, MatchMode.END)).list();
				} else {
					batchList = session.createCriteria(Batch.class).add(Restrictions.eq("userName", userName))
						.add(Restrictions.like("testCaseName", fieldValue, MatchMode.ANYWHERE)).list();
				}
			}
			return batchList;
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		}
		return batchList;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<Batch> searchBatchesByStatusValue(final String userName, final String status) {
		final Session session = getSessionFactory().openSession();
		List<Batch> batchList = new ArrayList<Batch>();
		try {
			batchList = session.createCriteria(Batch.class).add(Restrictions.eq("userName", userName))
				.add(Restrictions.eq("batchStatus", status)).list();
			return batchList;
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		}
		return batchList;
	}

	private Date getDate(final String dateSend) {
		try {
			final SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy");
			final Date date = sdf.parse(dateSend);
			return date;
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
			return null;
		}
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<Batch> searchBatchesByFieldAndDate(final String userName, final String fieldType, final String fieldValue,
		final String keywordLocation, final String frmDate, final String toDate) {
		final Session session = getSessionFactory().openSession();
		List<Batch> batchList = new ArrayList<Batch>();

		final Date startDate = getDate(frmDate);
		final Date endDate = getDate(toDate);

		try {
			if (fieldType.equals("batchName")) {
				if (keywordLocation.equals("startsWith")) {
					batchList = session.createCriteria(Batch.class).add(Restrictions.eq("userName", userName))
						.add(Restrictions.eq("userName", userName))
						.add(Restrictions.like("batchName", fieldValue, MatchMode.START))
						.add(Restrictions.between("startDtm", startDate, endDate)).list();
				} else if (keywordLocation.equals("endsWith")) {
					batchList = session.createCriteria(Batch.class).add(Restrictions.eq("userName", userName))
						.add(Restrictions.like("batchName", fieldValue, MatchMode.END))
						.add(Restrictions.between("startDtm", startDate, endDate)).list();
				} else {
					batchList = session.createCriteria(Batch.class).add(Restrictions.eq("userName", userName))
						.add(Restrictions.like("batchName", fieldValue, MatchMode.ANYWHERE))
						.add(Restrictions.between("startDtm", startDate, endDate)).list();
				}
			} else if (fieldType.equals("testCaseName")) {
				if (keywordLocation.equals("startsWith")) {
					batchList = session.createCriteria(TestCaseDetails.class).add(Restrictions.eq("userName", userName))
						.add(Restrictions.like("testCaseName", fieldValue, MatchMode.START))
						.add(Restrictions.between("startDtm", startDate, endDate)).list();
				} else if (keywordLocation.equals("endsWith")) {
					batchList = session.createCriteria(Batch.class).add(Restrictions.eq("userName", userName))
						.add(Restrictions.like("testCaseName", fieldValue, MatchMode.END))
						.add(Restrictions.between("startDtm", startDate, endDate)).list();
				} else {
					batchList = session.createCriteria(Batch.class).add(Restrictions.eq("userName", userName))
						.add(Restrictions.like("testCaseName", fieldValue, MatchMode.ANYWHERE))
						.add(Restrictions.between("startDtm", startDate, endDate)).list();
				}
			}
			return batchList;
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		}
		return batchList;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<Batch> searchBatchesByFieldAndStatus(final String userName, final String fieldType, final String fieldValue,
		final String keywordLocation, final String status) {
		final Session session = getSessionFactory().openSession();
		List<Batch> batchList = new ArrayList<Batch>();
		try {
			if (fieldType.equals("batchName")) {
				if (keywordLocation.equals("startsWith")) {
					batchList = session.createCriteria(Batch.class).add(Restrictions.eq("userName", userName))
						.add(Restrictions.eq("userName", userName))
						.add(Restrictions.like("batchName", fieldValue, MatchMode.START))
						.add(Restrictions.eq("batchStatus", status)).list();
				} else if (keywordLocation.equals("endsWith")) {
					batchList = session.createCriteria(Batch.class).add(Restrictions.eq("userName", userName))
						.add(Restrictions.like("batchName", fieldValue, MatchMode.END)).add(Restrictions.eq("batchStatus", status))
						.list();
				} else {
					batchList = session.createCriteria(Batch.class).add(Restrictions.eq("userName", userName))
						.add(Restrictions.like("batchName", fieldValue, MatchMode.ANYWHERE))
						.add(Restrictions.eq("batchStatus", status)).list();
				}
			} else if (fieldType.equals("testCaseName")) {
				if (keywordLocation.equals("startsWith")) {
					batchList = session.createCriteria(TestCaseDetails.class).add(Restrictions.eq("userName", userName))
						.add(Restrictions.like("testCaseName", fieldValue, MatchMode.START))
						.add(Restrictions.eq("batchStatus", status)).list();
				} else if (keywordLocation.equals("endsWith")) {
					batchList = session.createCriteria(Batch.class).add(Restrictions.eq("userName", userName))
						.add(Restrictions.like("testCaseName", fieldValue, MatchMode.END))
						.add(Restrictions.eq("batchStatus", status)).list();
				} else {
					batchList = session.createCriteria(Batch.class).add(Restrictions.eq("userName", userName))
						.add(Restrictions.like("testCaseName", fieldValue, MatchMode.ANYWHERE))
						.add(Restrictions.eq("batchStatus", status)).list();
				}
			}
			return batchList;
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		}
		return batchList;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<Batch> searchBatchesByDateAndStatus(final String userName, final String fromDate, final String toDate,
		final String status) {
		final Session session = getSessionFactory().openSession();
		List<Batch> batchList = new ArrayList<Batch>();

		final Date startDate = getDate(fromDate);
		final Date endDate = getDate(toDate);

		try {
			batchList = session.createCriteria(Batch.class).add(Restrictions.eq("userName", userName))
				.add(Restrictions.eq("batchStatus", status)).add(Restrictions.between("startDtm", startDate, endDate)).list();
			return batchList;
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		}
		return batchList;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<Batch> searchBatchesByAllField(final String userName, final String fieldType, final String fieldValue,
		final String keywordLocation, final String frmDate, final String toDate, final String status) {
		final Session session = getSessionFactory().openSession();
		List<Batch> batchList = new ArrayList<Batch>();

		final Date startDate = getDate(frmDate);
		final Date endDate = getDate(toDate);

		try {
			if (fieldType.equals("batchName")) {
				if (keywordLocation.equals("startsWith")) {
					batchList = session.createCriteria(Batch.class).add(Restrictions.eq("userName", userName))
						.add(Restrictions.eq("userName", userName))
						.add(Restrictions.like("batchName", fieldValue, MatchMode.START))
						.add(Restrictions.eq("batchStatus", status)).add(Restrictions.between("startDtm", startDate, endDate))
						.list();
				} else if (keywordLocation.equals("endsWith")) {
					batchList = session.createCriteria(Batch.class).add(Restrictions.eq("userName", userName))
						.add(Restrictions.like("batchName", fieldValue, MatchMode.END)).add(Restrictions.eq("batchStatus", status))
						.add(Restrictions.between("startDtm", startDate, endDate)).list();
				} else {
					batchList = session.createCriteria(Batch.class).add(Restrictions.eq("userName", userName))
						.add(Restrictions.like("batchName", fieldValue, MatchMode.ANYWHERE))
						.add(Restrictions.eq("batchStatus", status)).add(Restrictions.between("startDtm", startDate, endDate))
						.list();
				}
			} else if (fieldType.equals("testCaseName")) {
				if (keywordLocation.equals("startsWith")) {
					batchList = session.createCriteria(TestCaseDetails.class).add(Restrictions.eq("userName", userName))
						.add(Restrictions.like("testCaseName", fieldValue, MatchMode.START))
						.add(Restrictions.eq("batchStatus", status)).add(Restrictions.between("startDtm", startDate, endDate))
						.list();
				} else if (keywordLocation.equals("endsWith")) {
					batchList = session.createCriteria(Batch.class).add(Restrictions.eq("userName", userName))
						.add(Restrictions.like("testCaseName", fieldValue, MatchMode.END))
						.add(Restrictions.eq("batchStatus", status)).add(Restrictions.between("startDtm", startDate, endDate))
						.list();
				} else {
					batchList = session.createCriteria(Batch.class).add(Restrictions.eq("userName", userName))
						.add(Restrictions.like("testCaseName", fieldValue, MatchMode.ANYWHERE))
						.add(Restrictions.eq("batchStatus", status)).add(Restrictions.between("startDtm", startDate, endDate))
						.list();
				}
			}
			return batchList;
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		}
		return batchList;
	}
}
