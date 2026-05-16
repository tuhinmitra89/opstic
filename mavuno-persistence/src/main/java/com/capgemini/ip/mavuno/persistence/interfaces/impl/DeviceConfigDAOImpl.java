package com.capgemini.ip.mavuno.persistence.interfaces.impl;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Query;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

import com.capgemini.ip.mavuno.persistence.entity.Devices;
import com.capgemini.ip.mavuno.persistence.interfaces.BaseHibernateDAOSupport;
import com.capgemini.ip.mavuno.persistence.interfaces.DeviceConfigDAO;

@Repository
public class DeviceConfigDAOImpl extends BaseHibernateDAOSupport implements DeviceConfigDAO {

	@Override
	public boolean setDeviceConfigForSubOrganization(final Devices device) {
		try {
			getHibernateTemplate().saveOrUpdate(device);
			return true;
		} catch (final Exception e) {
			return false;
		}


	}

	@SuppressWarnings("unchecked")
	@Override
	public List<Devices> getDevices(final Long subOrganizationId) {
		final Session session = getSessionFactory().openSession();
		try {
			final String str = "from Devices where subOrganization.id =:subOrganizationId";
			final Query query = session.createQuery(str);
			query.setLong("subOrganizationId", subOrganizationId);
			final List<Devices> deviceConfigList = query.list();
			if (deviceConfigList != null && deviceConfigList.size() > 0) {
				return deviceConfigList;
			} else {
				return null;
			}

		} catch (final Exception e) {
			closeSession(session);
			return null;
		} finally {
			closeSession(session);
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

	@Override
	public void deleteDevice(final Long id) {

		final Devices device = getDeviceById(id);
		device.setSubOrganization(null);
		getHibernateTemplate().delete(device);
	}

	@Override
	public Devices getDeviceById(final Long id) {
		// TODO Auto-generated method stub
		try {
			final String str = "from Devices where id = " + id;
			@SuppressWarnings("unchecked")
			final List<Devices> deviceList = (List<Devices>) getHibernateTemplate().find(str);

			if (deviceList != null && deviceList.size() > 0) {
				return deviceList.get(0);
			}
		} catch (final Exception e) {
			logger.error("An exception in method getDeviceById : " + e.getMessage());
		}
		return null;
	}

	@Override
	public Devices getDeviceByName(final String deviceName, final Long id) {

		try {
			final String str = "from Devices where deviceName = ? and subOrganization.id = ?";
			final List<Object> queryParam = new ArrayList<Object>();
			queryParam.add(deviceName);
			queryParam.add(id);
			@SuppressWarnings("unchecked")
			final List<Devices> deviceList = (List<Devices>) getHibernateTemplate().find(str, queryParam.toArray());

			if (deviceList != null && deviceList.size() > 0) {
				return deviceList.get(0);
			}
		} catch (final Exception e) {
			logger.error("An exception in method getDeviceByName : " + e.getMessage());
		}
		return null;
	}

	@Override
	public List<Devices> getDeviceListFromNames(final List<String> deviceNames, final String gridType, final long subOrgId) {
		final List<Devices> deviceList = new ArrayList<Devices>();
		try {
			for (final String deviceName : deviceNames) {
				final Devices device = getDeviceByName(deviceName, subOrgId);
				if (device != null) {
					deviceList.add(device);
				}
			}
		} catch (final Exception e) {
			logger.error("An exception in method getDeviceListFromNames : " + e.getMessage());
		}
		return deviceList;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<Devices> getAllDevicesBySubOrganizationIdAndGridType(final long suborganizationId, final String gripType) {
		List<Devices> deviceList = new ArrayList<Devices>();
		try {
			final String query = "from Devices where subOrganization.id = ? and gridType = ?";
			final List<Object> queryParam = new ArrayList<Object>();
			queryParam.add(suborganizationId);
			queryParam.add(gripType);
			deviceList = (List<Devices>) getHibernateTemplate().find(query, queryParam.toArray());

		} catch (final Exception e) {
			logger.error("An exception in method getAllDevicesBySubOrganizationIdAndGridType : " + e.getMessage());
		}
		return deviceList;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<Devices> getUdidListByDeviceName(final String deviceName) {
		List<Devices> deviceList = new ArrayList<Devices>();
		try {
			final String query = "from Devices where deviceName = ?";
			final List<Object> queryParam = new ArrayList<Object>();
			queryParam.add(deviceName);
			deviceList = (List<Devices>) getHibernateTemplate().find(query, queryParam.toArray());
		} catch (final Exception e) {
			logger.error("An exception in method getUdidListByDeviceName : " + e.getMessage());
		}
		return deviceList;
	}
}
