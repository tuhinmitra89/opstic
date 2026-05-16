package com.capgemini.ip.mavuno.persistence.interfaces.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.capgemini.ip.mavuno.persistence.entity.SubOrganization;
import com.capgemini.ip.mavuno.persistence.entity.User;
import com.capgemini.ip.mavuno.persistence.interfaces.BaseHibernateDAOSupport;
import com.capgemini.ip.mavuno.persistence.interfaces.SubOrganizationDAO;

/**
 * The Class SubOrganizationDAOImpl.
 */
@Repository
public class SubOrganizationDAOImpl extends BaseHibernateDAOSupport implements SubOrganizationDAO {

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.capgemini.ip.mavuno.persistence.interfaces.SubOrganizationDAO#
	 * addSubOrganization
	 * (com.capgemini.ip.mavuno.persistence.entity.SubOrganization)
	 */
	@Override
	public void addSubOrganization(final SubOrganization subOrganization) {
		getHibernateTemplate().save(subOrganization);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.capgemini.ip.mavuno.persistence.interfaces.SubOrganizationDAO#
	 * getAllSubOrganizationsByOrgId(java.lang.Long)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public List<SubOrganization> getAllSubOrganizationsByOrgId(final Long organizationId) {
		final String str = "from SubOrganization where deleteIndicator='N' and organization.id= ?";
		final List<Object> queryParam = new ArrayList<Object>();
		queryParam.add(organizationId);
		return (List<SubOrganization>) getHibernateTemplate().find(str, queryParam.toArray());
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.capgemini.ip.mavuno.persistence.interfaces.SubOrganizationDAO#
	 * deleteSubOrganization(java.lang.Long)
	 */
	@Override
	public void deleteSubOrganization(final Long id) {
		final SubOrganization subOrganization = getSubOrganizationById(id);
		getHibernateTemplate().delete(subOrganization);

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.capgemini.ip.mavuno.persistence.interfaces.SubOrganizationDAO#
	 * updateSubOrganization
	 * (com.capgemini.ip.mavuno.persistence.entity.SubOrganization)
	 */
	@Override
	public void updateSubOrganization(final SubOrganization subOrganization) {
		getHibernateTemplate().update(subOrganization);

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.capgemini.ip.mavuno.persistence.interfaces.SubOrganizationDAO#
	 * getSubOrganizationById(java.lang.Long)
	 */
	@Override
	public SubOrganization getSubOrganizationById(final Long id) {
		final String str = "from SubOrganization where deleteIndicator='N' and id = ?";
		final List<Object> queryParam = new ArrayList<Object>();
		queryParam.add(id);
		final List<SubOrganization> suOrgList = (List<SubOrganization>) getHibernateTemplate().find(str, queryParam.toArray());

		if (suOrgList != null && suOrgList.size() > 0) {
			return suOrgList.get(0);
		} else {
			return null;
		}

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.capgemini.ip.mavuno.persistence.interfaces.SubOrganizationDAO#
	 * getAllSubOrganizations()
	 */
	@Override
	public List<SubOrganization> getAllSubOrganizations() {
		final String str = "from SubOrganization where deleteIndicator='N'";
		final List<SubOrganization> suOrgList = (List<SubOrganization>) getHibernateTemplate().find(str);
		return suOrgList;


	}


	/*
	 * (non-Javadoc)
	 * 
	 * @see com.capgemini.ip.mavuno.persistence.interfaces.SubOrganizationDAO#
	 * getDefaultSeleniumLink(java.lang.String)
	 */
	@Override
	public List<SubOrganization> getSubOrganisationList(final String subOrganizationName) {
		final String str = "from SubOrganization where deleteIndicator='N' and name = ?";
		final List<Object> queryParam = new ArrayList<Object>();
		queryParam.add(subOrganizationName);
		final List<SubOrganization> suOrgList = (List<SubOrganization>) getHibernateTemplate().find(str, queryParam.toArray());
		if (suOrgList != null && suOrgList.size() > 0) {
			return suOrgList;
		} else {
			return null;
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.capgemini.ip.mavuno.persistance.service.SubOrganizationDAO#
	 * getAllUserNames(java.lang.String)
	 */
	@Override
	public List<User> getAllUsers(final String subOrganizationName) {
		final String str = "from User where deleteIndicator='N' and subOrganization.name = ?";
		final List<Object> queryParam = new ArrayList<Object>();
		queryParam.add(subOrganizationName);
		final List<User> userList = (List<User>) getHibernateTemplate().find(str, queryParam.toArray());
		if (userList != null && userList.size() > 0) {
			return userList;
		} else {
			return null;
		}
	}

	@Override
	public List<SubOrganization> getSuborganizationByBName(final String subOrganization) {
		final String queryString = "from SubOrganization where name='" + subOrganization + "'";
		final List<SubOrganization> suOrgList = (List<SubOrganization>) getHibernateTemplate().find(queryString);
		return suOrgList;
	}

	@Override
	public List<SubOrganization> getSuborganizationByName(final SubOrganization subOrganization) {
		final String queryString = "from SubOrganization where name='" + subOrganization.getName() + "'";
		final List<SubOrganization> suOrgList = (List<SubOrganization>) getHibernateTemplate().find(queryString);
		return suOrgList;
	}
}
