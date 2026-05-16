package com.capgemini.ip.mavuno.controller;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.service.excelreaderutils.ExcelReaderUtil;
import com.capgemini.ip.mavuno.service.excelreaderutils.ExcelSheetObj;
import com.capgemini.ip.mavuno.service.excelreaderutils.ExcelTabObj;
import com.capgemini.ip.mavuno.service.excelreaderutils.ExcelTabRowObj;
import com.capgemini.ip.mavuno.service.excelreaderutils.ExcelUtilHomeFormBean;
import com.capgemini.ip.mavuno.service.excelreaderutils.MassUpdateForm;
import com.capgemini.ip.mavuno.service.excelreaderutils.ModifyExcelForm;
import com.capgemini.ip.mavuno.service.execution.BatchExecutionBO;
import com.capgemini.ip.mavuno.utilities.ResultDownloader;

/**
 * The Class ExcelController.
 */
@Controller
public class ExcelController {

	/** The buffer size. */
	private final int BUFFER_SIZE = 4096;

	/** The servlet context. */
	private ServletContext servletContext;

	/** The logger. */
	private final Logger logger = Logger.getLogger(ExcelController.class);

	@Autowired
	BatchExecutionBO batchExecutionBO;

	@InitBinder
	public void initBinder(final WebDataBinder binder) {
		binder.setAutoGrowCollectionLimit(1024);
	}

	/**
	 * Show settings page.
	 *
	 * @param modelMap
	 *            the model map
	 * @param request
	 *            the request
	 * @return the model and view
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 */
	@RequestMapping(value = "/excelUtilHome", method = RequestMethod.GET)
	public ModelAndView showExcelUtilPage(final ModelMap modelMap, final HttpServletRequest request) throws IOException {
		final ExcelSheetObj excelSheetObj = new ExcelSheetObj();
		excelSheetObj.setExcelModified(false);
		return new ModelAndView("excelUtilHome", "excelUtilHomeFormBean", new ExcelUtilHomeFormBean());
	}

