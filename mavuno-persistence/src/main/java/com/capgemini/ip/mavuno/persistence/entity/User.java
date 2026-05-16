package com.capgemini.ip.mavuno.persistence.entity;

import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.codehaus.jackson.annotate.JsonBackReference;
import org.hibernate.annotations.Type;

/**
 * The Class User.
 */
@Entity
@Table(name = "APPUSER")
public class User {

    /** The id. */
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "USER_ID", insertable = true, nullable = false)
    private Long id;

    /** The username. */
    @Column(name = "USER_NAME", insertable = true, nullable = false, length = 10)
    private String username;

    /** The firstname. */
    @Column(name = "FIRST_NAME", insertable = true, nullable = false, length = 100)
    private String firstname;


    /** The lastname. */
    @Column(name = "LAST_NAME", insertable = true, nullable = false, length = 100)
    private String lastname;


    /** The email id. */
    @Column(name = "EMAIL_ID", insertable = true, nullable = false, length = 100)
    private String emailId;

    /** The password. */
    @Column(name = "PASSWORD", insertable = true, nullable = false, length = 100)
    private String password;

    /** The session id. */
    @Column(name = "SESSIONID", insertable = true, nullable = true, length = 100)
    private String sessionId;

    /** The login attempt count. */
    @Column(name = "LOGIN_ATTEMPT_COUNT", insertable = true, nullable = false)
    private int loginAttemptCount = 0;

    /** The last login timestamp. */
    @Column(name = "LAST_LOGIN_DATE_TIME", insertable = true)
    private Timestamp lastLoginTimestamp;

    /** The login indicator. */
    @Column(name = "LOGIN_IND", insertable = true, nullable = false)
    @Type(type = "yes_no")
    private boolean loginIndicator = false;

    /** The lock indicator. */
    @Column(name = "LOCK_IND", insertable = true, nullable = false)
    @Type(type = "yes_no")
    private boolean lockIndicator = false;

    /** The account lock timestamp. */
    @Column(name = "LOCKED_DATE_TIME", insertable = true)
    private Timestamp accountLockTimestamp;

    /** The account unlock timestamp. */
    @Column(name = "ACCOUNT_UNLOCK_TIMESTAMP", insertable = true)
    private Timestamp accountUnlockTimestamp;

    /** The otp link indicator. */
    @Column(name = "OTP_IND", insertable = true, nullable = false)
    @Type(type = "yes_no")
    private boolean otpLinkIndicator = false;

    /** The otp link requested time. */
    @Column(name = "OTP_LINK_REQUESTED_TIMESTAMP", insertable = true)
    private Timestamp otpLinkRequestedTime;

    /** The otp link generated time. */
    @Column(name = "OTP_LINK_GENERATED_TIMESTAMP", insertable = true)
    private Timestamp otpLinkGeneratedTime;

    /** The delete indicator. */
    @Column(name = "DELETE_IND", insertable = true, nullable = false)
    @Type(type = "yes_no")
    private boolean deleteIndicator = false;

    /** The creation timestamp. */
    @Column(name = "USER_CREATION_TIMESTAMP", insertable = true)
    private Timestamp creationTimestamp = new Timestamp(System.currentTimeMillis());

    /** The last modified timestamp. */
    @Column(name = "LAST_MODIFIED_TIMESTAMP", insertable = true)
    private Timestamp lastModifiedTimestamp = new Timestamp(System.currentTimeMillis());

    /** The sub organization. */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinTable(name = "SUB_ORG_USER_XREF", joinColumns = {@JoinColumn(name = "USER_ID")}, inverseJoinColumns = {@JoinColumn(name = "SUB_ORG_ID")})
    @JsonBackReference
    private SubOrganization subOrganization;

    /** The role. */
    @OneToOne(fetch = FetchType.EAGER)
    @JoinTable(name = "USER_ROLES", joinColumns = @JoinColumn(name = "USER_ID"), inverseJoinColumns = @JoinColumn(name = "ROLE_ID"))
    @JsonBackReference
    private Role role;

    @Column(name = "EXPIRATION_LINK", insertable = true, nullable = true, length = 120)
    private String expirationLink;

    /** The user login flag. */
    @Transient
    private boolean userLoginFlag = true;

    /** The error. */
    @Transient
    private String error;

    /** The comments */
    @Transient
    private String comments;

    @Transient
    private String language;

    /**
     * @return the language
     */
    public String getLanguage() {
        return this.language;
    }

    /**
     * @param language
     *            the language to set
     */
    public void setLanguage(final String language) {
        this.language = language;
    }

    /**
     * @return the expirationLink
     */
    public String getExpirationLink() {
        return this.expirationLink;
    }

    /**
     * @param expirationLink
     *            the expirationLink to set
     */
    public void setExpirationLink(final String expirationLink) {
        this.expirationLink = expirationLink;
    }


    /**
     * Checks if is user login flag.
     * 
     * @return true, if is user login flag
     */
    public boolean isUserLoginFlag() {
        return userLoginFlag;
    }

    /**
     * Sets the user login flag.
     * 
     * @param userLoginFlag
     *            the new user login flag
     */
    public void setUserLoginFlag(final boolean userLoginFlag) {
        this.userLoginFlag = userLoginFlag;
    }

    /**
     * Gets the id.
     * 
     * @return the id
     */
    public Long getId() {
        return this.id;
    }

    /**
     * Sets the id.
     * 
     * @param id
     *            the id to set
     */
    public void setId(final Long id) {
        this.id = id;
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
     * Gets the login attempt count.
     * 
     * @return the loginAttemptCount
     */
    public int getLoginAttemptCount() {
        return this.loginAttemptCount;
    }

    /**
     * Sets the login attempt count.
     * 
     * @param loginAttemptCount
     *            the loginAttemptCount to set
     */
    public void setLoginAttemptCount(final int loginAttemptCount) {
        this.loginAttemptCount = loginAttemptCount;
    }

    /**
     * Gets the last login timestamp.
     * 
     * @return the lastLoginTimestamp
     */
    public Timestamp getLastLoginTimestamp() {
        return this.lastLoginTimestamp;
    }

    /**
     * Sets the last login timestamp.
     * 
     * @param lastLoginTimestamp
     *            the lastLoginTimestamp to set
     */
    public void setLastLoginTimestamp(final Timestamp lastLoginTimestamp) {
        this.lastLoginTimestamp = lastLoginTimestamp;
    }

    /**
     * Checks if is login indicator.
     * 
     * @return the loginIndicator
     */
    public boolean isLoginIndicator() {
        return this.loginIndicator;
    }

    /**
     * Sets the login indicator.
     * 
     * @param loginIndicator
     *            the loginIndicator to set
     */
    public void setLoginIndicator(final boolean loginIndicator) {
        this.loginIndicator = loginIndicator;
    }

    /**
     * Checks if is lock indicator.
     * 
     * @return the lockIndicator
     */
    public boolean isLockIndicator() {
        return this.lockIndicator;
    }

    /**
     * Sets the lock indicator.
     * 
     * @param lockIndicator
     *            the lockIndicator to set
     */
    public void setLockIndicator(final boolean lockIndicator) {
        this.lockIndicator = lockIndicator;
    }

    /**
     * Gets the account lock timestamp.
     * 
     * @return the accountLockTimestamp
     */
    public Timestamp getAccountLockTimestamp() {
        return this.accountLockTimestamp;
    }

    /**
     * Sets the account lock timestamp.
     * 
     * @param accountLockTimestamp
     *            the accountLockTimestamp to set
     */
    public void setAccountLockTimestamp(final Timestamp accountLockTimestamp) {
        this.accountLockTimestamp = accountLockTimestamp;
    }

    /**
     * Gets the account unlock timestamp.
     * 
     * @return the accountUnlockTimestamp
     */
    public Timestamp getAccountUnlockTimestamp() {
        return this.accountUnlockTimestamp;
    }

    /**
     * Sets the account unlock timestamp.
     * 
     * @param accountUnlockTimestamp
     *            the accountUnlockTimestamp to set
     */
    public void setAccountUnlockTimestamp(final Timestamp accountUnlockTimestamp) {
        this.accountUnlockTimestamp = accountUnlockTimestamp;
    }

    /**
     * Checks if is otp link indicator.
     * 
     * @return the otpLinkIndicator
     */
    public boolean isOtpLinkIndicator() {
        return this.otpLinkIndicator;
    }

    /**
     * Sets the otp link indicator.
     * 
     * @param otpLinkIndicator
     *            the otpLinkIndicator to set
     */
    public void setOtpLinkIndicator(final boolean otpLinkIndicator) {
        this.otpLinkIndicator = otpLinkIndicator;
    }

    /**
     * Gets the otp link requested time.
     * 
     * @return the otpLinkRequestedTime
     */
    public Timestamp getOtpLinkRequestedTime() {
        return this.otpLinkRequestedTime;
    }

    /**
     * Sets the otp link requested time.
     * 
     * @param otpLinkRequestedTime
     *            the otpLinkRequestedTime to set
     */
    public void setOtpLinkRequestedTime(final Timestamp otpLinkRequestedTime) {
        this.otpLinkRequestedTime = otpLinkRequestedTime;
    }

    /**
     * Gets the otp link generated time.
     * 
     * @return the otpLinkGeneratedTime
     */
    public Timestamp getOtpLinkGeneratedTime() {
        return this.otpLinkGeneratedTime;
    }

    /**
     * Sets the otp link generated time.
     * 
     * @param otpLinkGeneratedTime
     *            the otpLinkGeneratedTime to set
     */
    public void setOtpLinkGeneratedTime(final Timestamp otpLinkGeneratedTime) {
        this.otpLinkGeneratedTime = otpLinkGeneratedTime;
    }

    /**
     * Checks if is delete indicator.
     * 
     * @return the deleteIndicator
     */
    public boolean isDeleteIndicator() {
        return this.deleteIndicator;
    }

    /**
     * Sets the delete indicator.
     * 
     * @param deleteIndicator
     *            the deleteIndicator to set
     */
    public void setDeleteIndicator(final boolean deleteIndicator) {
        this.deleteIndicator = deleteIndicator;
    }

    /**
     * Gets the creation timestamp.
     * 
     * @return the creationTimestamp
     */
    public Timestamp getCreationTimestamp() {
        return this.creationTimestamp;
    }

    /**
     * Sets the creation timestamp.
     * 
     * @param creationTimestamp
     *            the creationTimestamp to set
     */
    public void setCreationTimestamp(final Timestamp creationTimestamp) {
        this.creationTimestamp = creationTimestamp;
    }

    /**
     * Gets the last modified timestamp.
     * 
     * @return the lastModifiedTimestamp
     */
    public Timestamp getLastModifiedTimestamp() {
        return this.lastModifiedTimestamp;
    }

    /**
     * Sets the last modified timestamp.
     * 
     * @param lastModifiedTimestamp
     *            the lastModifiedTimestamp to set
     */
    public void setLastModifiedTimestamp(final Timestamp lastModifiedTimestamp) {
        this.lastModifiedTimestamp = lastModifiedTimestamp;
    }

    /**
     * Gets the sub organization.
     * 
     * @return the sub organization
     */
    public SubOrganization getSubOrganization() {
        return this.subOrganization;
    }

    /**
     * Sets the sub organization.
     * 
     * @param subOrganization
     *            the new sub organization
     */
    public void setSubOrganization(final SubOrganization subOrganization) {
        this.subOrganization = subOrganization;
    }

    /**
     * Gets the role.
     * 
     * @return the role
     */
    public Role getRole() {
        return this.role;
    }

    /**
     * Sets the role.
     * 
     * @param role
     *            the new role
     */
    public void setRole(final Role role) {
        this.role = role;
    }

    /**
     * Gets the session id.
     * 
     * @return the session id
     */
    public String getSessionId() {
        return sessionId;
    }

    /**
     * Sets the session id.
     * 
     * @param sessionId
     *            the new session id
     */
    public void setSessionId(final String sessionId) {
        this.sessionId = sessionId;
    }

    /**
     * Gets the error.
     * 
     * @return the error
     */
    public String getError() {
        return error;
    }

    /**
     * Sets the error.
     * 
     * @param error
     *            the new error
     */
    public void setError(final String error) {
        this.error = error;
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
