package com.capgemini.ip.mavuno.service.excelreaderutils;

import java.util.Arrays;
import java.util.List;

import com.capgemini.ip.mavuno.service.constants.KeyConstants;

public class ExcelSheetObj {

	public ExcelSheetObj() {
		this.keywordList = Arrays.asList(KeyConstants.KEYWORD_LIST);
		this.booleanKeywordList = Arrays.asList(KeyConstants.BOOLEAN_KEYWORD_LIST);
	}

	private String excelSheetPath;
	private String excelSheetName;
	private List<ExcelTabObj> excelTabObjList;
	private boolean excelModified;
	private List<String> excelNameList;
	String isInBenchmarkFlow;
	String benchBatchName;

	// Fields for Mass Update Service
	private List<String> tabNameList;
	private int noOfTabs;
	private List<ExcelUpdateCellObj> excelUpdateCellObjList;
	private String errorStatus;

	private List<String> keywordList;
	private List<String> booleanKeywordList;

	public List<ExcelUpdateCellObj> getExcelUpdateCellObjList() {
		return excelUpdateCellObjList;
	}

	public void setExcelUpdateCellObjList(final List<ExcelUpdateCellObj> excelUpdateCellObjList) {
		this.excelUpdateCellObjList = excelUpdateCellObjList;
	}

	private String excelSheetOpStatus;

	private int noOfSearchResults;
	private List<ExcelTabRowObj> excelTabRowList;

	public List<ExcelTabRowObj> getExcelTabRowList() {
		return excelTabRowList;
	}

	public void setExcelTabRowList(final List<ExcelTabRowObj> excelTabRowList) {
		this.excelTabRowList = excelTabRowList;
	}

	public int getNoOfSearchResults() {
		return noOfSearchResults;
	}

	public void setNoOfSearchResults(final int noOfSearchResults) {
		this.noOfSearchResults = noOfSearchResults;
	}

	public List<String> getTabNameList() {
		return tabNameList;
	}

	public void setTabNameList(final List<String> tabNameList) {
		this.tabNameList = tabNameList;
	}

	public String getExcelSheetOpStatus() {
		return excelSheetOpStatus;
	}

	public void setExcelSheetOpStatus(final String excelSheetOpStatus) {
		this.excelSheetOpStatus = excelSheetOpStatus;
	}

	public List<String> getExcelNameList() {
		return excelNameList;
	}

	public void setExcelNameList(final List<String> excelNameList) {
		this.excelNameList = excelNameList;
	}

	public boolean getExcelModified() {
		return excelModified;
	}

	public void setExcelModified(final boolean excelModified) {
		this.excelModified = excelModified;
	}

	public String getExcelSheetPath() {
		return excelSheetPath;
	}

	public void setExcelSheetPath(final String excelSheetPath) {
		this.excelSheetPath = excelSheetPath;
	}

	public String getExcelSheetName() {
		return excelSheetName;
	}

	public void setExcelSheetName(final String excelSheetName) {
		this.excelSheetName = excelSheetName;
	}

	public List<ExcelTabObj> getExcelTabObjList() {
		return excelTabObjList;
	}

	public void setExcelTabObjList(final List<ExcelTabObj> excelTabObjList) {
		this.excelTabObjList = excelTabObjList;
	}

	public int getNoOfTabs() {
		return noOfTabs;
	}

	public void setNoOfTabs(final int noOfTabs) {
		this.noOfTabs = noOfTabs;
	}

	public List<String> getKeywordList() {
		return keywordList;
	}

	public void setKeywordList(final List<String> keywordList) {
		this.keywordList = keywordList;
	}

	public String getErrorStatus() {
		return errorStatus;
	}

	public void setErrorStatus(final String errorStatus) {
		this.errorStatus = errorStatus;
	}

	public List<String> getBooleanKeywordList() {
		return booleanKeywordList;
	}

	public void setBooleanKeywordList(final List<String> booleanKeywordList) {
		this.booleanKeywordList = booleanKeywordList;
	}

	public String getIsInBenchmarkFlow() {
		return isInBenchmarkFlow;
	}

	public void setIsInBenchmarkFlow(final String isInBenchmarkFlow) {
		this.isInBenchmarkFlow = isInBenchmarkFlow;
	}

	public String getBenchBatchName() {
		return benchBatchName;
	}

	public void setBenchBatchName(final String benchBatchName) {
		this.benchBatchName = benchBatchName;
	}
}