	/**
	 * Upload excel.
	 *
	 * @param httprequest
	 *            the httprequest
	 * @param response
	 *            the response
	 * @param modifyExcelForm
	 *            the modify excel form
	 * @return the model and view
	 *
	 */
	@RequestMapping(value = "/getExcelFromPath", method = RequestMethod.POST)
	public ModelAndView uploadExcel(final ExcelUtilHomeFormBean excelUtilHomeFormBean, final HttpServletRequest httprequest,
		final HttpServletResponse response) {

		servletContext = httprequest.getServletContext();
		String uploadPath = servletContext.getInitParameter("uploadPath");
		final String userName = (String) httprequest.getSession().getAttribute("authenticated_user");

		try {
			final MultipartFile excelFile = excelUtilHomeFormBean.getExcelFile();
			final MultipartFile testDataExcelFile = excelUtilHomeFormBean.getTestDataFile();
			final String originalExcelFileName = excelFile.getOriginalFilename();
			final String originalDataFileName = testDataExcelFile.getOriginalFilename();
			if (originalExcelFileName.length() > 0 && !originalExcelFileName.toLowerCase().endsWith(".xls")) {
				excelUtilHomeFormBean
				.setErrorIndicator("You seem to have uploaded some malicious files. You are requested to upload only excel files.");
				return new ModelAndView("excelUtilHome", "excelUtilHomeFormBean", excelUtilHomeFormBean);
			}
			if (originalDataFileName.length() > 0 && !originalDataFileName.toLowerCase().endsWith(".xls")) {
				excelUtilHomeFormBean
				.setErrorIndicator("You seem to have uploaded some malicious files. You are requested to upload only excel files.");
				return new ModelAndView("excelUtilHome", "excelUtilHomeFormBean", excelUtilHomeFormBean);
			}
			if (excelFile.getSize() != 0) {
				String dataPath = "";
				byte[] dataExcelBytes = null;
				String dataExcelName = "";

				if (testDataExcelFile.getSize() != 0) {
					dataExcelBytes = testDataExcelFile.getBytes();
					dataExcelName = testDataExcelFile.getOriginalFilename();
				}


				final byte[] modifyExcelBytes = excelFile.getBytes();

				final String uploadedExcelName = excelFile.getOriginalFilename();

				if (!excelUtilHomeFormBean.getIsInBenchmarkFlow().equals("Y")) {
					// Create Temporary Excel Folder
					final String temporaryExcelFolderPath = uploadPath + File.separator + "Temporary Excel";
					final File temporaryExcelFolderCreate = new File(temporaryExcelFolderPath);
					if (!temporaryExcelFolderCreate.exists()) {
						temporaryExcelFolderCreate.mkdir();
					}

					// Create user specific excel folder in Temporary Excel
					// Folder.
					final String userSpecificExcelFolder = uploadPath + File.separator + "Temporary Excel" + File.separator
						+ userName;
					final File userSpecificFolder = new File(userSpecificExcelFolder);
					if (!userSpecificFolder.exists()) {
						userSpecificFolder.mkdir();
					} else {
						final File[] tempExcelFileList = userSpecificFolder.listFiles();
						final List<File> fileList = Arrays.asList(tempExcelFileList);
						for (final File fileObj : fileList) {
							fileObj.delete();
						}
					}
					uploadPath = userSpecificExcelFolder + File.separator + uploadedExcelName;
					if (dataExcelName.length() > 0) {
						dataPath = userSpecificExcelFolder + File.separator + dataExcelName;
					}
				} else {
					uploadPath = uploadPath + File.separator + userName;
					final File userSpecificFolder = new File(uploadPath);
					if (!userSpecificFolder.exists()) {
						userSpecificFolder.mkdir();
					}

					final String batchName = batchExecutionBO.getBatchName(userName, KeyConstants.TEST_SCRIPT_TYPE_BENCHMRK);
					uploadPath = uploadPath + File.separator + batchName;
					final File userSpecificFolderTwo = new File(uploadPath);
					if (!userSpecificFolderTwo.exists()) {
						userSpecificFolderTwo.mkdir();
					}

					uploadPath = uploadPath + File.separator + uploadedExcelName;
					excelUtilHomeFormBean.setBenchBatchName(batchName);
				}

				// Copy the contents of the file to user specific excel folder.

				final BufferedOutputStream stream = new BufferedOutputStream(new FileOutputStream(uploadPath));
				stream.write(modifyExcelBytes);
				stream.close();

				if (dataPath.length() > 0) {
					final BufferedOutputStream dataStream = new BufferedOutputStream(new FileOutputStream(dataPath));
					dataStream.write(dataExcelBytes);
					dataStream.close();
				}


				final ExcelSheetObj excelSheetObj = new ExcelSheetObj();

				final ExcelReaderUtil excelReaderUtil = new ExcelReaderUtil();
				final List<String> excelTabNamesList = excelReaderUtil.getExcelTabNames(uploadPath);
				excelSheetObj.setTabNameList(excelTabNamesList);
				excelSheetObj.setExcelSheetPath(uploadPath);
				excelSheetObj.setExcelSheetName(excelFile.getOriginalFilename());
				excelSheetObj.setNoOfTabs(excelTabNamesList.size());
				excelSheetObj.setExcelTabObjList(excelReaderUtil.getExcelTabList(uploadPath));

				final ExcelSheetObj dataSheetObj = new ExcelSheetObj();
				if (dataPath.length() > 0) {
					final List<String> dataTabNamesList = excelReaderUtil.getExcelTabNames(dataPath);
					dataSheetObj.setTabNameList(dataTabNamesList);
					dataSheetObj.setExcelSheetPath(dataPath);
					dataSheetObj.setExcelSheetName(testDataExcelFile.getOriginalFilename());
					dataSheetObj.setNoOfTabs(dataTabNamesList.size());
					dataSheetObj.setExcelTabObjList(excelReaderUtil.getExcelTabList(dataPath));
				}

				final boolean isMacro = excelReaderUtil.isMacroPresent(dataPath);
				if (isMacro) {
					excelUtilHomeFormBean.setIsMacroInd("Y");
				} else {
					excelUtilHomeFormBean.setIsMacroInd("N");
				}
				excelUtilHomeFormBean.setExcelSheetObj(excelSheetObj);
				excelUtilHomeFormBean.setDataSheetObj(dataSheetObj);
				excelUtilHomeFormBean.setShowExcelDetails("Y");
				return new ModelAndView("excelUtilHome", "excelUtilHomeFormBean", excelUtilHomeFormBean);
			} else {
				excelUtilHomeFormBean.setErrorIndicator("You seem to have forgotten to upload the excel file. Please try again!");
				return new ModelAndView("excelUtilHome", "excelUtilHomeFormBean", excelUtilHomeFormBean);
			}
		} catch (final Exception e) {
			logger.error("Error in uploadExcel method of ExcelController.", e);
		}
		return new ModelAndView("excelUtilHome", "excelUtilHomeFormBean", new ExcelUtilHomeFormBean());
	}

	/**
	 * This method is used to upload the excel file.
	 *
	 * @param httprequest
	 * @param response
	 * @param modifyExcelForm
	 * @return ModelAndView
	 */
	@RequestMapping(value = "/getMassExcelFromPath", method = RequestMethod.POST)
	public ModelAndView getMassUpdateExcelFromPath(final HttpServletRequest httprequest, final HttpServletResponse response,
		final ModifyExcelForm modifyExcelForm) {
		final ExcelSheetObj excelSheetObj = new ExcelSheetObj();

		servletContext = httprequest.getServletContext();
		String uploadPath = servletContext.getInitParameter("uploadPath");
		final String userName = (String) httprequest.getSession().getAttribute("authenticated_user");

		try {
			final MultipartFile modifyExcelFile = modifyExcelForm.getModifyFile();
			if (modifyExcelFile != null) {
				final byte[] modifyExcelBytes = modifyExcelFile.getBytes();

				final String uploadedExcelName = modifyExcelFile.getOriginalFilename();

				// Create Temporary Excel Folder
				final String temporaryExcelFolderPath = uploadPath + File.separator + "Temporary Excel";
				final File temporaryExcelFolderCreate = new File(temporaryExcelFolderPath);
				if (!temporaryExcelFolderCreate.exists()) {
					temporaryExcelFolderCreate.mkdir();
				}

				// Create user specific excel folder in Temporary Excel Folder.
				final String userSpecificExcelFolder = uploadPath + File.separator + "Temporary Excel" + File.separator + userName;
				final File userSpecificFolder = new File(userSpecificExcelFolder);
				if (!userSpecificFolder.exists()) {
					userSpecificFolder.mkdir();
				} else {
					final File[] tempExcelFileList = userSpecificFolder.listFiles();
					final List<File> fileList = Arrays.asList(tempExcelFileList);
					for (final File fileObj : fileList) {
						fileObj.delete();
					}
				}

				// Copy the contents of the file to user specific excel folder.
				uploadPath = userSpecificExcelFolder + File.separator + uploadedExcelName;
				final BufferedOutputStream stream = new BufferedOutputStream(new FileOutputStream(uploadPath));
				stream.write(modifyExcelBytes);
				stream.close();

				final ExcelReaderUtil excelReaderUtil = new ExcelReaderUtil();
				// excelSheetObj = excelReaderUtil.readExcelFile(uploadPath);
				excelSheetObj.setExcelNameList(excelReaderUtil.getExcelTabNames(uploadPath));

				excelSheetObj.setExcelSheetPath(uploadPath);
				excelSheetObj.setExcelSheetName(modifyExcelFile.getOriginalFilename());
				excelSheetObj.setExcelModified(false);
				// excelSheetObj.setExcelBytes(modifyExcelBytes);

				final MassUpdateForm massUpdateForm = new MassUpdateForm();
				massUpdateForm.setExcelPath(uploadPath);
				massUpdateForm.setTabNameList(excelReaderUtil.getExcelTabNames(uploadPath));
				massUpdateForm.setExcelSheetObj(excelSheetObj);
				final ModifyExcelForm modifyExcelFormNew = new ModifyExcelForm();
				modifyExcelFormNew.setMassUpdateForm(massUpdateForm);
				return new ModelAndView("massUpdateExcel", "modifyExcelForm", modifyExcelFormNew);
			}
		} catch (final Exception e) {
			logger.error("Error in uploadExcel method of ExcelController.", e);
		}
		return new ModelAndView("modifyExcel", "excelSheetObj", excelSheetObj);
	}

