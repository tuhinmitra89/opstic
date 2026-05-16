package com.capgemini.ip.mavuno.persistence.interfaces;

import java.util.List;

import com.capgemini.ip.mavuno.persistence.entity.Organization;

/**
 * The Interface OrganizationDAO.
 */
public interface OrganizationDAO {

    /**
     * Adds the organization.
     *
     * @param organization
     *            the organization
     */
    public void addOrganization(Organization organization);

    /**
     * Gets the all organizations.
     *
     * @return the all organizations
     */
    public List<Organization> getAllOrganizations();

    /**
     * Delete organization.
     *
     * @param id
     *            the id
     */
    public void deleteOrganization(Long id);

    /**
     * Update organization.
     *
     * @param organization
     *            the organization
     */
    public void updateOrganization(Organization organization);

    /**
     * Gets the organization by id.
     *
     * @param id
     *            the id
     * @return the organization by id
     */
    public Organization getOrganizationById(Long id);

}
