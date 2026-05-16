package com.capgemini.ip.mavuno.persistence.interfaces;

import java.util.List;

import com.capgemini.ip.mavuno.persistence.entity.SubOrganization;
import com.capgemini.ip.mavuno.persistence.entity.User;

/**
 * The Interface SubOrganizationDAO.
 */
public interface SubOrganizationDAO {

	/**
	 * Adds the sub organization.
	 *
	 * @param subOrganization
	 *            the sub organization
	 */
	public void addSubOrganization(SubOrganization subOrganization);

	/**
	 * Gets the all sub organizations by org id.
	 *
	 * @param organizationId
	 *            the organization id
	 * @return the all sub organizations by org id
	 */
	public List<SubOrganization> getAllSubOrganizationsByOrgId(Long organizationId);

	/**
	 * Delete sub organization.
	 *
	 * @param id
	 *            the id
	 */
	public void deleteSubOrganization(Long id);

	/**
	 * Update sub organization.
	 *
	 * @param subOrganization
	 *            the sub organization
	 */
	public void updateSubOrganization(SubOrganization subOrganization);

	/**
	 * Gets the sub organization by id.
	 *
	 * @param id
	 *            the id
	 * @return the sub organization by id
	 */
	public SubOrganization getSubOrganizationById(Long id);

	/**
	 * Gets the all sub organizations.
	 *
	 * @return the all sub organizations
	 */
	public List<SubOrganization> getAllSubOrganizations();

	/**
	 * Gets the default selenium link.
	 *
	 * @param subOrganizationName
	 *            the sub organization name
	 * @return the default selenium link
	 */
	public List<SubOrganization> getSubOrganisationList(String subOrganizationName);

	/**
	 * Gets the all users.
	 *
	 * @param subOrganizationName
	 *            the sub organization name
	 * @return the all users
	 */
	public List<User> getAllUsers(String subOrganizationName);

	public List<SubOrganization> getSuborganizationByBName(String subOrganization);

	public List<SubOrganization> getSuborganizationByName(final SubOrganization subOrganizationName);

}
