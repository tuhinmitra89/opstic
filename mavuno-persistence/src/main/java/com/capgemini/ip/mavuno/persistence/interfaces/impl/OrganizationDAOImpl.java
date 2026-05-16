package com.capgemini.ip.mavuno.persistence.interfaces.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.capgemini.ip.mavuno.persistence.entity.Organization;
import com.capgemini.ip.mavuno.persistence.interfaces.BaseHibernateDAOSupport;
import com.capgemini.ip.mavuno.persistence.interfaces.OrganizationDAO;

/**
 * The Class OrganizationDAOImpl.
 */
@Repository
public class OrganizationDAOImpl extends BaseHibernateDAOSupport implements OrganizationDAO {

    /*
     * (non-Javadoc)
     * 
     * @see com.capgemini.ip.mavuno.persistence.interfaces.OrganizationDAO#
     * addOrganization(com.capgemini.ip.mavuno.persistence.entity.Organization)
     */
    @Override
    public void addOrganization(final Organization organization) {
        getHibernateTemplate().save(organization);
    }

    /*
     * (non-Javadoc)
     * 
     * @see com.capgemini.ip.mavuno.persistence.interfaces.OrganizationDAO#
     * getAllOrganizations()
     */
    @Override
    public List<Organization> getAllOrganizations() {
        return (List<Organization>) getHibernateTemplate().find("from Organization where deleteIndicator='N'");
    }

    /*
     * (non-Javadoc)
     * 
     * @see com.capgemini.ip.mavuno.persistence.interfaces.OrganizationDAO#
     * deleteOrganization(java.lang.Long)
     */
    @Override
    public void deleteOrganization(final Long id) {
        final Organization orgDomain = getOrganizationById(id);
        getHibernateTemplate().delete(orgDomain);
    }

    /*
     * (non-Javadoc)
     * 
     * @see com.capgemini.ip.mavuno.persistence.interfaces.OrganizationDAO#
     * updateOrganization
     * (com.capgemini.ip.mavuno.persistence.entity.Organization)
     */
    @Override
    public void updateOrganization(final Organization organization) {
        getHibernateTemplate().update(organization);

    }

    /*
     * (non-Javadoc)
     * 
     * @see com.capgemini.ip.mavuno.persistence.interfaces.OrganizationDAO#
     * getOrganizationById(java.lang.Long)
     */
    @Override
    public Organization getOrganizationById(final Long id) {
        final String str = "from Organization where deleteIndicator='N' and id= ?";
        final List<Object> queryParam = new ArrayList<Object>();
        queryParam.add(id);
        final List<Organization> organizationList = (List<Organization>) getHibernateTemplate().find(str, queryParam.toArray());

        if (organizationList != null && organizationList.size() > 0) {
            return organizationList.get(0);
        } else {
            return null;
        }

    }

}
