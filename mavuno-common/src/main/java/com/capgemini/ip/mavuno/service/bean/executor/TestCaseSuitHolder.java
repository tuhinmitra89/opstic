package com.capgemini.ip.mavuno.service.bean.executor;

import java.util.List;

public class TestCaseSuitHolder {

	private String excelSheet;
	private int noOfTabs;
	private List<TestCaseSuit> testCaseSuitList;

	public List<TestCaseSuit> getTestCaseSuitList() {
		return testCaseSuitList;
	}

	public void setTestCaseSuitList(final List<TestCaseSuit> testCaseSuitList) {
		this.testCaseSuitList = testCaseSuitList;
	}

	public String getExcelSheet() {
		return excelSheet;
	}

	public void setExcelSheet(final String excelSheet) {
		this.excelSheet = excelSheet;
	}

	public void setNoOfTabs(final int noOfTabs) {
		this.noOfTabs = noOfTabs;
	}

	public int getNoOfTabs() {
		return noOfTabs;
	}
}
