package com.capgemini.ip.mavuno.persistence.interfaces.impl;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Hibernate;
import org.hibernate.Query;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

import com.capgemini.ip.mavuno.persistence.entity.Batch;
import com.capgemini.ip.mavuno.persistence.entity.TestCaseDetails;
import com.capgemini.ip.mavuno.persistence.interfaces.BaseHibernateDAOSupport;
import com.capgemini.ip.mavuno.persistence.interfaces.ResultSummaryDAO;

@Repository("resultSummaryDAO")
public class ResultSummaryDAOImpl extends BaseHibernateDAOSupport implements ResultSummaryDAO {

	private static final Logger logger = Logger.getLogger(BatchDAOImpl.class);

	@SuppressWarnings("unchecked")
	@Override
	public List<Batch> getAllDetails(final String userName) {
		final Session session = getSessionFactory().openSession();
		List<Batch> batchList = new ArrayList<Batch>();

		try {
			final String queryString = "from Batch where userName =:userName and batchActive =:isActive";
			final Query query = session.createQuery(queryString);
			query.setString("userName", userName);
			query.setString("isActive", "Y");

			batchList = query.list();
			for (final Batch batch : batchList) {
				Hibernate.initialize(batch.getBatchTest());
			}
		} catch (final Exception e) {
			closeSession(session);
			return null;
		} finally {
			closeSession(session);
		}
		return batchList;
	}

	private void closeSession(final Session session) {
		if (session != null) {
			try {
				session.close();
			} catch (final Exception e) {
				logger.error("An exception occured while closing session. The exception is " + e.getMessage());
			}
		}
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<TestCaseDetails> getExecutionList(final List<Integer> listOfRunningBatches) {
		final Session session = getSessionFactory().openSession();
		final List<TestCaseDetails> executionList = new ArrayList<TestCaseDetails>();

		try {

			for (final int batchId : listOfRunningBatches) {
				final Batch batch = new Batch();
				batch.setBatchId(batchId);
				final String queryString = "from TestCaseDetails where batch =:batch";
				final Query query = session.createQuery(queryString);
				query.setParameter("batch", batch);
				final List<TestCaseDetails> resultExecutionList = query.list();
				executionList.addAll(resultExecutionList);
			}
		} catch (final Exception e) {
			closeSession(session);
			return null;
		} finally {
			closeSession(session);
		}
		return executionList;
	}
}
