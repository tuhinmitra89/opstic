package com.capgemini.ip.mavuno.service.excelreaderutils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jxl.Sheet;
import jxl.Workbook;

import org.apache.commons.codec.binary.Base64;
import org.apache.log4j.Logger;
import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;

/**
 * The Class ExcelReaderUtil.
 */
public class ExcelReaderUtil {
	/** The Constant logger. */
	private static final Logger logger = Logger.getLogger(ExcelReaderUtil.class);

	/** The tab name list dynamic. */
	private List<String> tabNameListDynamic = new ArrayList<String>();
	private final String[] colNamesList = { "Keyword", "Id", "Name", "Path", "Data", "Wait Time", "Step Description",
		"Compare UI with Reference", "Take ScreenShot", "Failure Check", "Object Key", "Comments" };

	/**
	 * Gets the excel tab names.
	 *
	 * @param inputFilePaths
	 *            the input file paths
	 * @return the excel tab names
	 */
	public List<String> getExcelTabNames(final String inputFilePaths) {
		final List<String> excelTabNames = new ArrayList<String>();
		final List<ExcelTabObj> excelTabList = getExcelTabList(inputFilePaths);
		for (final ExcelTabObj excelTabObj : excelTabList) {
			excelTabNames.add(excelTabObj.getTabName());
		}
		return excelTabNames;
	}

	/**
	 * Gets the tab details.
	 *
	 * @param inputFilePaths
	 *            the input file paths
	 * @param tabName
	 *            the tab name
	 * @return the tab details
	 */
	public ExcelTabObj getTabDetails(final String inputFilePaths, final String tabName) {
		final ExcelTabObj excelTabObj = new ExcelTabObj();
		FileInputStream excelFile = null;
		Workbook excelSheet = null;
		try {
			excelFile = new FileInputStream(inputFilePaths);
			if (excelFile != null) {
				excelSheet = Workbook.getWorkbook(excelFile);
				final Sheet sheetTemp = excelSheet.getSheet(tabName);
				excelTabObj.setTabName(tabName);
				final int noOfCols = sheetTemp.getColumns();
				final int noOfRows = sheetTemp.getRows();
				final List<ExcelTabRowObj> excelTabRowObjList = new ArrayList<ExcelTabRowObj>();
				for (int rowCounter = 0; rowCounter < noOfRows; rowCounter++) {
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
					excelTabRowObjList.add(excelTabRowObj);
					excelTabObj.setRowObjList(excelTabRowObjList);
				}
			}
			return excelTabObj;
		} catch (final Exception e) {
			logger.error("Error in getTabDetails : " + e.getMessage());
		}
		return new ExcelTabObj();
	}

	/**
	 * Gets the excel tab list.
	 *
	 * @param inputFilePaths
	 *            the input file paths
	 * @return the excel tab list
	 */
	public List<ExcelTabObj> getExcelTabList(final String inputFilePaths) {
		final String excelFileName = extractExcelFileName(inputFilePaths);
		final ExcelSheetObj excelSheetObj = new ExcelSheetObj();
		excelSheetObj.setExcelSheetName(excelFileName);

		final List<ExcelTabObj> excelTabObjList = new ArrayList<ExcelTabObj>();
		FileInputStream excelFile = null;
		Workbook workBook = null;
		try {
			excelFile = new FileInputStream(inputFilePaths);
			workBook = Workbook.getWorkbook(excelFile);
			tabNameListDynamic = Arrays.asList(workBook.getSheetNames());
			for (final String tabName : tabNameListDynamic) {
				final Sheet sheetTemp = workBook.getSheet(tabName);
				final ExcelTabObj excelTabObj = new ExcelTabObj();
				excelTabObj.setTabName(tabName);
				final int noOfCols = sheetTemp.getColumns();
				final int noOfRows = sheetTemp.getRows();
				final List<ExcelTabRowObj> excelTabRowObjList = new ArrayList<ExcelTabRowObj>();
				for (int rowCounter = 0; rowCounter < noOfRows; rowCounter++) {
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
					excelTabRowObjList.add(excelTabRowObj);
					excelTabObj.setRowObjList(excelTabRowObjList);
				}
				excelTabObjList.add(excelTabObj);
			}
			return excelTabObjList;
		} catch (final Exception e) {
			logger.error(e.getMessage());
		} finally {
			try {
				excelFile.close();
			} catch (final IOException e) {
				logger.error(e.getMessage());
			}
		}
		return excelTabObjList;
	}

