package com.capgemini.ip.mavuno.service.bean.form;

/**
 * The Class SubOrganizationForm.
 */
public class SubOrganizationForm {

	private String name;
	private Long organizationId;

	/**
	 * Gets the name.
	 *
	 * @return the name
	 */
	public String getName() {
		return this.name;
	}

	/**
	 * Sets the name.
	 *
	 * @param name
	 *            the name to set
	 */
	public void setName(final String name) {
		this.name = name;
	}

	/**
	 * Gets the organization id.
	 *
	 * @return the organizationId
	 */
	public Long getOrganizationId() {
		return this.organizationId;
	}

	/**
	 * Sets the organization id.
	 *
	 * @param organizationId
	 *            the organizationId to set
	 */
	public void setOrganizationId(final Long organizationId) {
		this.organizationId = organizationId;
	}
}
