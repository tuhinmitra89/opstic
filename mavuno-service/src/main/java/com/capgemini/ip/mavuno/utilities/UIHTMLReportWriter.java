package com.capgemini.ip.mavuno.utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

import com.capgemini.ip.mavuno.service.bean.executor.ExecutionBean;
import com.capgemini.ip.mavuno.service.bean.executor.SelectedBrowserOS;
import com.capgemini.ip.mavuno.service.bean.executor.UITestCaseSuit;
import com.x5.template.Chunk;
import com.x5.template.Theme;

/**
 * The Class UIHTMLReportWriter.
 */
public class UIHTMLReportWriter {

	/**
	 * Write html report.
	 *
	 * @param stepCount
	 *            the step count
	 * @param selectedBrowserOSList
	 *            the selected browser os list
	 * @param startTime
	 *            the start time
	 * @param endTime
	 *            the end time
	 * @param templatePath
	 *            the template path
	 * @param uploadPath
	 *            the upload path
	 * @param userName
	 *            the user name
	 * @param referenceBrowser
	 *            the reference browser
	 * @param referenceOS
	 *            the reference os
	 * @param resultType
	 *            the result type
	 * @param pageUpload
	 *            the page upload
	 * @param batch_name
	 *            the batch_name
	 * @param testApplicationUrl
	 *            the test application url
	 * @param formFactor
	 *            the form factor
	 * @param uiTestDescription
	 *            the ui test description
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 */
	public void writeHTMLReport(final String stepCount, final List<SelectedBrowserOS> selectedBrowserOSList, final long startTime,
		final long endTime, final String templatePath, final String uploadPath, final String userName,
		final String referenceBrowser, final String referenceOS, final String resultType, final String pageUpload,
		final String batch_name, final String testApplicationUrl, final String formFactor, final String uiTestDescription)
		throws IOException {

		final String themeLayers = "";

		final Theme theme = new Theme(templatePath, themeLayers);
		if (selectedBrowserOSList != null && selectedBrowserOSList.size() > 0) {
			final String[] htmlArray = new String[selectedBrowserOSList.size()];
			final Chunk htmlChunk = theme.makeChunk("uiResultTemplate#uiresultChunk");
			for (int i = 0; i < selectedBrowserOSList.size(); i++) {
				final SelectedBrowserOS selectBrowserOs = selectedBrowserOSList.get(i);
				final StringBuilder builder = new StringBuilder();
				builder.append("<td>" + selectBrowserOs.getOperatingSystem() + "</td>");
				builder.append("<td>" + selectBrowserOs.getSelectedBroswer() + selectBrowserOs.getBroswerVersion() + "</td>");
				final File htmlFile = new File(uploadPath + File.separator + userName + File.separator + batch_name
					+ File.separator + resultType + File.separator + stepCount + File.separator + "htmls" + File.separator
					+ selectBrowserOs.getSelectedBroswer() + selectBrowserOs.getBroswerVersion() + "_"
					+ selectBrowserOs.getOperatingSystem() + "_" + selectBrowserOs.getExecutionId() + ".html");
				if (htmlFile.exists()) {
					builder.append("<td>" + "<a href='./htmls/" + selectBrowserOs.getSelectedBroswer()
						+ selectBrowserOs.getBroswerVersion() + "_" + selectBrowserOs.getOperatingSystem() + "_"
						+ selectBrowserOs.getExecutionId() + ".html'>DOM Comparison</a>" + "</td>");
				} else {
					builder.append("<td>No Comparision available.</td>");
				}
				/*
				 * final File htmlFilePixel2 = new File(uploadPath +
				 * File.separator + userName + File.separator + batch_name +
				 * File.separator + resultType + File.separator + stepCount +
				 * File.separator + "htmls" + File.separator +
				 * selectBrowserOs.getSelectedBroswer() +
				 * selectBrowserOs.getBroswerVersion() + "_" +
				 * selectBrowserOs.getOperatingSystem() + "_" +
				 * selectBrowserOs.getExecutionId() + "_BHScreenshots.html");
				 */
				final File htmlFilePixel1 = new File(uploadPath + File.separator + userName + File.separator + batch_name
					+ File.separator + resultType + File.separator + stepCount + File.separator + "htmls" + File.separator
					+ selectBrowserOs.getSelectedBroswer() + selectBrowserOs.getBroswerVersion() + "_"
					+ selectBrowserOs.getOperatingSystem() + "_" + selectBrowserOs.getExecutionId() + "_TScreenshots.html");
				final File imageFile = new File(uploadPath + File.separator + userName + File.separator + batch_name
					+ File.separator + resultType + File.separator + stepCount + File.separator
					+ "screenshots/XScreenshots/XFormatScreenShot_" + selectBrowserOs.getSelectedBroswer()
					+ selectBrowserOs.getBroswerVersion() + "_" + selectBrowserOs.getOperatingSystem() + "_"
					+ selectBrowserOs.getExecutionId() + ".png");
				if (htmlFilePixel1.exists()) {
					builder.append("<td>" + "<a href='./htmls/" + selectBrowserOs.getSelectedBroswer()
						+ selectBrowserOs.getBroswerVersion() + "_" + selectBrowserOs.getOperatingSystem() + "_"
						+ selectBrowserOs.getExecutionId() + "_TScreenshots.html'>Transition View</a>" + "</td>");
				} else {
					builder.append("<td>No Comparision available.</td>");
				}
				/*
				 * if (htmlFilePixel2.exists()) { builder.append("<td>" +
				 * "<a href='./htmls/" + selectBrowserOs.getSelectedBroswer() +
				 * selectBrowserOs.getBroswerVersion() + "_" +
				 * selectBrowserOs.getOperatingSystem() + "_" +
				 * selectBrowserOs.getExecutionId() +
				 * "_BHScreenshots.html'>Click to Compare</a>" + "</td>"); }
				 * else { builder.append("<td>No Comparision available.</td>");
				 * }
				 */
				if (imageFile.exists()) {
					builder.append("<td>" + "<a href='./screenshots/XScreenshots/XFormatScreenShot_"
						+ selectBrowserOs.getSelectedBroswer() + selectBrowserOs.getBroswerVersion() + "_"
						+ selectBrowserOs.getOperatingSystem() + "_" + selectBrowserOs.getExecutionId() + ".png'>X-Ray View</a>"
						+ "</td>");
				} else {
					builder.append("<td>No Comparision available.</td>");
				}
				htmlArray[i] = builder.toString();
			}

			final SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

			Date date = new Date(startTime);
			Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("IST"));
			calendar.setTime(date);
			final String startTimeVal = "" + calendar.get(Calendar.HOUR_OF_DAY) + ":" + calendar.get(Calendar.MINUTE) + ":"
				+ calendar.get(Calendar.SECOND);

			final String todaysDate = sdf.format(date);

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
			htmlChunk.set("referenceOS", referenceOS);
			htmlChunk.set("referenceBrowser", referenceBrowser);
			htmlChunk.set("executionEndTime", endTimeVal);
			htmlChunk.set("elapsedTime", executionTime);
			htmlChunk.set("formFactor", formFactor);
			if (uiTestDescription != null && uiTestDescription != "" && uiTestDescription.length() > 0) {
				htmlChunk.set("uiTestDescription", uiTestDescription);
			} else {
				htmlChunk.set("uiTestDescription", testApplicationUrl);
			}
			final File htmlFile = new File(uploadPath + File.separator + userName + File.separator + batch_name + File.separator
				+ resultType + File.separator + stepCount + File.separator + "result.html");
			final File parentDir = htmlFile.getParentFile();
			if (parentDir.exists()) {
				parentDir.mkdirs();
			}
			final FileOutputStream fs = new FileOutputStream(htmlFile);
			fs.write(htmlChunk.toString().getBytes());
			fs.close();
			final File srcFolder = new File(templatePath + File.separator + "resultBuilders");
			final File destFolder = new File(pageUpload);
			copyFolder(srcFolder, destFolder);

		}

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
	 * <p>
	 * <b> TODO : Insert description of the method's responsibility/role. </b>
	 * </p>
	 *
	 * @param uITestCaseSuitList
	 *            the u i test case suit list
	 * @param batchStatus
	 *            the batch status
	 * @param selectedUrlsValuesList
	 *            the selected urls values list
	 * @param resultTemplatePath
	 *            the result template path
	 * @param batchStartTime
	 *            the batch start time
	 * @param batchEndTime
	 *            the batch end time
	 * @param executionBean
	 *            the execution bean
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 */
	public void writeUIBatchSummary(final List<UITestCaseSuit> uITestCaseSuitList, final String batchStatus,
		final List<String> selectedUrlsValuesList, final String resultTemplatePath, final String batchStartTime,
		final String batchEndTime, final ExecutionBean executionBean) throws IOException {

		final StringBuilder builder = new StringBuilder();
		final SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		final String themeLayers = "";
		final Theme theme = new Theme(resultTemplatePath, themeLayers);
		final Chunk htmlChunk = theme.makeChunk("uiBatchSummary#uiSummaryChunk");
		final String[] htmlArray = new String[selectedUrlsValuesList.size()];

		htmlChunk.set("batchName", executionBean.getBatchName());
		htmlChunk.set("batchDate", sdf.format(new Date()));
		htmlChunk.set("batchStartTime", batchStartTime);
		htmlChunk.set("batchEndTime", batchEndTime);
		htmlChunk.set("batchStatus", batchStatus);

		final Map<Integer, UITestCaseSuit> testCaseSuitMap = executionBean.getCreateUITestCaseSuitMap();

		for (int i = 0; i < selectedUrlsValuesList.size(); i++) {
			final String testCaseName = executionBean.getTestCaseList().get(i);
			final String stepCount = testCaseName.split("---ENS---")[1];
			final String excelSheetName = testCaseName.split("---ENS---")[0];
			final String uiTestDescription = testCaseSuitMap.get(Integer.parseInt(stepCount)).getTestDescription();
			final String url = selectedUrlsValuesList.get(i);
			builder.setLength(0);
			builder.append("<td>" + excelSheetName + "</td>");
			if (uiTestDescription != null && uiTestDescription != "" && uiTestDescription.length() > 0) {
				builder.append("<td colspan='2'><a href='" + url + "' target='_blank'>" + uiTestDescription + "</a></td>");
			} else {
				builder.append("<td colspan='2'><a href='" + url + "' target='_blank'>" + url + "</a></td>");
			}
			final File htmlFile = new File(executionBean.getUploadPath() + File.separator + executionBean.getUserName()
				+ File.separator + executionBean.getBatchName() + File.separator + "UIResults" + File.separator + stepCount
				+ File.separator + "result.html");
			if (htmlFile.isFile()) {
				builder.append("<td>" + "<a href='UIResults/" + stepCount + File.separator + "result.html'>View Detail</a>"
					+ "</td>");
			} else {
				builder.append("<td>" + "Test Failed. <a href='Error.log'>Error Detail</a>" + "</td>");
			}
			htmlArray[i] = builder.toString();
		}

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
	}
}
