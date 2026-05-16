package com.capgemini.ip.mavuno.service.excelreaderutils;

/**
 * The Class ExcelCellObj.
 */
public class ExcelCellObj {

	/** The cell value. */
	private String cellValue;

	/** The cell value type. */
	private Object cellValueType;

	/** The editable. */
	private boolean editable;

	/** The run macro ind col. */
	private String runMacroIndCol = "N";

	/**
	 * Gets the cell value type.
	 *
	 * @return the cell value type
	 */
	public Object getCellValueType() {
		return cellValueType;
	}

	/**
	 * Sets the cell value type.
	 *
	 * @param cellValueType
	 *            the new cell value type
	 */
	public void setCellValueType(final Object cellValueType) {
		this.cellValueType = cellValueType;
	}

	/**
	 * Gets the cell value.
	 *
	 * @return the cell value
	 */
	public String getCellValue() {
		return cellValue;
	}

	/**
	 * Sets the cell value.
	 *
	 * @param cellValue
	 *            the new cell value
	 */
	public void setCellValue(final String cellValue) {
		this.cellValue = cellValue;
	}

	/**
	 * Gets the editable.
	 *
	 * @return the editable
	 */
	public boolean getEditable() {
		return editable;
	}

	/**
	 * Sets the editable.
	 *
	 * @param editable
	 *            the new editable
	 */
	public void setEditable(final boolean editable) {
		this.editable = editable;
	}

	/**
	 * Gets the run macro ind col.
	 *
	 * @return the run macro ind col
	 */
	public String getRunMacroIndCol() {
		return runMacroIndCol;
	}

	/**
	 * Sets the run macro ind col.
	 *
	 * @param runMacroIndCol
	 *            the new run macro ind col
	 */
	public void setRunMacroIndCol(final String runMacroIndCol) {
		this.runMacroIndCol = runMacroIndCol;
	}

}