	/**
	 * Read excel file.
	 *
	 * @param inputFilePaths
	 *            the input file paths
	 * @return the excel sheet obj
	 */
	public final ExcelSheetObj readExcelFile(final String inputFilePaths) {
		final ExcelSheetObj excelSheetObj = new ExcelSheetObj();
		try {
			final String excelFileName = extractExcelFileName(inputFilePaths);
			excelSheetObj.setExcelSheetName(excelFileName);
			final List<ExcelTabObj> excelTabObjList = getExcelTabList(inputFilePaths);
			excelSheetObj.setExcelTabObjList(excelTabObjList);
		} catch (final Exception e) {
			logger.error(e.getMessage());
		}
		tabNameListDynamic = new ArrayList<String>();
		return excelSheetObj;
	}

	/**
	 * Modify excel file.
	 *
	 * @param inputExcelPaths
	 *            the input excel paths
	 * @param excelSheetObj
	 *            the excel sheet obj
	 * @return true, if successful
	 * @throws FileNotFoundException
	 *             the file not found exception
	 */
	public boolean modifyExcelFile(final String inputExcelPaths, final ExcelSheetObj excelSheetObj) throws FileNotFoundException {

		FileOutputStream outputTempExcelFile = null;
		FileInputStream excelFileInputStream = null;

		try {
			HSSFWorkbook excelSheet = null;
			excelFileInputStream = new FileInputStream(inputExcelPaths);
			if (excelFileInputStream != null) {
				excelSheet = new HSSFWorkbook(excelFileInputStream);
				for (final ExcelTabObj excelTabObj : excelSheetObj.getExcelTabObjList()) {
					int excelTabRowCounter = 0;
					final HSSFSheet excelTab = excelSheet.getSheet(excelTabObj.getTabName());
					final int noOfRowsOfActualExcel = excelTab.getPhysicalNumberOfRows();
					for (final ExcelTabRowObj excelTabRow : excelTabObj.getRowObjList()) {
						int excelCellObjCounter = 0;
						if (excelTabRow.getCellValues() != null) {
							for (final ExcelCellObj excelCellObj : excelTabRow.getCellValues()) {
								HSSFRow excelRow = excelTab.getRow(excelTabRowCounter);
								if (excelRow == null) {
									excelRow = excelTab.createRow(excelTabRowCounter);
								}
								// if (!excelCellObj.getCellValue().equals(""))
								// {
								final HSSFCell cell = excelRow.getCell(excelCellObjCounter);
								if (cell == null) {
									final HSSFCell cellNew = excelRow.createCell(excelCellObjCounter, Cell.CELL_TYPE_STRING);
									cellNew.setCellValue(excelCellObj.getCellValue());
								} else {
									cell.setCellValue(excelCellObj.getCellValue());
								}
								// }
								excelCellObjCounter++;
							}
						}
						excelTabRowCounter++;
					}
					if (excelTabRowCounter < noOfRowsOfActualExcel) {
						deleteRemainingRowsOfExcel(excelTab, excelTabRowCounter, noOfRowsOfActualExcel);
					}
				}
			}
			outputTempExcelFile = new FileOutputStream(new File(inputExcelPaths));
			excelSheet.write(outputTempExcelFile);
			return true;
		} catch (final FileNotFoundException e) {
			logger.error(e.getMessage());
			return false;
		} catch (final IOException e) {
			logger.error(e.getMessage());
			return false;
		} finally {
			try {
				if (excelFileInputStream != null) {
					excelFileInputStream.close();
				}
				if (outputTempExcelFile != null) {
					outputTempExcelFile.close();
				}
			} catch (final IOException e) {
				logger.error(e.getMessage());
			}
		}
	}

