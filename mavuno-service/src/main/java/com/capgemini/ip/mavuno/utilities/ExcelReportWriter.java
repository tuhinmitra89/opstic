package com.capgemini.ip.mavuno.utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import org.apache.log4j.Logger;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.springframework.beans.factory.annotation.Autowired;

import com.capgemini.ip.mavuno.persistence.entity.Batch;
import com.capgemini.ip.mavuno.persistence.entity.Execution;
import com.capgemini.ip.mavuno.persistence.entity.ExecutionDetails;
import com.capgemini.ip.mavuno.service.bean.executor.ExecutionBean;
import com.capgemini.ip.mavuno.service.bean.executor.SingleThreadExecutionBean;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.service.enums.EventEnum;
import com.capgemini.ip.mavuno.service.execution.BatchExecutionBO;
import com.capgemini.ip.mavuno.service.execution.ExecutionDetailsBO;

/**
 * The Class ExcelReportWriter.
 */
public class ExcelReportWriter {

	/** The execution details bo. */
	@Autowired
	private ExecutionDetailsBO executionDetailsBO;

	/** The batch execution bo. */
	@Autowired
	private BatchExecutionBO batchExecutionBO;

	/** The Constant logger. */
	private static final Logger logger = Logger.getLogger(ExcelReportWriter.class);

	/**
	 * Creates the excel.
	 *
	 * @param executionBean
	 *            the execution bean
	 * @param testCaseName
	 *            the test case name
	 */
	public void createExcel(final ExecutionBean executionBean, final String testCaseName) {
		try {
			final String excelPath = executionBean.getUploadPath() + File.separator + executionBean.getUserName() + File.separator
				+ executionBean.getBatchName() + File.separator + "ExcelResult";
			final File htmlFile = new File(excelPath);
			if (!htmlFile.exists()) {
				htmlFile.mkdirs();
			}
			final String filename = excelPath + File.separator + testCaseName + ".xls";
			final HSSFWorkbook workbook = new HSSFWorkbook();
			final FileOutputStream fileOut = new FileOutputStream(new File(filename));
			workbook.write(fileOut);
			fileOut.close();
		} catch (final IOException e) {
			logger.error(e.getMessage(), e);
		}
	}

	/**
	 * Creates the sheet.
	 *
	 * @param executionBean
	 *            the execution bean
	 * @param browser
	 *            the browser
	 * @param version
	 *            the version
	 * @param os
	 *            the os
	 * @param testCaseName
	 *            the test case name
	 * @param executionId
	 *            the execution id
	 */
	@SuppressWarnings("unused")
	public void createSheet(final ExecutionBean executionBean, final String browser, final String version, String os,
		final String testCaseName, final int executionId) {
		try {
			FileInputStream file = null;
			HSSFWorkbook workbook = new HSSFWorkbook();
			HSSFSheet sheet = null;
			final String excelPath = executionBean.getUploadPath() + File.separator + executionBean.getUserName() + File.separator
				+ executionBean.getBatchName() + File.separator + "ExcelResult" + File.separator + testCaseName + ".xls";
			file = new FileInputStream(new File(excelPath));
			if (file != null) {
				workbook = new HSSFWorkbook(file);
			}
			if ((sheet = workbook.getSheet("Consolidated summary")) == null) {
				sheet = workbook.createSheet("Consolidated summary");
			}
			if (os.contains("-MOBILEDEVICE-") && (sheet = workbook.getSheet(os)) == null) {
				os = os.split("-MOBILEDEVICE-")[1];
				sheet = workbook.createSheet(os);
			} else if ((sheet = workbook.getSheet(os + "-" + browser + "-" + version + "-" + executionId)) == null) {
				sheet = workbook.createSheet(os + "-" + browser + "-" + version + "-" + executionId);
			}
			final FileOutputStream out = new FileOutputStream(new File(excelPath));
			workbook.write(out);
			out.close();
		} catch (final FileNotFoundException ex) {
			logger.error(ex.getMessage(), ex);
		} catch (final IOException ex) {
			logger.error(ex.getMessage(), ex);
		}

	}

