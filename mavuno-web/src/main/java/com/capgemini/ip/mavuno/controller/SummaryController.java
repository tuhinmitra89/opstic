package com.capgemini.ip.mavuno.controller;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.List;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.codec.binary.Base64;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.servlet.view.RedirectView;

import com.capgemini.ip.mavuno.alm.ALMIntegrationService;
import com.capgemini.ip.mavuno.persistence.entity.Batch;
import com.capgemini.ip.mavuno.persistence.entity.DefectFields;
import com.capgemini.ip.mavuno.persistence.entity.Execution;
import com.capgemini.ip.mavuno.persistence.entity.ExecutionDetails;
import com.capgemini.ip.mavuno.persistence.entity.User;
import com.capgemini.ip.mavuno.persistence.interfaces.UserDAO;
import com.capgemini.ip.mavuno.persistence.service.DefectFieldService;
import com.capgemini.ip.mavuno.persistence.service.UserService;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.service.execution.BatchExecutionBO;
import com.capgemini.ip.mavuno.service.execution.ExecutionDetailsBO;
import com.capgemini.ip.mavuno.service.execution.TestCaseBO;
import com.capgemini.ip.mavuno.utilities.ResultDownloader;
import com.capgemini.ip.mavuno.valueobject.BatchVO;
import com.capgemini.ip.mavuno.valueobject.ExecutionDetailsVO;
import com.capgemini.ip.mavuno.valueobject.TargetExecutionVO;
import com.capgemini.ip.mavuno.valueobject.TestCaseVO;

/**
 * The Class SummaryController.
 */
@Controller
public class SummaryController {

	/** The logger. */
	private final Logger logger = Logger.getLogger(SummaryController.class);

	/** The batch execution bo. */
	@Autowired
	BatchExecutionBO batchExecutionBO;

	/** The execution details bo. */
	@Autowired
	ExecutionDetailsBO executionDetailsBO;

	@Autowired
	TestCaseBO testCaseBO;

	@Autowired
	ALMIntegrationService almIntegrationService;

	@Autowired
	DefectFieldService defectFieldService;

	@Autowired
	UserService userService;

	@Autowired
	UserDAO userDAO;

	private ServletContext servletContext;

	/**
	 * Gets the batch details.
	 *
	 * @param httprequest
	 *            the httprequest
	 * @param response
	 *            the response
	 * @param modelMap
	 *            the model map
	 * @return the batch details
	 */
	@RequestMapping(value = "/getFolderContents")
	public ModelAndView getBatchDetails(final HttpServletRequest httprequest, final HttpServletResponse response,
		final RedirectAttributes modelMap) {

		try {
			final String batchIdStr = httprequest.getParameter("batchId");
			final int batchId = Integer.parseInt(batchIdStr);
			final BatchVO batchVO = getBatchVO(batchId);
			return new ModelAndView("summary", "batchObject", batchVO);

		} catch (final Exception e) {
			this.logger.error(e.getMessage(), e);
		}
		return new ModelAndView("summary", "batchObject", null);
	}

	/**
	 * Gets the image content.
	 *
	 * @param httprequest
	 *            the httprequest
	 * @param response
	 *            the response
	 * @param modelMap
	 *            the model map
	 * @return the image content
	 */
	@RequestMapping(value = "/getExecutionDetails")
	public ModelAndView getImageContent(final HttpServletRequest httprequest, final HttpServletResponse response,
		final RedirectAttributes modelMap) {

		try {
			final String userName = (String) httprequest.getSession().getAttribute("authenticated_user");
			final String executionId = httprequest.getParameter("executionId");
			final Execution execution = batchExecutionBO.getExecution(Integer.parseInt(executionId));
			final String executionStatus = execution.getExeStatus();
			if (executionStatus.equals(KeyConstants.EXECUTION_KILLED)) {
				return new ModelAndView("executionDetails", "executionDetailsVOList", null);
			}
			final List<ExecutionDetails> executionDetailsList = executionDetailsBO.getExecutionDetailsList(Integer
				.parseInt(executionId));
			if (executionDetailsList != null && executionDetailsList.size() > 0) {
				final List<ExecutionDetailsVO> executionDetailsVOList = buildExecutionDetailsVOList(executionDetailsList,
					Integer.parseInt(executionId), userName);
				executionDetailsVOList.get(0).setOs(execution.getOs());
				executionDetailsVOList.get(0).setBrowser(execution.getBrowser());
				final ModelAndView modelAndView = new ModelAndView("executionDetails", "executionDetailsVOList",
					executionDetailsVOList);
				modelMap.addFlashAttribute("isFromExecution", "N");
				return modelAndView;
			} else {
				final ModelAndView modelAndView = new ModelAndView("executionDetails", "executionDetailsVOList", null);
				modelMap.addFlashAttribute("isFromExecution", "N");
				return modelAndView;
			}
		} catch (final Exception e) {
			this.logger.error(e.getMessage(), e);
		}
		final ModelAndView modelAndView = new ModelAndView("executionDetails", "executionDetailsVOList", null);
		modelMap.addFlashAttribute("isFromExecution", "N");
		return modelAndView;
	}

