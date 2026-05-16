package com.capgemini.ip.mavuno.persistence.service;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.capgemini.ip.mavuno.persistence.entity.Devices;
import com.capgemini.ip.mavuno.persistence.entity.Grid;
import com.capgemini.ip.mavuno.persistence.entity.SubOrganization;
import com.capgemini.ip.mavuno.persistence.entity.User;
import com.capgemini.ip.mavuno.persistence.interfaces.DeviceConfigDAO;
import com.capgemini.ip.mavuno.persistence.interfaces.GridDao;
import com.capgemini.ip.mavuno.persistence.interfaces.SubOrganizationDAO;
import com.capgemini.ip.mavuno.persistence.interfaces.UserDAO;

/**
 * The Class SubOrganizationService.
 */
@Service
public class SubOrganizationService {

	/** The sub organization dao. */
	@Autowired
	private SubOrganizationDAO subOrganizationDAO;

	@Autowired
	private UserDAO userDAO;

	@Autowired
	private DeviceConfigDAO deviceConfigDAO;

	@Autowired
	private GridDao gridDao;


	/**
	 * Adds the sub organization.
	 *
	 * @param subOrganization
	 *            the sub organization
	 */
	public void addSubOrganization(final SubOrganization subOrganization) {
		this.subOrganizationDAO.addSubOrganization(subOrganization);
	}

	/**
	 * Gets the sub organization by id.
	 *
	 * @param id
	 *            the id
	 * @return the sub organization by id
	 */
	public SubOrganization getSubOrganizationById(final Long id) {
		return this.subOrganizationDAO.getSubOrganizationById(id);
	}


	/**
	 * Gets the sub organization dao.
	 *
	 * @return the sub organization dao
	 */
	public SubOrganizationDAO getSubOrganizationDAO() {
		return this.subOrganizationDAO;
	}


	/**
	 * Sets the sub organization dao.
	 *
	 * @param subOrganizationDAO
	 *            the new sub organization dao
	 */
	public void setSubOrganizationDAO(final SubOrganizationDAO subOrganizationDAO) {
		this.subOrganizationDAO = subOrganizationDAO;
	}

	/**
	 * Update sub organization.
	 *
	 * @param subOrganization
	 *            the sub organization
	 * @param updateCurrentUserCount
	 *            the update current user count
	 */
	public void updateSubOrganization(final SubOrganization subOrganization, final boolean updateCurrentUserCount) {
		final SubOrganization subOrganizationDomain = this.subOrganizationDAO.getSubOrganizationById(subOrganization.getId());
		if (updateCurrentUserCount) {
			// only for call from add user and delete user functionality.
			subOrganizationDomain.setCurrentUserCount(subOrganization.getCurrentUserCount());
		}
		subOrganizationDomain.setName(subOrganization.getName());
		subOrganizationDomain.setLastModifiedTimestamp(new Timestamp(System.currentTimeMillis()));
		this.subOrganizationDAO.updateSubOrganization(subOrganizationDomain);
	}

	/**
	 * Gets the all sub organizations.
	 *
	 * @return the all sub organizations
	 */
	public List<SubOrganization> getAllSubOrganizations() {
		return this.subOrganizationDAO.getAllSubOrganizations();

	}

	/**
	 * Delete sub organization.
	 *
	 * @param id
	 *            the id
	 */
	public void deleteSubOrganization(final Long id) {
		final List<User> userList = userDAO.getUserListBySubOrganization(id);
		if (userList != null && userList.size() > 0) {
			for (final User user : userList) {
				userDAO.deleteUser(user.getId());
			}
		}
		final List<Devices> devices = deviceConfigDAO.getDevices(id);
		if (devices != null) {
			for (final Devices device : devices) {
				deviceConfigDAO.deleteDevice(device.getId());
			}
		}
		final List<Grid> gridList = gridDao.getGridDetailsBySubOrgId(id);
		if (gridList != null) {
			for (final Grid grid : gridList) {
				gridDao.deleteGrid(grid.getId());
			}
		}
		this.subOrganizationDAO.deleteSubOrganization(id);

	}

	/**
	 * Update contract.
	 *
	 * @param subOrganization
	 *            the sub organization
	 * @return the string
	 */
	public String updateContract(final SubOrganization subOrganization) {
		final SubOrganization subOrganizationDomain = this.subOrganizationDAO.getSubOrganizationById(subOrganization.getId());
		if (subOrganizationDomain.getCurrentUserCount() >= subOrganization.getMaxUserCount()) {
			return "Maximum User Count should be greater than Current User Count.";
		}
		subOrganizationDomain.setLastModifiedTimestamp(new Timestamp(System.currentTimeMillis()));
		subOrganizationDomain.setName(subOrganization.getName());
		subOrganizationDomain.setMaxUserCount(subOrganization.getMaxUserCount());
		this.subOrganizationDAO.updateSubOrganization(subOrganizationDomain);
		return "success";
	}

	/**
	 * Gets the all user names.
	 *
	 * @param subOrganizationName
	 *            the sub organization name
	 * @return the all user names
	 */
	public List<String> getAllUserNames(final String subOrganizationName) {
		final List<User> userList = this.subOrganizationDAO.getAllUsers(subOrganizationName);
		final List<String> userNameList = new ArrayList<String>();
		if (userList != null && userList.size() > 0) {
			for (final User user : userList) {
				userNameList.add(user.getUsername());
			}
		}
		return userNameList;
	}

	public List<SubOrganization> getSuborganizationByBName(final String subOrganizationName) {
		return this.subOrganizationDAO.getSuborganizationByBName(subOrganizationName);
	}

	public List<SubOrganization> getSuborganizationByName(final SubOrganization subOrganizationName) {
		// return
		// this.subOrganizationDAO.getSuborganizationByBName(subOrganizationName);
		return null;
	}
}
