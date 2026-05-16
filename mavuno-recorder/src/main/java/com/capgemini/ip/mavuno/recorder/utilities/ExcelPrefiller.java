package com.capgemini.ip.mavuno.recorder.utilities;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;

import jxl.Sheet;
import jxl.Workbook;
import jxl.read.biff.BiffException;

import org.apache.log4j.Logger;

import com.capgemini.ip.mavuno.recorder.execution.bean.StepDetails;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.utilities.DateUtility;

/**
 * The Class ExcelPrefiller.
 */
public class ExcelPrefiller {

	/** The Constant logger. */
	private static final Logger logger = Logger.getLogger(ExcelPrefiller.class);

	/**
	 * Read from excel sheet.
	 *
	 * @param uploadPath
	 *            the upload path
	 * @param testCaseName
	 *            the test case name
	 * @return the list
	 * @throws FileNotFoundException
	 *             the file not found exception
	 */
	public List<StepDetails> readFromExcelSheet(final String uploadPath, final String testCaseName) {

		FileInputStream filein = null;
		try {
			filein = new FileInputStream(uploadPath);
		} catch (final IOException ex) {
			logger.error(DateUtility.getSystemInfo() + " : Excel File doesn't exist. Please provide a valid Excel file.");
			logger.error(ex.getMessage(), ex);
			JOptionPane.showMessageDialog(null, "Excel File doesn't exist. Please provide a valid Excel file.");
		}
		Workbook workBook = null;
		String[] excelContents = new String[KeyConstants.MAX_COLOUMN_COUNT + 3];
		final List<StepDetails> stepDetailsList = new ArrayList<StepDetails>();
		try {
			workBook = Workbook.getWorkbook(filein);
			final Sheet sheet = workBook.getSheet(testCaseName);
			if (sheet != null) {
				for (int row = KeyConstants.TESTCASE_INFORMATIVE_TOTAL_ROWS + 1; row < sheet.getRows();) {
					final String keyWord = sheet.getCell(0, row).getContents();
					if (keyWord == null || keyWord.trim().length() <= 0 || keyWord.trim().equals("")) {
						break;
					} else {
						excelContents = readExcelContentByRow(sheet, excelContents, row);
						final StepDetails stepDetails = new StepDetails(excelContents[0].equals("select") ? "dropdown"
							: excelContents[0], excelContents[1], excelContents[2], excelContents[3], excelContents[4],
							excelContents[5], excelContents[6], excelContents[7].equals("Y") ? true : false,
							excelContents[8].equals("Y") ? true : false, excelContents[9].equals("Y") ? true : false,
									excelContents[10], excelContents[11]);
						stepDetailsList.add(stepDetails);
						row++;
					}
				}
			}
		} catch (final BiffException e) {
			logger.error(e);
		} catch (final IOException e) {
			logger.error(e);
		} finally {
			if (workBook != null) {
				workBook.close();
			}
			try {
				if (filein != null) {
					filein.close();
				}
			} catch (final IOException e) {
				logger.error(e);
			}
		}
		return stepDetailsList;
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
		final int currentColoumnCount = KeyConstants.MAX_COLOUMN_COUNT + 1;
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
		if (sheet.getRow(row).length > newColoumnCount + 1 && sheet.getCell(newColoumnCount + 1, row).getContents() != null
			&& sheet.getCell(newColoumnCount + 1, row).getContents().trim().length() > 0) {
			excelContents[newColoumnCount + 1] = sheet.getCell(newColoumnCount + 1, row).getContents();
		} else {
			excelContents[newColoumnCount + 1] = "";
		}
		if (sheet.getRow(row).length > currentColoumnCount + 1 && sheet.getCell(currentColoumnCount + 1, row).getContents() != null
			&& sheet.getCell(currentColoumnCount + 1, row).getContents().trim().length() > 0) {
			excelContents[currentColoumnCount + 1] = sheet.getCell(currentColoumnCount + 1, row).getContents();
		} else {
			excelContents[currentColoumnCount + 1] = "";
		}
		return excelContents;
	}
}