	/**
	 * Gets the execution details vo.
	 *
	 * @param details
	 *            the details
	 * @param request
	 *            the request
	 * @return the execution details vo
	 */
	@RequestMapping(value = "/getExecutionDetailsVO/{details}")
	public @ResponseBody Object getExecutionDetailsVO(@PathVariable(value = "details") final String details,
		final HttpServletRequest request) {
		final String userName = (String) request.getSession().getAttribute("authenticated_user");
		List<ExecutionDetailsVO> executionDetailsVOList = new ArrayList<ExecutionDetailsVO>();
		if (details.equals("0")) {
			return executionDetailsVOList;
		} else {
			final int executionId = Integer.parseInt(details.split("_")[1]);
			final int stepNumber = Integer.parseInt(details.split("_")[0]);
			if (!batchExecutionBO.isStatusRunning(executionId)) {
				return "COMPLETED";
			}
			try {
				final int stepCount = stepNumber + KeyConstants.TESTCASE_INFORMATIVE_TOTAL_ROWS;
				final List<ExecutionDetails> executionDetailsList = executionDetailsBO.getExecutionDetailsList(executionId);
				final List<ExecutionDetails> executionDetailsListFiltered = new ArrayList<ExecutionDetails>();
				for (final ExecutionDetails executionDetails : executionDetailsList) {
					if (executionDetails.getStepCount() > stepCount) {
						executionDetailsListFiltered.add(executionDetails);
					}
				}
				if (executionDetailsListFiltered != null && executionDetailsListFiltered.size() > 0) {
					executionDetailsVOList = buildExecutionDetailsVOList(executionDetailsListFiltered, executionId, userName);
				}
				return executionDetailsVOList;
			} catch (final Exception e) {
				this.logger.error(e.getMessage(), e);
			}
			return executionDetailsVOList;
		}
	}

	@RequestMapping(value = "/testAlmConnection/{testData}", method = RequestMethod.GET)
	public @ResponseBody boolean testAlmConnection(@PathVariable(value = "testData") final String testData,
		final HttpServletRequest request) {
		boolean isUSerAlmEnabled = false;
		String userName = "";

		try {
			final String[] testDataArray = testData.split(",");
			final String serverUrl = testDataArray[0];
			final String domain = testDataArray[1];
			final String project = testDataArray[2];
			userName = testDataArray[3];
			final String password = testDataArray[4];
			isUSerAlmEnabled = almIntegrationService.login(serverUrl, domain, project, userName, password);
			if (isUSerAlmEnabled) {
				return true;
			}
		} catch (final Exception e) {
			this.logger.error(e.getMessage(), e);
		} finally {
			if (isUSerAlmEnabled) {
				try {
					almIntegrationService.logout(userName);
				} catch (final Exception e) {
					this.logger.error(e.getMessage(), e);
				}
			}
		}
		return false;
	}

	@RequestMapping(value = "viewConsolidatedBatch")
	public ModelAndView viewConsolidatedBatch(final HttpServletRequest request, final ModelMap model) {

		try {
			final String userName = (String) request.getSession().getAttribute("authenticated_user");
			final List<Batch> batchList = batchExecutionBO.getConsolidatedBatches(userName);
			final java.util.Set<String> batchNames = new HashSet<String>();
			for (final Batch batch : batchList) {
				String origBatchName = batch.getBatchName().split("SUF_")[0];
				origBatchName = origBatchName.trim();
				batchNames.add(origBatchName);
			}

			final List<String> batchNameList = new ArrayList<String>(batchNames);
			return new ModelAndView("consolidatedResult", "batchNameList", batchNameList);
		} catch (final Exception e) {
			this.logger.error(e.getMessage(), e);
		}
		return null;
	}

