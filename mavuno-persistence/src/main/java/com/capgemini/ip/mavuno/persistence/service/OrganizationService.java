package com.capgemini.ip.mavuno.persistence.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.capgemini.ip.mavuno.persistence.entity.Organization;
import com.capgemini.ip.mavuno.persistence.entity.SubOrganization;
import com.capgemini.ip.mavuno.persistence.interfaces.OrganizationDAO;
import com.capgemini.ip.mavuno.persistence.interfaces.SubOrganizationDAO;

/**
 * The Class OrganizationService.
 */
@Service
public class OrganizationService {

	/** The organization dao. */
	@Autowired
	private OrganizationDAO organizationDAO;

	private SubOrganizationDAO subOrganizationDAO;

	/**
	 * Gets the organization dao.
	 *
	 * @return the organization dao
	 */
	public OrganizationDAO getOrganizationDAO() {
		return this.organizationDAO;
	}

	/**
	 * Sets the organization dao.
	 *
	 * @param organizationDAO
	 *            the new organization dao
	 */
	public void setOrganizationDAO(final OrganizationDAO organizationDAO) {
		this.organizationDAO = organizationDAO;
	}

	/**
	 * Adds the organization.
	 *
	 * @param organization
	 *            the organization
	 */
	public void addOrganization(final Organization organization) {
		this.organizationDAO.addOrganization(organization);
	}

	/**
	 * Gets the organizations.
	 *
	 * @return the organizations
	 */
	public List<Organization> getOrganizations() {
		return this.organizationDAO.getAllOrganizations();
	}


	/**
	 * Gets the organization by id.
	 *
	 * @param id
	 *            the id
	 * @return the organization by id
	 */
	public Organization getOrganizationById(final Long id) {
		return this.organizationDAO.getOrganizationById(id);
	}


	/**
	 * Delete organization.
	 *
	 * @param id
	 *            the id
	 */
	public void deleteOrganization(final Long id) {
		final List<SubOrganization> subOrganizationList = subOrganizationDAO.getAllSubOrganizationsByOrgId(id);
		if (subOrganizationList != null && subOrganizationList.size() > 0) {
			for (final SubOrganization subOrganization : subOrganizationList) {
				subOrganizationDAO.deleteSubOrganization(subOrganization.getId());
			}
		}
		this.organizationDAO.deleteOrganization(id);
	}

	/**
	 * Update organization.
	 *
	 * @param organization
	 *            the organization
	 */
	public void updateOrganization(final Organization organization) {
		this.organizationDAO.updateOrganization(organization);

	}

}
