package com.capgemini.ip.mavuno.persistence.interfaces.impl;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

import com.capgemini.ip.mavuno.persistence.entity.DefectFields;
import com.capgemini.ip.mavuno.persistence.interfaces.BaseHibernateDAOSupport;
import com.capgemini.ip.mavuno.persistence.interfaces.DefectFieldsConfigDAO;

@Repository
public class DefectFieldsConfigDAOImpl extends BaseHibernateDAOSupport implements DefectFieldsConfigDAO {

	private static final Logger logger = Logger.getLogger(DefectFieldsConfigDAOImpl.class);


	@SuppressWarnings("unchecked")
	@Override
	public List<DefectFields> getDefectFieldsByUserName(final String ownerName) {
		final Session session = getSessionFactory().openSession();
		try {
			final String str = "from DefectFields where ownerName=:ownerName";
			final Query query = session.createQuery(str);
			query.setString("ownerName", ownerName);
			final List<DefectFields> defectFieldsList = query.list();
			if (defectFieldsList != null && defectFieldsList.size() > 0) {
				return defectFieldsList;
			} else {
				return new ArrayList<DefectFields>();
			}
		} catch (final Exception e) {
			closeSession(session);
			return new ArrayList<DefectFields>();
		} finally {
			closeSession(session);
		}
	}

	@Override
	public DefectFields saveDefectField(final DefectFields defectField) {
		try {
			getHibernateTemplate().saveOrUpdate(defectField);
		} catch (final Exception e) {
			logger.error("Error in saveDefectField of DefectFieldsConfigDAO class : " + e.getMessage());
		}
		return defectField;
	}

	@Override
	public DefectFields getDefectFieldsById(final Long id) {
		try {
			final String str = "from DefectFields where defectFieldId = " + id;
			@SuppressWarnings("unchecked")
			final List<DefectFields> defectFieldsList = (List<DefectFields>) getHibernateTemplate().find(str);

			if (defectFieldsList != null && defectFieldsList.size() > 0) {
				return defectFieldsList.get(0);
			}
		} catch (final Exception e) {
			logger.error("Error in DefectFieldsConfigDAOImpl : " + e.getMessage());
		}
		return null;
	}

	@Override
	public boolean deleteDefectFieldsById(final Long id) {
		final DefectFields defectFields = getDefectFieldsById(id);
		getHibernateTemplate().delete(defectFields);
		return true;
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
}