	/**
	 * Gets the batch vo.
	 *
	 * @param batchId
	 *            the batch id
	 * @return the batch vo
	 */
	public BatchVO getBatchVO(final int batchId) {

		final List<String> testCaseNames = testCaseBO.getTestCaseNames(batchId);
		final Batch batch = batchExecutionBO.getBatchTestScriptDetail(batchId);

		final BatchVO batchVO = new BatchVO();
		batchVO.setBatchName(batch.getBatchName());
		batchVO.setBatchStatus(batch.getBatchStatus());
		batchVO.setBatchType(batch.getBatchType());
		batchVO.setReferenceRequired(batch.isIsreferenceRequired() ? "Yes" : "No");
		final SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		if (batch.getStartDtm() != null) {
			final String dateStr = batch.getStartDtm().toString();
			Date date = null;
			try {
				date = format.parse(dateStr);
			} catch (final ParseException e) {
				logger.error(e.getMessage());
			}
			batchVO.setBatchStart(format.format(date));
		}

		if (batch.getEndDtm() != null) {
			final String dateEnd = batch.getEndDtm().toString();
			Date date = null;
			try {
				date = format.parse(dateEnd);
			} catch (final ParseException e) {
				logger.error(e.getMessage());
			}
			batchVO.setBatchEnd(format.format(date));
		}

		final List<TestCaseVO> testCaseVOList = builsTargetExecutionList(testCaseNames, batchId);
		batchVO.setTestCaseList(testCaseVOList);

		if (batch.getBatchType().equals("BENCH") && batch.getRootBatchName() != null && batch.getRootBatchName().length() > 0
			&& !batch.getRootBatchName().equals(batch.getBatchName())) {
			batchVO.setHasParentBenchBatch(true);
		} else {
			batchVO.setHasParentBenchBatch(false);
		}

		return batchVO;
	}

	/**
	 * Gets the execution details vo.
	 *
	 * @param details
	 *            the details
	 * @param request
	 *            the request
	 * @return the execution details vo
	 */
	@RequestMapping(value = "/getLatestExecutionDetailsObjList/{executionIdCSVStr}")
	public @ResponseBody Object getLatestScreenshotFortTargetExe(
		@PathVariable(value = "executionIdCSVStr") final String executionIdCSVStr, final HttpServletRequest request) {
		final String[] executionIdStrArr = executionIdCSVStr.split(",");
		final List<String> executionIdList = Arrays.asList(executionIdStrArr);

		final List<ExecutionDetails> executionDetailsList = executionDetailsBO.getLatestScreenshot(executionIdList);
		final List<String> targetScreenhshotList = new ArrayList<String>();
		for (final ExecutionDetails executionDetailsObj : executionDetailsList) {

			final Execution execution = executionDetailsObj.getExecution();

			String executionDetStr = "";
			executionDetStr = executionDetStr + execution.getExecutionId();
			executionDetStr = executionDetStr + "---";

			final Execution executionObj = batchExecutionBO.getExecution(execution.getExecutionId());
			executionDetStr = executionDetStr + executionObj.getExeStatus();
			executionDetStr = executionDetStr + "---";

			if (executionDetailsObj.getStepStatus() != null) {
				final String status = executionDetailsObj.getStepStatus();
				executionDetStr = executionDetStr + status;
				executionDetStr = executionDetStr + "---";
				String stepNumber = "Step " + (executionDetailsObj.getStepCount() - 8) + " of "
					+ executionDetailsObj.getTotalSteps();

				stepNumber = stepNumber + "---";
				executionDetStr = executionDetStr + stepNumber;

				if (executionDetailsObj.getScreenShotPath() != null) {
					final String screenshot = executionDetailsObj.getScreenShotPath();
					final File imageFile = new File(screenshot);
					if (imageFile.isFile()) {
						executionDetStr = executionDetStr + imageEncoder(imageFile);
					} else {
						executionDetStr = executionDetStr + "N/A";
					}
				} else {
					executionDetStr = executionDetStr + "NF";
				}
			} else {
				final String status = "N/A";
				executionDetStr = executionDetStr + status;
				executionDetStr = executionDetStr + "---";

				final String stepNumber = "N/A";
				executionDetStr = executionDetStr + stepNumber;
				executionDetStr = executionDetStr + "---";

				final String screenShotStr = "N/A";
				executionDetStr = executionDetStr + screenShotStr;
			}
			targetScreenhshotList.add(executionDetStr);
		}
		return targetScreenhshotList;
	}