	/**
	 * Delete remaining rows of excel.
	 *
	 * @param exclTabObj
	 *            the excl tab obj
	 * @param startIndex
	 *            the start index
	 * @param endIndex
	 *            the end index
	 * @return true, if successful
	 */
	private boolean deleteRemainingRowsOfExcel(final HSSFSheet exclTabObj, final int startIndex, final int endIndex) {
		try {
			for (int rowCounter = startIndex; rowCounter < endIndex; rowCounter++) {
				final HSSFRow excelRow = exclTabObj.getRow(rowCounter);
				if (excelRow != null) {
					exclTabObj.removeRow(excelRow);
				}
			}
		} catch (final Exception e) {
			return false;
		}
		return true;
	}

	/**
	 * Copy target excel to local excel.
	 *
	 * @param excelSheetObj
	 *            the excel sheet obj
	 * @return true, if successful
	 */
	public boolean copyTargetExcelToLocalExcel(final String excelFilePath) {
		final String scriptLogSheetName = "Script_Log";
		final String testDataSheetName = "TestData";

		FileInputStream targetExcelFile = null;
		FileOutputStream outputStream = null;

		try {
			final Map<String, ExcelTabObj> testDataSheet = new HashMap<String, ExcelTabObj>();

			final List<List<Integer>> masterTestDataRowNumbers = new ArrayList<List<Integer>>();
			final List<List<String>> masterTestDataIdList = new ArrayList<List<String>>();
			targetExcelFile = new FileInputStream(excelFilePath);
			final HSSFWorkbook workbook = new HSSFWorkbook(targetExcelFile);
			final ExcelSheetObj inputExcelSheetObj = readExcelFile(excelFilePath);


			for (final ExcelTabObj scripLogSheetTab : inputExcelSheetObj.getExcelTabObjList()) {
				if (scripLogSheetTab.getTabName().equals(scriptLogSheetName)) {
					for (final ExcelTabRowObj excelTab : scripLogSheetTab.getRowObjList()) {
						int cellCount = 0;
						final List<String> testDataIdList = new ArrayList<String>();
						for (final ExcelCellObj cellObj : excelTab.getCellValues()) {
							if (cellCount == 1) {
								if (cellObj.getCellValue().trim().length() > 0) {
									final List<String> dataList = Arrays.asList(cellObj.getCellValue().split(","));
									for (final String data : dataList) {
										if (data != null && data.length() > 0) {
											testDataIdList.add(data);
										}
									}
								}
							}
							cellCount++;
						}
						if (testDataIdList.size() > 0) {
							masterTestDataIdList.add(testDataIdList);
						}
					}
				} else if (scripLogSheetTab.getTabName().equals(testDataSheetName)) {
					testDataSheet.put(testDataSheetName, scripLogSheetTab);
				}
			}

			HSSFSheet matrixSheet = workbook.getSheet("Matrix");
			if (matrixSheet == null) {
				matrixSheet = workbook.createSheet("Matrix");
			}
			for (final ExcelTabObj excelTabObj : inputExcelSheetObj.getExcelTabObjList()) {
				if (excelTabObj.getTabName().equals(testDataSheetName)) {
					for (final List<String> testDataIdList : masterTestDataIdList) {
						final List<Integer> testDataRowNumbers = new ArrayList<Integer>();
						for (final String testDataId : testDataIdList) {
							int testDataRowCount = 0;
							for (final ExcelTabRowObj excelTabRowObj : excelTabObj.getRowObjList()) {
								if (excelTabRowObj.getCellValues().get(0).getCellValue().equals(testDataId)) {
									testDataRowNumbers.add(testDataRowCount);
								}
								testDataRowCount++;
							}
						}
						masterTestDataRowNumbers.add(testDataRowNumbers);
					}
				}
			}

			for (final ExcelTabObj excelTabObj : inputExcelSheetObj.getExcelTabObjList()) {
				if (excelTabObj.getTabName().equals(scriptLogSheetName)) {
					int exelTabRowCount = 0;
					for (final ExcelTabRowObj excelTabRowObj : excelTabObj.getRowObjList()) {
						if (excelTabRowObj.getCellValues().get(0).getCellValue() != null
							&& excelTabRowObj.getCellValues().get(0).getCellValue().trim().length() > 0) {
							int excelCellCount = 0;
							final HSSFRow matrixRow = matrixSheet.createRow(exelTabRowCount);
							for (final ExcelCellObj excelCellObj : excelTabRowObj.getCellValues()) {
								if (excelCellCount < 2) {
									final HSSFCell hssfCell = matrixRow.createCell(excelCellCount);
									hssfCell.setCellValue(excelCellObj.getCellValue());
									excelCellCount++;
								}
							}

							final ExcelTabObj testDataTab = testDataSheet.get(testDataSheetName);
							for (final Integer i : masterTestDataRowNumbers.get(exelTabRowCount)) {
								int testDataTabRowCount = 0;
								for (final ExcelTabRowObj excelTabRowObjInner : testDataTab.getRowObjList()) {
									if (testDataTabRowCount == i) {
										int innerCellCount = 0;
										if (testDataTabRowCount == 0) {
											excelCellCount = 1;
											for (final ExcelCellObj excelCellInner : excelTabRowObjInner.getCellValues()) {
												if (innerCellCount >= 1 && excelCellInner.getCellValue().trim().length() > 0) {
													final HSSFCell hssfCell = matrixRow.createCell(excelCellCount);
													hssfCell.setCellValue(excelCellInner.getCellValue());
												}
												excelCellCount++;
												innerCellCount++;
											}
										} else {
											excelCellCount = 2;
											for (final ExcelCellObj excelCellInner : excelTabRowObjInner.getCellValues()) {
												if (innerCellCount >= 1) {
													HSSFCell hssfCell = matrixRow.getCell(excelCellCount);
													String cellValue = "";
													if (excelCellInner.getCellValue().trim().length() > 0) {
														if (hssfCell != null) {
															cellValue = hssfCell.getStringCellValue();
														}
														if (cellValue.trim().length() == 0) {
															hssfCell = matrixRow.createCell(excelCellCount);
														}
														if (hssfCell.getStringCellValue().trim().length() > 0) {
															hssfCell.setCellValue(hssfCell.getStringCellValue().trim() + "~"
																+ excelCellInner.getCellValue());
														} else {
															hssfCell.setCellValue(excelCellInner.getCellValue());
														}
													}
													excelCellCount++;
												}
												innerCellCount++;
											}
										}
									}
									testDataTabRowCount++;
								}
							}
							exelTabRowCount++;
						} else {
							break;
						}
					}
				}
			}
			outputStream = new FileOutputStream(excelFilePath);
			workbook.write(outputStream);
			return true;
		} catch (final Exception e) {
			logger.error(e.getMessage());
			return false;
		} finally {
			try {
				if (outputStream != null) {
					outputStream.close();
				}
				if (targetExcelFile != null) {
					targetExcelFile.close();
				}
			} catch (final IOException e) {
				logger.error(e.getMessage());
			}
		}
	}

