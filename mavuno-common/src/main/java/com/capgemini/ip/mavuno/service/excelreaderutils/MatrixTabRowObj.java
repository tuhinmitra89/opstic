package com.capgemini.ip.mavuno.service.excelreaderutils;

import java.util.List;

public class MatrixTabRowObj {
	List<ExcelCellObj> matrixRowCellList;
	String toRunMacro;

	public List<ExcelCellObj> getMatrixRowCellList() {
		return matrixRowCellList;
	}

	public void setMatrixRowCellList(final List<ExcelCellObj> matrixRowCellList) {
		this.matrixRowCellList = matrixRowCellList;
	}

	public String getToRunMacro() {
		return toRunMacro;
	}

	public void setToRunMacro(final String toRunMacro) {
		this.toRunMacro = toRunMacro;
	}
}