	@RequestMapping(value = "/returnDashBoard", method = RequestMethod.POST)
	public ModelAndView returnToDashBoard(final HttpServletRequest request, final RedirectAttributes modelMap) {

		final String batchName = request.getParameter("batchName");
		final Batch batch = batchExecutionBO.getBatchDetailsByName(batchName);
		if (batch.getBatchStatus().equals(KeyConstants.EXECUTION_INITIALIZED)
			|| batch.getBatchStatus().equals(KeyConstants.EXECUTION_RUNNING)
			|| batch.getBatchStatus().equals(KeyConstants.EXECUTION_STARTED)
			|| batch.getBatchStatus().equals(KeyConstants.EXECUTION_NOT_STARTED)
			|| batch.getBatchStatus().equals(KeyConstants.EXECUTION_QUEUED_UP)) {

			final ModelAndView modelAndView = new ModelAndView(new RedirectView("results"));
			modelMap.addFlashAttribute("isFromExecution", "Y");
			return modelAndView;
		} else {
			final ModelAndView modelAndView = new ModelAndView(new RedirectView("results"));
			modelMap.addFlashAttribute("isFromExecution", "N");
			return modelAndView;
		}
	}

	@RequestMapping(value = "/returnToSummary", method = RequestMethod.POST)
	public ModelAndView returnToSummaryFormId(final HttpServletRequest request, final RedirectAttributes modelMap) {


		final String executionIdStr = request.getParameter("executionIdName");
		int executionId = 0;
		if (executionIdStr.length() > 0) {
			executionId = Integer.parseInt(executionIdStr);
		}

		final Batch batch = batchExecutionBO.getBatchDetailsByExecutionId(executionId);

		final BatchVO batchVO = getBatchVO(batch.getBatchId());
		return new ModelAndView("summary", "batchObject", batchVO);
	}

	@RequestMapping(value = "/downloadConsolidatedBatch", method = RequestMethod.POST)
	public ModelAndView downloadConsolidatedBatch(final HttpServletRequest request, final HttpServletResponse response,
		final RedirectAttributes modelMap) throws IOException {
		final ModelAndView modelAndView = new ModelAndView(new RedirectView("consolidatedResult"));
		try {
			servletContext = request.getServletContext();
			final String excelUploadPath = servletContext.getInitParameter("uploadPath");
			final String userName = (String) request.getSession().getAttribute("authenticated_user");
			final String batchName = request.getParameter("batchName");
			final String SOURCE_FOLDER = batchExecutionBO.createConsolidatedBatchFolder(batchName, userName, excelUploadPath);
			if (SOURCE_FOLDER != null) {
				final String OUTPUT_ZIP_FILE = excelUploadPath + File.separator + batchName + ".zip";

				final File sourceFolder = new File(SOURCE_FOLDER);
				if (!sourceFolder.isDirectory()) {
					modelMap.addFlashAttribute("error", "Y");
					return modelAndView;
				}
				final ResultDownloader appZip = new ResultDownloader();
				appZip.generateFileList(new File(SOURCE_FOLDER), SOURCE_FOLDER);
				appZip.zipIt(OUTPUT_ZIP_FILE, SOURCE_FOLDER);

				final String fullPath = excelUploadPath + File.separator + batchName + ".zip";
				final File downloadFile = new File(fullPath);
				final FileInputStream inputStream = new FileInputStream(downloadFile);

				response.setContentType("application/zip");
				response.setContentLength((int) downloadFile.length());

				final String headerKey = "Content-Disposition";
				final String headerValue = String.format("attachment; filename=\"%s\"", downloadFile.getName());
				response.setHeader(headerKey, headerValue);

				final OutputStream outStream = response.getOutputStream();
				final byte[] buffer = new byte[4096];
				int bytesRead = -1;
				while ((bytesRead = inputStream.read(buffer)) != -1) {
					outStream.write(buffer, 0, bytesRead);
				}
				inputStream.close();
				outStream.close();
				return null;
			} else {
				modelMap.addFlashAttribute("error", "Y");
				return modelAndView;
			}
		} catch (final Exception e) {
			logger.error(e.getMessage());
		}
		modelMap.addFlashAttribute("error", "Y");
		return modelAndView;
	}

