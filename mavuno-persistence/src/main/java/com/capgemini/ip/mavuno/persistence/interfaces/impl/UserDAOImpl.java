package com.capgemini.ip.mavuno.persistence.interfaces.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.capgemini.ip.mavuno.persistence.entity.Registration;
import com.capgemini.ip.mavuno.persistence.entity.User;
import com.capgemini.ip.mavuno.persistence.interfaces.BaseHibernateDAOSupport;
import com.capgemini.ip.mavuno.persistence.interfaces.UserDAO;
import com.capgemini.ip.mavuno.service.encryption.EncryptionService;

/**
 * The Class UserDAOImpl.
 */
@Repository
public class UserDAOImpl extends BaseHibernateDAOSupport implements UserDAO {

	/** The encryption service. */
	@Autowired
	EncryptionService encryptionService;


	/*
	 * (non-Javadoc)
	 *
	 * @see
	 * com.capgemini.ip.mavuno.persistence.interfaces.UserDAO#addUser(com.capgemini
	 * .ip.mavuno.persistence.entity.User)
	 */
	@Override
	public void addUser(final User user) {
		user.setPassword(this.encryptionService.encode(user.getPassword()));
		getHibernateTemplate().save(user);

	}

	/*
	 * (non-Javadoc)
	 *
	 * @see
	 * com.capgemini.ip.mavuno.persistence.interfaces.UserDAO#getUserByUsername
	 * (java.lang.String)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public User getUserByUsername(final String username) {
		final String str = "from User where deleteIndicator='N' and username = ?";
		final List<Object> queryParam = new ArrayList<Object>();
		queryParam.add(username);
		final List<User> userList = (List<User>) getHibernateTemplate().find(str, queryParam.toArray());

		if (userList != null && userList.size() > 0) {
			return userList.get(0);
		} else {
			return null;
		}

	}

	/*
	 * (non-Javadoc)
	 *
	 * @see
	 * com.capgemini.ip.mavuno.persistence.interfaces.UserDAO#getUserByEmailId
	 * (java.lang.String)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public User getUserByEmailId(final String emailId) {
		final String str = "from User where deleteIndicator='N' and emailId = ?";
		final List<Object> queryParam = new ArrayList<Object>();
		queryParam.add(emailId);
		final List<User> userList = (List<User>) getHibernateTemplate().find(str, queryParam.toArray());

		if (userList != null && userList.size() > 0) {
			return userList.get(0);
		} else {
			return null;
		}
	}

	/*
	 * (non-Javadoc)
	 *
	 * @see com.capgemini.ip.mavuno.persistence.interfaces.UserDAO#
	 * getUserListBySubOrganization(java.lang.Long)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public List<User> getUserListBySubOrganization(final Long subOrganizationId) {
		final String str = "from User where deleteIndicator='N' and subOrganization.id = ?";
		final List<Object> queryParam = new ArrayList<Object>();
		queryParam.add(subOrganizationId);
		return (List<User>) getHibernateTemplate().find(str, queryParam.toArray());
	}

	/*
	 * (non-Javadoc)
	 *
	 * @see
	 * com.capgemini.ip.mavuno.persistence.interfaces.UserDAO#deleteUser(java
	 * .lang.Long)
	 */
	@Override
	public void deleteUser(final Long id) {
		final User user = getUserById(id);
		getHibernateTemplate().delete(user);

	}

	/*
	 * (non-Javadoc)
	 *
	 * @see
	 * com.capgemini.ip.mavuno.persistence.interfaces.UserDAO#updateUser(com
	 * .capgemini.ip.mavuno.persistence.entity.User)
	 */
	@Override
	public void updateUser(final User user) {
		getHibernateTemplate().update(user);
	}

