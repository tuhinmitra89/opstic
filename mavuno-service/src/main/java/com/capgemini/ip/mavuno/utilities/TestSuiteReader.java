package com.capgemini.ip.mavuno.utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import jxl.Sheet;
import jxl.Workbook;
import jxl.read.biff.BiffException;

import org.apache.log4j.Logger;

import com.capgemini.ip.mavuno.service.bean.executor.ExecutionBean;
import com.capgemini.ip.mavuno.service.bean.executor.TestCaseSuit;
import com.capgemini.ip.mavuno.service.bean.executor.TestCaseSuitHolder;

/**
 * The Class TestSuiteReader.
 */
public class TestSuiteReader {

	/** The logger. */
	private final Logger logger = Logger.getLogger(TestSuiteReader.class);

	/**
	 * Read test suite.
	 *
	 * @param userName
	 *            the user name
	 * @param uploadPath
	 *            the upload path
	 * @param executionBean
	 *            the execution bean
	 * @return the list
	 * @throws FileNotFoundException
	 *             the file not found exception
	 * @throws BiffException
	 *             the biff exception
	 */
	public List<TestCaseSuit> readTestSuite(final String userName, final String uploadPath, final ExecutionBean executionBean,
		final String excelSheetName) throws FileNotFoundException, BiffException {

		final FileInputStream filein = new FileInputStream(uploadPath + File.separator + userName + File.separator
			+ executionBean.getBatchName() + File.separator + excelSheetName);
		Workbook workBook;
		Sheet sheet;
		final List<TestCaseSuit> testCaseSuits = new ArrayList<TestCaseSuit>();
		try {
			workBook = Workbook.getWorkbook(filein);
			final String[] sheetNames = workBook.getSheetNames();
			for (int i = 0; i < sheetNames.length; i++) {
				sheet = workBook.getSheet(sheetNames[i]);
				if (sheet.getRows() > 0) {
					final String ref_os = sheet.getCell(1, 6).getContents();
					final String ref_browser = sheet.getCell(1, 5).getContents();
					final String formFactor = sheet.getCell(1, 4).getContents();
					final TestCaseSuit testCaseSuit = new TestCaseSuit();
					testCaseSuit.setReferenceBrowser(ref_browser);
					testCaseSuit.setReferenceOS(ref_os);
					testCaseSuit.setFormFactor(formFactor);
					testCaseSuit.setTestCaseName(sheetNames[i]);
					testCaseSuits.add(testCaseSuit);
				}
			}
		} catch (final IOException e) {
			logger.error(e);
		}

		return testCaseSuits;
	}

	public List<TestCaseSuitHolder> readTestSuiteList(final String userName, final String uploadPath,
		final ExecutionBean executionBean) throws FileNotFoundException, BiffException {

		final String excelSheetNameConso = executionBean.getExcelFileNameNew();
		final String[] excelSheetNames = excelSheetNameConso.split(";");
		final List<String> excelList = Arrays.asList(excelSheetNames);

		Workbook workBook;
		Sheet sheet;
		final List<TestCaseSuitHolder> testCaseSuitHolderList = new ArrayList<TestCaseSuitHolder>();

		for (final String excelSheetName : excelList) {
			final TestCaseSuitHolder testCaseSuitHolder = new TestCaseSuitHolder();
			final FileInputStream filein = new FileInputStream(uploadPath + File.separator + userName + File.separator
				+ executionBean.getBatchName() + File.separator + excelSheetName);

			try {
				final List<TestCaseSuit> testCaseSuits = new ArrayList<TestCaseSuit>();
				workBook = Workbook.getWorkbook(filein);
				final String[] sheetNames = workBook.getSheetNames();
				testCaseSuitHolder.setNoOfTabs(sheetNames.length);
				testCaseSuitHolder.setExcelSheet(excelSheetName);
				for (int i = 0; i < sheetNames.length; i++) {
					sheet = workBook.getSheet(sheetNames[i]);
					if (sheet.getRows() > 0) {
						final String ref_os = sheet.getCell(1, 6).getContents();
						final String ref_browser = sheet.getCell(1, 5).getContents();
						final String formFactor = sheet.getCell(1, 4).getContents();
						final TestCaseSuit testCaseSuit = new TestCaseSuit();
						testCaseSuit.setReferenceBrowser(ref_browser);
						testCaseSuit.setReferenceOS(ref_os);
						testCaseSuit.setFormFactor(formFactor);
						testCaseSuit.setTestCaseName(sheetNames[i]);
						testCaseSuits.add(testCaseSuit);
					}
				}
				testCaseSuitHolder.setTestCaseSuitList(testCaseSuits);
			} catch (final IOException e) {
				logger.error(e);
			}
			testCaseSuitHolderList.add(testCaseSuitHolder);
		}
		return testCaseSuitHolderList;
	}
}
