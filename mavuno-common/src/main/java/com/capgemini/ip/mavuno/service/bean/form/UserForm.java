package com.capgemini.ip.mavuno.service.bean.form;

/**
 * The Class UserForm.
 */
public class UserForm {

    /** The username. */
    private String username;

    /** The password. */
    private String password;

    /** The firstname. */
    private String firstname;

    /** The lastname. */
    private String lastname;

    /** The email id. */
    private String emailId;

    /** The role. */
    private String role;

    /** The organization. */
    private Long organization;

    /** The sub organization. */
    private Long subOrganization;

    /** The confirm password. */
    private String confirmPassword;

    /** The max user count. */
    private int maxUserCount;

    /** The comments. */
    private String comments;

    /**
     * Gets the max user count.
     *
     * @return the max user count
     */
    public int getMaxUserCount() {
        return maxUserCount;
    }


    /**
     * Sets the max user count.
     *
     * @param maxUserCount
     *            the new max user count
     */
    public void setMaxUserCount(final int maxUserCount) {
        this.maxUserCount = maxUserCount;
    }


    /**
     * Gets the confirm password.
     *
     * @return the confirm password
     */
    public String getConfirmPassword() {
        return this.confirmPassword;
    }


    /**
     * Gets the sub organization.
     *
     * @return the subOrganization
     */
    public Long getSubOrganization() {
        return this.subOrganization;
    }

    /**
     * Sets the sub organization.
     *
     * @param subOrganization
     *            the subOrganization to set
     */
    public void setSubOrganization(final Long subOrganization) {
        this.subOrganization = subOrganization;
    }

    /**
     * Gets the organization.
     *
     * @return the organization
     */
    public Long getOrganization() {
        return this.organization;
    }

    /**
     * Sets the organization.
     *
     * @param organization
     *            the organization to set
     */
    public void setOrganization(final Long organization) {
        this.organization = organization;
    }

    /**
     * Gets the role.
     *
     * @return the role
     */
    public String getRole() {
        return this.role;
    }

    /**
     * Sets the role.
     *
     * @param role
     *            the role to set
     */
    public void setRole(final String role) {
        this.role = role;
    }

    /**
     * Gets the email id.
     *
     * @return the emailId
     */
    public String getEmailId() {
        return this.emailId;
    }

    /**
     * Sets the email id.
     *
     * @param emailId
     *            the emailId to set
     */
    public void setEmailId(final String emailId) {
        this.emailId = emailId;
    }


    /**
     * Gets the firstname.
     *
     * @return the firstname
     */
    public String getFirstname() {
        return this.firstname;
    }


    /**
     * Sets the firstname.
     *
     * @param firstname
     *            the firstname to set
     */
    public void setFirstname(final String firstname) {
        this.firstname = firstname;
    }


    /**
     * Gets the lastname.
     *
     * @return the lastname
     */
    public String getLastname() {
        return this.lastname;
    }


    /**
     * Sets the lastname.
     *
     * @param lastname
     *            the lastname to set
     */
    public void setLastname(final String lastname) {
        this.lastname = lastname;
    }


    /**
     * Gets the username.
     *
     * @return the username
     */
    public String getUsername() {
        return this.username;
    }


    /**
     * Sets the username.
     *
     * @param username
     *            the username to set
     */
    public void setUsername(final String username) {
        this.username = username;
    }


    /**
     * Gets the password.
     *
     * @return the password
     */
    public String getPassword() {
        return this.password;
    }

    /**
     * Sets the password.
     *
     * @param password
     *            the password to set
     */
    public void setPassword(final String password) {
        this.password = password;
    }

    /**
     * Sets the confirm password.
     *
     * @param confirmPassword
     *            the new confirm password
     */
    public void setConfirmPassword(final String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }


    /**
     * @return the comments
     */
    public String getComments() {
        return comments;
    }


    /**
     * @param comments
     *            the comments to set
     */
    public void setComments(final String comments) {
        this.comments = comments;
    }
}
