package com.capgemini.ip.mavuno.controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.servlet.view.RedirectView;

import com.capgemini.ip.mavuno.persistence.entity.Execution;
import com.capgemini.ip.mavuno.persistence.entity.ExecutionDetails;
import com.capgemini.ip.mavuno.persistence.entity.TestCaseDetails;
import com.capgemini.ip.mavuno.service.execution.BatchExecutionBO;
import com.capgemini.ip.mavuno.service.execution.ExecutionDetailsBO;
import com.capgemini.ip.mavuno.service.execution.TestCaseBO;
import com.capgemini.ip.mavuno.utilities.ResultDownloader;

/**
 * The Class ResultDownloadController.
 */
@Controller
public class ResultDownloadController {

	/** The Constant logger. */
	private static final Logger logger = Logger.getLogger(ResultDownloadController.class);

	/** The Constant BUFFER_SIZE. */
	private static final int BUFFER_SIZE = 4096;

	/** The servlet context. */
	private ServletContext servletContext;

	@Autowired
	private BatchExecutionBO batchExecutionBO;

	@Autowired
	private ExecutionDetailsBO executionDetailsBO;

	@Autowired
	private TestCaseBO testCaseBO;

	/**
	 * Start result download.
	 *
	 * @param httprequest
	 *            the httprequest
	 * @param response
	 *            the response
	 * @param modelMap
	 *            the model map
	 * @return the model and view
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 */
	@RequestMapping(value = "/downloadResults")
	public ModelAndView startResultDownload(final HttpServletRequest httprequest, final HttpServletResponse response,
		final RedirectAttributes modelMap) throws IOException {

		final ModelAndView modelAndView = new ModelAndView(new RedirectView("results"));
		final String userName = (String) httprequest.getSession().getAttribute("authenticated_user");
		logger.info(httprequest.getRemoteAddr() + " : Download batch process started. User Name - " + userName);
		servletContext = httprequest.getServletContext();
		final String uploadPath = servletContext.getInitParameter("uploadPath");
		final String batchName = httprequest.getParameter("batchName");
		final String OUTPUT_ZIP_FILE = uploadPath + File.separator + batchName + ".zip";
		final String SOURCE_FOLDER = uploadPath + File.separator + userName + File.separator + batchName;
		final File sourceFolder = new File(SOURCE_FOLDER);
		if (!sourceFolder.isDirectory()) {
			modelMap.addFlashAttribute("error", "Y");
			return modelAndView;
		}
		final ResultDownloader appZip = new ResultDownloader();
		appZip.generateFileList(new File(SOURCE_FOLDER), SOURCE_FOLDER);
		appZip.zipIt(OUTPUT_ZIP_FILE, SOURCE_FOLDER);

		// construct the complete absolute path of the file
		final String fullPath = uploadPath + File.separator + batchName + ".zip";
		final File downloadFile = new File(fullPath);
		final FileInputStream inputStream = new FileInputStream(downloadFile);

		// set content attributes for the response
		response.setContentType("application/zip");
		response.setContentLength((int) downloadFile.length());

		// set headers for the response
		final String headerKey = "Content-Disposition";
		final String headerValue = String.format("attachment; filename=\"%s\"", downloadFile.getName());
		response.setHeader(headerKey, headerValue);

		// get output stream of the response
		final OutputStream outStream = response.getOutputStream();
		final byte[] buffer = new byte[ResultDownloadController.BUFFER_SIZE];
		int bytesRead = -1;
		// write bytes read from the input stream into the output stream
		while ((bytesRead = inputStream.read(buffer)) != -1) {
			outStream.write(buffer, 0, bytesRead);
		}
		inputStream.close();
		outStream.close();
		return null;
	}