	/**
	 * Creates the sheet.
	 *
	 * @param browser
	 *            the browser
	 * @param version
	 *            the version
	 * @param os
	 *            the os
	 * @param testName
	 *            the test name
	 * @param executionId
	 *            the execution id
	 * @param formFactor
	 *            the form factor
	 * @param passedNum
	 *            the passed num
	 * @param failedNum
	 *            the failed num
	 * @param passedPer
	 *            the passed per
	 * @param executionTime
	 *            the execution time
	 * @param endTimeVal
	 *            the end time val
	 * @param startTimeVal
	 *            the start time val
	 * @param todaysDate
	 *            the todays date
	 * @param singleThreadExecutionBean
	 *            the single thread execution bean
	 * @param uiScreenshot
	 *            the ui screenshot
	 */
	public void createSheet(final String browser, final String version, final String os, final String testName,
		final int executionId, final String formFactor, final String passedNum, final String failedNum, final String passedPer,
		final String executionTime, final String endTimeVal, final String startTimeVal, final String todaysDate,
		final SingleThreadExecutionBean singleThreadExecutionBean, final List<String> uiScreenshot) {
		try {
			FileInputStream file = null;
			HSSFWorkbook workbook = new HSSFWorkbook();
			HSSFSheet sheet = null;
			final String excelPath = singleThreadExecutionBean.getUploadPath() + File.separator
				+ singleThreadExecutionBean.getUserName() + File.separator + singleThreadExecutionBean.getBatchName()
				+ File.separator + "ExcelResult" + File.separator + testName + ".xls";
			file = new FileInputStream(new File(excelPath));
			if (file != null) {
				workbook = new HSSFWorkbook(file);
			}
			try {
				if (!version.equals("0")) {
					sheet = workbook.getSheet(os + "-" + browser + "-" + version + "-" + executionId);
				} else if (version.equals("0")) {
					sheet = workbook.getSheet(os);
				}
			} catch (final Exception e) {
				logger.error(e.getMessage(), e);
			}
			final Execution execution = batchExecutionBO.getExecution(executionId);
			final String executionStatus = execution.getExeStatus();
			if (!executionStatus.equals(KeyConstants.EXECUTION_KILLED)) {
				Row row = null;
				Cell cell = null;
				row = sheet.createRow(0);
				for (int i = 0; i < 25; i++) {
					cell = row.createCell(i);
					if (i == 0) {
						cell.setCellValue("Step#");
					}
					if (i == 1) {
						cell.setCellValue("KeyWord");
					}
					if (i == 2) {
						cell.setCellValue("Step Description");
					}
					if (i == 3) {
						cell.setCellValue("Step Message");
					}
					if (i == 4) {
						cell.setCellValue("Step Status");
					}
					if (i == 5) {
						cell.setCellValue("Environemntal Error");
					}
					if (i == 6) {
						cell.setCellValue("Screenshot");
					}
					if (i == 7) {
						cell.setCellValue("UI Comparison");
					}
					if (i == 8) {
						cell.setCellValue("Execution Date");
					}
					if (i == 9) {
						cell.setCellValue("Execution Start Time");
					}
					if (i == 10) {
						cell.setCellValue("TestCase Name");
					}
					if (i == 11) {
						cell.setCellValue("TestCase OS");
					}
					if (i == 12) {
						cell.setCellValue("Target Browser");
					}
					if (i == 13) {
						cell.setCellValue("Form Factor");
					}
					if (i == 14) {
						cell.setCellValue("Reference OS");
					}
					if (i == 15) {
						cell.setCellValue("Reference Browser");
					}
					if (i == 16) {
						cell.setCellValue("Execution End Time");
					}
					if (i == 17) {
						cell.setCellValue("Elapsed Test Time");
					}
					if (i == 18) {
						cell.setCellValue("Number of verifications Passed");
					}
					if (i == 19) {
						cell.setCellValue("Number of verifications Failed");
					}
					if (i == 20) {
						cell.setCellValue("Percentage of verifications Passed");
					}
					if (i == 21) {
						cell.setCellValue("Batch Name");
					}
					if (i == 22) {
						cell.setCellValue("Excelsheet Name");
					}
					if (i == 23) {
						cell.setCellValue("DOM Differences");
					}
					if (i == 24) {
						cell.setCellValue("UI Difference");
					}
				}
				int rowCount = 1;
				final List<ExecutionDetails> executionDetailsList = executionDetailsBO.getExecutionDetailsList(executionId);
				final Batch batch = batchExecutionBO.getBatchDetailsByExecutionId(executionId);
				for (final ExecutionDetails executionDetails : executionDetailsList) {
					row = sheet.createRow(rowCount++);
					for (int i = 0; i < 25; i++) {
						cell = row.createCell(i);
						if (i == 0) {
							cell.setCellValue(rowCount - 1);
						}
						if (i == 1) {
							cell.setCellValue(executionDetails.getKeyWord());
						}
						if (i == 2) {
							if (executionDetails.getStepDescription() != null && executionDetails.getStepDescription().length() > 0) {
								cell.setCellValue(executionDetails.getStepDescription());
							} else {
								cell.setCellValue("Not Available");
							}
						}
						if (i == 3) {
							cell.setCellValue(executionDetails.getStepMessage());
						}
						if (i == 4) {
							cell.setCellValue(executionDetails.getStepStatus());
						}

						if (i == 5) {
							cell.setCellValue(executionDetails.getEnvironmentalError());
						}
						if (i == 6) {
							if (executionDetails.getKeyWord().equals(EventEnum.scroll.name())) {
								cell.setCellValue(executionDetails.getScreenShotPath().equals("Not Available") ? "No" : "Yes");
							} else {
								cell.setCellValue(executionDetails.getScreenShotPath().equals("Not Available")
									|| !new File(executionDetails.getScreenShotPath()).isFile() ? "No" : "Yes");
							}
						}
						if (i == 7) {
							cell.setCellValue(uiScreenshot.get(rowCount - 2));
						}
						if (i == 8) {
							cell.setCellValue(todaysDate);
						}
						if (i == 9) {
							cell.setCellValue(startTimeVal);
						}
						if (i == 10) {
							cell.setCellValue(testName);
						}
						if (i == 11) {
							cell.setCellValue(os);
						}
						if (i == 12) {
							cell.setCellValue(version.equals("0") ? browser : browser + "-" + version);
						}
						if (i == 13) {
							cell.setCellValue(version.equals("0") ? "N/A" : formFactor);
						}
						if (i == 14) {
							cell.setCellValue(singleThreadExecutionBean.getRefDevice() != null
								&& singleThreadExecutionBean.getRefDevice().length() > 0 ? singleThreadExecutionBean.getRefDevice()
								: singleThreadExecutionBean.getRefOs());
						}
						if (i == 15) {
							cell.setCellValue(singleThreadExecutionBean.getRefVersion() == 0 ? singleThreadExecutionBean
								.getRefBrowser() : singleThreadExecutionBean.getRefBrowser() + "-"
								+ singleThreadExecutionBean.getRefVersion());
						}
						if (i == 16) {
							cell.setCellValue(endTimeVal);
						}
						if (i == 17) {
							cell.setCellValue(executionTime);
						}
						if (i == 18) {
							cell.setCellValue(passedNum);
						}
						if (i == 19) {
							cell.setCellValue(failedNum);
						}
						if (i == 20) {
							cell.setCellValue(passedPer);
						}
						if (i == 21) {
							cell.setCellValue(batch.getBatchName());
						}
						if (i == 22) {
							cell.setCellValue(singleThreadExecutionBean.getExcelSheetName());
						}
						if (i == 23) {
							cell.setCellValue(executionDetails.getDomDifferences());
						}
						if (i == 24) {
							cell.setCellValue(executionDetails.getXrayDifferencePercentage() + "%");
						}
					}
				}
			} else {
				Row row = null;
				Cell cell = null;
				row = sheet.createRow(0);
				cell = row.createCell(0);
				cell.setCellValue("Execution Killed");
			}
			final FileOutputStream out = new FileOutputStream(new File(excelPath));
			workbook.write(out);
			out.close();
		} catch (final FileNotFoundException ex) {
			logger.error(ex.getMessage(), ex);
		} catch (final IOException ex) {
			logger.error(ex.getMessage(), ex);
		}
	}

