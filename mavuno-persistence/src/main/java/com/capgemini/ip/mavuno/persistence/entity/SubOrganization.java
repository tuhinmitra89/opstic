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
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.codehaus.jackson.annotate.JsonBackReference;
import org.hibernate.annotations.Type;
import org.springframework.transaction.annotation.Transactional;

/**
 * The Class SubOrganization.
 */
@Entity
@Table(name = "SUB_ORGANIZATION")
@Transactional
public class SubOrganization {

	/** The id. */
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "SUB_ORG_ID", insertable = true, nullable = false)
	private Long id;

	/** The name. */
	@Column(name = "SUB_ORG_NAME", insertable = true, nullable = false, length = 100)
	private String name;

	/** The max user count. */
	@Column(name = "MAX_USER_COUNT", insertable = true, nullable = false)
	private int maxUserCount;

	/** The current user count. */
	@Column(name = "CURRENT_USER_COUNT", insertable = true, nullable = false)
	private int currentUserCount;

	/** The delete indicator. */
	@Column(name = "DELETE_IND", insertable = true, nullable = false)
	@Type(type = "yes_no")
	private boolean deleteIndicator;

	/** The creation timestamp. */
	@Column(name = "CREATION_TIME_STAMP", insertable = true)
	private Timestamp creationTimestamp;

	/** The last modified timestamp. */
	@Column(name = "LAST_MODIFIED_TIME_STAMP", insertable = true)
	private Timestamp lastModifiedTimestamp;

	/** The organization. */
	@ManyToOne(optional = true, fetch = FetchType.EAGER)
	@JoinTable(name = "ORG_SUB_ORG_XREF", joinColumns = { @JoinColumn(name = "SUB_ORG_ID", unique = false) }, inverseJoinColumns = { @JoinColumn(name = "ORG_ID") })
	@JsonBackReference
	private Organization organization;


	/** The users. */
	@OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	@JoinTable(name = "SUB_ORG_USER_XREF", joinColumns = { @JoinColumn(name = "SUB_ORG_ID") }, inverseJoinColumns = { @JoinColumn(name = "USER_ID") })
	@JsonBackReference
	private Set<User> users;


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
	 * Gets the max user count.
	 *
	 * @return the maxUserCount
	 */
	public int getMaxUserCount() {
		return this.maxUserCount;
	}

	/**
	 * Sets the max user count.
	 *
	 * @param maxUserCount
	 *            the maxUserCount to set
	 */
	public void setMaxUserCount(final int maxUserCount) {
		this.maxUserCount = maxUserCount;
	}

	/**
	 * Gets the current user count.
	 *
	 * @return the currentUserCount
	 */
	public int getCurrentUserCount() {
		return this.currentUserCount;
	}

	/**
	 * Sets the current user count.
	 *
	 * @param currentUserCount
	 *            the currentUserCount to set
	 */
	public void setCurrentUserCount(final int currentUserCount) {
		this.currentUserCount = currentUserCount;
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
	 * Gets the organization.
	 *
	 * @return the organization
	 */
	public Organization getOrganization() {
		return this.organization;
	}

	/**
	 * Sets the organization.
	 *
	 * @param organization
	 *            the new organization
	 */
	public void setOrganization(final Organization organization) {
		this.organization = organization;
	}

	/**
	 * Gets the users.
	 *
	 * @return the users
	 */
	public Set<User> getUsers() {
		return this.users;
	}

	/**
	 * Sets the users.
	 *
	 * @param users
	 *            the new users
	 */
	public void setUsers(final Set<User> users) {
		this.users = users;
	}


}
