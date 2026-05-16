package com.capgemini.ip.mavuno.persistence.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.capgemini.ip.mavuno.persistence.entity.Grid;
import com.capgemini.ip.mavuno.persistence.interfaces.GridDao;

@Service
public class GridService {

	@Autowired
	private GridDao gridDAO;

	public List<Grid> getGridDetailsBySubOrgId(final long subOrgId) {
		return gridDAO.getGridDetailsBySubOrgId(subOrgId);
	}

	public boolean addGrid(final Grid grid) {
		return gridDAO.addGrid(grid);
	}

	public Grid getGridById(final Long gridId) {
		return gridDAO.getGridById(gridId);
	}

	public void deleteGrid(final Long id) {
		gridDAO.deleteGrid(id);
	}

}
