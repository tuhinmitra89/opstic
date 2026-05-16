package com.capgemini.ip.mavuno.utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;

import com.capgemini.ip.mavuno.persistence.entity.Execution;
import com.capgemini.ip.mavuno.persistence.entity.TestCaseDetails;
import com.capgemini.ip.mavuno.service.bean.executor.ExecutionBean;
import com.capgemini.ip.mavuno.service.bean.executor.SingleThreadExecutionBean;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.bean.node.TestStep;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.service.enums.EventEnum;
import com.capgemini.ip.mavuno.service.execution.BatchExecutionBO;
import com.capgemini.ip.mavuno.service.execution.ExecutionDetailsBO;
import com.capgemini.ip.mavuno.service.execution.TestCaseBO;
import com.x5.template.Chunk;
import com.x5.template.Theme;

/**
 * The Class HTMLReportWriter.
 */
public class HTMLReportWriter {

	/** The execution details bo. */
	@Autowired
	private ExecutionDetailsBO executionDetailsBO;

	/** The batch execution bo. */
	@Autowired
	private BatchExecutionBO batchExecutionBO;

	/** The excel report writer. */
	@Autowired
	ExcelReportWriter excelReportWriter;

	/** The test case bo. */
	@Autowired
	private TestCaseBO testCaseBO;

	/** The Constant logger. */
	private static final Logger logger = Logger.getLogger(HTMLReportWriter.class);

