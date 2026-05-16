package com.capgemini.ip.mavuno.utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;

import jxl.Sheet;
import jxl.Workbook;
import jxl.read.biff.BiffException;

import org.apache.log4j.Logger;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

import com.capgemini.ip.mavuno.service.bean.executor.ExecutionBean;
import com.capgemini.ip.mavuno.service.bean.node.TestStep;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.service.enums.EventEnum;

/**
 * The Class ExcelReader.
 */
@Service("excelReader")
@Scope("singleton")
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
	 * @return the hash map
	 * @throws FileNotFoundException
	 *             the file not found exception
	 */
	@SuppressWarnings("unchecked")
	public HashMap<Integer, TestStep> buildCommanObjectFromExcelSheet(final String userName, final String uploadPath,
		final String testCaseName, final int testSetCount, final ExecutionBean executionBean,
		HashMap<Integer, TestStep> testStepMap, int count, final boolean isFromLinkScript, final String excelSheetName)
			throws FileNotFoundException {

		final FileInputStream filein = new FileInputStream(uploadPath + File.separator + userName + File.separator
			+ executionBean.getBatchName() + File.separator + excelSheetName);
		Workbook workBook;
		String[] excelContents = new String[KeyConstants.MAX_COLOUMN_COUNT + 1];
		final TestStep testStep = null;
		try {
			workBook = Workbook.getWorkbook(filein);
			// Get the first sheet
			final Sheet sheet = workBook.getSheet(testCaseName);
			// Row for loop
			// breakLoop:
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
							String[] nextExcelContents = new String[KeyConstants.MAX_COLOUMN_COUNT + 1];
							String[] currentExcelContents = new String[KeyConstants.MAX_COLOUMN_COUNT + 1];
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
								// Object[] objArray = new Object[2];
								final Object[] objArray = writeTestStepMap(currentExcelContents, sheet, loopCount, testStepMap,
									testSetCount, testStep, userName, uploadPath, executionBean, excelSheetName);
								testStepMap = (HashMap<Integer, TestStep>) objArray[1];
								loopCount = (Integer) objArray[0];
								inLoopStep++;
							} while (!nextExcelContents[0].toString().equalsIgnoreCase(EventEnum.endloop.toString()));
						}
						row = row + inLoopStep + 2;
						count = loopCount;
					} else {
						final Object[] objArray = writeTestStepMap(excelContents, sheet, count, testStepMap, testSetCount,
							testStep, userName, uploadPath, executionBean, excelSheetName);
						testStepMap = (HashMap<Integer, TestStep>) objArray[1];
						count = (Integer) objArray[0];
						row++;
					}
				}
			}
		} catch (final BiffException e) {
			logger.error(e);
		} catch (final IOException e) {
			logger.error(e);
		}
		return testStepMap;
	}


	/**
	 * Builds the execution bean.
	 *
	 * @param executionBean
	 *            the execution bean
	 * @param userName
	 *            the user name
	 * @param uploadPath
	 *            the upload path
	 * @param testCaseName
	 *            the test case name
	 * @param excelSheetName
	 *            the excel sheet name
	 * @return the execution bean
	 * @throws FileNotFoundException
	 *             the file not found exception
	 */
	public ExecutionBean buildExecutionBean(final ExecutionBean executionBean, final String userName, final String uploadPath,
		final String testCaseName, final String excelSheetName) throws FileNotFoundException {


		final FileInputStream filein = new FileInputStream(uploadPath + File.separator + userName + File.separator
			+ executionBean.getBatchName() + File.separator + excelSheetName);
		Workbook workBook;
		try {
			workBook = Workbook.getWorkbook(filein);
			// Get the first sheet
			final Sheet sheet = workBook.getSheet(testCaseName);
			final String deviceName = sheet.getCell(1, 3).getContents();
			if (deviceName != null && deviceName.length() > 0) {
				executionBean.setDeviceName(deviceName);
			}
			String f_factor = sheet.getCell(1, 4).getContents();
			final String url = sheet.getCell(1, 7).getContents();
			final String browser_ver = executionBean.getMasterReferenceBrowserVersionCombo().equals("0") ? executionBean
				.getReferenceBrowserVersionCombo() : executionBean.getMasterReferenceBrowserVersionCombo();
			final String reference_OS = sheet.getCell(1, 6).getContents();
				if (browser_ver.contains("_")) {
					final String[] browser_parts = browser_ver.split("_");
					final String browser = browser_parts[0];
					final String version = browser_parts[1];
					final int iversion = Integer.parseInt(version);
					executionBean.setReferenceBrowser(browser);
					executionBean.setReferenceBrowserVersion(iversion);
				} else {
					executionBean.setReferenceBrowser(browser_ver);
					executionBean.setReferenceBrowserVersion(0);
				}
				f_factor = f_factor.equals("N/A") ? "0x0" : f_factor;
				final String[] form_factor = f_factor.split("x");
				final int width = Integer.parseInt(form_factor[0]);
				final int height = Integer.parseInt(form_factor[1]);
				executionBean.setUrl(url);
				executionBean.setReferenceOS(reference_OS);
				executionBean.setHeight(height);
				executionBean.setWidth(width);
				executionBean.setFormFatcor(f_factor);
		} catch (final BiffException e) {
			logger.error(e);
		} catch (final IOException e) {
			logger.error(e);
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
		final int oldColoumnCount = KeyConstants.MAX_COLOUMN_COUNT - 1;
		final int newColoumnCount = KeyConstants.MAX_COLOUMN_COUNT;
		for (int coloumn = 0; coloumn < oldColoumnCount; coloumn++) {
			if (sheet.getCell(coloumn, row).getContents() != null) {
				excelContents[coloumn] = sheet.getCell(coloumn, row).getContents();
			}
		}
		if (sheet.getRow(row).length > oldColoumnCount && sheet.getCell(oldColoumnCount, row).getContents() != null
			&& sheet.getCell(oldColoumnCount, row).getContents().trim().length() > 0) {
			excelContents[oldColoumnCount] = sheet.getCell(oldColoumnCount, row).getContents();
		} else {
			excelContents[oldColoumnCount] = "Y";
		}
		if (sheet.getRow(row).length > newColoumnCount && sheet.getCell(newColoumnCount, row).getContents() != null
			&& sheet.getCell(newColoumnCount, row).getContents().trim().length() > 0) {
			excelContents[newColoumnCount] = sheet.getCell(newColoumnCount, row).getContents();
		} else {
			excelContents[newColoumnCount] = "N";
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
		HashMap<Integer, TestStep> testStepMap, final int testSetCount, TestStep testStep, final String userName,
		final String uploadPath, final ExecutionBean executionBean, final String excelSheetName) throws FileNotFoundException {

		final Object[] returnObjArray = new Object[2];
		if (excelContents[0].toString().equalsIgnoreCase(EventEnum.alert.toString())) {
			if (testStepMap.isEmpty()) {
				testStep = new TestStep(excelContents[0], excelContents[1], excelContents[2], excelContents[3], excelContents[4],
					testSetCount, excelContents[5], excelContents[6], excelContents[7], count
					- KeyConstants.TESTCASE_INFORMATIVE_TOTAL_ROWS, excelContents[8], excelContents[9]);
				testStepMap.put(count, testStep);
				count++;
			} else {
				testStep = testStepMap.get(count - 1);
				final String searhData = testStep.getSearchData() + "@" + excelContents[4];
				testStep = new TestStep(testStep.getKeyWord(), testStep.getId(), testStep.getName(), testStep.getPath(), searhData,
					testSetCount, String.valueOf(testStep.getWaitTime()), testStep.getStepDescr(), testStep.getExcelUITest(), count
					- 1 - KeyConstants.TESTCASE_INFORMATIVE_TOTAL_ROWS, testStep.getScrRequired(), testStep.getFailureCheck());
				testStepMap.put(count - 1, testStep);
			}
		} else if (excelContents[0].toString().equalsIgnoreCase(EventEnum.linkscript.toString())) {
			final String sheets[] = excelContents[4].split(",");
			for (final String sheetName : sheets) {
				testStepMap = buildCommanObjectFromExcelSheet(userName, uploadPath, sheetName, testSetCount, executionBean,
					testStepMap, count, true, excelSheetName);
				count = KeyConstants.TESTCASE_INFORMATIVE_TOTAL_ROWS + testStepMap.size();
				count++;
			}
		} else {
			testStep = new TestStep(excelContents[0], excelContents[1], excelContents[2], excelContents[3], excelContents[4],
				testSetCount, excelContents[5], excelContents[6], excelContents[7], count
				- KeyConstants.TESTCASE_INFORMATIVE_TOTAL_ROWS, excelContents[8], excelContents[9]);
			testStepMap.put(count, testStep);
			count++;
		}
		returnObjArray[0] = count;
		returnObjArray[1] = testStepMap;
		return returnObjArray;
	}
}