	/**
	 * Run macro.
	 *
	 * @param excelTabObj
	 *            the excel tab obj
	 * @param macroExcelPath
	 *            the macro excel path
	 * @return true, if successful
	 */
	public boolean runMacro(final ExcelTabObj dataTabObj, final String testExcelPath) {
		final Map<String, String> columnValueMap = new HashMap<String, String>();
		FileInputStream targetExcelFile = null;
		FileOutputStream outputStream = null;
		try {
			targetExcelFile = new FileInputStream(new File(testExcelPath));
			HSSFWorkbook workbook = new HSSFWorkbook();
			if (targetExcelFile != null) {
				workbook = new HSSFWorkbook(targetExcelFile);
				int rowNum = 0;
				for (final ExcelTabRowObj excelTabRowObj : dataTabObj.getRowObjList()) {
					if (excelTabRowObj.getRunMacroInd() != null && !excelTabRowObj.getRunMacroInd().equals("N")) {
						final String testCaseName = dataTabObj.getRowObjList().get(rowNum).getCellValues().get(0).getCellValue();
						final HSSFSheet targetSheet = workbook.getSheet(testCaseName);
						if (targetSheet != null) {
							final ExcelTabRowObj headerRow = dataTabObj.getRowObjList().get(0);
							final int columnRowLength = headerRow.getCellValues().size();
							for (int colCount = 1; colCount < columnRowLength; colCount++) {
								if (headerRow.getCellValues().get(colCount).getRunMacroIndCol() != null
									&& headerRow.getCellValues().get(colCount).getRunMacroIndCol().equals("Y")) {
									final String columnHeader = headerRow.getCellValues().get(colCount).getCellValue().trim();
									final String targetRowValue = excelTabRowObj.getCellValues().get(colCount).getCellValue()
										.trim();
									columnValueMap.put(columnHeader, targetRowValue);
								}
							}
							for (int testCaseDataRowCount = 9; testCaseDataRowCount < targetSheet.getPhysicalNumberOfRows(); testCaseDataRowCount++) {
								final String commentColValue = targetSheet.getRow(testCaseDataRowCount).getCell(11) != null
									&& targetSheet.getRow(testCaseDataRowCount).getCell(11).getStringCellValue().trim().length() > 0 ? targetSheet
									.getRow(testCaseDataRowCount).getCell(11).getStringCellValue().trim()
									: "";
										if (commentColValue.trim().length() > 0 && columnValueMap.get(commentColValue) != null
											&& columnValueMap.get(commentColValue).length() > 0) {
											targetSheet.getRow(testCaseDataRowCount).getCell(4)
											.setCellValue(columnValueMap.get(commentColValue));
										}
							}
						}
					}
					rowNum++;
				}
			}
			outputStream = new FileOutputStream(testExcelPath);
			workbook.write(outputStream);
			outputStream.close();
			return true;
		} catch (final FileNotFoundException e) {
			logger.error(e.getMessage());
			return false;
		} catch (final IOException e) {
			logger.error(e.getMessage());
			return false;
		} catch (final Exception e) {
			logger.error(e.getMessage());
			return false;
		} finally {
			try {
				if (targetExcelFile != null) {
					targetExcelFile.close();
				}
				if (outputStream != null) {
					outputStream.close();
				}
			} catch (final IOException e) {
				logger.error(e.getMessage());
			}
		}
	}

