package com.capgemini.ip.mavuno.persistence.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.capgemini.ip.mavuno.persistence.entity.Role;
import com.capgemini.ip.mavuno.persistence.interfaces.RoleDAO;

/**
 * The Class RoleService.
 */
@Service
public class RoleService {

    /** The role dao. */
    @Autowired
    private RoleDAO roleDAO;


    /**
     * Gets the roles.
     *
     * @return the roles
     */
    public List<Role> getRoles() {
        return this.roleDAO.getRoleList();
    }


    /**
     * Gets the role dao.
     *
     * @return the roleDAO
     */
    public RoleDAO getRoleDAO() {
        return this.roleDAO;
    }


    /**
     * Sets the role dao.
     *
     * @param roleDAO
     *            the roleDAO to set
     */
    public void setRoleDAO(final RoleDAO roleDAO) {
        this.roleDAO = roleDAO;
    }


    /**
     * Gets the role by id.
     *
     * @param role
     *            the role
     * @return the role by id
     */
    public Role getRoleById(final String role) {
        return this.roleDAO.getRoleById(Long.parseLong(role));
    }

}
