package com.capgemini.ip.mavuno.service.excelreaderutils;

public class ExcelUpdateCellObj {

	private String isSelected;
	private String cellValue;
	private String cellName;
	private int cellCounter;

	public String getIsSelected() {
		return isSelected;
	}

	public void setIsSelected(final String isSelected) {
		this.isSelected = isSelected;
	}

	public String getCellValue() {
		return cellValue;
	}

	public void setCellValue(final String cellValue) {
		this.cellValue = cellValue;
	}

	public String getCellName() {
		return cellName;
	}

	public void setCellName(final String cellName) {
		this.cellName = cellName;
	}

	public int getCellCounter() {
		return cellCounter;
	}

	public void setCellCounter(final int cellCounter) {
		this.cellCounter = cellCounter;
	}
}