	@RequestMapping(value = "/returnToResult", method = RequestMethod.POST)
	public ModelAndView returnToResultFormId(final HttpServletRequest request, final RedirectAttributes modelMap) {

		final String executionIdStr = request.getParameter("executionIdName");
		int executionId = 0;
		if (executionIdStr.length() > 0) {
			executionId = Integer.parseInt(executionIdStr);
		}

		final Batch batch = batchExecutionBO.getBatchDetailsByExecutionId(executionId);

		if (batch.getBatchStatus().equals(KeyConstants.EXECUTION_INITIALIZED)
			|| batch.getBatchStatus().equals(KeyConstants.EXECUTION_RUNNING)
			|| batch.getBatchStatus().equals(KeyConstants.EXECUTION_STARTED)
			|| batch.getBatchStatus().equals(KeyConstants.EXECUTION_NOT_STARTED)
			|| batch.getBatchStatus().equals(KeyConstants.EXECUTION_QUEUED_UP)) {

			final ModelAndView modelAndView = new ModelAndView(new RedirectView("results"));
			modelMap.addFlashAttribute("isFromExecution", "Y");
			return modelAndView;
		} else {
			final ModelAndView modelAndView = new ModelAndView(new RedirectView("results"));
			modelMap.addFlashAttribute("isFromExecution", "N");
			return modelAndView;
		}
	}

	/**
	 * Builds the execution details vo list.
	 *
	 * @param executionDetailsList
	 *            the execution details list
	 * @param executionId
	 *            the execution id
	 * @return the list
	 */
	private List<ExecutionDetailsVO> buildExecutionDetailsVOList(final List<ExecutionDetails> executionDetailsList,
		final int executionId, final String userName) {
		final List<ExecutionDetailsVO> executionDetailsVOList = new ArrayList<ExecutionDetailsVO>();
		for (final ExecutionDetails executionDetails : executionDetailsList) {
			final String imageFilePath = executionDetails.getScreenShotPath();
			final List<String> imageList = new ArrayList<String>();
			final ExecutionDetailsVO executionDetailsVO = new ExecutionDetailsVO();
			executionDetailsVO.setImageList(getImageList(imageFilePath, imageList));
			executionDetailsVO.setExecutionId(executionId);
			executionDetailsVO.setKeyWord(executionDetails.getKeyWord());
			executionDetailsVO.setStatus(executionDetails.getStepStatus());
			if (executionDetails.getStepDescription() != null && executionDetails.getStepDescription().length() > 0) {
				executionDetailsVO.setStepDesc(executionDetails.getStepDescription());
			} else {
				executionDetailsVO.setStepDesc("Not Available");
			}
			executionDetailsVO.setStepNumber(executionDetails.getStepCount() - KeyConstants.TESTCASE_INFORMATIVE_TOTAL_ROWS);
			final User user = userDAO.getUserByUsername(userName);
			final String adminName = userDAO.getAdminUser(user).getUsername();
			executionDetailsVO.setDefectId(String.valueOf(executionDetails.getDefectId()));
			final List<DefectFields> defectFieldList = defectFieldService.getDefectFieldsByUserName(adminName);
			executionDetailsVO.setDefectFieldValues(defectFieldList);
			executionDetailsVOList.add(executionDetailsVO);
		}
		return executionDetailsVOList;
	}

	/**
	 * Image encoder.
	 *
	 * @param imageFile
	 *            the image file
	 * @return the string
	 */
	private String imageEncoder(final File imageFile) {
		try {
			final FileInputStream fileInputStream = new FileInputStream(imageFile);
			final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
			int b;
			final byte[] buffer = new byte[1024];
			while ((b = fileInputStream.read(buffer)) != -1) {
				byteArrayOutputStream.write(buffer, 0, b);
			}
			final byte[] fileBytes = byteArrayOutputStream.toByteArray();
			fileInputStream.close();
			byteArrayOutputStream.close();
			final byte[] encodedImage = Base64.encodeBase64(fileBytes);
			final String encodedImageString = new String(encodedImage);
			return encodedImageString;
		} catch (final IOException ioException) {
			logger.error("IOException occured during imagefile encoding and the exception is " + ioException.getMessage());
			return null;
		}
	}