	/**
	 * This method is used for retrieving tab selected by the user.
	 *
	 * @param httprequest
	 * @param response
	 * @return ModelAndView
	 */
	@RequestMapping(value = "getTabData", method = RequestMethod.GET)
	public ModelAndView uploadExcel(final HttpServletRequest httprequest, final HttpServletResponse response) {
		final String tabName = httprequest.getParameter("tabName");
		final String excelPath = httprequest.getParameter("excelPath");
		final String excelSheetName = httprequest.getParameter("excelSheetName");
		final String isInBenchmarkFlow = httprequest.getParameter("isInBenchmarkFlow");
		final String benchBatchName = httprequest.getParameter("benchBatchName");
		final String parentBenchBatchName = httprequest.getParameter("parentReferencebatcName");

		final ExcelReaderUtil excelReaderUtil = new ExcelReaderUtil();
		final ExcelTabObj excelTabObj = excelReaderUtil.getTabDetails(excelPath, tabName);
		final ExcelSheetObj excelSheetObj = new ExcelSheetObj();
		List<String> excelNameList = new ArrayList<String>();
		excelNameList = excelReaderUtil.getExcelTabNames(excelPath);

		final List<ExcelTabObj> excelTabList = new ArrayList<ExcelTabObj>();
		excelTabList.add(excelTabObj);
		excelSheetObj.setExcelTabObjList(excelTabList);
		excelSheetObj.setExcelSheetName(excelSheetName);
		excelSheetObj.setExcelSheetPath(excelPath);
		excelSheetObj.setTabNameList(excelNameList);
		excelSheetObj.setNoOfTabs(excelTabList.size());
		excelSheetObj.setExcelModified(false);

		excelSheetObj.setExcelSheetName(extractExcelFileName(excelPath));
		final ExcelUtilHomeFormBean excelUtilHomeFormBean = new ExcelUtilHomeFormBean();
		excelUtilHomeFormBean.setExcelSheetObj(excelSheetObj);
		excelUtilHomeFormBean.setIsInBenchmarkFlow(isInBenchmarkFlow);
		excelUtilHomeFormBean.setBenchBatchName(benchBatchName);
		excelUtilHomeFormBean.setParentReferencebatcName(parentBenchBatchName);
		final boolean isMacroInd = excelReaderUtil.isMacroPresent(excelPath);
		if (isMacroInd) {
			excelUtilHomeFormBean.setIsMacroInd("Y");
		}

		if (isInBenchmarkFlow != null && isInBenchmarkFlow.equals("Y")) {
			final List<String> excelTabNamesListModified = batchExecutionBO.getBenchMarkSpecificTabNames(
				excelSheetObj.getTabNameList(), parentBenchBatchName);
			excelSheetObj.setTabNameList(excelTabNamesListModified);
		}

		return new ModelAndView("modifyExcel", "excelUtilHomeFormBean", excelUtilHomeFormBean);
	}

	/**
	 * Change excel.
	 *
	 * @param excelSheetObj
	 *            the excel sheet obj
	 * @param httprequest
	 *            the httprequest
	 * @param response
	 *            the response
	 * @return the model and view
	 */