	/**
	 * Creates the consolidated sheet.
	 *
	 * @param executionBean
	 *            the execution bean
	 * @param date
	 *            the date
	 * @param startTimeString
	 *            the start time string
	 * @param endTimeString
	 *            the end time string
	 * @param os
	 *            the os
	 * @param browser
	 *            the browser
	 * @param formFactor
	 *            the form factor
	 * @param testCaseName
	 *            the test case name
	 * @param batchId
	 *            the batch id
	 * @param startTimeVal
	 *            the start time val
	 * @param endTimeVal
	 *            the end time val
	 */
	public void createConsolidatedSheet(final ExecutionBean executionBean, final String date, final String startTimeString,
		final String endTimeString, final String os, final String browser, final String formFactor, final String testCaseName,
		final int batchId, final String startTimeVal, final String endTimeVal) {
		try {
			final String excelPath = executionBean.getUploadPath() + File.separator + executionBean.getUserName() + File.separator
				+ executionBean.getBatchName() + File.separator + "ExcelResult" + File.separator + testCaseName + ".xls";
			if (new File(excelPath).isFile()) {
				HSSFWorkbook workbook = new HSSFWorkbook();
				HSSFSheet sheet = null;
				final FileInputStream file = new FileInputStream(new File(excelPath));
				if (file != null) {
					workbook = new HSSFWorkbook(file);
				}
				if ((sheet = workbook.getSheet("Consolidated summary")) == null) {
					sheet = workbook.createSheet("Consolidated summary");
				}
				Row row = null;
				Cell cell = null;
				row = sheet.createRow(0);
				for (int i = 0; i < 15; i++) {
					cell = row.createCell(i);
					if (i == 0) {
						cell.setCellValue("Target Operating System");
					}
					if (i == 1) {
						cell.setCellValue("Target Browser");
					}
					if (i == 2) {
						cell.setCellValue("Result Status");
					}
					if (i == 3) {
						cell.setCellValue("TestCase Name");
					}
					if (i == 4) {
						cell.setCellValue("Execution Date");
					}
					if (i == 5) {
						cell.setCellValue("Execution Start Time");
					}
					if (i == 6) {
						cell.setCellValue("Execution End Time");
					}
					if (i == 7) {
						cell.setCellValue("Reference OS");
					}
					if (i == 8) {
						cell.setCellValue("Reference Browser");
					}
					if (i == 9) {
						cell.setCellValue("Form Factor");
					}
					if (i == 10) {
						cell.setCellValue("Batch Name");
					}
					if (i == 11) {
						cell.setCellValue("Batch Start Time");
					}
					if (i == 12) {
						cell.setCellValue("Batch End Time");
					}
					if (i == 13) {
						cell.setCellValue("Batch Status");
					}
					if (i == 14) {
						cell.setCellValue("Excelsheet Name");
					}
				}
				int rowCount = 1;
				final List<Execution> executionList = batchExecutionBO.getCompleteExecutionList(batchId, testCaseName);
				for (final Execution execution : executionList) {
					if (!execution.isRefExeInd()) {
						row = sheet.createRow(rowCount++);
						for (int i = 0; i < 15; i++) {
							cell = row.createCell(i);
							if (i == 0) {
								cell.setCellValue(execution.getOs().contains("-MOBILEDEVICE-") ? execution.getOs().split(
									"-MOBILEDEVICE-")[1] : execution.getOs());
							}
							if (i == 1) {
								cell.setCellValue(execution.getBrowser());
							}
							if (i == 2) {
								cell.setCellValue(execution.getExeStatus());
							}
							if (i == 3) {
								cell.setCellValue(testCaseName);
							}
							if (i == 4) {
								cell.setCellValue(date);
							}
							if (i == 5) {
								cell.setCellValue(startTimeString);
							}
							if (i == 6) {
								cell.setCellValue(endTimeString);
							}
							if (i == 7) {
								cell.setCellValue(os.contains("-MOBILEDEVICE-") ? os.split("-MOBILEDEVICE-")[1] : os);
							}
							if (i == 8) {
								cell.setCellValue(browser);
							}
							if (i == 9) {
								cell.setCellValue(os.contains("-MOBILEDEVICE-") ? "N/A" : formFactor);
							}
							if (i == 10) {
								cell.setCellValue(executionBean.getBatchName());
							}
							if (i == 11) {
								cell.setCellValue(startTimeVal);
							}
							if (i == 12) {
								cell.setCellValue(endTimeVal);
							}
							if (i == 13) {
								cell.setCellValue(executionBean.getBatchStatus());
							}
							if (i == 14) {
								cell.setCellValue(execution.getExcelSheetName());
							}
						}
					}
				}
				final FileOutputStream out = new FileOutputStream(new File(excelPath));
				workbook.write(out);
				out.close();
			}
		} catch (final FileNotFoundException ex) {
			logger.error(ex.getMessage(), ex);
		} catch (final IOException ex) {
			logger.error(ex.getMessage(), ex);
		}
	}

