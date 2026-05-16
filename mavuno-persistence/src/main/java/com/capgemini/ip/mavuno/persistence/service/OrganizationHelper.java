package com.capgemini.ip.mavuno.persistence.service;

import java.sql.Timestamp;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.capgemini.ip.mavuno.persistence.entity.Organization;

/**
 * The Class OrganizationHelper.
 */
@Service
public class OrganizationHelper {

    /** The organization service. */
    @Autowired
    private OrganizationService organizationService;

    /**
     * Adds the organization.
     *
     * @param organization
     *            the organization
     */
    public void addOrganization(final Organization organization) {
        organization.setDeleteIndicator(false);
        organization.setCreationTimeStamp(new Timestamp(System.currentTimeMillis()));
        organization.setLastModifiedTime(new Timestamp(System.currentTimeMillis()));
        this.organizationService.addOrganization(organization);
    }

    /**
     * Gets the organizations.
     *
     * @return the organizations
     */
    public List<Organization> getOrganizations() {
        return this.organizationService.getOrganizations();
    }

    /**
     * Gets the organization by id.
     *
     * @param organizationId
     *            the organization id
     * @return the organization by id
     */
    public Organization getOrganizationById(final Long organizationId) {
        return this.organizationService.getOrganizationById(organizationId);
    }

    /**
     * Delete organization.
     *
     * @param id
     *            the id
     */
    public void deleteOrganization(final String id) {
        this.organizationService.deleteOrganization(Long.parseLong(id));

    }

    /**
     * Update organization.
     *
     * @param organization
     *            the organization
     */
    public void updateOrganization(final Organization organization) {
        final Organization orgDomain = this.organizationService.getOrganizationById(organization.getId());
        orgDomain.setLastModifiedTime(new Timestamp(System.currentTimeMillis()));
        orgDomain.setName(organization.getName());
        this.organizationService.updateOrganization(orgDomain);
    }

}
