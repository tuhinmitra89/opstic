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
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

import com.capgemini.ip.mavuno.service.bean.executor.ExecutionBean;
import com.capgemini.ip.mavuno.service.bean.executor.UITestCaseSuit;
import com.capgemini.ip.mavuno.service.bean.executor.UITestCaseSuitHolder;

/**
 * The Class UIExcelUrlsReader.
 */
@Service("uiExcelReader")
@Scope("singleton")
public class UIExcelUrlsReader {

	/** The logger. */
	private static final Logger logger = Logger.getLogger(UIExcelUrlsReader.class);

	/**
	 * Read urls test case suit list.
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
	 */
	public List<UITestCaseSuitHolder> readUrlsTestCaseSuitList(final String userName, final String uploadPath,
		final ExecutionBean executionBean) throws FileNotFoundException {


		final String excelSheetNameConso = executionBean.getExcelFileNameNew();
		final String[] excelSheetNames = excelSheetNameConso.split(";");
		final List<String> excelList = Arrays.asList(excelSheetNames);

		final List<UITestCaseSuitHolder> uiTestCaseHolderList = new ArrayList<UITestCaseSuitHolder>();

		for (final String excelSheetName : excelList) {
			final FileInputStream filein = new FileInputStream(uploadPath + File.separator + userName + File.separator
				+ executionBean.getBatchName() + File.separator + excelSheetName);

			final List<UITestCaseSuit> uITestCaseSuitList = new ArrayList<UITestCaseSuit>();
			int id = 1;
			try {
				final Workbook workBook = Workbook.getWorkbook(filein);
				final Sheet sheet = workBook.getSheet("urls");
				for (int row = 1; row < sheet.getRows(); row++) {
					final String url = sheet.getCell(1, row).getContents();
					if (url == null || url.trim().length() <= 0 || url.trim().equals("")) {
						break;
					} else {
						final UITestCaseSuit uITestCaseSuit = new UITestCaseSuit();
						for (int coloumn = 0; coloumn < sheet.getColumns(); coloumn++) {
							final String value = sheet.getCell(coloumn, row).getContents();
							switch (coloumn) {
							case 0:
								uITestCaseSuit.setTestDescription(value);
								break;
							case 1:
								uITestCaseSuit.setUrl(value);
								break;
							case 2:
								uITestCaseSuit.setWaitTime(value);
								break;
							default:
								break;
							}
						}
						uITestCaseSuit.setId(id++);
						uITestCaseSuitList.add(uITestCaseSuit);
					}
				}
			} catch (final BiffException e) {
				logger.error(e);
			} catch (final IOException e) {
				logger.error(e);
			}
			final UITestCaseSuitHolder uiTestCaseSuitHolder = new UITestCaseSuitHolder();
			uiTestCaseSuitHolder.setUiTestCaseSuitList(uITestCaseSuitList);
			uiTestCaseSuitHolder.setExcelSheetName(excelSheetName);
			uiTestCaseHolderList.add(uiTestCaseSuitHolder);
		}
		return uiTestCaseHolderList;
	}

}
