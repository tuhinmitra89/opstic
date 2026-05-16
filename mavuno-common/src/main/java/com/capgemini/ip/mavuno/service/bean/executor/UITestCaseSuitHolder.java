package com.capgemini.ip.mavuno.service.bean.executor;

import java.util.List;

public class UITestCaseSuitHolder {
	private String excelSheetName;
	private List<UITestCaseSuit> uiTestCaseSuitList;
	private int noOfTabs;

	public String getExcelSheetName() {
		return excelSheetName;
	}

	public void setExcelSheetName(final String excelSheetName) {
		this.excelSheetName = excelSheetName;
	}

	public List<UITestCaseSuit> getUiTestCaseSuitList() {
		return uiTestCaseSuitList;
	}

	public void setUiTestCaseSuitList(final List<UITestCaseSuit> uiTestCaseSuitList) {
		this.uiTestCaseSuitList = uiTestCaseSuitList;
	}

	public int getNoOfTabs() {
		return noOfTabs;
	}

	public void setNoOfTabs(final int noOfTabs) {
		this.noOfTabs = noOfTabs;
	}

}