	@RequestMapping(value = "/downloadExcelReport")
	public ModelAndView startExcelReportDownload(final HttpServletRequest httprequest, final HttpServletResponse response,
		final RedirectAttributes modelMap) throws IOException {

		final ModelAndView modelAndView = new ModelAndView(new RedirectView("results"));
		final String userName = (String) httprequest.getSession().getAttribute("authenticated_user");
		logger.info(httprequest.getRemoteAddr() + " : Download excel report process started. User Name - " + userName);
		servletContext = httprequest.getServletContext();
		final String uploadPath = servletContext.getInitParameter("uploadPath");
		final String batchName = httprequest.getParameter("batchName");
		final String OUTPUT_ZIP_FILE = uploadPath + File.separator + batchName + "-ExcelResult" + ".zip";
		final String SOURCE_FOLDER = uploadPath + File.separator + userName + File.separator + batchName + File.separator
			+ "ExcelResult";
		final boolean isUpdated = uploadExcelFile(SOURCE_FOLDER, batchName);
		final File sourceFolder = new File(SOURCE_FOLDER);
		if (!sourceFolder.isDirectory()) {
			modelMap.addFlashAttribute("error", "Y");
			return modelAndView;
		}
		final ResultDownloader appZip = new ResultDownloader();
		appZip.generateFileList(new File(SOURCE_FOLDER), SOURCE_FOLDER);
		appZip.zipIt(OUTPUT_ZIP_FILE, SOURCE_FOLDER);

		// construct the complete absolute path of the file
		final String fullPath = uploadPath + File.separator + batchName + "-ExcelResult" + ".zip";
		final File downloadFile = new File(fullPath);
		final FileInputStream inputStream = new FileInputStream(downloadFile);

		// set content attributes for the response
		response.setContentType("application/zip");
		response.setContentLength((int) downloadFile.length());

		// set headers for the response
		final String headerKey = "Content-Disposition";
		final String headerValue = String.format("attachment; filename=\"%s\"", downloadFile.getName());
		response.setHeader(headerKey, headerValue);

		// get output stream of the response
		final OutputStream outStream = response.getOutputStream();
		final byte[] buffer = new byte[ResultDownloadController.BUFFER_SIZE];
		int bytesRead = -1;
		// write bytes read from the input stream into the output stream
		while ((bytesRead = inputStream.read(buffer)) != -1) {
			outStream.write(buffer, 0, bytesRead);
		}
		inputStream.close();
		outStream.close();
		return null;
	}

	public boolean uploadExcelFile(final String excelPath, final String batchName) {
		try {

			final com.capgemini.ip.mavuno.persistence.entity.Batch batch = batchExecutionBO.getBatchDetailsByName(batchName);
			final List<TestCaseDetails> testCaseDetailsList = testCaseBO.getTestCaseList(batch.getBatchId());

			for (final TestCaseDetails testCaseDetails : testCaseDetailsList) {
				final String thisExcelPath = excelPath + "\\" + testCaseDetails.getTestCaseName() + ".xls";
				final File file = new File(thisExcelPath);
				if (file != null) {
					final FileInputStream fileInputStr = new FileInputStream(file);
					final HSSFWorkbook excelSheet = new HSSFWorkbook(fileInputStr);


					if (batch.getIsAlmSynced().equalsIgnoreCase("Y")) {
						final List<Execution> executionList = batchExecutionBO.getCompleteExecutionList(batch.getBatchId(),
							testCaseDetails.getTestCaseName());
						for (final Execution execution : executionList) {
							if (!execution.isRefExeInd()) {
								final List<ExecutionDetails> executionDetailsList = executionDetailsBO
									.getExecutionDetailsList(execution.getExecutionId());
								final String tabName = execution.getOs() + "-" + execution.getBrowser() + "-"
									+ execution.getExecutionId();
								final HSSFSheet hssfSheet = excelSheet.getSheet(tabName);
								final int colIndex = 25;
								final HSSFCell hssfCell = hssfSheet.getRow(0).createCell(colIndex);
								hssfCell.setCellValue("Defect Id");
								int rowCounter = 1;
								for (final ExecutionDetails executionDetails : executionDetailsList) {
									final HSSFCell hssfCellThis = hssfSheet.getRow(rowCounter).createCell(colIndex);
									hssfCellThis.setCellValue(executionDetails.getDefectId());
									rowCounter++;
								}
							}
						}
						final FileOutputStream out = new FileOutputStream(new File(thisExcelPath));
						excelSheet.write(out);
						out.close();
					}
				}
			}
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		}
		return true;
	}
}
