package com.capgemini.ip.mavuno.persistence.interfaces;

import java.util.List;

import com.capgemini.ip.mavuno.persistence.entity.Grid;

public interface GridDao {

	public List<Grid> getGridDetailsBySubOrgId(long id);

	public boolean addGrid(final Grid grid);

	public Grid getGridById(Long gridId);

	public void deleteGrid(Long id);


}