	/**
	 * Write html report.
	 *
	 * @param uploadPath
	 *            the upload path
	 * @param htmlReportPath
	 *            the html report path
	 * @param templatePath
	 *            the template path
	 * @param stepResult
	 *            the step result
	 * @param testStepMap
	 *            the test step map
	 * @param startTime
	 *            the start time
	 * @param endTime
	 *            the end time
	 * @param browser
	 *            the browser
	 * @param version
	 *            the version
	 * @param os
	 *            the os
	 * @param todaysDate
	 *            the todays date
	 * @param testName
	 *            the test name
	 * @param pageUpload
	 *            the page upload
	 * @param isUITest
	 *            the is ui test
	 * @param formFactor
	 *            the form factor
	 * @param executionId
	 *            the execution id
	 * @param singleThreadExecutionBean
	 *            the single thread execution bean
	 * @param targetDevice
	 *            the target device
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 */
	public void writeHTMLReport(final String uploadPath, final String htmlReportPath, final String templatePath,
		final Map<Integer, Result> stepResult, final Map<Integer, TestStep> testStepMap, final long startTime, final long endTime,
		final String browser, final String version, String os, final String todaysDate, final String testName,
		final String pageUpload, final boolean isUITest, final String formFactor, final int executionId,
		final SingleThreadExecutionBean singleThreadExecutionBean, final String targetDevice) throws IOException {


		final String themeLayers = "";

		final Theme theme = new Theme(templatePath, themeLayers);
		if (testStepMap != null && testStepMap.keySet() != null) {
			final String[] htmlArray = new String[testStepMap.keySet().size()];
			Chunk htmlChunk = null;
			if (isUITest) {
				htmlChunk = theme.makeChunk("functionalUIResultTemplate#resultChunk");
			} else {
				htmlChunk = theme.makeChunk("resultTemplate#resultChunk");
			}

			final Iterator<Integer> itr = testStepMap.keySet() != null ? testStepMap.keySet().iterator() : null;
			int j = 0;
			int totalSteps = 0;
			int passedSteps = 0;
			final List<String> uiScreenshot = new ArrayList<String>();
			if (itr != null) {
				while (itr.hasNext()) {
					final Integer i = itr.next();
					final TestStep testStep = testStepMap.get(i);
					if (testStep.getKeyWord().equalsIgnoreCase(EventEnum.authcredentials.toString())) {
						continue;
					}
					final Result res = stepResult.get(i);
					final StringBuilder builder = new StringBuilder();
					if ("".equals(testStepMap.get(i).getStepDescr())) {
						final String textMsg = getText(testStepMap.get(i).getKeyWord());
						String searchValue = "";
						if (testStepMap.get(i).getId() != null && testStepMap.get(i).getId().trim().length() > 0) {
							searchValue = testStepMap.get(i).getId();
						} else if (testStepMap.get(i).getName() != null && testStepMap.get(i).getName().trim().length() > 0) {
							searchValue = testStepMap.get(i).getName();
						} else {
							searchValue = testStepMap.get(i).getPath();
						}
						builder.append("<td>" + textMsg + searchValue + "</td>");

					} else {
						builder.append("<td>" + testStepMap.get(i).getStepDescr() + "</td>");

					}
					if (testStepMap.get(i).getStepDescr().contains("password")) {
						builder.append("<td>**************</td>");
					} else if (!testStepMap.get(i).getSearchData().contains(KeyConstants.MAVUNO_SELECT_DIVIDER)) {
						builder.append("<td>" + testStepMap.get(i).getSearchData() + "</td>");
					} else {
						builder.append("<td>" + testStepMap.get(i).getSearchData().split(KeyConstants.MAVUNO_SELECT_DIVIDER)[0]
							+ "</td>");
					}

					final String fileName = "screenshot/" + testName + "_step" + (i - KeyConstants.TESTCASE_INFORMATIVE_TOTAL_ROWS)
						+ ".png";
					final String strScreenshotPath = htmlReportPath + File.separator + fileName;
					if (res != null) {
						if (stepResult.get(i).getStatus().equalsIgnoreCase("Pass")) {
							builder.append("<td><font color='Green'>" + stepResult.get(i).getStatus() + "</td>");
							passedSteps = passedSteps + 1;
						} else {
							builder.append("<td><font color='Red'>" + stepResult.get(i).getStatus() + "</td>");
						}
						builder.append("<td>" + stepResult.get(i).getEnvironmentalError() + "</td>");

						// For Scrollable Component
						if ("scroll".equalsIgnoreCase(testStepMap.get(i).getKeyWord())) {
							final int stepnum = i - KeyConstants.TESTCASE_INFORMATIVE_TOTAL_ROWS;
							final File dir = new File(htmlReportPath + "/screenshot/");
							final String[] FileNameList = dir.list(new FilenameFilter() {
								@Override
								public boolean accept(final File dir, final String name) {
									return name.matches(".*" + stepnum + "_Scroll_.*.png$");
								}
							});
							builder.append("<td>");
							if (FileNameList != null && FileNameList.length > 0) {
								for (int k = 0; k < FileNameList.length; k++) {
									builder.append(k + 1 + ". <a href=\"screenshot\\" + FileNameList[k] + "\">Screenshot</a> ");
								}
							} else {
								builder.append("No Screenshot available");
							}
							builder.append("</td>");
							if (testStepMap.get(i).isUITest() && isUITest) {
								builder.append("<td><a href='uiHTMLs" + File.separator + "step"
									+ (i - KeyConstants.TESTCASE_INFORMATIVE_TOTAL_ROWS) + ".html'>View UI Result</a></td>");
								uiScreenshot.add("Yes");
							} else {
								uiScreenshot.add("No");
							}
						} else if (new File(strScreenshotPath).isFile()) {
							builder
								.append("<td><a href=\""
									+ fileName
									+ "\"><input type='button' value='VIEW' style='width: 100px; height: 25px; font-weight:bold;'/></a></td>");
							if (testStepMap.get(i).isUITest() && isUITest) {
								final int[] percentages = executionDetailsBO.getExecutionDetail(executionId, i);
								if (percentages[2] > 10) {
									builder.append("<td><a href='uiHTMLs" + File.separator + "step"
										+ (i - KeyConstants.TESTCASE_INFORMATIVE_TOTAL_ROWS)
										+ ".html'><input type='button' value='VIEW (" + percentages[2]
										+ ")' style='width: 100px; height: 25px; font-weight:bold; color: RED;'/></a></td>");
								} else {
									builder.append("<td><a href='uiHTMLs" + File.separator + "step"
										+ (i - KeyConstants.TESTCASE_INFORMATIVE_TOTAL_ROWS)
										+ ".html'><input type='button' value='VIEW (" + percentages[2]
										+ ")' style='width: 100px; height: 25px; font-weight:bold;'/></a></td>");
								}
								builder
									.append("<td><a href='uiHTMLs"
										+ File.separator
										+ "step"
										+ (i - KeyConstants.TESTCASE_INFORMATIVE_TOTAL_ROWS)
										+ "_TScreenshots.html'><input type='button' value='VIEW' style='width: 100px; height: 25px; font-weight:bold;'/></a></td>");
								if (percentages[0] > 15) {
									builder.append("<td><a href='screenshot/XScreenshots" + File.separator + "XScreenshots_"
										+ testName + "_step" + (i - KeyConstants.TESTCASE_INFORMATIVE_TOTAL_ROWS)
										+ ".png'><input type='button' value='VIEW (" + percentages[0]
										+ "%)' style='width: 100px; height: 25px; font-weight:bold; color: RED;'/></a></td>");
								} else {
									builder.append("<td><a href='screenshot/XScreenshots" + File.separator + "XScreenshots_"
										+ testName + "_step" + (i - KeyConstants.TESTCASE_INFORMATIVE_TOTAL_ROWS)
										+ ".png'><input type='button' value='VIEW (" + percentages[0]
										+ "%)' style='width: 100px; height: 25px; font-weight:bold;'/></a></td>");
								}
								uiScreenshot.add("Yes");
							} else {
								uiScreenshot.add("No");

							}
						} else {
							builder.append("<td></td>");
							uiScreenshot.add("No");
						}

						final int totalStep = stepResult.size();
						insertIndividualExecutionDetails(i, stepResult.get(i).getMessage(), stepResult.get(i).getStatus(),
							testStepMap.get(i).getKeyWord(), testStepMap.get(i).getStepDescr(), executionId, new File(
								strScreenshotPath).isFile() ? strScreenshotPath : "Not Available", false, totalStep, stepResult
								.get(i).getEnvironmentalError());
					} else {
						final int totalStep = stepResult.size();
						final boolean isForNotExecutedSteps = true;
						insertIndividualExecutionDetails(i, "Not Available", "Did not Execute", testStepMap.get(i).getKeyWord(),
							testStepMap.get(i).getStepDescr(), executionId, "Not Available", isForNotExecutedSteps, totalStep,
							KeyConstants.NO_ENVIRONMENTAL_ERROR);
						builder.append("<td><font color='Red'>" + "Did not Execute" + "</td>");
						builder.append("<td>" + "Not Available" + "</td>");
						builder.append("<td>" + "No Screenshot available" + "</td>");
						uiScreenshot.add("No");
					}

					htmlArray[j] = builder.toString();
					j++;
					totalSteps++;
				}
			}

			Date date = new Date(startTime);
			Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("IST"));
			calendar.setTime(date);
			String startTimeValHrStr = "";
			String startTimeValMinStr = "";
			String startTimeValSecStr = "";
			final int startTimeValHr = calendar.get(Calendar.HOUR_OF_DAY);
			final int startTimeValMin = calendar.get(Calendar.MINUTE);
			final int startTimeValSec = calendar.get(Calendar.SECOND);

			if (startTimeValHr < 10) {
				startTimeValHrStr = startTimeValHrStr + "0" + String.valueOf(startTimeValHr);
			} else {
				startTimeValHrStr = startTimeValHrStr + String.valueOf(startTimeValHr);
			}
			if (startTimeValMin < 10) {
				startTimeValMinStr = startTimeValMinStr + "0" + String.valueOf(startTimeValMin);
			} else {
				startTimeValMinStr = startTimeValMinStr + String.valueOf(startTimeValMin);
			}
			if (startTimeValSec < 10) {
				startTimeValSecStr = startTimeValSecStr + "0" + String.valueOf(startTimeValSec);
			} else {
				startTimeValSecStr = startTimeValSecStr + String.valueOf(startTimeValSec);
			}
			final String startTimeVal = startTimeValHrStr + ":" + startTimeValMinStr + ":" + startTimeValSecStr;

			date = new Date(endTime);
			calendar = Calendar.getInstance(TimeZone.getTimeZone("IST"));
			calendar.setTime(date);
			final String endTimeVal = "" + calendar.get(Calendar.HOUR_OF_DAY) + ":" + calendar.get(Calendar.MINUTE) + ":"
				+ calendar.get(Calendar.SECOND);

			long secs = (endTime - startTime) / 1000;
			final int hours = (int) (secs / 3600);
			secs = secs % 3600;
			final int mins = (int) (secs / 60);
			secs = secs % 60;

			final String executionTime = "" + hours + ":" + mins + ":" + secs;

			htmlChunk.set("list", htmlArray);
			htmlChunk.set("executionDate", todaysDate);
			htmlChunk.set("executionStartTime", startTimeVal);
			htmlChunk.set("testCaseName", testName);
			if (targetDevice != null && targetDevice.length() > 0) {
				os = targetDevice;
			}
			htmlChunk.set("operatingSystem", os);
			if (version.equals("0")) {
				htmlChunk.set("browser", browser);
				htmlChunk.set("formFactor", "N/A");
			} else {
				htmlChunk.set("browser", browser + "-" + version);
				htmlChunk.set("formFactor", formFactor);
			}

			htmlChunk.set("executionEndTime", endTimeVal);
			htmlChunk.set("elapsedTime", executionTime);
			htmlChunk.set("passedNum", String.valueOf(passedSteps));
			htmlChunk.set("failedNum", String.valueOf(totalSteps - passedSteps));
			htmlChunk.set("passedPer", String.valueOf(100 * passedSteps / totalSteps));
			final File reportPath = new File(htmlReportPath);
			if (!reportPath.exists()) {
				reportPath.mkdirs();
			}
			final File htmlFile = new File(htmlReportPath + File.separator + "result.html");
			final FileOutputStream fs = new FileOutputStream(htmlFile);
			fs.write(htmlChunk.toString().getBytes());
			fs.close();
			excelReportWriter.createSheet(browser, version, os, testName, executionId, formFactor, String.valueOf(passedSteps),
				String.valueOf(totalSteps - passedSteps), String.valueOf(100 * passedSteps / totalSteps), executionTime,
				endTimeVal, startTimeVal, todaysDate, singleThreadExecutionBean, uiScreenshot);
		}

	}


	/**
	 * Message to be shown on results page.
	 *
	 * @param test
	 *            the test
	 * @return the text
	 */
	private String getText(final String test) {

		String textMsg = "";
		final EventEnum eventEnum = Enum.valueOf(EventEnum.class, test.replaceAll("\\s+", ""));
		switch (eventEnum) {
		case entertext:
			textMsg = "Enter text value in: ";
			break;

		case verifytitle:
			textMsg = "Verify text at: ";
			break;

		case click:
		case clickelement:
			textMsg = "Click Element: ";
			break;

		case select:
		case selectfromdropdown:
			textMsg = "Select from dropdown: ";
			break;

		case switch_to:
		case switchto:
			textMsg = "Switch to Window: ";
			break;

		case gotochildwindow:
			textMsg = "Goto child window: ";
			break;

		case backtoparent:
			textMsg = "Goto parent window: ";
			break;

		case executejs:
			textMsg = "Execute JS: ";
			break;

		case verifyelementpresent:
			textMsg = "Verify element present: ";
			break;

		case verifyelementtextpresent:
			textMsg = "Verify element text present: ";
			break;

		case navigatetourl:
			textMsg = "Navigated to Url: ";
			break;

		case closenavigatedurl:
			textMsg = "Navigated back to parent window: ";
			break;

		case presstabkey:
			textMsg = "Tab key press event executed : ";
			break;

		case pressenterkey:
			textMsg = "Enter key press event executed : ";
			break;

		case verifyelementtextcontain:
			textMsg = "Verify element text contain: ";
			break;

		case focusout:
			textMsg = "Focus removed: ";
			break;

		case tollcheck:
			textMsg = "Failure Check: ";
			break;

		case entertextandtab:
			textMsg = "Enter text value in: ";
			break;

		case checkbox:
			textMsg = "Check/Uncheck action perform in: ";
			break;

		case back:
			textMsg = "Move Back focus to previous page: ";
			break;

		case drag:
			textMsg = "Drag Element: ";
			break;

		case drop:
			textMsg = "Drop Element: ";
			break;

		default:
			textMsg = " ";

		}
		return textMsg;

	}

	/**
	 * Copy folder.
	 *
	 * @param src
	 *            the src
	 * @param dest
	 *            the dest
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 */
	private void copyFolder(final File src, final File dest) throws IOException {

		if (src.isDirectory()) {
			// if directory not exists, create it
			if (!dest.exists()) {
				dest.mkdir();
			}
			// list all the directory contents
			final String files[] = src.list();
			for (final String file : files) {
				// construct the src and dest file structure
				final File srcFile = new File(src, file);
				final File destFile = new File(dest, file);
				// recursive copy
				copyFolder(srcFile, destFile);
			}
		} else {
			// if file, then copy it
			// Use bytes stream to support all file types
			final InputStream in = new FileInputStream(src);
			final OutputStream out = new FileOutputStream(dest);
			final byte[] buffer = new byte[1024];
			int length;
			// copy the file content in bytes
			while ((length = in.read(buffer)) > 0) {
				out.write(buffer, 0, length);
			}
			in.close();
			out.close();
		}
	}


	/**
	 * Builds the html chunk.
	 *
	 * @param resultTemplatePath
	 *            the result template path
	 * @param batchId
	 *            the batch id
	 * @param startTimeVal
	 *            the start time val
	 * @param executionBean
	 *            the execution bean
	 * @param testExecutionSet
	 *            the test execution set
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 */
	public void buildHtmlChunk(final String resultTemplatePath, final int batchId, final String startTimeVal,
		final ExecutionBean executionBean, final List<Execution> testExecutionSet) throws IOException {
		final SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

		int i = 0;
		final String endTimeVal = DateUtility.getCurrentTimeVal();

		final Map<String, List<Execution>> testExecutionRefMap = createTargetExecutionMap(testExecutionSet);

		final StringBuilder builder = new StringBuilder();
		final String themeLayers = "";
		final Theme theme = new Theme(resultTemplatePath, themeLayers);

		final List<TestCaseDetails> testCaseDetailList = testCaseBO.getTestCaseList(batchId);

		for (final Execution execution : testExecutionSet) {
			if (execution.isRefExeInd()) {
				final Chunk htmlChunk;
				if (executionBean.isHasBenchMarkReference()) {
					htmlChunk = theme.makeChunk("benchTestSummary#functionalSummaryChunk");
				} else {
					htmlChunk = theme.makeChunk("testSummary#functionalSummaryChunk");
				}
				htmlChunk.set("testCaseName", execution.getTestScriptName());

				String startTimeString = "";
				String endTimeString = "";

				for (final TestCaseDetails testCaseDetails : testCaseDetailList) {
					if (testCaseDetails.getTestCaseName().equals(execution.getTestScriptName())) {
						startTimeString = testCaseDetails.getStartDtm() != null ? new SimpleDateFormat("HH:mm:ss")
						.format(testCaseDetails.getStartDtm()) : new SimpleDateFormat("HH:mm:ss").format(testCaseDetails
							.getEndDtm());
						endTimeString = new SimpleDateFormat("HH:mm:ss").format(testCaseDetails.getEndDtm());
					}
				}

				htmlChunk.set("startDate", sdf.format(new Date()));
				htmlChunk.set("startTime", startTimeString);
				htmlChunk.set("endTime", endTimeString);
				String os = execution.getOs();
				if (os.contains("-MOBILEDEVICE-")) {
					os = os.split("-MOBILEDEVICE-")[1];
					htmlChunk.set("formFactor", "N/A");
				} else {
					htmlChunk.set("formFactor", execution.getFormFactor());
				}
				if (!executionBean.isHasBenchMarkReference()) {
					htmlChunk.set("referenceOS", os);
					htmlChunk.set("referenceBrowser", execution.getBrowser());
				}
				htmlChunk.set("excelName", execution.getExcelSheetName());
				final String errorFileTechnical = executionBean.getUploadPath() + File.separator + executionBean.getUserName()
					+ File.separator + executionBean.getBatchName() + File.separator + execution.getTestScriptName()
					+ File.separator + "Error_Technical.log";
				if (new File(errorFileTechnical).isFile()) {
					htmlChunk.set("technicalException", "Technical Exception");
				}

				final List<Execution> targetList = testExecutionRefMap.get(execution.getTestScriptName());
				final String[] htmlArray = new String[targetList.size()];
				final List<Integer> browserSatsticsList = getBrowserStatistics(targetList);
				htmlChunk.set("totalBrowsers", browserSatsticsList.get(0));
				htmlChunk.set("browsersCompleted", browserSatsticsList.get(1));
				htmlChunk.set("browsersException", browserSatsticsList.get(2));
				htmlChunk.set("browsersCompletedWithException", browserSatsticsList.get(3));
				htmlChunk.set("browsersKilled", browserSatsticsList.get(4));
				htmlChunk.set("successRate", browserSatsticsList.get(5) + "%");
				i = 0;
				for (final Iterator<Execution> targetIterator = targetList.iterator(); targetIterator.hasNext();) {
					final Execution targetTestExecutionDetail = targetIterator.next();

					final String filePath = executionBean.getUploadPath() + File.separator + executionBean.getUserName()
						+ File.separator + executionBean.getBatchName() + File.separator + execution.getTestScriptName();

					builder.setLength(0);
					String targetOs = targetTestExecutionDetail.getOs();
					String targetPlatform = "";
					String targetFilePath = "";
					if (targetOs.contains("-MOBILEDEVICE-")) {
						final String[] targetSpec = targetOs.split("-MOBILEDEVICE-");
						targetOs = targetSpec[1];
						targetPlatform = targetSpec[0];
						builder.append("<td colspan=" + 2 + " align = 'center'>" + targetOs + "</td>");
						targetFilePath = targetPlatform + "_" + targetTestExecutionDetail.getBrowser().replaceAll("-", "_") + "_0"
							+ "_" + targetTestExecutionDetail.getExecutionId();
					} else {
						builder.append("<td colspan=" + 2 + " align = 'center'>" + targetOs + "</td>");
						targetFilePath = targetOs + "_" + targetTestExecutionDetail.getBrowser().replaceAll("-", "_") + "_"
							+ targetTestExecutionDetail.getExecutionId();
					}
					if (executionBean.isHasBenchMarkReference()) {
						builder.append("<td align = 'center'>" + targetTestExecutionDetail.getBrowser() + "</td>");
					}
					builder.append("<td align = 'center'>" + targetTestExecutionDetail.getBrowser() + "</td>");
					builder.append("<td align = 'center'>" + targetTestExecutionDetail.getExeStatus() + "</td>");
					if (KeyConstants.EXECUTION_EXCEPTION.equals(targetTestExecutionDetail.getExeStatus())) {

						final String errorFileTarget = filePath + File.separator + targetFilePath + File.separator
							+ "Error_Target.log";

						final String errorFileReference = filePath + File.separator + "Error_Reference.log";

						if (new File(errorFileTarget).isFile()) {
							builder.append("<td colspan=" + 2 + " align = 'center'>" + "Execution Target:"
								+ targetTestExecutionDetail.getExeStatus() + "</td>");
							if (new File(filePath + File.separator + targetFilePath + "/results/result.html").isFile()) {
								builder.append("<td colspan=" + 2 + " align = 'center'>" + "<a href='" + targetFilePath
									+ "/results/result.html'>View Details</a>" + "&nbsp||&nbsp<a href='" + targetFilePath
									+ "/Error_Target.log'>Exception</a>" + "</td>");
							} else {
								builder.append("<td colspan=" + 2 + " align = 'center'>" + "<a href='" + targetFilePath
									+ "/Error_Target.log'>Exception</a>" + "</td>");
							}

						} else if (new File(errorFileReference).isFile()) {
							builder.append("<td colspan=" + 2 + " align = 'center'>Execution Reference:"
								+ targetTestExecutionDetail.getExeStatus() + "</td>");
							builder.append("<td colspan=" + 2
								+ " align = 'center'><a href='Error_Reference.log'>Exception</a></td>");
						} else {
							builder.append("<td colspan=" + 2 + " align = 'center'>Execution Reference:"
								+ targetTestExecutionDetail.getExeStatus() + "</td>");
							builder.append("<td colspan=" + 2 + " align = 'center'> N/A </td>");
						}
					} else {
						if (!targetTestExecutionDetail.getExeStatus().equals(KeyConstants.EXECUTION_KILLED)) {
							final String resultFile = filePath + File.separator + targetFilePath + "/results/result.html";
							if (new File(resultFile).isFile()) {
								builder.append("<td colspan=" + 2 + " align = 'center'>" + "Execution Target:"
									+ targetTestExecutionDetail.getExeStatus() + "</td>");
								builder.append("<td colspan=" + 2 + " align = 'center'>" + "<a href='" + targetFilePath
									+ "/results/result.html'>View Detail</a>" + "</td>");
							} else {
								builder.append("<td colspan=" + 2 + " align = 'center'>" + "Execution Target:"
									+ targetTestExecutionDetail.getExeStatus() + "</td>");
								builder.append("<td colspan=" + 2 + " align = 'center'> N/A </td>");
							}
						} else {
							builder.append("<td colspan=" + 2 + " align = 'center'>" + "Execution Target:"
								+ targetTestExecutionDetail.getExeStatus() + "</td>");
							builder.append("<td colspan=" + 2 + " align = 'center'> N/A </td>");
						}
					}
					htmlArray[i] = builder.toString();
					i++;
					excelReportWriter.createConsolidatedSheet(executionBean, sdf.format(new Date()), startTimeString,
						endTimeString, execution.getOs(), execution.getBrowser(), execution.getFormFactor(),
						execution.getTestScriptName(), batchId, startTimeVal, endTimeVal);
				}

				htmlChunk.set("list", htmlArray);
				final File htmlFile = new File(executionBean.getUploadPath() + File.separator + executionBean.getUserName()
					+ File.separator + executionBean.getBatchName() + File.separator + execution.getTestScriptName()
					+ File.separator + "functionalSummary.html");

				final File parentDir = htmlFile.getParentFile();
				if (!parentDir.exists()) {
					parentDir.mkdirs();
				}
				final FileOutputStream fs = new FileOutputStream(htmlFile);
				fs.write(htmlChunk.toString().getBytes());
				fs.close();

			}
		}

		final Chunk htmlChunk = theme.makeChunk("batchSummary#summaryChunk");
		final List<Integer> satsticsList = getTestCaseStatistics(batchId);
		final List<String> htmlArray = new ArrayList<String>();
		excelReportWriter.createExcel(executionBean, "BatchSummary");
		excelReportWriter.createSheetsInBatchSummaryExcel(executionBean);
		htmlChunk.set("batchName", executionBean.getBatchName());
		htmlChunk.set("batchDate", sdf.format(new Date()));
		htmlChunk.set("batchStartTime", startTimeVal);
		htmlChunk.set("batchEndTime", endTimeVal);
		htmlChunk.set("batchStatus", executionBean.getBatchStatus());

		htmlChunk.set("totalTestCases", satsticsList.get(0));
		htmlChunk.set("testCasesCompleted", satsticsList.get(1));
		htmlChunk.set("testCasesException", satsticsList.get(2));
		htmlChunk.set("testCasesCompletedWithException", satsticsList.get(3));
		htmlChunk.set("testCasesKilled", satsticsList.get(4));
		htmlChunk.set("successRate", satsticsList.get(5) + "%");
		excelReportWriter.writeBatchSummarySheet(executionBean, sdf.format(new Date()), startTimeVal, endTimeVal, satsticsList);
		final List<String[]> testCaseDetailsArrayList = new ArrayList<String[]>();

		if (satsticsList.get(1) > 0) {
			builder.setLength(0);
			builder.append("<tr><td colspan='6' align = 'center'><b><u>TEST CASE DETAILS (COMPLETED)</u></b></td></tr>");
			builder.append("<tr class='list_table_tr'><td colspan='2' align = 'center'><b>Test Case Name</b></td>"
				+ "<td align = 'center'><b>Excel Sheet Name</b></td>" + "<td align = 'center'><b>Test Case Status</b></td>"
				+ "<td colspan='2' align = 'center'><b>Results</b></td></tr>");
			for (final TestCaseDetails testCaseDetails : testCaseDetailList) {
				if (testCaseDetails.getTestCaseStatus().equals(KeyConstants.EXECUTION_COMPLETED)) {
					final String[] detailsArray = new String[3];
					builder.append("<tr class='list_table_tr'>");
					builder.append("<td colspan='2' align = 'center'>" + testCaseDetails.getTestCaseName() + "</td>");
					detailsArray[0] = testCaseDetails.getTestCaseName();
					builder.append("<td align = 'center'>" + testCaseDetails.getExcelSheetName() + "</td>");
					detailsArray[1] = testCaseDetails.getExcelSheetName();
					builder.append("<td align = 'center'>" + testCaseDetails.getTestCaseStatus() + "</td>");
					detailsArray[2] = testCaseDetails.getTestCaseStatus();
					builder.append("<td colspan='2' align = 'center'>" + "<a href='" + testCaseDetails.getTestCaseName()
						+ File.separator + "/functionalSummary.html'>View Detail</a>" + "</td>");
					builder.append("</tr>");
					testCaseDetailsArrayList.add(detailsArray);
				}
			}
			htmlArray.add(builder.toString());
		}

		if (satsticsList.get(2) > 0) {
			builder.setLength(0);
			builder.append("<tr><td colspan='6' align = 'center'><b><u>TEST CASE DETAILS (EXCEPTION)</u></b></td></tr>");
			builder.append("<tr class='list_table_tr'><td colspan='2' align = 'center'><b>Test Case Name</b></td>"
				+ "<td align = 'center'><b>Excel Sheet Name</b></td>" + "<td align = 'center'><b>Test Case Status</b></td>"
				+ "<td colspan='2' align = 'center'><b>Results</b></td></tr>");
			for (final TestCaseDetails testCaseDetails : testCaseDetailList) {
				if (testCaseDetails.getTestCaseStatus().equals(KeyConstants.EXECUTION_EXCEPTION)) {
					final String[] detailsArray = new String[3];
					builder.append("<tr class='list_table_tr'>");
					builder.append("<td colspan='2' align = 'center'>" + testCaseDetails.getTestCaseName() + "</td>");
					detailsArray[0] = testCaseDetails.getTestCaseName();
					builder.append("<td align = 'center'>" + testCaseDetails.getExcelSheetName() + "</td>");
					detailsArray[1] = testCaseDetails.getExcelSheetName();
					builder.append("<td align = 'center'>" + testCaseDetails.getTestCaseStatus() + "</td>");
					detailsArray[2] = testCaseDetails.getTestCaseStatus();
					builder.append("<td colspan='2' align = 'center'>" + "<a href='" + testCaseDetails.getTestCaseName()
						+ File.separator + "/functionalSummary.html'>View Detail</a>" + "</td>");
					builder.append("</tr>");
					testCaseDetailsArrayList.add(detailsArray);
				}
			}
			htmlArray.add(builder.toString());
		}

		if (satsticsList.get(3) > 0) {
			builder.setLength(0);
			builder
			.append("<tr><td colspan='6' align = 'center'><b><u>TEST CASE DETAILS (COMPLETED WITH EXCEPTION)</u></b></td></tr>");
			builder.append("<tr class='list_table_tr'><td colspan='2' align = 'center'><b>Test Case Name</b></td>"
				+ "<td align = 'center'><b>Excel Sheet Name</b></td>" + "<td align = 'center'><b>Test Case Status</b></td>"
				+ "<td colspan='2' align = 'center'><b>Results</b></td></tr>");
			for (final TestCaseDetails testCaseDetails : testCaseDetailList) {
				if (testCaseDetails.getTestCaseStatus().equals(KeyConstants.EXECUTION_COMPLETED_EXCEPTION)) {
					final String[] detailsArray = new String[3];
					builder.append("<tr class='list_table_tr'>");
					builder.append("<td colspan='2' align = 'center'>" + testCaseDetails.getTestCaseName() + "</td>");
					detailsArray[0] = testCaseDetails.getTestCaseName();
					builder.append("<td align = 'center'>" + testCaseDetails.getExcelSheetName() + "</td>");
					detailsArray[1] = testCaseDetails.getExcelSheetName();
					builder.append("<td align = 'center'>" + testCaseDetails.getTestCaseStatus() + "</td>");
					detailsArray[2] = testCaseDetails.getTestCaseStatus();
					builder.append("<td colspan='2' align = 'center'>" + "<a href='" + testCaseDetails.getTestCaseName()
						+ File.separator + "/functionalSummary.html'>View Detail</a>" + "</td>");
					builder.append("</tr>");
					testCaseDetailsArrayList.add(detailsArray);
				}
			}
			htmlArray.add(builder.toString());
		}

		if (satsticsList.get(4) > 0) {
			builder.setLength(0);
			builder.append("<tr><td colspan='6' align = 'center'><b><u>TEST CASE DETAILS (KILLED)</u></b></td></tr>");
			builder.append("<tr class='list_table_tr'><td colspan='2' align = 'center'><b>Test Case Name</b></td>"
				+ "<td align = 'center'><b>Excel Sheet Name</b></td>" + "<td align = 'center'><b>Test Case Status</b></td>"
				+ "<td colspan='2' align = 'center'><b>Results</b></td></tr>");
			for (final TestCaseDetails testCaseDetails : testCaseDetailList) {
				if (testCaseDetails.getTestCaseStatus().equals(KeyConstants.EXECUTION_KILLED)) {
					final String[] detailsArray = new String[3];
					builder.append("<tr class='list_table_tr'>");
					builder.append("<td colspan='2' align = 'center'>" + testCaseDetails.getTestCaseName() + "</td>");
					detailsArray[0] = testCaseDetails.getTestCaseName();
					builder.append("<td align = 'center'>" + testCaseDetails.getExcelSheetName() + "</td>");
					detailsArray[1] = testCaseDetails.getExcelSheetName();
					builder.append("<td align = 'center'>" + testCaseDetails.getTestCaseStatus() + "</td>");
					detailsArray[2] = testCaseDetails.getTestCaseStatus();
					builder.append("<td colspan='2' align = 'center'>" + "<a href='" + testCaseDetails.getTestCaseName()
						+ File.separator + "/functionalSummary.html'>View Detail</a>" + "</td>");
					builder.append("</tr>");
					testCaseDetailsArrayList.add(detailsArray);
				}
			}
			htmlArray.add(builder.toString());
		}

		excelReportWriter.writeTestCaseDetailsSheet(executionBean, testCaseDetailsArrayList);
		htmlChunk.set("list", htmlArray);
		final File htmlFile = new File(executionBean.getUploadPath() + File.separator + executionBean.getUserName()
			+ File.separator + executionBean.getBatchName() + File.separator + "batchSummary.html");

		final File parentDir = htmlFile.getParentFile();
		if (!parentDir.exists()) {
			parentDir.mkdirs();
		}
		final FileOutputStream fs = new FileOutputStream(htmlFile);
		fs.write(htmlChunk.toString().getBytes());
		fs.close();
		final File srcFolder = new File(resultTemplatePath + File.separator + "resultBuilders");
		final File destFolder = new File(executionBean.getUploadPath() + File.separator + executionBean.getUserName()
			+ File.separator + executionBean.getBatchName());
		copyFolder(srcFolder, destFolder);
	}

	/**
	 * Creates the target execution map.
	 *
	 * @param testExecutionSet
	 *            the test execution set
	 * @return the map
	 */
	private Map<String, List<Execution>> createTargetExecutionMap(final List<Execution> testExecutionSet) {
		final Map<String, List<Execution>> testExecutionRefMap = new HashMap<String, List<Execution>>();

		for (final Execution execution : testExecutionSet) {
			if (!execution.isRefExeInd()) {
				final String testCaseName = execution.getTestScriptName();
				List<Execution> targetList = testExecutionRefMap.get(testCaseName);
				if (targetList == null) {
					targetList = new ArrayList<Execution>();
				}
				targetList.add(execution);
				testExecutionRefMap.put(testCaseName, targetList);
			}
		}

		return testExecutionRefMap;
	}

	/**
	 * Insert individual execution details.
	 *
	 * @param stepCount
	 *            the step count
	 * @param stepMessage
	 *            the step message
	 * @param stepStatus
	 *            the step status
	 * @param keyword
	 *            the keyword
	 * @param stepDescription
	 *            the step description
	 * @param executionId
	 *            the execution id
	 * @param screenShotPath
	 *            the screen shot path
	 * @param isForNotExecutedSteps
	 *            the is for not executed steps
	 * @param totalSteps
	 *            the total steps
	 * @param environmentalError
	 *            the environmental error
	 */
	private void insertIndividualExecutionDetails(final int stepCount, final String stepMessage, final String stepStatus,
		final String keyword, final String stepDescription, final int executionId, final String screenShotPath,
		final boolean isForNotExecutedSteps, final int totalSteps, final String environmentalError) {
		if (!isForNotExecutedSteps) {
			final boolean isDetailsPresent = executionDetailsBO.isExecutionDetailsPresent(executionId, stepCount);
			if (!isDetailsPresent) {
				executionDetailsBO.insertIndividualExecutionDetails(stepCount, stepMessage, stepStatus, keyword, stepDescription,
					executionId, screenShotPath, totalSteps, environmentalError);
			}
		} else {
			executionDetailsBO.insertIndividualExecutionDetails(stepCount, stepMessage, stepStatus, keyword, stepDescription,
				executionId, screenShotPath, totalSteps, environmentalError);
		}
	}

	/**
	 * Gets the test case statistics.
	 *
	 * @param batchId
	 *            the batch id
	 * @return the test case statistics
	 */
	private List<Integer> getTestCaseStatistics(final int batchId) {
		final List<Integer> statisticList = new ArrayList<Integer>();
		try {
			int testCasesCompleted = 0;
			int testCasesCompletedWithException = 0;
			int testCasesException = 0;
			int testCasesKilled = 0;
			int successRate = 0;

			final List<TestCaseDetails> testCaseDetailList = testCaseBO.getTestCaseList(batchId);
			for (final TestCaseDetails testCaseDetails : testCaseDetailList) {
				if (testCaseDetails.getTestCaseStatus().equals(KeyConstants.EXECUTION_COMPLETED)) {
					testCasesCompleted++;
				} else if (testCaseDetails.getTestCaseStatus().equals(KeyConstants.EXECUTION_COMPLETED_EXCEPTION)) {
					testCasesCompletedWithException++;
				} else if (testCaseDetails.getTestCaseStatus().equals(KeyConstants.EXECUTION_KILLED)) {
					testCasesKilled++;
				} else if (testCaseDetails.getTestCaseStatus().equals(KeyConstants.EXECUTION_EXCEPTION)) {
					testCasesException++;
				}
			}

			final int totalTestCases = testCaseDetailList.size();
			successRate = testCasesCompleted * 100;
			successRate = successRate / totalTestCases;
			statisticList.add(totalTestCases);
			statisticList.add(testCasesCompleted);
			statisticList.add(testCasesException);
			statisticList.add(testCasesCompletedWithException);
			statisticList.add(testCasesKilled);
			statisticList.add(successRate);
		} catch (final Exception e) {
			logger.error(e.getMessage());
		}
		return statisticList;
	}

	/**
	 * Gets the browser statistics.
	 *
	 * @param targetList
	 *            the target list
	 * @return the browser statistics
	 */
	private List<Integer> getBrowserStatistics(final List<Execution> targetList) {
		final List<Integer> statisticList = new ArrayList<Integer>();
		try {
			int browsersCompleted = 0;
			int browsersCompletedWithException = 0;
			int browsersException = 0;
			int browsersKilled = 0;
			int successRate = 0;

			for (final Execution execution : targetList) {
				if (execution.getExeStatus().equals(KeyConstants.EXECUTION_COMPLETED)) {
					browsersCompleted++;
				} else if (execution.getExeStatus().equals(KeyConstants.EXECUTION_COMPLETED_EXCEPTION)) {
					browsersCompletedWithException++;
				} else if (execution.getExeStatus().equals(KeyConstants.EXECUTION_KILLED)) {
					browsersKilled++;
				} else if (execution.getExeStatus().equals(KeyConstants.EXECUTION_EXCEPTION)) {
					browsersException++;
				}
			}

			final int totalTestCases = targetList.size();
			successRate = browsersCompleted * 100;
			successRate = successRate / totalTestCases;
			statisticList.add(totalTestCases);
			statisticList.add(browsersCompleted);
			statisticList.add(browsersException);
			statisticList.add(browsersCompletedWithException);
			statisticList.add(browsersKilled);
			statisticList.add(successRate);
		} catch (final Exception e) {
			logger.error(e.getMessage());
		}
		return statisticList;
	}
}