	@RequestMapping(value = "/saveExcelFile")
	public ModelAndView saveExcel(@ModelAttribute("excelSheetObj") final ExcelUtilHomeFormBean excelUtilHomeFormBean,
		final HttpServletRequest httprequest, final HttpServletResponse response) {
		servletContext = httprequest.getServletContext();
		final String userName = (String) httprequest.getSession().getAttribute("authenticated_user");
		try {
			String temporaryFolderExcelPath = "";

			if (excelUtilHomeFormBean.getIsInBenchmarkFlow().equals("Y")) {
				temporaryFolderExcelPath = servletContext.getInitParameter("uploadPath") + File.separator + userName
					+ File.separator + excelUtilHomeFormBean.getBenchBatchName() + File.separator
					+ excelUtilHomeFormBean.getExcelSheetObj().getExcelSheetName();

			} else {
				temporaryFolderExcelPath = servletContext.getInitParameter("uploadPath") + File.separator + "Temporary Excel"
					+ File.separator + userName + File.separator + excelUtilHomeFormBean.getExcelSheetObj().getExcelSheetName();
			}
			final ExcelReaderUtil excelReaderUtil = new ExcelReaderUtil();
			final boolean isExcelModified = excelReaderUtil.modifyExcelFile(temporaryFolderExcelPath,
				excelUtilHomeFormBean.getExcelSheetObj());
			excelUtilHomeFormBean.getExcelSheetObj().setExcelModified(isExcelModified);

			if (isExcelModified) {

				final String excelStatus = "UPDATESUCCESS";
				excelUtilHomeFormBean.getExcelSheetObj().setExcelSheetOpStatus(excelStatus);
				excelUtilHomeFormBean.getExcelSheetObj().setExcelNameList(
					excelReaderUtil.getExcelTabNames(temporaryFolderExcelPath));
				excelUtilHomeFormBean.getExcelSheetObj().setExcelSheetPath(temporaryFolderExcelPath);

				excelUtilHomeFormBean.getExcelSheetObj().setTabNameList(excelReaderUtil.getExcelTabNames(temporaryFolderExcelPath));
				excelUtilHomeFormBean.getExcelSheetObj().setExcelSheetPath(temporaryFolderExcelPath);
				excelUtilHomeFormBean.getExcelSheetObj().setExcelTabObjList(new ArrayList<ExcelTabObj>());

				if (excelReaderUtil.isMacroPresent(temporaryFolderExcelPath)) {
					excelUtilHomeFormBean.setIsMacroInd("Y");
				}

				if (excelUtilHomeFormBean.getIsInBenchmarkFlow() != null
					&& excelUtilHomeFormBean.getIsInBenchmarkFlow().equals("Y")) {
					final List<String> excelTabNamesListModified = batchExecutionBO.getBenchMarkSpecificTabNames(
						excelUtilHomeFormBean.getExcelSheetObj().getTabNameList(),
						excelUtilHomeFormBean.getParentReferencebatcName());
					excelUtilHomeFormBean.getExcelSheetObj().setTabNameList(excelTabNamesListModified);
				}

				return new ModelAndView("modifyExcel", "excelUtilHomeFormBean", excelUtilHomeFormBean);
			} else {
				List<String> excelNameList = new ArrayList<String>();
				final String excelStatus = "UPDATEFAILED";
				excelUtilHomeFormBean.getExcelSheetObj().setExcelSheetOpStatus(excelStatus);
				excelNameList = excelReaderUtil.getExcelTabNames(excelUtilHomeFormBean.getExcelSheetObj().getExcelSheetPath());

				excelUtilHomeFormBean.getExcelSheetObj().setTabNameList(excelNameList);
				excelUtilHomeFormBean.getExcelSheetObj().setNoOfTabs(excelNameList.size());
				excelUtilHomeFormBean.getExcelSheetObj().setExcelModified(false);
				excelUtilHomeFormBean.getExcelSheetObj().setExcelTabObjList(new ArrayList<ExcelTabObj>());

				excelUtilHomeFormBean.setErrorIndicator("Y");
				final boolean isMacroInd = excelReaderUtil.isMacroPresent(excelUtilHomeFormBean.getExcelSheetObj()
					.getExcelSheetPath());
				if (isMacroInd) {
					excelUtilHomeFormBean.setIsMacroInd("Oops! There seems to have been an error. Please try again later.");
				}

				if (excelUtilHomeFormBean.getIsInBenchmarkFlow() != null
					&& excelUtilHomeFormBean.getIsInBenchmarkFlow().equals("Y")) {
					final List<String> excelTabNamesListModified = batchExecutionBO.getBenchMarkSpecificTabNames(
						excelUtilHomeFormBean.getExcelSheetObj().getTabNameList(),
						excelUtilHomeFormBean.getParentReferencebatcName());
					excelUtilHomeFormBean.getExcelSheetObj().setTabNameList(excelTabNamesListModified);
				}

				return new ModelAndView("modifyExcel", "excelUtilHomeFormBean", excelUtilHomeFormBean);
			}
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
			excelUtilHomeFormBean.setErrorIndicator("Oops! There seems to have been an error. Please try again later.");
			excelUtilHomeFormBean.setShowExcelDetails("N");
			excelUtilHomeFormBean.getExcelSheetObj().setNoOfTabs(
				new ExcelReaderUtil().getExcelTabNames(excelUtilHomeFormBean.getExcelSheetObj().getExcelSheetPath()).size());
			excelUtilHomeFormBean.getExcelSheetObj().setTabNameList(
				new ExcelReaderUtil().getExcelTabNames(excelUtilHomeFormBean.getExcelSheetObj().getExcelSheetPath()));
			logger.error("Error in saveExcelFile method : " + e.getMessage());
		}
		return new ModelAndView("excelUtilHome", "excelUtilHomeFormBean", excelUtilHomeFormBean);
	}