	/**
	 * Creates the batch summary excel.
	 *
	 * @param executionBean
	 *            the execution bean
	 */
	@SuppressWarnings("unused")
	public void createSheetsInBatchSummaryExcel(final ExecutionBean executionBean) {
		try {
			FileInputStream file = null;
			HSSFWorkbook workbook = new HSSFWorkbook();
			HSSFSheet sheet1 = null;
			HSSFSheet sheet2 = null;
			final String excelPath = executionBean.getUploadPath() + File.separator + executionBean.getUserName() + File.separator
				+ executionBean.getBatchName() + File.separator + "ExcelResult" + File.separator + "BatchSummary.xls";
			file = new FileInputStream(new File(excelPath));
			if (file != null) {
				workbook = new HSSFWorkbook(file);
			}
			if ((sheet1 = workbook.getSheet("Batch Summary")) == null) {
				sheet1 = workbook.createSheet("Batch Summary");
			}
			if ((sheet2 = workbook.getSheet("Test Case Details")) == null) {
				sheet2 = workbook.createSheet("Test Case Details");
			}
			final FileOutputStream out = new FileOutputStream(new File(excelPath));
			workbook.write(out);
			out.close();
		} catch (final FileNotFoundException ex) {
			logger.error(ex.getMessage(), ex);
		} catch (final IOException ex) {
			logger.error(ex.getMessage(), ex);
		}
	}

