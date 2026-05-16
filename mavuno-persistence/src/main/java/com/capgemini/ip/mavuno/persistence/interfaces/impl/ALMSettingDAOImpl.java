package com.capgemini.ip.mavuno.persistence.interfaces.impl;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Hibernate;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.criterion.Restrictions;
import org.springframework.stereotype.Repository;

import com.capgemini.ip.mavuno.persistence.entity.AlmSetting;
import com.capgemini.ip.mavuno.persistence.entity.User;
import com.capgemini.ip.mavuno.persistence.interfaces.ALMSettingDAO;
import com.capgemini.ip.mavuno.persistence.interfaces.BaseHibernateDAOSupport;

@Repository("almSettingDAO")
public class ALMSettingDAOImpl extends BaseHibernateDAOSupport implements ALMSettingDAO {

	/** The Constant logger. */
	private static final Logger logger = Logger.getLogger(ALMSettingDAOImpl.class);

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

	/**
	 * This method persists the ALM setting details.
	 *
	 */
	@Override
	public AlmSetting saveAlmSetting(final AlmSetting almSetting) {
		try {
			getHibernateTemplate().saveOrUpdate(almSetting);
			getHibernateTemplate().flush();
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		}
		return almSetting;
	}

	/**
	 * This method updates the status all the entries for the copreesponding
	 * username passed to it.
	 *
	 * @param almLoginName
	 * @param status
	 * @return boolean
	 */
	@Override
	public boolean updateAlmSettingStatus(final long mavunoUserId, final String status) {
		final Session session = getSessionFactory().openSession();
		try {
			final String slqQuery = "UPDATE AlmSetting SET isActive=:isActive WHERE mavunoUserId=:mavunoUserId";
			final Query updateQuery = session.createQuery(slqQuery);
			updateQuery.setLong("mavunoUserId", mavunoUserId);
			updateQuery.setString("isActive", status);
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
	 * This method retrieves all records based on column name and value passed.
	 *
	 */
	@SuppressWarnings("unchecked")
	@Override
	public List<AlmSetting> getAlmSettingByColumn(final String columnName, final Object columnValueParam) {
		final Session session = getSessionFactory().openSession();
		List<AlmSetting> almSettingList = new ArrayList<AlmSetting>();
		try {
			almSettingList = session.createCriteria(AlmSetting.class).add(Restrictions.eq(columnName, columnValueParam)).list();
			return almSettingList;
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		} finally {
			closeSession(session);
		}
		return almSettingList;
	}

	@SuppressWarnings("unchecked")
	@Override
	public AlmSetting isUserAdminALMEnabled(final String userName) {
		final Session session = getSessionFactory().openSession();
		User userResult = new User();
		User adminUser = new User();
		AlmSetting almSetting = new AlmSetting();

		try {
			userResult = (User) session.createCriteria(User.class).add(Restrictions.eq("username", userName)).uniqueResult();
			Hibernate.initialize(userResult.getSubOrganization());
			Hibernate.initialize(userResult.getSubOrganization().getOrganization());

			final String str = "from User where deleteIndicator='N' and role.roleName='ADMIN' and subOrganization.organization.name = ? and subOrganization.name = ?";
			final List<Object> queryParam = new ArrayList<Object>();
			queryParam.add(userResult.getSubOrganization().getOrganization().getName());
			queryParam.add(userResult.getSubOrganization().getName());
			final List<User> userList = (List<User>) getHibernateTemplate().find(str, queryParam.toArray());
			if (userList != null && userList.size() > 0) {
				adminUser = userList.get(0);
			}

			almSetting = (AlmSetting) session.createCriteria(AlmSetting.class)
				.add(Restrictions.eq("mavunoUserId", adminUser.getId())).add(Restrictions.eq("isActive", "Y")).uniqueResult();

		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		} finally {
			closeSession(session);
		}
		if (almSetting == null) {
			return new AlmSetting();
		} else {
			return almSetting;
		}
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<AlmSetting> getAllAlmSettings() {
		final Session session = getSessionFactory().openSession();
		List<AlmSetting> almSettingsList = new ArrayList<AlmSetting>();
		try {
			almSettingsList = session.createCriteria(AlmSetting.class).add(Restrictions.eq("isActive", "Y")).list();
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		} finally {
			closeSession(session);
		}
		return almSettingsList;
	}

	@Override
	public AlmSetting getAlmSettingByMavunoId(final long mavunoUserId) {
		final Session session = getSessionFactory().openSession();
		AlmSetting almSetting = new AlmSetting();
		try {
			almSetting = (AlmSetting) session.createCriteria(AlmSetting.class).add(Restrictions.eq("mavunoUserId", mavunoUserId))
				.uniqueResult();
		} catch (final Exception e) {
			logger.error("Error in getAlmSettingByMavunoId : " + e.getMessage());
		}
		return almSetting;
	}

	@Override
	public boolean deleteALmSettingByUserId(final long userId) {
		try {
			final AlmSetting almSetting = getAlmSettingByMavunoId(userId);
			getHibernateTemplate().delete(almSetting);
			return true;
		} catch (final Exception e) {
			logger.error("Error in deleteALmSettingByUserId : " + e.getMessage());
			return false;
		}
	}
}