	/**
	 * This method is used for downloadinf excel file after modifying.
	 *
	 * @param excelFileName
	 * @param httprequest
	 * @param response
	 * @param modelMap
	 * @return ModelAndView
	 * @throws IOException
	 */
	@RequestMapping(value = "/downloadModifiedExcel", method = RequestMethod.GET)
	public ModelAndView changeExcel(@RequestParam("downloadExcelFileName") final String excelFileName,
		final HttpServletRequest httprequest, final HttpServletResponse response, final RedirectAttributes modelMap)
		throws IOException {

		servletContext = httprequest.getServletContext();
		final String uploadPath = servletContext.getInitParameter("uploadPath");
		final String userName = (String) httprequest.getSession().getAttribute("authenticated_user");
		try {
			final String OUTPUT_ZIP_FILE = uploadPath + File.separator + "Temporary Excel" + File.separator + userName
				+ File.separator + "Temporary Excel.zip";
			final String SOURCE_FOLDER = uploadPath + File.separator + "Temporary Excel" + File.separator + userName;
			final File sourceFolder = new File(SOURCE_FOLDER);
			if (!sourceFolder.isDirectory()) {
				logger.error("Download file for the excel not found!");
				throw new FileNotFoundException();
			}
			final ResultDownloader appZip = new ResultDownloader();
			appZip.generateFileList(new File(SOURCE_FOLDER), SOURCE_FOLDER);
			appZip.zipIt(OUTPUT_ZIP_FILE, SOURCE_FOLDER);
			final String fullPath = uploadPath + File.separator + "Temporary Excel" + File.separator + userName + File.separator
				+ "Temporary Excel.zip";
			final File downloadFile = new File(fullPath);
			final FileInputStream inputStream = new FileInputStream(downloadFile);
			response.setContentType("application/zip");
			response.setContentLength((int) downloadFile.length());
			final String headerKey = "Content-Disposition";
			final String headerValue = String.format("attachment; filename=\"%s\"", downloadFile.getName());
			response.setHeader(headerKey, headerValue);
			final OutputStream outStream = response.getOutputStream();
			final byte[] buffer = new byte[BUFFER_SIZE];
			int bytesRead = -1;
			while ((bytesRead = inputStream.read(buffer)) != -1) {
				outStream.write(buffer, 0, bytesRead);
			}
			inputStream.close();
			outStream.flush();
			outStream.close();
			return null;
		} catch (final Exception e) {
			logger.error("Error in changeExcel method of ExcelController.", e);
		} finally {
			final String deleteZipFilePath = uploadPath + File.separator + "Temporary Excel" + File.separator + userName
				+ File.separator + "Temporary Excel.zip";
			final File deleteZipFile = new File(deleteZipFilePath);
			if (deleteZipFile != null) {
				deleteZipFile.delete();
			}
		}
		return null;
	}

	/**
	 * This method is used for downloading excel from file path.
	 *
	 * @param httprequest
	 * @param response
	 * @param modelMap
	 * @return ModelAndView
	 * @throws IOException
	 */
	@RequestMapping(value = "/downloadModifiedExcelFromUrl")
	public ModelAndView downloadExcel(final HttpServletRequest httprequest, final HttpServletResponse response,
		final RedirectAttributes modelMap) throws IOException {

		servletContext = httprequest.getServletContext();
		final String uploadPath = servletContext.getInitParameter("uploadPath");
		final String userName = (String) httprequest.getSession().getAttribute("authenticated_user");
		try {
			final String OUTPUT_ZIP_FILE = uploadPath + File.separator + "Temporary Excel" + File.separator + userName
				+ File.separator + "Temporary Excel.zip";
			final String SOURCE_FOLDER = uploadPath + File.separator + "Temporary Excel" + File.separator + userName;
			final File sourceFolder = new File(SOURCE_FOLDER);
			if (!sourceFolder.isDirectory()) {
				logger.error("Download file for the excel not found!");
				throw new FileNotFoundException();
			}
			final ResultDownloader appZip = new ResultDownloader();
			appZip.generateFileList(new File(SOURCE_FOLDER), SOURCE_FOLDER);
			appZip.zipIt(OUTPUT_ZIP_FILE, SOURCE_FOLDER);
			final String fullPath = uploadPath + File.separator + "Temporary Excel" + File.separator + userName + File.separator
				+ "Temporary Excel.zip";
			final File downloadFile = new File(fullPath);
			final FileInputStream inputStream = new FileInputStream(downloadFile);
			response.setContentType("application/zip");
			response.setContentLength((int) downloadFile.length());
			final String headerKey = "Content-Disposition";
			final String headerValue = String.format("attachment; filename=\"%s\"", downloadFile.getName());
			response.setHeader(headerKey, headerValue);
			final OutputStream outStream = response.getOutputStream();
			final byte[] buffer = new byte[BUFFER_SIZE];
			int bytesRead = -1;
			while ((bytesRead = inputStream.read(buffer)) != -1) {
				outStream.write(buffer, 0, bytesRead);
			}
			inputStream.close();
			outStream.flush();
			outStream.close();
			return null;
		} catch (final Exception e) {
			logger.error("Error in changeExcel method of ExcelController.", e);
		} finally {
			final String deleteZipFilePath = uploadPath + File.separator + "Temporary Excel" + File.separator + userName
				+ File.separator + "Temporary Excel.zip";
			final File deleteZipFile = new File(deleteZipFilePath);
			if (deleteZipFile != null) {
				deleteZipFile.delete();
			}
		}
		return null;
	}