	/**
	 * Write batch summary sheet.
	 *
	 * @param executionBean
	 *            the execution bean
	 * @param date
	 *            the date
	 * @param startTimeString
	 *            the start time string
	 * @param endTimeString
	 *            the end time string
	 * @param satsticsList
	 *            the satstics list
	 */
	public void writeBatchSummarySheet(final ExecutionBean executionBean, final String date, final String startTimeString,
		final String endTimeString, final List<Integer> satsticsList) {
		try {
			FileInputStream file = null;
			HSSFWorkbook workbook = new HSSFWorkbook();
			HSSFSheet sheet = null;
			final String excelPath = executionBean.getUploadPath() + File.separator + executionBean.getUserName() + File.separator
				+ executionBean.getBatchName() + File.separator + "ExcelResult" + File.separator + "BatchSummary.xls";
			file = new FileInputStream(new File(excelPath));
			if (file != null) {
				workbook = new HSSFWorkbook(file);
			}
			if ((sheet = workbook.getSheet("Batch Summary")) == null) {
				sheet = workbook.createSheet("Batch Summary");
			}
			Row row = null;
			Cell cell = null;
			row = sheet.createRow(0);
			for (int i = 0; i < 11; i++) {
				cell = row.createCell(i);
				if (i == 0) {
					cell.setCellValue("Batch Name");
				}
				if (i == 1) {
					cell.setCellValue("Batch Execution Date");
				}
				if (i == 2) {
					cell.setCellValue("Batch Start Time");
				}
				if (i == 3) {
					cell.setCellValue("Batch End Time");
				}
				if (i == 4) {
					cell.setCellValue("Batch Status");
				}
				if (i == 5) {
					cell.setCellValue("Total Test Cases");
				}
				if (i == 6) {
					cell.setCellValue("Completed Test Cases");
				}
				if (i == 7) {
					cell.setCellValue("Exception Test Cases");
				}
				if (i == 8) {
					cell.setCellValue("Completed With Exception Test Cases");
				}
				if (i == 9) {
					cell.setCellValue("Killed Test Cases");
				}
				if (i == 10) {
					cell.setCellValue("Success Rate");
				}
			}
			row = sheet.createRow(1);
			for (int i = 0; i < 11; i++) {
				cell = row.createCell(i);
				if (i == 0) {
					cell.setCellValue(executionBean.getBatchName());
				}
				if (i == 1) {
					cell.setCellValue(date);
				}
				if (i == 2) {
					cell.setCellValue(startTimeString);
				}
				if (i == 3) {
					cell.setCellValue(endTimeString);
				}
				if (i == 4) {
					cell.setCellValue(executionBean.getBatchStatus());
				}
				if (i == 5) {
					cell.setCellValue(satsticsList.get(0));
				}
				if (i == 6) {
					cell.setCellValue(satsticsList.get(1));
				}
				if (i == 7) {
					cell.setCellValue(satsticsList.get(2));
				}
				if (i == 8) {
					cell.setCellValue(satsticsList.get(3));
				}
				if (i == 9) {
					cell.setCellValue(satsticsList.get(4));
				}
				if (i == 10) {
					cell.setCellValue(satsticsList.get(5) + "%");
				}
			}
			final FileOutputStream out = new FileOutputStream(new File(excelPath));
			workbook.write(out);
			out.close();
		} catch (final FileNotFoundException ex) {
			logger.error(ex.getMessage(), ex);
		} catch (final IOException ex) {
			logger.error(ex.getMessage(), ex);
		}
	}

