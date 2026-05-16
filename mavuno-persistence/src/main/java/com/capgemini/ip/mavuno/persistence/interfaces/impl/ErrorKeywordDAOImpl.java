package com.capgemini.ip.mavuno.persistence.interfaces.impl;

import java.util.List;

import org.hibernate.Query;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

import com.capgemini.ip.mavuno.persistence.entity.ErrorKeywords;
import com.capgemini.ip.mavuno.persistence.interfaces.BaseHibernateDAOSupport;
import com.capgemini.ip.mavuno.persistence.interfaces.ErrorKeywordDAO;

@Repository("errorKeywordDAO")
public class ErrorKeywordDAOImpl extends BaseHibernateDAOSupport implements ErrorKeywordDAO {

	@SuppressWarnings("unchecked")
	@Override
	public List<ErrorKeywords> getKeywordListBySuborId(final long subOrganizationId) {
		final Session session = getSessionFactory().openSession();
		try {
			final String queryString = "from ErrorKeywords where subOrganization.id =:subOrganizationId";
			final Query query = session.createQuery(queryString);
			query.setLong("subOrganizationId", subOrganizationId);
			return query.list();
		} catch (final Exception e) {
			logger.error("An exception occured in getKeywordListBySuborId :" + e.getMessage());
			closeSession(session);
			return null;
		} finally {
			closeSession(session);
		}
	}

	@Override
	public boolean saveKeyword(final ErrorKeywords errorKeywords) {
		try {
			getHibernateTemplate().saveOrUpdate(errorKeywords);
			return true;
		} catch (final Exception e) {
			logger.error("An exception occured in saveKeyword :" + e.getMessage());
			return false;
		}
	}

	@Override
	public boolean deleteKeyword(final long errorKeywordId) {
		try {
			final ErrorKeywords errorKeywords = new ErrorKeywords();
			errorKeywords.setId(errorKeywordId);
			getHibernateTemplate().delete(errorKeywords);
			return true;
		} catch (final Exception e) {
			logger.error("An exception occured in deleteKeyword :" + e.getMessage());
			return false;
		}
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
	public ErrorKeywords getErrorKeywordById(final Long errorKeywordId) {
		try {
			final String str = "from ErrorKeywords where id = " + errorKeywordId;
			final List<ErrorKeywords> errorKeywordsList = (List<ErrorKeywords>) getHibernateTemplate().find(str);
			if (errorKeywordsList != null && errorKeywordsList.size() > 0) {
				return errorKeywordsList.get(0);
			}
			return new ErrorKeywords();
		} catch (final Exception e) {
			logger.error("An exception occured in deleteKeyword :" + e.getMessage());
			return new ErrorKeywords();
		}

	}
}
