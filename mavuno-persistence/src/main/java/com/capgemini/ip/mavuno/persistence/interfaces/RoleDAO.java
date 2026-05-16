package com.capgemini.ip.mavuno.persistence.interfaces;

import java.util.List;

import com.capgemini.ip.mavuno.persistence.entity.Role;

/**
 * The Interface RoleDAO.
 */
public interface RoleDAO {

    /**
     * Adds the role.
     *
     * @param role
     *            the role
     */
    public void addRole(Role role);

    /**
     * Gets the role by id.
     *
     * @param roleId
     *            the role id
     * @return the role by id
     */
    public Role getRoleById(Long roleId);

    /**
     * Gets the role list.
     *
     * @return the role list
     */
    public List<Role> getRoleList();

    /**
     * Delete role.
     *
     * @param id
     *            the id
     */
    public void deleteRole(Long id);

    /**
     * Update role.
     *
     * @param role
     *            the role
     */
    public void updateRole(Role role);

}
