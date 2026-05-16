package com.capgemini.ip.mavuno.persistence.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "REGISTRATION")
public class Registration {
    /** The id. */
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "USER_ID", insertable = true, nullable = false)
    private Long id;

    /** The firstname. */
    @Column(name = "FIRST_NAME", insertable = true, nullable = false, length = 60)
    private String firstname;


    /** The lastname. */
    @Column(name = "LAST_NAME", insertable = true, nullable = false, length = 60)
    private String lastname;


    /** The email id. */
    @Column(name = "EMAIL_ID", insertable = true, nullable = false, length = 100)
    private String emailId;

    /** The comments */
    @Column(name = "COMMENTS", insertable = true, nullable = true, length = 300)
    private String comments;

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
}
