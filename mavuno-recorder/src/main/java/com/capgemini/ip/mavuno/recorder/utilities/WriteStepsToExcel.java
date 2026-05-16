package com.capgemini.ip.mavuno.recorder.utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import javax.swing.JOptionPane;

import org.apache.log4j.Logger;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.json.JSONException;

import com.capgemini.ip.mavuno.recorder.enums.EventEnum;
import com.capgemini.ip.mavuno.recorder.execution.bean.RecordingInformation;
import com.capgemini.ip.mavuno.recorder.execution.bean.StepDetails;
import com.capgemini.ip.mavuno.utilities.DateUtility;

/**
 * The Class WriteStepsToExcel.
 */
public class WriteStepsToExcel {

	/** The logger. */
	private static final Logger logger = Logger.getLogger(CreateTestCase.class);

	/** The workbook. */
	private HSSFWorkbook workbook = null;

	/** The sheet. */
	private HSSFSheet sheet = null;

	/** The row. */
	private Row row = null;

	/** The cell. */
	private Cell cell = null;

	/** The first_index. */
	private int firstIndex = 9;


	/**
	 * Populate excel.
	 *
	 * @param stepDetailsList
	 *            the step details list
	 * @param recordingInformation
	 *            the recording information
	 * @throws JSONException
	 *             the JSON exception
	 */
	public void populateExcel(final List<StepDetails> stepDetailsList, final RecordingInformation recordingInformation,
		final boolean isForModify) {

		FileInputStream file = null;
		try {
			file = new FileInputStream(new File(recordingInformation.getExcelFilePath()));
			if (file != null) {
				workbook = new HSSFWorkbook(file);
			}
		} catch (final IOException ex) {
			logger.error(DateUtility.getSystemInfo() + " : Excel File doesn't exist. Please provide a valid Excel file.");
			logger.error(ex.getMessage(), ex);
			JOptionPane.showMessageDialog(null, "Excel File doesn't exist. Please provide a valid Excel file.");
		}

		if (!isForModify) {
			if ((sheet = workbook.getSheet(recordingInformation.getTestcaseName())) == null) {
				sheet = workbook.createSheet(recordingInformation.getTestcaseName());
			}
			for (int i = 0; i < 8; i++) {
				row = sheet.createRow(i);
				cell = row.createCell(0);
				if (i == 0) {
					cell.setCellValue("TestcaseName");
					cell = row.createCell(1);
					cell.setCellValue(recordingInformation.getTestcaseName());
				}
				if (i == 1) {
					cell.setCellValue("Description");
					cell = row.createCell(1);
					cell.setCellValue(recordingInformation.getDescription());
				}
				if (i == 2) {
					cell.setCellValue("Tester");
					cell = row.createCell(1);
					cell.setCellValue(recordingInformation.getTester());
				}
				if (i == 3) {
					cell.setCellValue("Device");
					cell = row.createCell(1);
					cell.setCellValue(recordingInformation.getDevice());
				}
				if (i == 4) {
					cell.setCellValue("Form Factor");
					cell = row.createCell(1);
					cell.setCellValue(recordingInformation.getFormFactor());
				}
				if (i == 5) {
					cell.setCellValue("Reference Browser");
					cell = row.createCell(1);
					cell.setCellValue(recordingInformation.getReferenceBrowser());
				}
				if (i == 6) {
					cell.setCellValue("Reference OS");
					cell = row.createCell(1);
					cell.setCellValue(recordingInformation.getReferenceOS());
				}
				if (i == 7) {
					cell.setCellValue("URL");
					cell = row.createCell(1);
					cell.setCellValue(recordingInformation.getUrl());
				}
			}
		} else {
			sheet = workbook.getSheet(recordingInformation.getTestcaseName());
		}
		row = sheet.createRow(8);
		for (int i = 0; i < 12; i++) {
			cell = row.createCell(i);
			if (i == 0) {
				cell.setCellValue("Keyword");
			}
			if (i == 1) {
				cell.setCellValue("Id");
			}
			if (i == 2) {
				cell.setCellValue("Name");
			}
			if (i == 3) {
				cell.setCellValue("Path");
			}
			if (i == 4) {
				cell.setCellValue("Data");
			}
			if (i == 5) {
				cell.setCellValue("Wait Time");
			}
			if (i == 6) {
				cell.setCellValue("Step Description");
			}
			if (i == 7) {
				cell.setCellValue("Compare UI with Reference");
			}
			if (i == 8) {
				cell.setCellValue("Take ScreenShot");
			}
			if (i == 9) {
				cell.setCellValue("Failure Check");
			}
			if (i == 10) {
				cell.setCellValue("Object Key");
			}
			if (i == 11) {
				cell.setCellValue("Comments");
			}
		}
		for (final StepDetails stepDetails : stepDetailsList) {
			if (stepDetails.getId() != null && stepDetails.getId().trim().length() > 0) {
				writeExcel(stepDetails);
			} else {
				if (stepDetails.getName() != null && stepDetails.getName().trim().length() > 0) {
					writeExcel(stepDetails);
				} else {
					writeExcel(stepDetails);
				}
			}
		}
		try {
			file.close();
		} catch (final IOException ex) {
			logger.error(ex.getMessage(), ex);
		}
		try {
			final FileOutputStream out = new FileOutputStream(new File(recordingInformation.getExcelFilePath()));
			workbook.write(out);
			out.close();
		} catch (final IOException ex) {
			logger.error(DateUtility.getSystemInfo() + " : Element addition failed.");
			logger.error(ex.getMessage(), ex);
			JOptionPane.showMessageDialog(null, "Element addition failed");
		}
	}