	/**
	 * Used for executing macro on excel.
	 *
	 * @param excelUtilHomeFormBean
	 * @param httprequest
	 * @param response
	 * @return ModelAndView
	 */
	@RequestMapping(value = "/macroExcelValues", method = RequestMethod.POST)
	public ModelAndView runMacro(@ModelAttribute("excelSheetObj") final ExcelUtilHomeFormBean excelUtilHomeFormBean,
		final HttpServletRequest httprequest, final HttpServletResponse response) {
		servletContext = httprequest.getServletContext();
		final ExcelTabObj excelTabObj = excelUtilHomeFormBean.getExcelTabObj();
		final String uploadPath = servletContext.getInitParameter("uploadPath");
		final String userName = (String) httprequest.getSession().getAttribute("authenticated_user");
		final String macroExcelPath = uploadPath + File.separator + "Temporary Excel" + File.separator + userName + File.separator
			+ excelTabObj.getTestCaseExcelSheetName();
		try {
			final ExcelReaderUtil excelReaderUtil = new ExcelReaderUtil();
			excelReaderUtil.runMacro(excelTabObj, macroExcelPath);
			excelTabObj.setMacroInd(true);

			final ExcelUtilHomeFormBean excelUtilHomeFormBeanReturn = new ExcelUtilHomeFormBean();
			final ExcelSheetObj excelSheetObjRet = new ExcelSheetObj();
			excelSheetObjRet.setExcelSheetName(extractExcelFileName(macroExcelPath));
			excelSheetObjRet.setExcelSheetPath(macroExcelPath);
			excelSheetObjRet.setNoOfTabs(new ExcelReaderUtil().getExcelTabList(macroExcelPath).size());
			excelUtilHomeFormBeanReturn.setExcelSheetObj(excelSheetObjRet);
			excelUtilHomeFormBeanReturn.setIsMacroInd("Y");
			excelUtilHomeFormBeanReturn.setExcelTabObj(excelTabObj);
			excelUtilHomeFormBeanReturn.setDataSheetObj(excelUtilHomeFormBean.getDataSheetObj());
			return new ModelAndView("macroExcel", "excelUtilHomeFormBean", excelUtilHomeFormBeanReturn);
		} catch (final Exception e) {
			logger.error(e.getMessage());
			final ExcelUtilHomeFormBean excelUtilHomeFormBeanReturnObj = new ExcelUtilHomeFormBean();
			final ExcelSheetObj excelSheetObjRet = new ExcelSheetObj();
			excelSheetObjRet.setExcelSheetName(extractExcelFileName(macroExcelPath));
			excelSheetObjRet.setExcelSheetPath(macroExcelPath);
			excelSheetObjRet.setNoOfTabs(new ExcelReaderUtil().getExcelTabList(macroExcelPath).size());
			excelUtilHomeFormBeanReturnObj.setDataSheetObj(excelUtilHomeFormBean.getDataSheetObj());
			excelUtilHomeFormBeanReturnObj.setExcelSheetObj(excelSheetObjRet);
			if (new ExcelReaderUtil().isMacroPresent(macroExcelPath)) {
				excelUtilHomeFormBeanReturnObj.setIsMacroInd("Y");
			}
			excelUtilHomeFormBean.setErrorIndicator("Y");
			return new ModelAndView("macroExcel", "excelUtilHomeFormBean", excelUtilHomeFormBeanReturnObj);
		}
	}

