package com.capgemini.ip.mavuno.persistence.interfaces.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.capgemini.ip.mavuno.persistence.entity.WaittimeConfig;
import com.capgemini.ip.mavuno.persistence.interfaces.BaseHibernateDAOSupport;
import com.capgemini.ip.mavuno.persistence.interfaces.WaittimeConfigDAO;


/**
 * The Class WaittimeConfigDAOImpl.
 */
@Repository
public class WaittimeConfigDAOImpl extends BaseHibernateDAOSupport implements WaittimeConfigDAO {

	/*
	 * (non-Javadoc)
	 *
	 * @see com.capgemini.ip.mavuno.persistence.interfaces.WaittimeConfigDAO#
	 * setWaittimeConfigForUser
	 * (com.capgemini.ip.mavuno.persistence.entity.WaittimeConfig, boolean)
	 */
	@Override
	public void setWaittimeConfigForUser(final WaittimeConfig waittimeConfig, final boolean isWaittimeConfigPresent) {
		if (isWaittimeConfigPresent) {
			getHibernateTemplate().update(waittimeConfig);
		} else {
			getHibernateTemplate().save(waittimeConfig);
		}
		getHibernateTemplate().flush();
	}

	/*
	 * (non-Javadoc)
	 *
	 * @see com.capgemini.ip.mavuno.persistence.interfaces.WaittimeConfigDAO#
	 * getWaittimeConfig(java.lang.Long)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public WaittimeConfig getWaittimeConfig(final Long userId) {
		final String str = "from WaittimeConfig where user.id = ?";
		final List<Object> queryParam = new ArrayList<Object>();
		queryParam.add(userId);
		final List<WaittimeConfig> waittimeConfigList = (List<WaittimeConfig>) getHibernateTemplate().find(str, queryParam.toArray());
		if (waittimeConfigList != null && waittimeConfigList.size() > 0) {
			return waittimeConfigList.get(0);
		} else {
			return null;
		}
	}

	/*
	 * (non-Javadoc)
	 *
	 * @see com.capgemini.ip.mavuno.persistence.interfaces.WaittimeConfigDAO#
	 * deleteWaittimeConfig(java.lang.Long)
	 */
	@Override
	public void deleteWaittimeConfig(final Long userId) {
		final WaittimeConfig waittimeConfig = getWaittimeConfig(userId);
		if (waittimeConfig != null) {
			waittimeConfig.setUser(null);
			getHibernateTemplate().delete(waittimeConfig);
		}
	}
}