	/**
	 * Buils target execution list.
	 *
	 * @param testCaseNames
	 *            the test case names
	 * @param batchId
	 *            the batch id
	 * @return the list
	 */
	private List<TestCaseVO> builsTargetExecutionList(final List<String> testCaseNames, final int batchId) {
		final List<TestCaseVO> testCaseVOList = new ArrayList<TestCaseVO>();

		for (final String testCaseName : testCaseNames) {
			final TestCaseVO testCaseVO = new TestCaseVO();
			final List<TargetExecutionVO> targetExecutionVOList = new ArrayList<TargetExecutionVO>();

			final List<Execution> executionList = batchExecutionBO.getCompleteExecutionList(batchId, testCaseName);
			for (final Execution execution : executionList) {
				if (execution.isRefExeInd()) {
					final TargetExecutionVO referenceExecutionVO = getTargetExcutionVO(execution, batchId);
					testCaseVO.setReferenceObject(referenceExecutionVO);
				} else {
					final TargetExecutionVO targetExecutionVO = getTargetExcutionVO(execution, batchId);
					targetExecutionVOList.add(targetExecutionVO);
				}
			}
			testCaseVO.setTargetList(targetExecutionVOList);
			testCaseVOList.add(testCaseVO);
		}
		return testCaseVOList;
	}

	/**
	 * Gets the screenshot str.
	 *
	 * @param executionId
	 *            the execution id
	 * @return the screenshot str
	 */
	private String getScreenshotStr(final int executionId) {
		final String screenhotStr = batchExecutionBO.getLatestScreenshot(executionId);
		if (screenhotStr != null && screenhotStr.length() > 0) {
			final String[] imagePaths = screenhotStr.split(",");
			return imagePaths[imagePaths.length - 1];
		} else {
			return "";
		}
	}

	/**
	 * Gets the target excution vo.
	 *
	 * @param execution
	 *            the execution
	 * @param batchId
	 *            the batch id
	 * @return the target excution vo
	 */
	private TargetExecutionVO getTargetExcutionVO(final Execution execution, final int batchId) {
		final TargetExecutionVO targetExecutionVO = new TargetExecutionVO();
		targetExecutionVO.setBatchId(batchId);
		targetExecutionVO.setBrowserName(execution.getBrowser());
		targetExecutionVO.setEndDate(execution.getEndDtm());
		targetExecutionVO.setExecutionId(execution.getExecutionId());
		targetExecutionVO.setExeStatus(execution.getExeStatus());
		targetExecutionVO.setFormFactor(execution.getFormFactor());
		targetExecutionVO.setOsName(!execution.getOs().contains("-MOBILEDEVICE-") ? execution.getOs() : execution.getOs().split(
			"-MOBILEDEVICE-")[1]);
		targetExecutionVO.setStrtDate(execution.getStartDtm());
		targetExecutionVO.setTestScriptName(execution.getTestScriptName());

		if (!execution.isRefExeInd()) {
			final String screenShotImagePath = getScreenshotStr(execution.getExecutionId());
			if (screenShotImagePath != null && screenShotImagePath.length() > 0) {
				final File imageFile = new File(screenShotImagePath);
				if (imageFile.isFile()) {
					targetExecutionVO.setScreenshotStr(imageEncoder(imageFile));
				} else {
					targetExecutionVO.setScreenshotStr("N/A");
				}
			} else {
				targetExecutionVO.setScreenshotStr("");
			}

			final List<ExecutionDetails> executionDetailsList = executionDetailsBO.getExecutedStepList(execution.getExecutionId());
			if (executionDetailsList.size() > 0) {
				int stepNumber = executionDetailsList.get(executionDetailsList.size() - 1).getStepCount();
				if (stepNumber > 9) {
					stepNumber = stepNumber - 9;
				}
				final String stepStr = "Step " + String.valueOf(stepNumber) + " of " + executionDetailsList.get(0).getTotalSteps();
				targetExecutionVO.setSetStepNumDet(stepStr);
			}
		}
		return targetExecutionVO;
	}

	/**
	 * Gets the image list.
	 *
	 * @param imageFilePath
	 *            the image file path
	 * @param imageList
	 *            the image list
	 * @return the image list
	 */
	private List<String> getImageList(final String imageFilePath, final List<String> imageList) {
		final String[] imagePaths = imageFilePath.split(",");
		for (final String path : imagePaths) {
			final File imageFile = new File(path);
			if (imageFile.isFile()) {
				imageList.add(imageEncoder(imageFile));
			} else {
				imageList.add("N/A");
			}
		}
		return imageList;
	}


}