	/**
	 * This method is used to download the excel after executing macro.
	 *
	 * @param mExcelFileName
	 * @param httprequest
	 * @param httpresponse
	 * @param modelMap
	 * @return ModelAndView
	 * @throws IOException
	 */
	@RequestMapping(value = "/downloadMacroExcel")
	public ModelAndView macroExcel(@RequestParam("downloadExcelFileName") final String mExcelFileName,
		final HttpServletRequest httprequest, final HttpServletResponse httpresponse, final RedirectAttributes modelMap)
		throws IOException {

		servletContext = httprequest.getServletContext();
		final String uploadPath = servletContext.getInitParameter("uploadPath");
		final String userName = (String) httprequest.getSession().getAttribute("authenticated_user");
		FileInputStream filIo = null;
		FileOutputStream fileOp = null;
		FileInputStream inputStream = null;
		OutputStream outStream = null;
		try {
			final String macroExcelPath = uploadPath + File.separator + "Temporary Excel" + File.separator + userName
				+ File.separator + mExcelFileName;
			final String OUTPUT_ZIP_FILE = uploadPath + File.separator + "Temporary Excel" + File.separator + userName
				+ File.separator + "Temporary Excel.zip";
			final String SOURCE_FOLDER = uploadPath + File.separator + "Temporary Excel" + File.separator + userName;
			final File sourceFolder = new File(SOURCE_FOLDER);
			if (new File(macroExcelPath).exists()) {
				filIo = new FileInputStream(new File(macroExcelPath));
				final HSSFWorkbook workBook = new HSSFWorkbook(filIo);
				final HSSFSheet matrix = workBook.getSheet("Matrix");
				final int sheetIndex = workBook.getSheetIndex(matrix);
				if (sheetIndex != -1) {
					workBook.removeSheetAt(sheetIndex);
				}
				final File destFolderFile = new File(macroExcelPath);
				fileOp = new FileOutputStream(destFolderFile);
				workBook.write(fileOp);
			}
			if (!sourceFolder.isDirectory()) {
				logger.error("Download file for the excel not found!");
				throw new FileNotFoundException();
			}
			final ResultDownloader appZip = new ResultDownloader();
			appZip.generateFileList(new File(SOURCE_FOLDER), SOURCE_FOLDER);
			appZip.zipIt(OUTPUT_ZIP_FILE, SOURCE_FOLDER);
			final String fullPath = uploadPath + File.separator + "Temporary Excel" + File.separator + userName + File.separator
				+ "Temporary Excel.zip";
			final File downloadFile = new File(fullPath);
			inputStream = new FileInputStream(downloadFile);
			httpresponse.setContentType("application/zip");
			httpresponse.setContentLength((int) downloadFile.length());
			final String headerKey = "Content-Disposition";
			final String headerValue = String.format("attachment; filename=\"%s\"", downloadFile.getName());
			httpresponse.setHeader(headerKey, headerValue);
			outStream = httpresponse.getOutputStream();
			final byte[] buffer = new byte[BUFFER_SIZE];
			int bytesRead = -1;
			while ((bytesRead = inputStream.read(buffer)) != -1) {
				outStream.write(buffer, 0, bytesRead);
			}
			outStream.flush();
			return null;
		} catch (final Exception e) {
			logger.error("Error in changeExcel method of ExcelController.", e);
			final String deleteFilePath = uploadPath + File.separator + "Temporary Excel" + File.separator + userName;
			final File tempExcelFolder = new File(deleteFilePath);
			if (tempExcelFolder != null) {
				final File[] tempExcelFileList = tempExcelFolder.listFiles();
				final List<File> fileList = Arrays.asList(tempExcelFileList);
				for (final File fileObj : fileList) {
					fileObj.delete();
				}
			}
			final String deleteFilePathTwo = uploadPath + File.separator + "Temporary Excel" + File.separator + userName
				+ File.separator + "Temporary Excel.zip";
			final File deleteFileTwo = new File(deleteFilePathTwo);
			if (deleteFileTwo != null) {
				deleteFileTwo.delete();
			}
			return null;
		} finally {
			try {
				filIo.close();
				fileOp.close();
				inputStream.close();
				outStream.close();
			} catch (final IOException e) {
				logger.error(e.getMessage());
			}
			final String deleteFilePathTwo = uploadPath + File.separator + "Temporary Excel" + File.separator + userName
				+ File.separator + "Temporary Excel.zip";
			final File deleteFileTwo = new File(deleteFilePathTwo);
			if (deleteFileTwo != null) {
				deleteFileTwo.delete();
			}
		}
	}

	/**
	 * This method is used to redirect the action of the form according to the
	 * operation selected by the user.
	 *
	 * @param excelActionType
	 * @param excelPath
	 * @param httprequest
	 * @param httpresponse
	 * @param modelMap
	 * @return ModelAndView
	 * @throws IOException
	 */
	@RequestMapping(value = "/excelAction", method = RequestMethod.POST)
	public ModelAndView getExcelAction(@RequestParam("excelActionType") final String excelActionType,
		@RequestParam("excelPath") final String excelPath, @RequestParam("isInBenchmarkFlow") final String isInBenchmarkFlow,
		@RequestParam("benchBatchName") final String benchBatchName,
		@RequestParam("parentReferencebatcName") final String parentReferencebatcName, final HttpServletRequest httprequest,
		final HttpServletResponse httpresponse, final RedirectAttributes modelMap,
		@RequestParam("testDataPath") final String testDataPath) throws IOException {

		final ExcelReaderUtil excelReaderUtil = new ExcelReaderUtil();
		if (excelActionType.equals("MODIFYEXCEL")) {
			final List<String> excelTabNamesList = excelReaderUtil.getExcelTabNames(excelPath);
			final ExcelSheetObj excelSheetObj = new ExcelSheetObj();
			excelSheetObj.setTabNameList(excelTabNamesList);
			excelSheetObj.setExcelSheetPath(excelPath);
			excelSheetObj.setExcelSheetName(extractExcelFileName(excelPath));
			final ExcelUtilHomeFormBean excelUtilHomeFormBean = new ExcelUtilHomeFormBean();
			excelUtilHomeFormBean.setExcelSheetObj(excelSheetObj);
			final boolean isMacroInd = excelReaderUtil.isMacroPresent(excelPath);
			if (isMacroInd) {
				excelUtilHomeFormBean.setIsMacroInd("Y");
			}
			excelUtilHomeFormBean.setIsInBenchmarkFlow(isInBenchmarkFlow);
			excelUtilHomeFormBean.setBenchBatchName(benchBatchName);
			excelUtilHomeFormBean.setParentReferencebatcName(parentReferencebatcName);

			if (isInBenchmarkFlow != null && isInBenchmarkFlow.equals("Y")) {
				final List<String> excelTabNamesListModified = batchExecutionBO.getBenchMarkSpecificTabNames(
					excelSheetObj.getTabNameList(), parentReferencebatcName);
				excelSheetObj.setTabNameList(excelTabNamesListModified);
			}

			return new ModelAndView("modifyExcel", "excelUtilHomeFormBean", excelUtilHomeFormBean);
		} else if (excelActionType.equals("MACROEXCEL")) {
			ExcelTabObj excelTabObjRet = new ExcelTabObj();
			final ExcelUtilHomeFormBean excelUtilHomeFormBeanReturn = new ExcelUtilHomeFormBean();
			final boolean isModified = excelReaderUtil.copyTargetExcelToLocalExcel(testDataPath);
			if (isModified) {
				final ExcelSheetObj excelSheetObj = excelReaderUtil.readExcelFile(testDataPath);
				for (final ExcelTabObj excelTabObj : excelSheetObj.getExcelTabObjList()) {
					if (excelTabObj.getTabName().equals("Matrix")) {
						excelTabObjRet = excelTabObj;
					}
				}
				excelTabObjRet.setParentExcelSheetPath(testDataPath);
				excelTabObjRet.setExcelSheetName(extractExcelFileName(testDataPath));
				excelTabObjRet.setTestCaseExcelSheetName(extractExcelFileName(excelPath));
				excelUtilHomeFormBeanReturn.setExcelTabObj(excelTabObjRet);

				final ExcelSheetObj excelSheetObjRet = new ExcelSheetObj();
				excelSheetObjRet.setExcelSheetName(extractExcelFileName(excelPath));
				excelSheetObjRet.setExcelSheetPath(excelPath);
				excelSheetObjRet.setNoOfTabs(new ExcelReaderUtil().getExcelTabList(excelPath).size());
				excelUtilHomeFormBeanReturn.setExcelSheetObj(excelSheetObjRet);

				final ExcelSheetObj dataSheetObjRet = new ExcelSheetObj();
				dataSheetObjRet.setExcelSheetName(extractExcelFileName(testDataPath));
				dataSheetObjRet.setExcelSheetPath(testDataPath);
				dataSheetObjRet.setNoOfTabs(new ExcelReaderUtil().getExcelTabList(testDataPath).size());
				excelUtilHomeFormBeanReturn.setDataSheetObj(dataSheetObjRet);

				excelUtilHomeFormBeanReturn.setIsMacroInd("Y");
			}
			excelUtilHomeFormBeanReturn.setIsInBenchmarkFlow(isInBenchmarkFlow);
			return new ModelAndView("macroExcel", "excelUtilHomeFormBean", excelUtilHomeFormBeanReturn);

		} else if (excelActionType.equals("REPLACEEXCEL")) {
			final ExcelSheetObj excelSheetObj = new ExcelSheetObj();
			excelSheetObj.setExcelSheetPath(excelPath);
			excelSheetObj.setExcelSheetName(extractExcelFileName(excelPath));
			excelSheetObj.setIsInBenchmarkFlow(isInBenchmarkFlow);
			excelSheetObj.setBenchBatchName(benchBatchName);
			return new ModelAndView("massUpdateExcel", "excelSheetObj", excelSheetObj);
		}
		return null;
	}

