package com.capgemini.ip.mavuno.persistence.interfaces.impl;

import java.util.List;

import org.hibernate.Query;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

import com.capgemini.ip.mavuno.persistence.entity.Grid;
import com.capgemini.ip.mavuno.persistence.interfaces.BaseHibernateDAOSupport;
import com.capgemini.ip.mavuno.persistence.interfaces.GridDao;

@Repository("gridDAO")
public class GridDaoImpl extends BaseHibernateDAOSupport implements GridDao {

	@SuppressWarnings("unchecked")
	@Override
	public List<Grid> getGridDetailsBySubOrgId(final long id) {
		final Session session = getSessionFactory().openSession();
		try {
			final String queryString = "from Grid where subOrganization.id =:subOrganizationId";
			final Query query = session.createQuery(queryString);
			query.setLong("subOrganizationId", id);
			return query.list();
		} catch (final Exception e) {
			closeSession(session);
			return null;
		} finally {
			closeSession(session);
		}
	}

	@Override
	public boolean addGrid(final Grid grid) {
		try {

			if (!grid.getGridType().equals("Perfecto")) {
				grid.setUserName(null);
				grid.setPassword(null);
			}
			getHibernateTemplate().saveOrUpdate(grid);
			return true;
		} catch (final Exception e) {
			return false;
		}
	}


	private void closeSession(final Session session) {
		if (session != null) {
			try {
				session.close();
			} catch (final Exception e) {
				logger.error("An exception occured while closing session. The exception is " + e.getMessage());
			}
		}
	}

	@SuppressWarnings("unchecked")
	@Override
	public Grid getGridById(final Long gridId) {
		try {
			final String str = "from Grid where id = " + gridId;
			final List<Grid> gridList = (List<Grid>) getHibernateTemplate().find(str);
			if (gridList != null && gridList.size() > 0) {
				return gridList.get(0);
			}
		} catch (final Exception e) {
			logger.error("An exception in getGridById : " + e.getMessage());
		}
		return null;
	}

	@Override
	public void deleteGrid(final Long id) {
		final Grid grid = getGridById(id);
		grid.setSubOrganization(null);
		getHibernateTemplate().delete(grid);
	}
}
