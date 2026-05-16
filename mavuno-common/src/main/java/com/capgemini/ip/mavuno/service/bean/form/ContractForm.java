package com.capgemini.ip.mavuno.service.bean.form;

/**
 * The Class ContractForm.
 */
public class ContractForm {

    /** The organization. */
    private Long organization;

    /** The sub organization. */
    private Long subOrganization;

    /** The default selenium link. */
    private String defaultSeleniumLink;

    /** The user capacity. */
    private int userCapacity;

    /**
     * Gets the organization.
     *
     * @return the organization
     */
    public Long getOrganization() {
        return organization;
    }

    /**
     * Sets the organization.
     *
     * @param organization
     *            the new organization
     */
    public void setOrganization(Long organization) {
        this.organization = organization;
    }

    /**
     * Gets the sub organization.
     *
     * @return the sub organization
     */
    public Long getSubOrganization() {
        return subOrganization;
    }

    /**
     * Sets the sub organization.
     *
     * @param subOrganization
     *            the new sub organization
     */
    public void setSubOrganization(Long subOrganization) {
        this.subOrganization = subOrganization;
    }

    /**
     * Gets the default selenium link.
     *
     * @return the default selenium link
     */
    public String getDefaultSeleniumLink() {
        return defaultSeleniumLink;
    }

    /**
     * Sets the default selenium link.
     *
     * @param defaultSeleniumLink
     *            the new default selenium link
     */
    public void setDefaultSeleniumLink(String defaultSeleniumLink) {
        this.defaultSeleniumLink = defaultSeleniumLink;
    }

    /**
     * Gets the user capacity.
     *
     * @return the user capacity
     */
    public int getUserCapacity() {
        return userCapacity;
    }

    /**
     * Sets the user capacity.
     *
     * @param userCapacity
     *            the new user capacity
     */
    public void setUserCapacity(int userCapacity) {
        this.userCapacity = userCapacity;
    }

}
