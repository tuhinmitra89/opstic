package com.capgemini.ip.mavuno.persistence.entity;

import java.sql.Timestamp;
import java.util.Set;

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

/**
 * The Class Role.
 */
@Entity
@Table(name = "APPROLE")
public class Role {


    /** The role id. */
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "ROLE_ID", nullable = false)
    private Long roleId;

    /** The role name. */
    @Column(name = "ROLE_NAME", nullable = false, length = 100)
    private String roleName;

    /** The delete indicator. */
    @Column(name = "DELETE_IND", nullable = false)
    @Type(type = "yes_no")
    private boolean deleteIndicator = false;

    /** The creation timestamp. */
    @Column(name = "CREATION_TIMESTAMP")
    private Timestamp creationTimestamp = new Timestamp(System.currentTimeMillis());

    /** The last modified timestamp. */
    @Column(name = "LAST_MODIFIED_TIMESTAMP")
    private Timestamp lastModifiedTimestamp = new Timestamp(System.currentTimeMillis());;

    /** The users. */
    @OneToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "USER_ROLES", joinColumns = @JoinColumn(name = "ROLE_ID"), inverseJoinColumns = @JoinColumn(name = "USER_ID"))
    @JsonBackReference
    private Set<User> users;

    /**
     * Gets the role id.
     *
     * @return the roleId
     */
    public Long getRoleId() {
        return this.roleId;
    }

    /**
     * Sets the role id.
     *
     * @param roleId
     *            the roleId to set
     */
    public void setRoleId(final Long roleId) {
        this.roleId = roleId;
    }

    /**
     * Gets the role name.
     *
     * @return the roleName
     */
    public String getRoleName() {
        return this.roleName;
    }

    /**
     * Sets the role name.
     *
     * @param roleName
     *            the roleName to set
     */
    public void setRoleName(final String roleName) {
        this.roleName = roleName;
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
     * Checks if is delete indicator.
     *
     * @return true, if is delete indicator
     */
    public boolean isDeleteIndicator() {
        return this.deleteIndicator;
    }

    /**
     * Sets the delete indicator.
     *
     * @param deleteIndicator
     *            the new delete indicator
     */
    public void setDeleteIndicator(final boolean deleteIndicator) {
        this.deleteIndicator = deleteIndicator;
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
