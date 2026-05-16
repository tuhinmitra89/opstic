package com.capgemini.ip.mavuno.recorder.utilities;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.swing.JOptionPane;

import jxl.Sheet;
import jxl.Workbook;
import jxl.read.biff.BiffException;

import org.apache.log4j.Logger;

import com.capgemini.ip.mavuno.recorder.enums.EventEnum;
import com.capgemini.ip.mavuno.recorder.execution.bean.ExecutionBean;
import com.capgemini.ip.mavuno.service.bean.node.TestStep;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.utilities.DateUtility;

// TODO: Auto-generated Javadoc
/**
 * The Class ExcelReader.
 */
public class ExcelReader {

	/** The Constant logger. */
	private static final Logger logger = Logger.getLogger(ExcelReader.class);

	/**
	 * Builds the comman object from excel sheet.
	 *
	 * @param userName
	 *            the user name
	 * @param uploadPath
	 *            the upload path
	 * @param testCaseName
	 *            the test case name
	 * @param testSetCount
	 *            the test set count
	 * @param executionBean
	 *            the execution bean
	 * @param testStepMap
	 *            the test step map
	 * @param count
	 *            the count
	 * @param isFromLinkScript
	 *            the is from link script
	 * @return the map
	 */
	@SuppressWarnings("unchecked")
	public Map<Integer, TestStep> buildCommanObjectFromExcelSheet(final String userName, final String uploadPath,
		final String testCaseName, final int testSetCount, final ExecutionBean executionBean, Map<Integer, TestStep> testStepMap,
		int count, final boolean isFromLinkScript) {

		try {
			final FileInputStream filein = new FileInputStream(uploadPath);
			Workbook workBook = null;
			String[] excelContents = new String[8];
			final TestStep testStep = null;
			try {
				workBook = Workbook.getWorkbook(filein);
				// Get the first sheet
				final Sheet sheet = workBook.getSheet(testCaseName);
				// Row for loop
				for (int row = KeyConstants.TESTCASE_INFORMATIVE_TOTAL_ROWS + 1; row < sheet.getRows();) {
					// Coloumn for loop
					final String keyWord = sheet.getCell(0, row).getContents();
					if (keyWord == null || keyWord.trim().length() <= 0 || keyWord.trim().equals("")) {
						break;
					} else {
						excelContents = readExcelContentByRow(sheet, excelContents, row);
						if (excelContents[0].toString().equalsIgnoreCase(EventEnum.startloop.toString())) {
							final int inLoopStepCount = Integer.parseInt(excelContents[4]);
							int loopCount = count;
							int inLoopStep = 0;
							for (int j = 0; j < inLoopStepCount; j++) {
								inLoopStep = 0;
								int loopSteps = 0;
								String[] nextExcelContents = new String[8];
								String[] currentExcelContents = new String[8];
								do {
									if (isFromLinkScript) {
										loopSteps = row + 1 + inLoopStep;
									} else {
										loopSteps = count + 1 + inLoopStep;
									}
									currentExcelContents = readExcelContentByRow(sheet, currentExcelContents, loopSteps);
									final String loopDataString = currentExcelContents[4];
									final String[] loopDataArray = loopDataString.split(KeyConstants.MAVUNO_LOOP_DIVIDER);
									final int dataLength = loopDataArray.length;
									if (loopDataArray.length >= inLoopStepCount) {
										currentExcelContents[4] = loopDataArray[j];
									} else if (dataLength < inLoopStepCount) {
										final int modulus = j % dataLength;
										currentExcelContents[4] = loopDataArray[modulus];
									}
									nextExcelContents = readExcelContentByRow(sheet, nextExcelContents, loopSteps + 1);
									final Object[] objArray = writeTestStepMap(currentExcelContents, sheet, loopCount, testStepMap,
										testSetCount, testStep, userName, uploadPath, executionBean);
									testStepMap = (Map<Integer, TestStep>) objArray[1];
									loopCount = (Integer) objArray[0];
									inLoopStep++;
								} while (!nextExcelContents[0].toString().equalsIgnoreCase(EventEnum.endloop.toString()));
							}
							row = row + inLoopStep + 2;
							count = loopCount;
						} else {
							final Object[] objArray = writeTestStepMap(excelContents, sheet, count, testStepMap, testSetCount,
								testStep, userName, uploadPath, executionBean);
							testStepMap = (Map<Integer, TestStep>) objArray[1];
							count = (Integer) objArray[0];
							row++;
						}
					}
				}
			} catch (final BiffException e) {
				logger.error(e.getMessage(), e);
			} catch (final IOException e) {
				logger.error(e.getMessage(), e);
			}
			workBook.close();
			try {
				filein.close();
			} catch (final IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		} catch (final FileNotFoundException f) {
			logger.error(f.getMessage(), f);
			JOptionPane.showMessageDialog(null, "File does not exist");
		}
		return testStepMap;
	}

	/**
	 * Builds the execution bean.
	 *
	 * @param uploadPath
	 *            the upload path
	 * @param testCaseName
	 *            the test case name
	 * @return the execution bean
	 */
	public ExecutionBean buildExecutionBean(final String uploadPath, final String testCaseName) {

		Workbook workBook = null;
		Sheet sheet = null;
		boolean flag = false;

		final ExecutionBean executionBean = new ExecutionBean();
		try {
			final FileInputStream filein = new FileInputStream(uploadPath);
			try {
				workBook = Workbook.getWorkbook(filein);

				for (final String sheet1 : workBook.getSheetNames()) {
					if (testCaseName.equals(sheet1.trim())) {
						flag = true;
						sheet = workBook.getSheet(sheet1);
						final String f_factor = sheet.getCell(1, 4).getContents();
						final String url = sheet.getCell(1, 7).getContents();
						final String browser_ver = sheet.getCell(1, 5).getContents();
						final String reference_OS = sheet.getCell(1, 6).getContents();
						final String deviceName = sheet.getCell(1, 3).getContents();
						final String[] browser_parts = browser_ver.split("_");
						final String browser = browser_parts[0];
						String version = "0";
						if (browser_parts.length > 1) {
							version = browser_parts[1];
						}

						final int iversion = Integer.parseInt(version);
						int width = 0;
						int height = 0;
						if (f_factor.contains("x")) {
							final String[] form_factor = f_factor.split("x");
							width = Integer.parseInt(form_factor[0]);
							height = Integer.parseInt(form_factor[1]);
						}
						executionBean.setUploadPath(uploadPath);
						executionBean.setUrl(url);
						executionBean.setReferenceBrowser(browser_ver);
						executionBean.setReferenceBrowserName(browser);
						executionBean.setReferenceBrowserVersion(iversion);
						executionBean.setReferenceOS(reference_OS);
						executionBean.setHeight(height);
						executionBean.setWidth(width);
						executionBean.setFormFatcor(f_factor);
						executionBean.setTestCaseName(sheet1);
						executionBean.setDeviceName(deviceName);
					}
				}
			} catch (final BiffException e) {
				logger.error(e.getMessage(), e);

			} catch (final IOException e) {
				logger.error(e.getMessage(), e);
			}
			workBook.close();
			try {
				filein.close();
			} catch (final IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		} catch (final FileNotFoundException f) {
			logger.error(f.getMessage(), f);
			JOptionPane.showMessageDialog(null, "File does not exist");
		}
		if (flag) {
			return executionBean;
		} else {
			logger.info(DateUtility.getSystemInfo() + " : Testcase " + testCaseName + " does not exist");
			JOptionPane.showMessageDialog(null, "Testcase " + testCaseName + " does not exist");
			return null;
		}
	}

	/**
	 * Gets the all test cases.
	 *
	 * @param uploadPath
	 *            the upload path
	 * @return the all test cases
	 */
	public String[] getAllTestCases(final String uploadPath) {

		Workbook workBook = null;
		try {
			final FileInputStream filein = new FileInputStream(uploadPath);
			try {
				workBook = Workbook.getWorkbook(filein);
			} catch (final BiffException e) {
				logger.error(e.getMessage(), e);
			} catch (final IOException e) {
				logger.error(e.getMessage(), e);
			}
		} catch (final FileNotFoundException f) {
			logger.error(f.getMessage(), f);
			JOptionPane.showMessageDialog(null, "File does not exist");
		}
		return workBook.getSheetNames();
	}

	/**
	 * Builds the execution bean all.
	 *
	 * @param uploadPath
	 *            the upload path
	 * @param testCaseName
	 *            the test case name
	 * @return the execution bean
	 */
	public ExecutionBean buildExecutionBeanAll(final String uploadPath, final String testCaseName) {

		Workbook workBook = null;
		Sheet sheet = null;
		final ExecutionBean executionBean = new ExecutionBean();
		try {
			final FileInputStream filein = new FileInputStream(uploadPath);
			try {
				workBook = Workbook.getWorkbook(filein);
				sheet = workBook.getSheet(testCaseName);
				final String f_factor = sheet.getCell(1, 4).getContents();
				final String url = sheet.getCell(1, 7).getContents();
				final String browser_ver = sheet.getCell(1, 5).getContents();
				final String reference_OS = sheet.getCell(1, 6).getContents();
				final String[] browser_parts = browser_ver.split("_");
				final String browser = browser_parts[0];
				final String version = browser_parts[1];
				final int iversion = Integer.parseInt(version);
				final String[] form_factor = f_factor.split("x");
				final int width = Integer.parseInt(form_factor[0]);
				final int height = Integer.parseInt(form_factor[1]);
				executionBean.setUploadPath(uploadPath);
				executionBean.setUrl(url);
				executionBean.setReferenceBrowser(browser_ver);
				executionBean.setReferenceBrowserName(browser);
				executionBean.setReferenceOS(reference_OS);
				executionBean.setReferenceBrowserVersion(iversion);
				executionBean.setHeight(height);
				executionBean.setWidth(width);
				executionBean.setFormFatcor(f_factor);
				executionBean.setTestCaseName(testCaseName);
			} catch (final BiffException e) {
				logger.error(e.getMessage(), e);
			} catch (final IOException e) {
				logger.error(e.getMessage(), e);
			}
			workBook.close();
			try {
				filein.close();
			} catch (final IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		} catch (final FileNotFoundException f) {
			logger.error(f.getMessage(), f);
			JOptionPane.showMessageDialog(null, "File does not exist");
		}
		return executionBean;
	}

	/**
	 * Read excel content by row.
	 *
	 * @param sheet
	 *            the sheet
	 * @param excelContents
	 *            the excel contents
	 * @param row
	 *            the row
	 * @return the string[]
	 */
	private String[] readExcelContentByRow(final Sheet sheet, final String[] excelContents, final int row) {
		final int newColoumnCount = KeyConstants.MAX_COLOUMN_COUNT;
		for (int coloumn = 0; coloumn <= 6; coloumn++) {
			if (sheet.getCell(coloumn, row).getContents() != null) {
				excelContents[coloumn] = sheet.getCell(coloumn, row).getContents();
			}
		}
		if (sheet.getRow(row).length > newColoumnCount && sheet.getCell(newColoumnCount, row).getContents() != null
			&& sheet.getCell(newColoumnCount, row).getContents().trim().length() > 0) {
			excelContents[7] = sheet.getCell(newColoumnCount, row).getContents();
		} else {
			excelContents[7] = "N";
		}
		return excelContents;
	}

	/**
	 * Write test step map.
	 *
	 * @param excelContents
	 *            the excel contents
	 * @param sheet
	 *            the sheet
	 * @param count
	 *            the count
	 * @param testStepMap
	 *            the test step map
	 * @param testSetCount
	 *            the test set count
	 * @param testStep
	 *            the test step
	 * @param userName
	 *            the user name
	 * @param uploadPath
	 *            the upload path
	 * @param executionBean
	 *            the execution bean
	 * @return the object[]
	 * @throws FileNotFoundException
	 *             the file not found exception
	 */
	private Object[] writeTestStepMap(final String[] excelContents, final Sheet sheet, int count,
		Map<Integer, TestStep> testStepMap, final int testSetCount, TestStep testStep, final String userName,
		final String uploadPath, final ExecutionBean executionBean) throws FileNotFoundException {

		final Object[] returnObjArray = new Object[2];
		if (excelContents[0].toString().equalsIgnoreCase(EventEnum.alert.toString())) {
			if (testStepMap.isEmpty()) {
				testStep = new TestStep(excelContents[0], excelContents[1], excelContents[2], excelContents[3], excelContents[4],
					testSetCount, excelContents[5], excelContents[6], excelContents[7]);
				testStepMap.put(count, testStep);
				count++;
			} else {
				testStep = testStepMap.get(count - 1);
				final String searhData = testStep.getSearchData() + "@" + excelContents[4];
				testStep = new TestStep(testStep.getKeyWord(), testStep.getId(), testStep.getName(), testStep.getPath(), searhData,
					testSetCount, String.valueOf(testStep.getWaitTime()), testStep.getStepDescr(), testStep.getFailureCheck());
				testStepMap.put(count - 1, testStep);
			}
		} else if (excelContents[0].toString().equalsIgnoreCase(EventEnum.linkscript.toString())) {
			final String sheets[] = excelContents[4].split(",");
			for (final String sheetName : sheets) {
				testStepMap = buildCommanObjectFromExcelSheet(userName, uploadPath, sheetName, testSetCount, executionBean,
					testStepMap, count, true);
				count = KeyConstants.TESTCASE_INFORMATIVE_TOTAL_ROWS + testStepMap.size();
				count++;
			}
		} else {
			testStep = new TestStep(excelContents[0], excelContents[1], excelContents[2], excelContents[3], excelContents[4],
				testSetCount, excelContents[5], excelContents[6], excelContents[7]);
			testStepMap.put(count, testStep);
			count++;
		}
		returnObjArray[0] = count;
		returnObjArray[1] = testStepMap;
		return returnObjArray;
	}

	/**
	 * Read test data reference key.
	 *
	 * @return the string[]
	 */
	public String[] readTestDataReferenceKey() {
		final List<String> dataKeyList = new ArrayList<String>();
		try {
			final FileInputStream filein = new FileInputStream("TestDataReference.xls");
			Workbook workBook = null;
			workBook = Workbook.getWorkbook(filein);
			final Sheet sheet = workBook.getSheet("TestDataKey");
			for (int row = 0; row < sheet.getRows(); row++) {
				final String dataKeyReference = sheet.getCell(0, row).getContents();
				if (dataKeyReference == null || dataKeyReference.trim().length() <= 0 || dataKeyReference.trim().equals("")) {
					break;
				} else {
					dataKeyList.add(dataKeyReference);
				}
			}
			workBook.close();
			filein.close();
		} catch (final Exception f) {
			logger.error(f.getMessage(), f);
			dataKeyList.clear();
		}
		dataKeyList.add(0, "Select");
		dataKeyList.add("Custom Reference");
		final String[] dataKeyArray = new String[dataKeyList.size()];
		dataKeyList.toArray(dataKeyArray);
		return dataKeyArray;
	}
}