	/**
	 * Write excel.
	 *
	 * @param stepDetails
	 *            the step details
	 * @throws JSONException
	 *             the JSON exception
	 */
	public void writeExcel(final StepDetails stepDetails) {
		row = sheet.createRow(firstIndex++);
		for (int i = 0; i < 12; i++) {
			cell = row.createCell(i);
			if (i == 0) {
				populateKeyWord(stepDetails);
			}
			if (i == 1) {
				if (stepDetails.getName().toString().equals("ExecuteJS")) {
					cell.setCellValue("");
				} else {
					cell.setCellValue(stepDetails.getId());
				}
			}
			if (i == 2) {
				if (stepDetails.getName().toString().equals("ExecuteJS")) {
					cell.setCellValue("");
				} else {
					cell.setCellValue(stepDetails.getName());
				}
			}
			if (i == 3) {
				if (stepDetails.getXpath() != null) {
					cell.setCellValue(stepDetails.getXpath());
				} else {
					cell.setCellValue("HTML");
				}
			}
			if (i == 4) {
				if (stepDetails.getData() != null && stepDetails.getData().trim().length() > 0) {
					cell.setCellValue(stepDetails.getData());
				}
			}
			if (i == 5) {
				if (stepDetails.getWaitTime() == null && stepDetails.getWaitTime().trim().length() == 0) {
					cell.setCellValue(0);
				} else {
					cell.setCellValue(stepDetails.getWaitTime());
				}
			}
			if (i == 6) {
				cell.setCellValue(stepDetails.getStepDescription());
			}
			if (i == 7) {
				cell.setCellValue(stepDetails.isUIRequired() ? "Y" : "N");
			}
			if (i == 8) {
				cell.setCellValue(stepDetails.isScreenshotRequired() ? "Y" : "N");
			}
			if (i == 9) {
				cell.setCellValue(stepDetails.isFailureCheck() ? "Y" : "N");
			}
			if (i == 10) {
				cell.setCellValue(stepDetails.getObjectKey());
			}
			if (i == 11) {
				cell.setCellValue(stepDetails.getComments());
			}
		}
	}

	/**
	 * Populate key word.
	 *
	 * @param stepDetails
	 *            the step details
	 * @throws JSONException
	 *             the JSON exception
	 */
	private void populateKeyWord(final StepDetails stepDetails) {
		final EventEnum eventEnum = EventEnum.valueOf(stepDetails.getKeyword().toLowerCase().trim().replaceAll("\\s+", ""));
		switch (eventEnum) {
		case entertext:
			cell.setCellValue("entertext");
			break;
		case input:
			cell.setCellValue("entertext");
			break;
		case click:
			cell.setCellValue("click");
			break;
		case a:
			cell.setCellValue("click");
			break;
		case dropdown:
		case select:
			cell.setCellValue("select");
			break;
		case submit:
			cell.setCellValue("submit");
			break;
		case executejs:
			cell.setCellValue("executejs");
			break;
		case openbrowser:
			cell.setCellValue("openbrowser");
			break;
		case closebrowser:
			cell.setCellValue("closebrowser");
			break;
		case verifytitle:
			cell.setCellValue("verifytitle");
			break;
		case switchto:
			cell.setCellValue("switchto");
			break;
		case gotochildwindow:
			cell.setCellValue("gotochildwindow");
			break;
		case backtoparent:
			cell.setCellValue("backtoparent");
			break;
		case verifyelementpresent:
			cell.setCellValue("verifyelementpresent");
			break;
		case verifyelementtextpresent:
			cell.setCellValue("verifyelementtextpresent");
			break;
		case hover:
			cell.setCellValue("hover");
			break;
		case scroll:
			cell.setCellValue("scroll");
			break;
		case copy:
			cell.setCellValue("copy");
			break;
		case paste:
			cell.setCellValue("paste");
			break;
		case browse:
			cell.setCellValue("browse");
			break;
		case alert:
			cell.setCellValue("alert");
			break;
		case navigatetourl:
			cell.setCellValue("navigatetourl");
			break;
		case closenavigatedurl:
			cell.setCellValue("closenavigatedurl");
			break;
		case authcredentials:
			cell.setCellValue("authcredentials");
			break;
		case linkscript:
			cell.setCellValue("linkscript");
			break;
		case startloop:
			cell.setCellValue("startloop");
			break;
		case endloop:
			cell.setCellValue("endloop");
			break;
		case startif:
			cell.setCellValue("startif");
			break;
		case then:
			cell.setCellValue("then");
			break;
		case startelse:
			cell.setCellValue("startelse");
			break;
		case endif:
			cell.setCellValue("endif");
			break;
		case presstabkey:
			cell.setCellValue("presstabkey");
			break;
		case pressenterkey:
			cell.setCellValue("pressenterkey");
			break;
		case verifyelementtextcontain:
			cell.setCellValue("verifyelementtextcontain");
			break;
		case focusout:
			cell.setCellValue("focusout");
			break;
		case tollcheck:
			cell.setCellValue("tollcheck");
			break;
		case entertextandtab:
			cell.setCellValue("entertextandtab");
			break;
		case checkbox:
			cell.setCellValue("checkbox");
			break;
		case back:
			cell.setCellValue("back");
			break;
		case drag:
			cell.setCellValue("drag");
			break;
		case drop:
			cell.setCellValue("drop");
			break;
		default:
			break;
		}
	}
}
