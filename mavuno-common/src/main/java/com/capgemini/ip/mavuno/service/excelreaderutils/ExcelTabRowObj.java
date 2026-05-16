package com.capgemini.ip.mavuno.service.excelreaderutils;

import java.util.List;

/**
 * The Class ExcelTabRowObj.
 */
public class ExcelTabRowObj {

	/** The run macro ind. */
	private String runMacroInd = "N";

	/** The run mass update. */
	private String runMassUpdate;

	/** The cell values. */
	private List<ExcelCellObj> cellValues;

	/** The tab name. */
	private String tabName;

	/** The row count. */
	private int rowCount;

	/** The col count. */
	private int colCount;

	/** The total columns. */
	private int totalColumns;

	/** The is changed. */
	private String isChanged;

	/**
	 * Gets the run mass update.
	 *
	 * @return the run mass update
	 */
	public String getRunMassUpdate() {
		return runMassUpdate;
	}

	/**
	 * Sets the run mass update.
	 *
	 * @param runMassUpdate
	 *            the new run mass update
	 */
	public void setRunMassUpdate(final String runMassUpdate) {
		this.runMassUpdate = runMassUpdate;
	}

	/**
	 * Gets the checks if is changed.
	 *
	 * @return the checks if is changed
	 */
	public String getIsChanged() {
		return isChanged;
	}

	/**
	 * Sets the checks if is changed.
	 *
	 * @param isChanged
	 *            the new checks if is changed
	 */
	public void setIsChanged(final String isChanged) {
		this.isChanged = isChanged;
	}

	/**
	 * Gets the total columns.
	 *
	 * @return the total columns
	 */
	public int getTotalColumns() {
		return totalColumns;
	}

	/**
	 * Sets the total columns.
	 *
	 * @param totalColumns
	 *            the new total columns
	 */
	public void setTotalColumns(final int totalColumns) {
		this.totalColumns = totalColumns;
	}

	/**
	 * Gets the row count.
	 *
	 * @return the row count
	 */
	public int getRowCount() {
		return rowCount;
	}

	/**
	 * Sets the row count.
	 *
	 * @param rowCount
	 *            the new row count
	 */
	public void setRowCount(final int rowCount) {
		this.rowCount = rowCount;
	}

	/**
	 * Gets the col count.
	 *
	 * @return the col count
	 */
	public int getColCount() {
		return colCount;
	}

	/**
	 * Sets the col count.
	 *
	 * @param colCount
	 *            the new col count
	 */
	public void setColCount(final int colCount) {
		this.colCount = colCount;
	}

	/**
	 * Gets the tab name.
	 *
	 * @return the tab name
	 */
	public String getTabName() {
		return tabName;
	}

	/**
	 * Sets the tab name.
	 *
	 * @param tabName
	 *            the new tab name
	 */
	public void setTabName(final String tabName) {
		this.tabName = tabName;
	}

	/**
	 * Gets the run macro ind.
	 *
	 * @return the run macro ind
	 */
	public String getRunMacroInd() {
		return runMacroInd;
	}

	/**
	 * Sets the run macro ind.
	 *
	 * @param runMacroInd
	 *            the new run macro ind
	 */
	public void setRunMacroInd(final String runMacroInd) {
		this.runMacroInd = runMacroInd;
	}


	/**
	 * Gets the cell values.
	 *
	 * @return the cell values
	 */
	public List<ExcelCellObj> getCellValues() {
		return cellValues;
	}

	/**
	 * Sets the cell values.
	 *
	 * @param cellValues
	 *            the new cell values
	 */
	public void setCellValues(final List<ExcelCellObj> cellValues) {
		this.cellValues = cellValues;
	}
}