	/**
	 * Gets the keyword search result.
	 *
	 * @param excelPath
	 *            the excel path
	 * @param keywordList
	 *            the keyword list
	 * @return the keyword search result
	 */
	public List<ExcelTabRowObj> getKeywordSearchResult(final String excelPath, final List<String> keywordList) {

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
			logger.error(e.getMessage());
		} finally {
			if (excelFile != null) {
				try {
					excelFile.close();
				} catch (final IOException e) {
					logger.error(e.getMessage());
				}
			}
		}
		return excelTabRowObjList;
	}

	/**
	 * Execute mass update.
	 *
	 * @param excelsheetObj
	 *            the excelsheet obj
	 * @return true, if successful
	 */
	public boolean executeMassUpdate(final ExcelSheetObj excelsheetObj) {
		int changeCounter = 0;

		final List<ExcelTabRowObj> excelTabRowObjList = excelsheetObj.getExcelTabRowList();
		final String excelPath = excelsheetObj.getExcelSheetPath();

		FileInputStream excelFile = null;
		FileOutputStream outputTempExcelFile = null;
		HSSFWorkbook workBook = null;
		try {
			excelFile = new FileInputStream(excelPath);
			workBook = new HSSFWorkbook(excelFile);
			for (final ExcelTabRowObj excelTabRowObj : excelTabRowObjList) {
				if (excelTabRowObj.getIsChanged() != null) {
					if (excelTabRowObj.getIsChanged().equals("YES")) {
						final HSSFSheet sheetTemp = workBook.getSheet(excelTabRowObj.getTabName());
						for (int colCounter = 0; colCounter < excelTabRowObj.getTotalColumns(); colCounter++) {
							final ExcelUpdateCellObj excelUpdateCellObj = excelsheetObj.getExcelUpdateCellObjList().get(colCounter);
							if (excelUpdateCellObj.getIsSelected() != null) {
								final boolean isToChange = excelUpdateCellObj.getIsSelected().equals("YES");
								if (isToChange) {
									final HSSFCell thisCell = sheetTemp.getRow(excelTabRowObj.getRowCount()).getCell(colCounter);
									thisCell.setCellValue(excelUpdateCellObj.getCellValue());
									changeCounter = changeCounter++;
								}
							}
						}
					}
				}
			}

			if (excelFile != null) {
				try {
					excelFile.close();
				} catch (final IOException e) {
					logger.error(e.getMessage());
				}
			}

			outputTempExcelFile = new FileOutputStream(excelPath);
			workBook.write(outputTempExcelFile);
			return true;
		} catch (final Exception e) {
			logger.error(e.getMessage());
		} finally {
			if (outputTempExcelFile != null) {
				try {
					outputTempExcelFile.close();
				} catch (final IOException e) {
					logger.error(e.getMessage());
				}
			}
		}
		return false;
	}

	/**
	 * Checks if is keyword present.
	 *
	 * @param keyword
	 *            the keyword
	 * @param keywordList
	 *            the keyword list
	 * @param fullKeywordMatchInd
	 *            the full keyword match ind
	 * @return true, if is keyword present
	 */
	private static boolean isKeywordPresent(final String keyword, final List<String> keywordList, final boolean fullKeywordMatchInd) {
		for (final String thisKeyword : keywordList) {
			if (fullKeywordMatchInd) {
				if (thisKeyword.equals(keyword)) {
					return true;
				}
			} else {
				final String thisKeywordDecoded = new String(Base64.decodeBase64(thisKeyword)).split("mavunoxpathdivider")[0];
				final String keywordDecoded = new String(Base64.decodeBase64(keyword)).split("mavunoxpathdivider")[0];
				if (thisKeywordDecoded.contains(keywordDecoded) || keywordDecoded.contains(thisKeywordDecoded)) {
					return compareXpath(thisKeywordDecoded, keywordDecoded);
				}
			}
		}
		return false;
	}


	/**
	 * Extract excel file name.
	 *
	 * @param filePath
	 *            the file path
	 * @return the string
	 */
	private String extractExcelFileName(final String filePath) {
		String excelFileName = "";
		final int lastSlashLoc = filePath.lastIndexOf("\\");
		excelFileName = filePath.substring(lastSlashLoc + 1);
		return excelFileName;
	}

	/**
	 * Compare xpath.
	 *
	 * @param stringOne
	 *            the string one
	 * @param stringTwo
	 *            the string two
	 * @return true, if successful
	 */
	private static boolean compareXpath(final String stringOne, final String stringTwo) {
		final char[] str1CharArr = stringOne.toCharArray();
		final char[] str2CharArr = stringTwo.toCharArray();

		final int lengthOne = str1CharArr.length;
		final int lengthTwo = str2CharArr.length;

		String compStr = "";
		String compStrTwo = "";

		if (lengthOne > lengthTwo) {
			compStr = stringOne;
			compStrTwo = stringTwo;

		} else {
			compStr = stringTwo;
			compStrTwo = stringOne;
		}

		final int lastIndexOfBS = compStr.lastIndexOf("\\");
		compStr = compStr.substring(0, lastIndexOfBS);
		return compStr.equals(compStrTwo);
	}

	/**
	 * Checks if is macro present.
	 *
	 * @param filePath
	 *            the file path
	 * @return true, if is macro present
	 */
	public boolean isMacroPresent(final String filePath) {
		FileInputStream excelFileInputStream = null;
		final String scriptLogTab = "Script_Log";
		final String testDataTab = "TestData";
		try {
			excelFileInputStream = new FileInputStream(new File(filePath));
			final Workbook excel = Workbook.getWorkbook(excelFileInputStream);
			final List<String> excelTabNamesList = Arrays.asList(excel.getSheetNames());
			if (excelTabNamesList.contains(scriptLogTab) || excelTabNamesList.contains(testDataTab)) {
				return true;
			}
		} catch (final Exception e) {
			logger.error("Error in ExcelReaderUtil method isMacro : " + e.getMessage());
			logger.error(e.getMessage());
		}
		return false;
	}

	/**
	 * Gets the col name for mass update.
	 *
	 * @return the col name for mass update
	 */
	public List<ExcelUpdateCellObj> getColNameForMassUpdate() {
		final List<String> colNameList = Arrays.asList(colNamesList);
		final List<ExcelUpdateCellObj> excelUpdateCellObjList = new ArrayList<ExcelUpdateCellObj>();
		int cellCounter = 0;
		for (final String colName : colNameList) {
			final ExcelUpdateCellObj excelUpdateCellObj = new ExcelUpdateCellObj();
			excelUpdateCellObj.setCellName(colName);
			excelUpdateCellObj.setIsSelected("N");
			excelUpdateCellObj.setCellCounter(cellCounter);
			excelUpdateCellObjList.add(excelUpdateCellObj);
			cellCounter++;
		}
		return excelUpdateCellObjList;
	}
}