	/*
	 * (non-Javadoc)
	 *
	 * @see com.capgemini.ip.mavuno.authorization.dao.UserDAO#getAllUsers()
	 */
	@SuppressWarnings("unchecked")
	@Override
	public List<User> getAllUsers(final User user) {
		// TODO Auto-generated method stub
		if (user.getRole().getRoleName().equals("GLOBAL_ADMIN")) {
			final String str = "from User where deleteIndicator='N' ";
			final List<User> userList = (List<User>) getHibernateTemplate().find(str);
			return userList;
		} else {
			final String str = "from User where deleteIndicator='N' and subOrganization.organization.name = ? ";
			final List<Object> queryParam = new ArrayList<Object>();
			queryParam.add(user.getSubOrganization().getOrganization().getName());
			final List<User> userList = (List<User>) getHibernateTemplate().find(str, queryParam.toArray());
			if (userList != null && userList.size() > 0) {
				return userList;
			} else {
				return null;
			}
		}
	}

	/*
	 * (non-Javadoc)
	 *
	 * @see
	 * com.capgemini.ip.mavuno.authorization.dao.UserDAO#getUserById(java.lang
	 * .Long)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public User getUserById(final Long id) {
		try {
			final String str = "from User where deleteIndicator='N' and id = " + id;
			final List<User> userList = (List<User>) getHibernateTemplate().find(str);

			if (userList != null && userList.size() > 0) {
				return userList.get(0);
			}
		} catch (final Exception e) {
			logger.error("An error occurred in getUserById method : " + e.getMessage());
		}
		return null;
	}

	/*
	 * (non-Javadoc)
	 *
	 * @see
	 * com.capgemini.ip.mavuno.persistence.interfaces.UserDAO#getAdminUser(com
	 * .capgemini.ip.mavuno.persistence.entity.User)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public User getAdminUser(final User user) {
		final String str = "from User where deleteIndicator='N' and role.roleName='ADMIN' and subOrganization.organization.name = ? and subOrganization.name = ?";
		final List<Object> queryParam = new ArrayList<Object>();
		queryParam.add(user.getSubOrganization().getOrganization().getName());
		queryParam.add(user.getSubOrganization().getName());
		final List<User> userList = (List<User>) getHibernateTemplate().find(str, queryParam.toArray());
		if (userList != null && userList.size() > 0) {
			return userList.get(0);
		} else {
			return null;
		}
	}

	/*
	 * (non-Javadoc)
	 *
	 * @see
	 * com.capgemini.ip.mavuno.persistence.interfaces.UserDAO#getGlobalAdminUser
	 * ()
	 */
	@SuppressWarnings("unchecked")
	@Override
	public User getGlobalAdminUser() {
		final String str = "from User where deleteIndicator='N' and role.roleName='GLOBAL_ADMIN'";
		final List<User> userList = (List<User>) getHibernateTemplate().find(str);
		if (userList != null && userList.size() > 0) {
			return userList.get(0);
		} else {
			return null;
		}
	}

	@Override
	public boolean checkForExistingEmail(final Registration registration) {
		final String str = "from Registration where emailId =?";
		final List<Object> queryParam = new ArrayList<Object>();
		queryParam.add(registration.getEmailId());
		final List<Registration> register = (List<Registration>) getHibernateTemplate().find(str, queryParam.toArray());
		if (register != null && register.size() > 0) {
			final String emailId = registration.getEmailId();
			if (register.get(0).getEmailId().equals(emailId)) {
				return false;
			}
		}
		getHibernateTemplate().save(registration);
		return true;
	}

	@Override
	public void addExpirationURL(final User user) {
		final User userExp = getUserByUsername(user.getUsername());
		userExp.setExpirationLink(user.getExpirationLink());
		getHibernateTemplate().saveOrUpdate(userExp);

	}

	@Override
	public User getUserByExpirationURL(final String expirationUrl) {
		final String str = "from User where expirationLink = ?";
		final List<Object> queryParam = new ArrayList<Object>();
		queryParam.add(expirationUrl);

		final List<User> userList = (List<User>) getHibernateTemplate().find(str, queryParam.toArray());
		if (userList != null && userList.size() > 0) {
			return userList.get(0);
		} else {
			return null;
		}
	}
}
