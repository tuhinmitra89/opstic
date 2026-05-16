package com.capgemini.ip.mavuno.recorder.utilities;

import java.awt.HeadlessException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import javax.swing.JCheckBox;
import javax.swing.JOptionPane;

import org.apache.log4j.Logger;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.json.JSONException;
import org.json.JSONObject;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

import com.capgemini.ip.mavuno.recorder.enums.EventEnum;

// TODO: Auto-generated Javadoc
/**
 * The Class CreateTestCase.
 */
public class CreateTestCase {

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

	/** The ele. */
	private JSONObject ele = null;

	/** The first_index. */
	private int firstIndex = 9;

	/** The previous_value. */
	private String previousValue = null;

	/** The previous_ele. */
	private JSONObject previousEle = null;

	/** The flag. */
	boolean flag = false;

	/** The is new test. */
	private boolean isNewTest = false;


	/**
	 * Test case.
	 *
	 * @param element
	 *            the element
	 * @param testcaseName
	 *            the testcase name
	 * @param selectedPath
	 *            the selected path
	 * @param des
	 *            the des
	 * @param tester
	 *            the tester
	 * @param elementList
	 *            the element list
	 * @param dimension
	 *            the dimension
	 * @param selectedBrowser
	 *            the selected browser
	 * @param url
	 *            the url
	 * @param selectedOS
	 *            the selected_ os
	 * @param driver
	 *            the driver
	 * @param previousWindow
	 *            the previous window
	 * @param deviceName
	 *            the device name
	 * @throws InvalidFormatException
	 *             the invalid format exception
	 * @throws JSONException
	 *             the JSON exception
	 */
	public void testCase(final JSONObject element, final String testcaseName, final String selectedPath, final String des,
		final String tester, final List<JSONObject> elementList, final String dimension, final String selectedBrowser,
		final String url, final String selectedOS, final WebDriver driver, final List<String> previousWindow,
		final String deviceName) throws InvalidFormatException, JSONException {

		FileInputStream file = null;
		try {
			file = new FileInputStream(new File(selectedPath));
			if (file != null) {
				workbook = new HSSFWorkbook(file);
			}
		} catch (final FileNotFoundException ex) {
			logger.error(ex.getMessage(), ex);
		} catch (final IOException ex) {
			logger.error(ex.getMessage(), ex);
		}


		if (elementList != null && elementList.size() > 0) {

			for (final JSONObject ob : elementList) {

				if (element.get("path").toString() != null && element.get("path").toString().length() > 0
					&& ob.get("path").toString().equals(element.get("path").toString())
					&& ob.get("id").toString().equals(element.get("id").toString())
					&& ob.get("value").toString().equals(element.get("value").toString())) {
					flag = true;
					break;
				}
			}
			if (flag) {
				final Object[] options1 = { "Add Element", "Update Element", "Quit" };

				final int result = JOptionPane.showOptionDialog(null, "Element already exists", "Element already exists",
					JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE, null, options1, null);
				if (result == JOptionPane.YES_OPTION) {
					populateExcel(workbook, element, selectedPath, testcaseName, des, tester, dimension, selectedBrowser, url,
						selectedOS, driver, previousWindow, deviceName);
				} else if (result == JOptionPane.NO_OPTION) {
					updateElement(workbook, element, selectedPath, testcaseName);
				}

			} else {
				populateExcel(workbook, element, selectedPath, testcaseName, des, tester, dimension, selectedBrowser, url,
					selectedOS, driver, previousWindow, deviceName);

			}

		} else {
			populateExcel(workbook, element, selectedPath, testcaseName, des, tester, dimension, selectedBrowser, url, selectedOS,
				driver, previousWindow, deviceName);
		}
		elementList.add(element);
		try {
			file.close();
		} catch (final IOException ex) {
			logger.error(ex.getMessage(), ex);
		}
	}

