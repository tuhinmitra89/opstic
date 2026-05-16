package com.capgemini.ip.mavuno.service.excelreaderutils;

import java.util.List;


/**
 * The Class ExcelTabObj.
 */
public class ExcelTabObj {

	/** The tab name. */
	private String tabName;

	/** The col header list. */
	private List<String> colHeaderList;

	/** The row obj list. */
	private List<ExcelTabRowObj> rowObjList;

	/** The data excel sheet path. */
	private String dataExcelSheetPath;

	/** The data excel sheet name. */
	private String dataExcelSheetName;

	/** The parent excel sheet bytes. */
	private byte[] parentExcelSheetBytes;

	/** The data excel sheet bytes. */
	private byte[] dataExcelSheetBytes;

	/** The parent excel sheet path. */
	private String parentExcelSheetPath;

	/** The excel sheet name. */
	private String excelSheetName;

	/** The macro ind. */
	private boolean macroInd;

	/** The test case excel sheet name. */
	private String testCaseExcelSheetName;

	/**
	 * Gets the macro ind.
	 *
	 * @return the macro ind
	 */
	public boolean getMacroInd() {
		return macroInd;
	}

	/**
	 * Sets the macro ind.
	 *
	 * @param macroInd
	 *            the new macro ind
	 */
	public void setMacroInd(final boolean macroInd) {
		this.macroInd = macroInd;
	}

	/**
	 * Gets the excel sheet name.
	 *
	 * @return the excel sheet name
	 */
	public String getExcelSheetName() {
		return excelSheetName;
	}

	/**
	 * Sets the excel sheet name.
	 *
	 * @param excelSheetName
	 *            the new excel sheet name
	 */
	public void setExcelSheetName(final String excelSheetName) {
		this.excelSheetName = excelSheetName;
	}

	/**
	 * Gets the parent excel sheet bytes.
	 *
	 * @return the parent excel sheet bytes
	 */
	public byte[] getParentExcelSheetBytes() {
		return parentExcelSheetBytes;
	}

	/**
	 * Sets the parent excel sheet bytes.
	 *
	 * @param parentExcelSheetBytes
	 *            the new parent excel sheet bytes
	 */
	public void setParentExcelSheetBytes(final byte[] parentExcelSheetBytes) {
		this.parentExcelSheetBytes = parentExcelSheetBytes;
	}

	/**
	 * Gets the parent excel sheet path.
	 *
	 * @return the parent excel sheet path
	 */
	public String getParentExcelSheetPath() {
		return parentExcelSheetPath;
	}

	/**
	 * Sets the parent excel sheet path.
	 *
	 * @param parentExcelSheetPath
	 *            the new parent excel sheet path
	 */
	public void setParentExcelSheetPath(final String parentExcelSheetPath) {
		this.parentExcelSheetPath = parentExcelSheetPath;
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
	 * Gets the row obj list.
	 *
	 * @return the row obj list
	 */
	public List<ExcelTabRowObj> getRowObjList() {
		return rowObjList;
	}

	/**
	 * Sets the row obj list.
	 *
	 * @param rowObjList
	 *            the new row obj list
	 */
	public void setRowObjList(final List<ExcelTabRowObj> rowObjList) {
		this.rowObjList = rowObjList;
	}

	/**
	 * Gets the col header list.
	 *
	 * @return the col header list
	 */
	public List<String> getColHeaderList() {
		return colHeaderList;
	}

	/**
	 * Sets the col header list.
	 *
	 * @param colHeaderList
	 *            the new col header list
	 */
	public void setColHeaderList(final List<String> colHeaderList) {
		this.colHeaderList = colHeaderList;
	}

	/**
	 * Gets the data excel sheet path.
	 *
	 * @return the data excel sheet path
	 */
	public String getDataExcelSheetPath() {
		return dataExcelSheetPath;
	}

	/**
	 * Sets the data excel sheet path.
	 *
	 * @param dataExcelSheetPath
	 *            the new data excel sheet path
	 */
	public void setDataExcelSheetPath(final String dataExcelSheetPath) {
		this.dataExcelSheetPath = dataExcelSheetPath;
	}

	/**
	 * Gets the data excel sheet name.
	 *
	 * @return the data excel sheet name
	 */
	public String getDataExcelSheetName() {
		return dataExcelSheetName;
	}

	/**
	 * Sets the data excel sheet name.
	 *
	 * @param dataExcelSheetName
	 *            the new data excel sheet name
	 */
	public void setDataExcelSheetName(final String dataExcelSheetName) {
		this.dataExcelSheetName = dataExcelSheetName;
	}

	/**
	 * Gets the data excel sheet bytes.
	 *
	 * @return the data excel sheet bytes
	 */
	public byte[] getDataExcelSheetBytes() {
		return dataExcelSheetBytes;
	}

	/**
	 * Sets the data excel sheet bytes.
	 *
	 * @param dataExcelSheetBytes
	 *            the new data excel sheet bytes
	 */
	public void setDataExcelSheetBytes(final byte[] dataExcelSheetBytes) {
		this.dataExcelSheetBytes = dataExcelSheetBytes;
	}

	/**
	 * Gets the test case excel sheet name.
	 *
	 * @return the test case excel sheet name
	 */
	public String getTestCaseExcelSheetName() {
		return testCaseExcelSheetName;
	}

	/**
	 * Sets the test case excel sheet name.
	 *
	 * @param testCaseExcelSheetName
	 *            the new test case excel sheet name
	 */
	public void setTestCaseExcelSheetName(final String testCaseExcelSheetName) {
		this.testCaseExcelSheetName = testCaseExcelSheetName;
	}
}