	/**
	 * Write test case details sheet.
	 *
	 * @param executionBean
	 *            the execution bean
	 * @param testCaseDetailsArrayList
	 *            the test case details array list
	 */
	public void writeTestCaseDetailsSheet(final ExecutionBean executionBean, final List<String[]> testCaseDetailsArrayList) {
		try {
			FileInputStream file = null;
			HSSFWorkbook workbook = new HSSFWorkbook();
			HSSFSheet sheet = null;
			final String excelPath = executionBean.getUploadPath() + File.separator + executionBean.getUserName() + File.separator
				+ executionBean.getBatchName() + File.separator + "ExcelResult" + File.separator + "BatchSummary.xls";
			file = new FileInputStream(new File(excelPath));
			if (file != null) {
				workbook = new HSSFWorkbook(file);
			}
			if ((sheet = workbook.getSheet("Test Case Details")) == null) {
				sheet = workbook.createSheet("Test Case Details");
			}
			Row row = null;
			Cell cell = null;
			row = sheet.createRow(0);
			for (int i = 0; i < 4; i++) {
				cell = row.createCell(i);
				if (i == 0) {
					cell.setCellValue("Test Case Name");
				}
				if (i == 1) {
					cell.setCellValue("Excel Sheet Name");
				}
				if (i == 2) {
					cell.setCellValue("Test Case Status");
				}
			}
			int rowCount = 1;
			for (final String[] detailsArray : testCaseDetailsArrayList) {
				row = sheet.createRow(rowCount++);
				for (int i = 0; i < 3; i++) {
					cell = row.createCell(i);
					if (i == 0) {
						cell.setCellValue(detailsArray[0]);
					}
					if (i == 1) {
						cell.setCellValue(detailsArray[1]);
					}
					if (i == 2) {
						cell.setCellValue(detailsArray[2]);
					}
				}
			}
			final FileOutputStream out = new FileOutputStream(new File(excelPath));
			workbook.write(out);
			out.close();
		} catch (final FileNotFoundException ex) {
			logger.error(ex.getMessage(), ex);
		} catch (final IOException ex) {
			logger.error(ex.getMessage(), ex);
		}
	}
}