	/**
	 * Populate excel.
	 *
	 * @param workbook
	 *            the workbook
	 * @param element
	 *            the element
	 * @param selectedPath
	 *            the selectedPath
	 * @param testcaseName
	 *            the testcaseName
	 * @param des
	 *            the des
	 * @param tester
	 *            the tester
	 * @param dimension
	 *            the dimension
	 * @param selectedBrowser
	 *            the selectedBrowser
	 * @param url
	 *            the url
	 * @param selectedOS
	 *            the selected_ os
	 * @param driver
	 *            the driver
	 * @param previousWindow
	 *            the previous window
	 * @param deviceName
	 *            the device name
	 * @throws JSONException
	 *             the JSON exception
	 */
	public void populateExcel(final HSSFWorkbook workbook, final JSONObject element, final String selectedPath,
		final String testcaseName, final String des, final String tester, final String dimension, final String selectedBrowser,
		final String url, final String selectedOS, final WebDriver driver, final List<String> previousWindow,
		final String deviceName) throws JSONException {

		// creating new workbook
		if ((sheet = workbook.getSheet(testcaseName)) == null) {


			isNewTest = true;
			firstIndex = 9;
			sheet = workbook.createSheet(testcaseName);
			ele = new JSONObject();

			ele = element;

			if (ele.getString("tagName").toString().equalsIgnoreCase("navigatetourl")) {
				navigateToUrl(driver, previousWindow);
			}

			for (int i = 0; i < 8; i++) {
				row = sheet.createRow(i);
				cell = row.createCell(0);
				if (i == 0) {
					cell.setCellValue("TestcaseName");
					cell = row.createCell(1);
					cell.setCellValue(testcaseName);
				}
				if (i == 1) {
					cell.setCellValue("Description");
					cell = row.createCell(1);
					cell.setCellValue(des);
				}
				if (i == 2) {
					cell.setCellValue("Tester");
					cell = row.createCell(1);
					cell.setCellValue(tester);
				}
				if (i == 3) {
					cell.setCellValue("Device");
					cell = row.createCell(1);
					cell.setCellValue(deviceName);

				}
				if (i == 4) {
					cell.setCellValue("Form Factor");
					cell = row.createCell(1);
					cell.setCellValue(dimension);

				}
				if (i == 5) {
					cell.setCellValue("Reference Browser");
					cell = row.createCell(1);
					cell.setCellValue(selectedBrowser);

				}
				if (i == 6) {
					cell.setCellValue("Reference OS");
					cell = row.createCell(1);
					cell.setCellValue(selectedOS);

				}
				if (i == 7) {
					cell.setCellValue("URL");
					cell = row.createCell(1);
					cell.setCellValue(url);

				}

			}
			row = sheet.createRow(8);
			for (int i = 0; i < 11; i++) {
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
					cell.setCellValue("Comments");
				}
			}

			if (ele.get("id") != null && ele.getString("id").trim().length() > 0) {
				writeExcel();
			} else {
				if (ele.get("name") != null && ele.getString("name").trim().length() > 0) {
					writeExcel();
				} else {
					writeExcel();
				}
			}

		} // new workbook ends

		// if test case exists
		else {
			boolean isPresent = false;
			sheet = workbook.getSheet(testcaseName);
			ele = new JSONObject();
			ele = element;
			firstIndex = sheet.getPhysicalNumberOfRows();

			if (ele == previousEle && !ele.getString("tagName").toString().equalsIgnoreCase("navigatetourl")
				&& !ele.getString("tagName").toString().equalsIgnoreCase("closenavigatedurl")) {
				firstIndex = firstIndex - 1;
			}
			if (!isNewTest && ele.getString("tagName").toString().equalsIgnoreCase("navigatetourl")) {
				for (final Row row : sheet) {
					for (final Cell cell : row) {
						if (cell.getCellType() == Cell.CELL_TYPE_STRING) {
							if (cell.getRichStringCellValue().getString().trim().equalsIgnoreCase("navigatetourl")) {
								isPresent = true;
								break;
							}
						}
					}

				}
				if (isPresent) {
					final Object[] options1 = { "NavigateTo", "NavigateTo and Record", "Quit" };
					final int result = JOptionPane.showOptionDialog(null, "NavigateToUrl already exists",
						"NavigateToUrl already exists", JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE, null,
						options1, null);
					if (result == JOptionPane.YES_OPTION) {
						navigateToUrl(driver, previousWindow);
					} else if (result == JOptionPane.NO_OPTION) {
						navigateToUrl(driver, previousWindow);
						if (ele.get("id") != null && ele.getString("id").trim().length() > 0) {
							writeExcel();
						} else {
							if (ele.get("name") != null && ele.getString("name").trim().length() > 0) {
								writeExcel();
							} else {
								writeExcel();
							}
						}
					}
				} else {
					navigateToUrl(driver, previousWindow);
					if (ele.get("id") != null && ele.getString("id").trim().length() > 0) {
						writeExcel();
					} else {
						if (ele.get("name") != null && ele.getString("name").trim().length() > 0) {
							writeExcel();
						} else {
							writeExcel();
						}
					}
				}
			} else {
				if (ele.getString("tagName").toString().equalsIgnoreCase("navigatetourl")) {
					navigateToUrl(driver, previousWindow);
				}
				if (ele.get("id") != null && ele.getString("id").trim().length() > 0) {
					writeExcel();
				} else {
					if (ele.get("name") != null && ele.getString("name").trim().length() > 0) {
						writeExcel();
					} else {
						writeExcel();
					}

				}
			}
			previousEle = ele;
		} // modification of workbook ends

