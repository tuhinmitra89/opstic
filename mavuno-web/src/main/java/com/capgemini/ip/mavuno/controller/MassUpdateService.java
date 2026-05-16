package com.capgemini.ip.mavuno.controller;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import jxl.Sheet;
import jxl.Workbook;

import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

import com.capgemini.ip.mavuno.service.excelreaderutils.ExcelCellObj;
import com.capgemini.ip.mavuno.service.excelreaderutils.ExcelSheetObj;
import com.capgemini.ip.mavuno.service.excelreaderutils.ExcelTabRowObj;

public class MassUpdateService {

	final private static String excelPath = "D:\\Users\\vmullick\\Desktop\\Excel POC\\Demo3.xls";

	public static void main(final String[] args) {
		final String xpath1 = "HTML/BODY[1]/FORM[1]/DIV[2]/DIV[19]/TABLE[1]/TBODY[1]/TR[1]/TD[1]/INPUT[1]";
		final String xpath2 = "HTML/BODY[1]/FORM[1]/DIV[2]/DIV[19]/TABLE[1]/TBODY[1]/TR[1]/TD[1]/INPUT[1]";
	}

	private static boolean compareXpath(final String stringOne, final String stringTwo) {
		final char[] str1CharArr = stringOne.toCharArray();
		final char[] str2CharArr = stringTwo.toCharArray();

		final int lengthOne = str1CharArr.length;
		final int lengthTwo = str2CharArr.length;
		float maxLength = 0;
		float baseLength = 0;

		String compStr = "";
		String compStrTwo = "";

		if (lengthOne > lengthTwo) {
			maxLength = lengthTwo;
			baseLength = lengthOne;
			compStr = stringOne;
			compStrTwo = stringTwo;

		} else {
			maxLength = lengthOne;
			baseLength = lengthTwo;
			compStr = stringTwo;
			compStrTwo = stringOne;
		}

		final int lastIndexOfBS = compStr.lastIndexOf("/");
		compStr = compStr.substring(0, lastIndexOfBS);
		return compStr.equals(compStrTwo);
	}

	private static String extractExcelFileName(final String filePath) {
		String excelFileName = "";
		final int lastSlashLoc = filePath.lastIndexOf("\\");
		excelFileName = filePath.substring(lastSlashLoc + 1);
		return excelFileName;
	}

	private static boolean isKeywordPresent(final String keyword, final List<String> keywordList, final boolean fullKeywordMatchInd) {
		for (final String thisKeyword : keywordList) {
			if (fullKeywordMatchInd) {
				if (thisKeyword.equals(keyword)) {
					return true;
				}
			} else {
				if (thisKeyword.contains(keyword)) {
					return true;
				}
			}
		}
		return false;
	}

	private static List<ExcelTabRowObj> getKeywordSearchResult(final String excelPath, final List<String> keywordList,
		final boolean fullKeywordMatchInd) {

		final String excelName = extractExcelFileName(excelPath);
		final ExcelSheetObj excelSheetObj = new ExcelSheetObj();
		excelSheetObj.setExcelSheetName(excelName);

		final List<ExcelTabRowObj> excelTabRowObjList = new ArrayList<ExcelTabRowObj>();
		FileInputStream excelFile = null;
		Workbook workBook = null;
		try {
			excelFile = new FileInputStream(excelPath);
			workBook = Workbook.getWorkbook(excelFile);
			final List<String> tabNameList = Arrays.asList(workBook.getSheetNames());

			for (final String tabName : tabNameList) {
				final Sheet sheetTemp = workBook.getSheet(tabName);
				final int noOfCols = sheetTemp.getColumns();
				final int noOfRows = sheetTemp.getRows();
				for (int rowCounter = 0; rowCounter < noOfRows; rowCounter++) {
					boolean isKeyWordPresentFlag = false;
					try {
						String thisRowCommentValue = sheetTemp.getCell(10, rowCounter).getContents();
						thisRowCommentValue = thisRowCommentValue.trim();
						isKeyWordPresentFlag = isKeywordPresent(thisRowCommentValue, keywordList, true);
					} catch (final Exception e) {
						isKeyWordPresentFlag = false;
					}
					if (isKeyWordPresentFlag) {
						final ExcelTabRowObj excelTabRowObj = new ExcelTabRowObj();
						final List<ExcelCellObj> thisRowContents = new ArrayList<ExcelCellObj>();
						for (int colCounter = 0; colCounter < noOfCols; colCounter++) {
							final ExcelCellObj excelCellObj = new ExcelCellObj();
							final String cellContent = sheetTemp.getCell(colCounter, rowCounter).getContents();
							excelCellObj.setCellValue(cellContent);
							excelCellObj.setEditable(true);
							thisRowContents.add(excelCellObj);
						}
						excelTabRowObj.setCellValues(thisRowContents);
						excelTabRowObj.setTabName(tabName);
						excelTabRowObj.setRowCount(rowCounter);
						excelTabRowObj.setTotalColumns(noOfCols);
						excelTabRowObjList.add(excelTabRowObj);
					}
				}
			}
			return excelTabRowObjList;
		} catch (final Exception e) {
			e.printStackTrace();
		} finally {
			if (excelFile != null) {
				try {
					excelFile.close();
				} catch (final IOException e) {
					e.printStackTrace();
				}
			}
		}
		return excelTabRowObjList;
	}

