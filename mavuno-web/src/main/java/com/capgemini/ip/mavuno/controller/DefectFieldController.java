package com.capgemini.ip.mavuno.controller;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;

import org.apache.commons.codec.binary.Base64;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.capgemini.ip.mavuno.alm.ALMIntegrationService;
import com.capgemini.ip.mavuno.persistence.entity.DefectFields;
import com.capgemini.ip.mavuno.persistence.entity.Execution;
import com.capgemini.ip.mavuno.persistence.entity.ExecutionDetails;
import com.capgemini.ip.mavuno.persistence.entity.User;
import com.capgemini.ip.mavuno.persistence.interfaces.UserDAO;
import com.capgemini.ip.mavuno.persistence.service.DefectFieldService;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.service.execution.BatchExecutionBO;
import com.capgemini.ip.mavuno.service.execution.ExecutionDetailsBO;
import com.capgemini.ip.mavuno.valueobject.ExecutionDetailsVO;

@Controller
public class DefectFieldController {


	/** The logger. */
	private final Logger logger = Logger.getLogger(DefectFieldController.class);


	@Autowired
	private DefectFieldService defectFieldService;

	@Autowired
	private ALMIntegrationService aLMIntegrationService;

	@Autowired
	private BatchExecutionBO batchExecutionBO;

	@Autowired
	private ExecutionDetailsBO executionDetailsBO;

	@Autowired
	private UserDAO userDAO;


	@RequestMapping(value = "listDefectFields")
	public String listDefectFields(final ModelMap modelMap, final HttpServletRequest request) {
		final String userName = (String) request.getSession().getAttribute("authenticated_user");
		final List<DefectFields> defectFieldList = defectFieldService.getDefectFieldsByUserName(userName);
		modelMap.addAttribute("defectFieldList", defectFieldList);
		return "listDefectFields";
	}

	@RequestMapping(value = "/getAddDefectFieldsForm", method = RequestMethod.GET)
	public ModelAndView defectFieldsPage() {
		final DefectFields defectFields = new DefectFields();
		return new ModelAndView("defectFields", "defectFields", defectFields);
	}

	@RequestMapping(value = "/addDefectField")
	public ModelAndView addDefectFields(@ModelAttribute final DefectFields defectFields, final Errors errors,
		final HttpServletRequest request) throws ServletException {
		final String userName = (String) request.getSession().getAttribute("authenticated_user");
		defectFields.setOwnerName(userName);
		defectFieldService.saveDefectFields(defectFields);
		return new ModelAndView("redirect:listDefectFields");
	}

	@RequestMapping(value = "deleteDefectField")
	public ModelAndView deleteDevice(@RequestParam(value = "id", required = true) final Long id, final ModelMap modelMap) {
		defectFieldService.deleteDefectFieldsById(id);
		modelMap.addAttribute("successView", "Device Deleted successfully");
		return new ModelAndView("redirect:listDefectFields");
	}

	@RequestMapping(value = "/updateDefectField")
	public ModelAndView updateDevice(@RequestParam(value = "id", required = true) final Long id, final ModelMap modelMap) {
		final DefectFields defectFields = defectFieldService.getDefectFieldsById(id);
		return new ModelAndView("updateDefectFields", "defectFields", defectFields);
	}

	@RequestMapping(value = "/raiseDefect")
	public ModelAndView raiseDefect(final HttpServletRequest request, final RedirectAttributes modelMap) {
		try {
			final String executionDetailsId = request.getParameter("executionDetailsId");
			final String executionIdStruing = executionDetailsId.split("-stepId-")[0];
			final String stepNumberString = executionDetailsId.split("-stepId-")[1];
			final int executionId = Integer.parseInt(executionIdStruing);
			final String defectFields = request.getParameter("defectFields");
			final String userName = (String) request.getSession().getAttribute("authenticated_user");
			final int defectId = aLMIntegrationService
				.createNewDefect(executionIdStruing, stepNumberString, userName, defectFields);

			final Execution execution = batchExecutionBO.getExecution(executionId);
			final String executionStatus = execution.getExeStatus();
			if (executionStatus.equals(KeyConstants.EXECUTION_KILLED)) {
				return new ModelAndView("executionDetails", "executionDetailsVOList", null);
			}
			final List<ExecutionDetails> executionDetailsList = executionDetailsBO.getExecutionDetailsList(executionId);
			if (executionDetailsList != null && executionDetailsList.size() > 0) {
				final List<ExecutionDetailsVO> executionDetailsVOList = buildExecutionDetailsVOList(executionDetailsList,
					executionId, userName, execution);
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

	private List<ExecutionDetailsVO> buildExecutionDetailsVOList(final List<ExecutionDetails> executionDetailsList,
		final int executionId, final String userName, final Execution execution) {

		final User user = userDAO.getUserByUsername(userName);
		final String adminName = userDAO.getAdminUser(user).getUsername();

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
			executionDetailsVO.setDefectId(String.valueOf(executionDetails.getDefectId()));

			final List<DefectFields> defectFieldList = defectFieldService.getDefectFieldsByUserName(adminName);
			executionDetailsVO.setDefectFieldValues(defectFieldList);

			if (execution.getBatchTestDetail().getIsAlmSynced() != null
				&& execution.getBatchTestDetail().getIsAlmSynced().equalsIgnoreCase("Y")) {
				executionDetailsVO.setAlmSynced("Y");
			} else {
				executionDetailsVO.setAlmSynced("N");
			}

			executionDetailsVOList.add(executionDetailsVO);
		}
		return executionDetailsVOList;
	}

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

}