		try {
			final FileOutputStream out = new FileOutputStream(new File(selectedPath));
			workbook.write(out);
			out.close();
		} catch (final IOException ex) {
			logger.debug("Showing message: Element addition failed.");
			logger.error(ex.getMessage(), ex);
			JOptionPane.showMessageDialog(null, "Element addition failed");
		}

	}

	/**
	 * Update element.
	 *
	 * @param workbook
	 *            the workbook
	 * @param element
	 *            the element
	 * @param selectedPath
	 *            the selectedPath
	 * @param testcaseName
	 *            the testcaseName
	 * @throws JSONException
	 *             the JSON exception
	 */
	public void updateElement(final HSSFWorkbook workbook, final JSONObject element, final String selectedPath,
		final String testcaseName) throws JSONException {

		int row_num = 0;
		int count = 0;
		sheet = workbook.getSheet(testcaseName);
		ele = new JSONObject();
		ele = element;

		for (final Row row : sheet) {

			for (final Cell cell : row) {
				if (cell.getCellType() == Cell.CELL_TYPE_STRING) {
					if (cell.getRichStringCellValue().getString().trim().equals(ele.getString("path").toString())) {
						count++;
						row_num = row.getRowNum();
						flag = true;
						break;
					}
				}
			}

		}
		if (count < 2) {
			row = sheet.createRow(row_num);
			for (int i = 0; i < 10; i++) {
				cell = row.createCell(i);
				if (i == 0) {
					populateKeyWord();
				}
				if (i == 1) {
					if (ele.getString("tagName").toString().equals("ExecuteJS")) {
						cell.setCellValue("");
					} else {
						cell.setCellValue(ele.getString("id"));
					}
				}
				if (i == 2) {

					if (ele.getString("tagName").toString().equals("ExecuteJS")) {
						cell.setCellValue("");
					} else {
						cell.setCellValue(ele.getString("name"));
					}
				}
				if (i == 3) {


					if (ele.getString("path") != null) {
						cell.setCellValue(ele.getString("path"));
					} else {
						cell.setCellValue("HTML");
					}
				}
				if (i == 4) {

					cell.setCellValue(ele.getString("value"));

				}
				if (i == 5) {

					if (ele.getString("waitTime") == null) {
						cell.setCellValue(0);
					} else {
						cell.setCellValue(ele.getString("waitTime"));
					}
				}
				if (i == 6) {

					cell.setCellValue(ele.getString("stepDes"));
				}
				if (i == 7) {

					cell.setCellValue(ele.getString("uiCheck"));
				}
				if (i == 8) {

					cell.setCellValue(ele.getString("screenshotFlag"));
				}
				if (i == 9) {

					cell.setCellValue(ele.getString("failureCheck"));
				}
			}
		} else {
			logger.debug("Showing message: Multiple instances of element present, update manually.");
			JOptionPane.showMessageDialog(null, "Multiple instances of element present, update manually");
		}

		try {
			final FileOutputStream out = new FileOutputStream(new File(selectedPath));
			workbook.write(out);
			out.close();
		} catch (final IOException ex) {
			logger.debug("Showing message: Element addition failed.");
			logger.error(ex.getMessage(), ex);
			JOptionPane.showMessageDialog(null, "Element addition failed");
		} catch (final Exception ex) {
			logger.error(ex.getMessage(), ex);
		}
	}

	/**
	 * Switch window populate excel.
	 *
	 * @param selectedPath
	 *            the selectedPath
	 * @param testcaseName
	 *            the testcaseName
	 * @param gotoChildParent
	 *            the goto child parent
	 * @param waitTime
	 *            the waitTime
	 * @param isUICheck
	 *            the is ui check
	 * @param isScreenShotCheck
	 *            the is screen shot check
	 * @param isFailureCheck
	 *            the is failure check
	 */
	public void switchWindowPopulateExcel(final String selectedPath, final String testcaseName, final String gotoChildParent,
		final String waitTime, final String isUICheck, final String isScreenShotCheck, final String isFailureCheck) {

		FileInputStream file = null;
		try {
			file = new FileInputStream(new File(selectedPath));
			if (file != null) {
				try {
					workbook = new HSSFWorkbook(file);
					try {
						sheet = workbook.getSheet(testcaseName);
						if (sheet.getPhysicalNumberOfRows() == firstIndex) {
							row = sheet.createRow(firstIndex++);
						} else {
							final int num = sheet.getPhysicalNumberOfRows();
							row = sheet.createRow(num);
						}
						cell = row.createCell(0);
						cell.setCellValue(gotoChildParent);
						cell = row.createCell(5);
						cell.setCellValue(waitTime);
						cell = row.createCell(7);
						cell.setCellValue(isUICheck);
						cell = row.createCell(8);
						cell.setCellValue(isScreenShotCheck);
						cell = row.createCell(9);
						cell.setCellValue(isFailureCheck);
						try {
							final FileOutputStream out = new FileOutputStream(new File(selectedPath));
							workbook.write(out);
							out.close();
						} catch (final IOException ex) {
							logger.debug("Showing message: Close the selected excel file.");
							logger.error(ex.getMessage(), ex);
							JOptionPane.showMessageDialog(null, "Close the selected excel file.");
						}
					} catch (final Exception ex) {
						logger.debug("Showing message: Test case doesnot exist.");
						logger.error(ex.getMessage(), ex);
						JOptionPane.showMessageDialog(null, "Test case doesnot exist");
					}

					firstIndex = sheet.getPhysicalNumberOfRows();


				} catch (final IOException ex) {
					logger.debug("Showing message: Close the selected excel file if open.");
					logger.error(ex.getMessage(), ex);
					JOptionPane.showMessageDialog(null, "Close the selected excel file if open.");
				}
			}
		} catch (final Exception ex) {
			logger.debug("Showing message: Could not find the specified spread sheet.");
			logger.error(ex.getMessage(), ex);
			JOptionPane.showMessageDialog(null, "Could not find the specified spread sheet.");
		}


	}

	/**
	 * Switch to parent window.
	 *
	 * @param selectedPath
	 *            the selectedPath
	 * @param testcaseName
	 *            the testcaseName
	 * @param gotoChildParent
	 *            the goto child parent
	 * @param waitTime
	 *            the wait time
	 * @param isUICheck
	 *            the is ui check
	 * @param driver
	 *            the driver
	 * @param isScreenShotCheck
	 *            the is screen shot check
	 * @param isFailureCheck
	 *            the is failure check
	 */
	public void switchToParentWindow(final String selectedPath, final String testcaseName, final String gotoChildParent,
		final String waitTime, final String isUICheck, final WebDriver driver, final String isScreenShotCheck,
		final String isFailureCheck) {
		switchWindowPopulateExcel(selectedPath, testcaseName, gotoChildParent, waitTime, isUICheck, isScreenShotCheck,
			isFailureCheck);
	}

	/**
	 * Switch to child window.
	 *
	 * @param selectedPath
	 *            the selectedPath
	 * @param testcaseName
	 *            the testcaseName
	 * @param gotoChildParent
	 *            the goto child parent
	 * @param waitTime
	 *            the wait time
	 * @param isUICheck
	 *            the is ui check
	 * @param driver
	 *            the driver
	 * @param previousWindow
	 *            the previousWindow
	 * @param stepUICheck
	 *            the step ui check
	 * @param isScreenShotCheck
	 *            the is screen shot check
	 * @param screenshotCheck
	 *            the screenshot check
	 * @param failureCheck
	 *            the failure check
	 * @param isfailureCheck
	 *            the isfailure check
	 */
	public void switchToChildWindow(final String selectedPath, final String testcaseName, final String gotoChildParent,
		final String waitTime, final String isUICheck, final WebDriver driver, final List<String> previousWindow,
		final JCheckBox stepUICheck, final String isScreenShotCheck, final JCheckBox screenshotCheck, final JCheckBox failureCheck,
		final String isfailureCheck) {
		boolean isPresent = false;
		if (isNewTest) {
			switchC(selectedPath, testcaseName, gotoChildParent, waitTime, isUICheck, driver, previousWindow, stepUICheck,
				isScreenShotCheck, screenshotCheck, failureCheck, isfailureCheck);
		} else {
			FileInputStream file = null;
			try {
				file = new FileInputStream(new File(selectedPath));
				if (file != null) {
					workbook = new HSSFWorkbook(file);
					sheet = workbook.getSheet(testcaseName);
					for (final Row row : sheet) {
						for (final Cell cell : row) {
							if (cell.getCellType() == Cell.CELL_TYPE_STRING) {
								if (cell.getRichStringCellValue().getString().trim().equalsIgnoreCase("gotochildwindow")) {
									isPresent = true;
									break;
								}
							}
						}

					}
					if (isPresent) {
						final Object[] options1 = { "SwitchTo", "SwitchTo and Record", "Quit" };
						final int result = JOptionPane.showOptionDialog(null, "Gotochildwindow already exists",
							"Gotochildwindow already exists", JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE, null,
							options1, null);
						if (result == JOptionPane.YES_OPTION) {
							final Set<String> windows = driver.getWindowHandles();
							final Iterator<String> itr = windows.iterator();
							String lastWindow = "";
							while (itr.hasNext()) {
								lastWindow = itr.next();
							}
							if (windows.size() <= 1) {
								logger.debug("Showing message: No child window is open");
								JOptionPane.showMessageDialog(null, "No child window is open.");
							} else {
								driver.switchTo().window(lastWindow);
								if (!previousWindow.contains(lastWindow)) {
									previousWindow.add(lastWindow);
								}
							}
						} else if (result == JOptionPane.NO_OPTION) {
							switchC(selectedPath, testcaseName, gotoChildParent, waitTime, isUICheck, driver, previousWindow,
								stepUICheck, isScreenShotCheck, screenshotCheck, failureCheck, isfailureCheck);
						}
					} else {
						switchC(selectedPath, testcaseName, gotoChildParent, waitTime, isUICheck, driver, previousWindow,
							stepUICheck, isScreenShotCheck, screenshotCheck, failureCheck, isfailureCheck);
					}

				}

			} catch (final Exception e) {
				logger.debug("Showing message: Could not find the specified spread sheet.");
				logger.error(e.getMessage(), e);
				JOptionPane.showMessageDialog(null, "Could not find the specified spread sheet.");
			}
		}
	}

	/**
	 * Switch c.
	 *
	 * @param selectedPath
	 *            the selectedPath
	 * @param testcaseName
	 *            the testcaseName
	 * @param gotoChildParent
	 *            the goto child parent
	 * @param waitTime
	 *            the wait time
	 * @param isUICheck
	 *            the is ui check
	 * @param driver
	 *            the driver
	 * @param previousWindow
	 *            the previousWindow
	 * @param stepUICheck
	 *            the step ui check
	 * @param isScreenShotCheck
	 *            the is screen shot check
	 * @param screenshotCheck
	 *            the screenshot check
	 * @param failureCheck
	 *            the failure check
	 * @param isfailureCheck
	 *            the isfailure check
	 */
	public void switchC(final String selectedPath, final String testcaseName, final String gotoChildParent, String waitTime,
		String isUICheck, final WebDriver driver, final List<String> previousWindow, final JCheckBox stepUICheck,
		String isScreenShotCheck, final JCheckBox screenshotCheck, final JCheckBox failureCheck, String isfailureCheck) {

		final Set<String> windows = driver.getWindowHandles();
		final Iterator<String> itr = windows.iterator();
		String lastWindow = "";
		while (itr.hasNext()) {
			lastWindow = itr.next();
		}
		if (windows.size() <= 1) {
			logger.debug("Showing message: No child window is open");
			JOptionPane.showMessageDialog(null, "No child window is open.");
		} else {
			driver.switchTo().window(lastWindow);
			if (!previousWindow.contains(lastWindow)) {
				previousWindow.add(lastWindow);
			}
			try {
				if (waitTime == null || waitTime == "Select") {
					waitTime = "0";
				}
				if (stepUICheck.isSelected()) {
					isUICheck = "Y";
				} else {
					isUICheck = "N";
				}
				if (screenshotCheck.isSelected()) {
					isScreenShotCheck = "Y";
				} else {
					isScreenShotCheck = "N";
				}
				if (failureCheck.isSelected()) {
					isfailureCheck = "Y";
				} else {
					isfailureCheck = "N";
				}
				switchWindowPopulateExcel(selectedPath, testcaseName, gotoChildParent, waitTime, isUICheck, isScreenShotCheck,
					isfailureCheck);
			} catch (final Exception exp) {
				logger.debug("Test case not present for parent window");
				logger.error(exp.getMessage(), exp);
				JOptionPane.showMessageDialog(null, "Test case not present for parent window");
			}

		}

	}

	/**
	 * Populate key word.
	 *
	 * @throws JSONException
	 *             the JSON exception
	 */
	private void populateKeyWord() throws JSONException {
		final EventEnum eventEnum = EventEnum.valueOf(ele.getString("tagName").toLowerCase().trim().replaceAll("\\s+", ""));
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
		default:
			break;
		}

	}

	/**
	 * Write excel.
	 *
	 * @throws JSONException
	 *             the JSON exception
	 */
	public void writeExcel() throws JSONException {
		row = sheet.createRow(firstIndex++);
		for (int i = 0; i < 11; i++) {
			cell = row.createCell(i);
			if (i == 0) {
				populateKeyWord();
			}
			if (i == 1) {
				if (ele.getString("tagName").toString().equals("ExecuteJS")) {
					cell.setCellValue("");
				} else {
					cell.setCellValue(ele.getString("id"));
				}

			}
			if (i == 2) {
				if (ele.getString("tagName").toString().equals("ExecuteJS")) {
					cell.setCellValue("");
				} else {
					cell.setCellValue(ele.getString("name"));
				}
			}
			if (i == 3) {
				if (ele.getString("path") != null) {
					cell.setCellValue(ele.getString("path"));
				} else {
					cell.setCellValue("HTML");
				}


			}
			if (i == 4) {

				if (ele.has("value") && ele.get("value") != null && ele.getString("value").trim().length() > 0) {
					if (ele.getString("value") != previousValue) {
						cell.setCellValue(ele.getString("value"));
					}
					previousValue = ele.getString("value");
				}
			}
			if (i == 5) {
				if (ele.getString("waitTime") == null) {
					cell.setCellValue(0);
				} else {
					cell.setCellValue(ele.getString("waitTime"));
				}

			}
			if (i == 6) {

				cell.setCellValue(ele.getString("stepDes"));
			}
			if (i == 7) {

				cell.setCellValue(ele.getString("uiCheck"));
			}
			if (i == 8) {

				cell.setCellValue(ele.getString("screenshotFlag"));
			}
			if (i == 9) {

				cell.setCellValue(ele.getString("failureCheck"));
			}
			if (i == 10) {

				cell.setCellValue(ele.getString("comments"));
			}
		}
	}

	/**
	 * Navigate to url.
	 *
	 * @param driver
	 *            the driver
	 * @param previousWindow
	 *            the previous window
	 * @throws HeadlessException
	 *             the headless exception
	 * @throws JSONException
	 *             the JSON exception
	 */
	private void navigateToUrl(final WebDriver driver, final List<String> previousWindow) throws HeadlessException, JSONException {

		if (ele.getString("value").toString() == null || ele.getString("value").toString().length() == 0) {
			JOptionPane.showMessageDialog(null, "Please provide a proper URL.");
		} else {
			((JavascriptExecutor) driver).executeScript("window.open()");
			final ArrayList<String> windows = new ArrayList<String>(driver.getWindowHandles());
			if (windows.size() <= 1) {
				logger.debug("Showing message: No child window is open");
				JOptionPane.showMessageDialog(null, "No child window is open.");
			} else {
				final String lastWindow = windows.get(windows.size() - 1);
				driver.switchTo().window(lastWindow);
				driver.navigate().to(ele.getString("value").toString());
				if (!previousWindow.contains(lastWindow)) {
					previousWindow.add(lastWindow);
				}
			}
		}

	}
}
