package com.capgemini.ip.mavuno.persistence.entity;

import java.sql.Timestamp;
import java.util.Set;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.codehaus.jackson.annotate.JsonBackReference;
import org.hibernate.annotations.Type;
import org.springframework.transaction.annotation.Transactional;

/**
 * The Class Organization.
 */
@Entity
@Table(name = "ORGANIZATION")
@Transactional
public class Organization {

    /** The id. */
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "ORG_ID", insertable = true, nullable = false)
    private Long id;

    /** The name. */
    @Column(name = "ORG_NAME", insertable = true, nullable = false, length = 100)
    private String name;

    /** The delete indicator. */
    @Column(name = "ORG_DELETE_IND", insertable = true, nullable = false)
    @Type(type = "yes_no")
    private boolean deleteIndicator = false;

    /** The creation time stamp. */
    @Column(name = "ORG_CREATION_TIMESTAMP", insertable = true)
    private Timestamp creationTimeStamp;

    /** The last modified time. */
    @Column(name = "ORG_LAST_MODIFIED_TIMESTAMP", insertable = true)
    private Timestamp lastModifiedTime;

    /** The suborganizations. */
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinTable(name = "ORG_SUB_ORG_XREF", joinColumns = {@JoinColumn(name = "ORG_ID", unique = true)}, inverseJoinColumns = {@JoinColumn(name = "SUB_ORG_ID")})
    @JsonBackReference
    private Set<SubOrganization> suborganizations;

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
     * Gets the creation time stamp.
     *
     * @return the creationTimeStamp
     */
    public Timestamp getCreationTimeStamp() {
        return this.creationTimeStamp;
    }

    /**
     * Sets the creation time stamp.
     *
     * @param creationTimeStamp
     *            the creationTimeStamp to set
     */
    public void setCreationTimeStamp(final Timestamp creationTimeStamp) {
        this.creationTimeStamp = creationTimeStamp;
    }

    /**
     * Gets the last modified time.
     *
     * @return the lastModifiedTime
     */
    public Timestamp getLastModifiedTime() {
        return this.lastModifiedTime;
    }

    /**
     * Sets the last modified time.
     *
     * @param lastModifiedTime
     *            the lastModifiedTime to set
     */
    public void setLastModifiedTime(final Timestamp lastModifiedTime) {
        this.lastModifiedTime = lastModifiedTime;
    }

    /**
     * Gets the suborganizations.
     *
     * @return the suborganizations
     */
    public Set<SubOrganization> getSuborganizations() {
        return this.suborganizations;
    }

    /**
     * Sets the suborganizations.
     *
     * @param suborganizations
     *            the suborganizations to set
     */
    public void setSuborganizations(final Set<SubOrganization> suborganizations) {
        this.suborganizations = suborganizations;
    }

}
