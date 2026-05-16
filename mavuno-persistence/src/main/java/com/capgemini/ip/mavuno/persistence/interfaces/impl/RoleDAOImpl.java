package com.capgemini.ip.mavuno.persistence.interfaces.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.capgemini.ip.mavuno.persistence.entity.Role;
import com.capgemini.ip.mavuno.persistence.interfaces.BaseHibernateDAOSupport;
import com.capgemini.ip.mavuno.persistence.interfaces.RoleDAO;

/**
 * The Class RoleDAOImpl.
 */
@Repository
public class RoleDAOImpl extends BaseHibernateDAOSupport implements RoleDAO {

    /*
     * (non-Javadoc)
     * 
     * @see
     * com.capgemini.ip.mavuno.persistence.interfaces.RoleDAO#addRole(com.capgemini
     * .ip.mavuno.persistence.entity.Role)
     */
    @Override
    public void addRole(final Role role) {
        getHibernateTemplate().save(role);

    }

    /*
     * (non-Javadoc)
     * 
     * @see
     * com.capgemini.ip.mavuno.persistence.interfaces.RoleDAO#getRoleById(java
     * .lang.Long)
     */
    @Override
    public Role getRoleById(final Long roleId) {
        final String str = "from Role where deleteIndicator='N' and roleId = ?";
        final List<Object> queryParam = new ArrayList<Object>();
        queryParam.add(roleId);
        final List<Role> roleList = (List<Role>) getHibernateTemplate().find(str, queryParam.toArray());

        if (roleList != null && roleList.size() > 0) {
            return roleList.get(0);
        } else {
            return null;
        }

    }

    /*
     * (non-Javadoc)
     * 
     * @see
     * com.capgemini.ip.mavuno.persistence.interfaces.RoleDAO#getRoleList()
     */
    @Override
    public List<Role> getRoleList() {
        return (List<Role>) getHibernateTemplate().find("from Role where deleteIndicator = 'N'");
    }

    /*
     * (non-Javadoc)
     * 
     * @see
     * com.capgemini.ip.mavuno.persistence.interfaces.RoleDAO#deleteRole(java
     * .lang.Long)
     */
    @Override
    public void deleteRole(final Long id) {
        getHibernateTemplate().delete(id);
    }

    /*
     * (non-Javadoc)
     * 
     * @see
     * com.capgemini.ip.mavuno.persistence.interfaces.RoleDAO#updateRole(com
     * .capgemini.ip.mavuno.persistence.entity.Role)
     */
    @Override
    public void updateRole(final Role role) {
        getHibernateTemplate().update(role);

    }

}