	/**
	 * Used for searching keyword provided by the user.
	 *
	 * @param searchKeyword
	 * @param excelPath
	 * @param httprequest
	 * @param httpresponse
	 * @return ModelAndView
	 * @throws IOException
	 */
	@RequestMapping(value = "/searchKeywordInTabs", method = RequestMethod.POST)
	public ModelAndView searchKeywordInTabs(@RequestParam("searchKeyword") final String searchKeyword,
		@RequestParam("excelPath") final String excelPath, final HttpServletRequest httprequest,
		final HttpServletResponse httpresponse) throws IOException {

		final List<String> keywordList = new ArrayList<String>();
		keywordList.add(searchKeyword);
		final ExcelReaderUtil excelReaderUtil = new ExcelReaderUtil();
		final List<ExcelTabRowObj> tabRowObjList = excelReaderUtil.getKeywordSearchResult(excelPath, keywordList);

		final ExcelSheetObj excelsheetObj = new ExcelSheetObj();
		excelsheetObj.setExcelSheetPath(excelPath);
		excelsheetObj.setExcelSheetName(extractExcelFileName(excelPath));
		excelsheetObj.setNoOfSearchResults(tabRowObjList.size());
		excelsheetObj.setExcelTabRowList(tabRowObjList);
		excelsheetObj.setExcelUpdateCellObjList(excelReaderUtil.getColNameForMassUpdate());

		if (tabRowObjList.size() == 0) {
			excelsheetObj.setErrorStatus("No Results Found!");
		}
		return new ModelAndView("massUpdateExcel", "excelSheetObj", excelsheetObj);
	}

	/**
	 * Used for updating the excel file with changes posted from jsp.
	 *
	 * @param excelSheetObj
	 * @param httprequest
	 * @param httpresponse
	 * @return ModelAndView
	 * @throws IOException
	 */
	@RequestMapping(value = "/updateExcelSheet", method = RequestMethod.POST)
	public ModelAndView updateExcel(final ExcelSheetObj excelSheetObj, final HttpServletRequest httprequest,
		final HttpServletResponse httpresponse) throws IOException {
		final ExcelReaderUtil excelReaderUtil = new ExcelReaderUtil();
		final boolean isChanged = excelReaderUtil.executeMassUpdate(excelSheetObj);
		if (isChanged) {
			excelSheetObj.setExcelSheetOpStatus("UPDATESUCCESS");
			return new ModelAndView("massUpdateExcel", "excelSheetObj", excelSheetObj);
		} else {
			excelSheetObj.setExcelSheetOpStatus("UPDATEFAILED");
			return new ModelAndView("massUpdateExcel", "excelSheetObj", excelSheetObj);
		}
	}

	/**
	 * Used for extracting excel file name.
	 *
	 * @param filePath
	 * @return String
	 */
	private static String extractExcelFileName(final String filePath) {
		String excelFileName = "";
		final int lastSlashLoc = filePath.lastIndexOf("\\");
		excelFileName = filePath.substring(lastSlashLoc + 1);
		return excelFileName;
	}
}
