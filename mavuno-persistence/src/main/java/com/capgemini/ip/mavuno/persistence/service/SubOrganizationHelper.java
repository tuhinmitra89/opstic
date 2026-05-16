package com.capgemini.ip.mavuno.persistence.service;

import java.sql.Timestamp;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.capgemini.ip.mavuno.persistence.entity.SubOrganization;
import com.capgemini.ip.mavuno.service.bean.form.SubOrganizationForm;

/**
 * The Class SubOrganizationHelper.
 */
@Service
public class SubOrganizationHelper {

	/** The sub organization service. */
	@Autowired
	private SubOrganizationService subOrganizationService;

	/** The organization service. */
	@Autowired
	private OrganizationService organizationService;


	/**
	 * Adds the sub organization.
	 *
	 * @param subOrganizationForm
	 *            the sub organization form
	 */
	public void addSubOrganization(final SubOrganizationForm subOrganizationForm) {

		final SubOrganization subOrganization = new SubOrganization();
		subOrganization.setName(subOrganizationForm.getName());
		subOrganization.setOrganization(this.organizationService.getOrganizationById(subOrganizationForm.getOrganizationId()));
		subOrganization.setDeleteIndicator(false);
		subOrganization.setMaxUserCount(0);
		subOrganization.setCurrentUserCount(0);
		subOrganization.setCreationTimestamp(new Timestamp(System.currentTimeMillis()));
		subOrganization.setLastModifiedTimestamp(new Timestamp(System.currentTimeMillis()));
		this.subOrganizationService.addSubOrganization(subOrganization);
	}


	/**
	 * Gets the sub organizations.
	 *
	 * @return the sub organizations
	 */
	public List<SubOrganization> getSubOrganizations() {
		return this.subOrganizationService.getAllSubOrganizations();
	}


	/**
	 * Delete sub organization.
	 *
	 * @param id
	 *            the id
	 */
	public void deleteSubOrganization(final Long id) {
		this.subOrganizationService.deleteSubOrganization(id);
	}


	/**
	 * Gets the sub organization by id.
	 *
	 * @param id
	 *            the id
	 * @return the sub organization by id
	 */
	public SubOrganization getSubOrganizationById(final Long id) {
		return this.subOrganizationService.getSubOrganizationById(id);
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
		this.subOrganizationService.updateSubOrganization(subOrganization, updateCurrentUserCount);

	}

	/**
	 * Update contract.
	 *
	 * @param subOrganization
	 *            the sub organization
	 * @return the string
	 */
	public String updateContract(final SubOrganization subOrganization) {
		return this.subOrganizationService.updateContract(subOrganization);

	}

	public List<SubOrganization> getSubOrganizationByName(final String subOrganizationName) {
		return this.subOrganizationService.getSuborganizationByBName(subOrganizationName);

	}

}
