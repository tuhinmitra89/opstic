package com.capgemini.ip.mavuno.service.excelreaderutils;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

public class MassUpdateForm {

	private String excelPath;
	private String keywordList;
	private String seacrhTypeInd;
	private List<String> tabNameList;
	private ExcelSheetObj excelSheetObj;
	MultipartFile modifyFile;

	public String getExcelPath() {
		return excelPath;
	}

	public void setExcelPath(final String excelPath) {
		this.excelPath = excelPath;
	}

	public String getKeywordList() {
		return keywordList;
	}

	public void setKeywordList(final String keywordList) {
		this.keywordList = keywordList;
	}

	public String getSeacrhTypeInd() {
		return seacrhTypeInd;
	}

	public void setSeacrhTypeInd(final String seacrhTypeInd) {
		this.seacrhTypeInd = seacrhTypeInd;
	}

	public List<String> getTabNameList() {
		return tabNameList;
	}

	public void setTabNameList(final List<String> tabNameList) {
		this.tabNameList = tabNameList;
	}

	public ExcelSheetObj getExcelSheetObj() {
		return excelSheetObj;
	}

	public void setExcelSheetObj(final ExcelSheetObj excelSheetObj) {
		this.excelSheetObj = excelSheetObj;
	}

	public MultipartFile getModifyFile() {
		return modifyFile;
	}

	public void setModifyFile(final MultipartFile modifyFile) {
		this.modifyFile = modifyFile;
	}
}
