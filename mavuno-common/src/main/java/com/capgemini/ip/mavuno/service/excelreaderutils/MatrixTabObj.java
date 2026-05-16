package com.capgemini.ip.mavuno.service.excelreaderutils;

import java.util.List;

public class MatrixTabObj {
	List<MatrixTabRowObj> cellValues;

	public List<MatrixTabRowObj> getCellValues() {
		return cellValues;
	}

	public void setCellValues(final List<MatrixTabRowObj> cellValues) {
		this.cellValues = cellValues;
	}
}