	private static boolean executeMassUpdate(final String excelPath, final List<ExcelTabRowObj> excelTabRowObjList) {
		int changeCounter = 0;
		final String excelName = extractExcelFileName(excelPath);
		final ExcelSheetObj excelSheetObj = new ExcelSheetObj();
		excelSheetObj.setExcelSheetName(excelName);

		FileInputStream excelFile = null;
		FileOutputStream outputTempExcelFile = null;
		HSSFWorkbook workBook = null;
		try {
			excelFile = new FileInputStream(excelPath);
			workBook = new HSSFWorkbook(excelFile);
			for (final ExcelTabRowObj excelTabRowObj : excelTabRowObjList) {
				final HSSFSheet sheetTemp = workBook.getSheet(excelTabRowObj.getTabName());
				for (int colCounter = 0; colCounter < excelTabRowObj.getTotalColumns(); colCounter++) {
					final HSSFCell thisCell = sheetTemp.getRow(excelTabRowObj.getRowCount()).getCell(colCounter);
					final String thisCellValue = thisCell.getStringCellValue();
					final ExcelCellObj excelCellObj = excelTabRowObj.getCellValues().get(colCounter);
					if (!excelCellObj.getCellValue().equals(thisCellValue)) {
						thisCell.setCellValue(excelCellObj.getCellValue());
						changeCounter = changeCounter++;
					}
				}
			}

			if (excelFile != null) {
				try {
					excelFile.close();
				} catch (final IOException e) {
					e.printStackTrace();
				}
			}

			outputTempExcelFile = new FileOutputStream(excelPath);
			workBook.write(outputTempExcelFile);
			return true;
		} catch (final Exception e) {
			e.printStackTrace();
		} finally {
			if (outputTempExcelFile != null) {
				try {
					outputTempExcelFile.close();
				} catch (final IOException e) {
					e.printStackTrace();
				}
			}
		}
		return false;
	}

	private boolean comparePercent(final String stringOne, final String stringTwo) {
		final char[] str1CharArr = stringOne.toCharArray();
		final char[] str2CharArr = stringTwo.toCharArray();

		final int lengthOne = str1CharArr.length;
		final int lengthTwo = str2CharArr.length;
		float maxLength = 0;
		float baseLength = 0;

		if (lengthOne > lengthTwo) {
			maxLength = lengthTwo;
			baseLength = lengthOne;
		} else {
			maxLength = lengthOne;
			baseLength = lengthTwo;
		}
		float matchCount = 0;
		for (int i = 0; i < maxLength; i++) {
			if (str1CharArr[i] == str2CharArr[i]) {
				matchCount++;
			}
		}
		final float matchPercent = matchCount / baseLength * 100;
		if (matchPercent >= 85) {
			return true;
		} else {
			return false;
		}
	}
}
