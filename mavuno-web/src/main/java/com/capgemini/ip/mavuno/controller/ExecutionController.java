package com.capgemini.ip.mavuno.controller;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;

import org.apache.commons.io.FileUtils;
import org.apache.log4j.Logger;
import org.codehaus.jackson.JsonGenerationException;
import org.codehaus.jackson.map.JsonMappingException;
import org.codehaus.jackson.map.ObjectMapper;
import org.codehaus.jackson.map.ObjectWriter;
import org.json.JSONException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.context.ServletContextAware;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.servlet.view.RedirectView;

import com.capgemini.ip.mavuno.persistence.entity.Devices;
import com.capgemini.ip.mavuno.persistence.entity.Grid;
import com.capgemini.ip.mavuno.persistence.entity.SubOrganization;
import com.capgemini.ip.mavuno.persistence.service.DeviceService;
import com.capgemini.ip.mavuno.persistence.service.GridService;
import com.capgemini.ip.mavuno.persistence.service.SubOrganizationService;
import com.capgemini.ip.mavuno.persistence.service.WaittimeConfigService;
import com.capgemini.ip.mavuno.service.bean.executor.ExecutionBean;
import com.capgemini.ip.mavuno.service.bean.form.DeviceConfigForm;
import com.capgemini.ip.mavuno.service.bean.form.WaittimeConfigForm;
import com.capgemini.ip.mavuno.service.enums.ExecutorTypeEnum;
import com.capgemini.ip.mavuno.service.execution.ExecutionService;
import com.capgemini.ip.mavuno.service.executor.ExecutionBeanBuilder;
import com.capgemini.ip.mavuno.validator.ExecutionValidator;
import com.capgemini.ip.mavuno.validator.UIExecutionValidator;

/**
 * Controls the functional, functiona UI and UI execution flows.
 *
 * @author Mahendra Rathod.
 */
@Controller
public class ExecutionController implements ServletContextAware {

	/** The logger. */
	private static final Logger logger = Logger.getLogger(ExecutionController.class);

	private ServletContext servletContext;

	/** executionBean instance variable. */
	@Autowired
	private ExecutionBean executionBean;


	/** functionalExecutionService instance variable. */
	@Autowired
	@Qualifier("functionalExecutionService")
	private ExecutionService functionalExecutionService;

	@Autowired
	private GridService gridService;

	/** functionalUIExecutionService instance variable. */
	/*
	 * @Autowired
	 * 
	 * @Qualifier("functionalUIExecutionService") private ExecutionService
	 * functionalUIExecutionService;
	 */

	/**
	 * uiExecutionService instance variable
	 */
	@Autowired
	@Qualifier("uiExecutionService")
	private ExecutionService uiExecutionService;

	/** executionValidator instance variable. */
	@Autowired
	@Qualifier("executionValidator")
	ExecutionValidator executionValidator;

	/** The u i execution validator. */
	@Autowired
	@Qualifier("uiExecutionValidator")
	UIExecutionValidator uIExecutionValidator;

	/** executionBeanBuilder instance variable. */
	@Autowired
	@Qualifier("executionBeanBuilder")
	private ExecutionBeanBuilder executionBeanBuilder;

	/** The sub organization service. */
	@Autowired
	private SubOrganizationService subOrganizationService;

	/** The waittime config service. */
	@Autowired
	private WaittimeConfigService waittimeConfigService;

	@Autowired
	private DeviceService deviceService;

	/**
	 * Starts Functional ExecutionBean.
	 *
	 * @param executionBean
	 *            the execution bean
	 * @param request
	 *            the request
	 * @param errors
	 *            the errors
	 * @param modelMap
	 *            the model map
	 * @return the model and view
	 * @throws InterruptedException
	 *             the interrupted exception
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 * @throws JSONException
	 *             the JSON exception
	 */
	@RequestMapping(value = "/startFunctionalExecution")
	public ModelAndView startFunctionalExecution(@ModelAttribute("executionBean") ExecutionBean executionBean,
		final HttpServletRequest request, final Errors errors, final RedirectAttributes modelMap) throws InterruptedException,
		IOException, JSONException {
		final String userName = (String) request.getSession().getAttribute("authenticated_user");
		executionBean.setUserName(userName);
		executionBean.setExecutorTypeEnum(ExecutorTypeEnum.TEST_SCRIPT_TYPE_FUNCTIONAL);
		this.executionValidator.validate(executionBean, errors);
		if (errors.hasErrors()) {
			return new ModelAndView("execution", "executionBean", executionBean);
		} else {
			final ModelAndView modelAndView = new ModelAndView(new RedirectView("results"));
			modelMap.addFlashAttribute("isFromExecution", "Y");
			if (executionBean.getReferenceExeRequired() != null) {
				executionBean.setReferenceExecutionRequired(executionBean.getReferenceExeRequired().equalsIgnoreCase("Y") ? true
					: false);
			} else {
				executionBean.setReferenceExecutionRequired(false);
			}
			if (executionBean.getStrAutoExecuteFailedTestcases() != null
				&& executionBean.getStrAutoExecuteFailedTestcases().equalsIgnoreCase("Y")) {
				executionBean.setAutoExecuteFailedTestcases(true);
			} else {
				executionBean.setAutoExecuteFailedTestcases(false);
			}
			if (executionBean.getStrScheduledForLater() != null && executionBean.getStrScheduledForLater().equalsIgnoreCase("Y")) {
				executionBean.setScheduledForLater(true);
				executionBean.setScheduledNanoSec(getDelayedNanoSeconds(executionBean, request));
			} else {
				executionBean.setScheduledForLater(false);
			}
			if (executionBean.getStrExecuteParallelTestcases() != null
				&& executionBean.getStrExecuteParallelTestcases().equalsIgnoreCase("Y")) {
				executionBean.setExecuteParallelTestcases(true);
			} else {
				executionBean.setExecuteParallelTestcases(false);
			}
			executionBean.setRootBatchName(executionBean.getBatchName());
			final WaittimeConfigForm waittimeConfigForm = waittimeConfigService.getWaittimeConfigForUser(userName);
			executionBean.setWaittimeConfigForm(waittimeConfigForm);

			final List<Devices> deviceList = deviceService.getAllDevices(userName);

			final List<DeviceConfigForm> deviceConfigFormList = new ArrayList<DeviceConfigForm>();
			if (deviceList != null && deviceList.size() != 0) {
				for (final Devices d : deviceList) {
					final DeviceConfigForm deviceConfigForm = new DeviceConfigForm(d.getDeviceName(), d.getUdid(), d.getGridType(),
						d.getDeviceOs());
					deviceConfigFormList.add(deviceConfigForm);
				}
			}

			executionBean.setDeviceList(deviceConfigFormList);
			executionBean = this.executionBeanBuilder.buildExecutionBean(executionBean, request.getSession());
			logger.info(request.getRemoteAddr() + " : Functional Execution process started. User Name - "
				+ (String) request.getSession().getAttribute("authenticated_user") + " and Batch Name - "
				+ executionBean.getBatchName());

			if (executionBean.getExecuteSeparateTestCases() != null
				&& executionBean.getExecuteSeparateTestCases().equalsIgnoreCase("Y")) {
				final List<ExecutionBean> executionBeanList = getExecutionBeanList(executionBean);

				for (final ExecutionBean executionBeanThis : executionBeanList) {

					final String excelUploadPath = servletContext.getInitParameter("uploadPath");
					final String originalExcelFilePath = excelUploadPath + File.separator + userName + File.separator
						+ executionBean.getBatchName();
					final File origExcelFile = new File(originalExcelFilePath);

					final File dir = new File(excelUploadPath + File.separator + userName + File.separator
						+ executionBeanThis.getBatchName());
					if (!dir.exists()) {
						dir.mkdirs();
					}


					final String destinationFileLocation = excelUploadPath + File.separator + userName + File.separator
						+ executionBeanThis.getBatchName();
					final File detinationFile = new File(destinationFileLocation);
					if (!detinationFile.exists()) {
						detinationFile.mkdir();
					}
					FileUtils.copyDirectory(origExcelFile, detinationFile);
				}

				for (final ExecutionBean executionBeanThis : executionBeanList) {
					this.functionalExecutionService.executeBatchTest(executionBeanThis);
				}
			} else {
				this.functionalExecutionService.executeBatchTest(executionBean);
			}
			return modelAndView;
		}
	}

	private List<ExecutionBean> getExecutionBeanList(final ExecutionBean executionBean) {
		final List<ExecutionBean> executionBeanList = new ArrayList<ExecutionBean>();
		try {
			final List<String> testCaseList = executionBean.getTestCaseList();
			final List<String> referenceBrowserList = executionBean.getReferenceBrowserVersionComboList();

			int testCaseCounter = 1;
			int referenceBrowserCount = 0;
			for (final String testCaseName : testCaseList) {
				final ExecutionBean thisExecutionBean = (ExecutionBean) executionBean.clone();
				thisExecutionBean.setTestCaseNames(testCaseName);
				thisExecutionBean.setTestCaseList(new ArrayList<String>(Arrays.asList(testCaseName)));


				final String referenceBrowserStr = referenceBrowserList.get(referenceBrowserCount);
				final String referenceBrowser = referenceBrowserStr.split("---RBVC---")[1];
				thisExecutionBean.setReferenceBrowserVersionCombo(referenceBrowser);
				thisExecutionBean
				.setReferenceBrowserVersionComboList(Arrays.asList(referenceBrowserList.get(referenceBrowserCount)));
				thisExecutionBean.setBatchName(executionBean.getBatchName() + "SUF_" + testCaseCounter);
				executionBeanList.add(thisExecutionBean);
				testCaseCounter++;
				referenceBrowserCount++;
			}
			return executionBeanList;
		} catch (final Exception e) {
			logger.error(e.getMessage());
			return executionBeanList;
		}
	}

	/**
	 * Starts Functional UI ExecutionBean.
	 *
	 * @param executionBean
	 *            the execution bean
	 * @param request
	 *            the request
	 * @param errors
	 *            the errors
	 * @param modelMap
	 *            the model map
	 * @return the model and view
	 * @throws InterruptedException
	 *             the interrupted exception
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 * @throws JSONException
	 *             the JSON exception
	 */
	@RequestMapping(value = "/startFunctionalUIExecution")
	public ModelAndView startFunctionalUIExecution(@ModelAttribute("executionBean") ExecutionBean executionBean,
		final HttpServletRequest request, final Errors errors, final RedirectAttributes modelMap) throws InterruptedException,
		IOException, JSONException {
		executionBean.setExecutorTypeEnum(ExecutorTypeEnum.TEST_SCRIPT_TYPE_FUNCTIONAL_UI);
		this.executionValidator.validate(executionBean, errors);
		final String userName = (String) request.getSession().getAttribute("authenticated_user");
		if (errors.hasErrors()) {
			return new ModelAndView("uifunctionalexecution", "executionBean", executionBean);
		} else {
			final ModelAndView modelAndView = new ModelAndView(new RedirectView("results"));
			modelMap.addFlashAttribute("isFromExecution", "Y");
			executionBean.setReferenceExecutionRequired(true);
			if (executionBean.getStrAutoExecuteFailedTestcases() != null
				&& executionBean.getStrAutoExecuteFailedTestcases().equalsIgnoreCase("Y")) {
				executionBean.setAutoExecuteFailedTestcases(true);
			} else {
				executionBean.setAutoExecuteFailedTestcases(false);
			}
			if (executionBean.getStrScheduledForLater() != null && executionBean.getStrScheduledForLater().equalsIgnoreCase("Y")) {
				executionBean.setScheduledForLater(true);
				executionBean.setScheduledNanoSec(getDelayedNanoSeconds(executionBean, request));
			} else {
				executionBean.setScheduledForLater(false);
			}
			if (executionBean.getStrExecuteParallelTestcases() != null
				&& executionBean.getStrExecuteParallelTestcases().equalsIgnoreCase("Y")) {
				executionBean.setExecuteParallelTestcases(true);
			} else {
				executionBean.setExecuteParallelTestcases(false);
			}
			executionBean.setRootBatchName(executionBean.getBatchName());
			final WaittimeConfigForm waittimeConfigForm = waittimeConfigService.getWaittimeConfigForUser(userName);
			executionBean.setWaittimeConfigForm(waittimeConfigForm);

			final List<Devices> deviceList = deviceService.getAllDevices(userName);

			final List<DeviceConfigForm> deviceConfigFormList = new ArrayList<DeviceConfigForm>();

			if (deviceList != null && deviceList.size() != 0) {
				for (final Devices d : deviceList) {
					final DeviceConfigForm deviceConfigForm = new DeviceConfigForm(d.getDeviceName(), d.getUdid(), d.getGridType(),
						d.getDeviceOs());
					deviceConfigFormList.add(deviceConfigForm);
				}
			}

			executionBean.setDeviceList(deviceConfigFormList);
			executionBean = this.executionBeanBuilder.buildExecutionBean(executionBean, request.getSession());
			logger.info(request.getRemoteAddr() + " : Functional UI Execution process started. User Name - "
				+ (String) request.getSession().getAttribute("authenticated_user") + " and Batch Name - "
				+ executionBean.getBatchName());
			this.functionalExecutionService.executeBatchTest(executionBean);
			return modelAndView;
		}
	}

	@RequestMapping(value = "/startBenchMarkExecution")
	public ModelAndView startBenchmarkExecution(@ModelAttribute("executionBean") ExecutionBean executionBean,
		final HttpServletRequest request, final Errors errors, final RedirectAttributes modelMap) throws InterruptedException,
		IOException, JSONException {

		executionBean.setExecutorTypeEnum(ExecutorTypeEnum.TEST_SCRIPT_TYPE_BENCHMRK);
		this.executionValidator.validate(executionBean, errors);
		final String userName = (String) request.getSession().getAttribute("authenticated_user");

		if (errors.hasErrors()) {
			return new ModelAndView("benchMarkExecution", "executionBean", executionBean);
		}

		final ModelAndView modelAndView = new ModelAndView(new RedirectView("results"));
		modelMap.addFlashAttribute("isFromExecution", "Y");
		executionBean.setReferenceExecutionRequired(true);
		executionBean.setAutoExecuteFailedTestcases(false);
		executionBean.setRootBatchName(executionBean.getBatchName());

		final WaittimeConfigForm waittimeConfigForm = waittimeConfigService.getWaittimeConfigForUser(userName);
		executionBean.setWaittimeConfigForm(waittimeConfigForm);

		executionBean = this.executionBeanBuilder.buildExecutionBean(executionBean, request.getSession());

		logger.info(request.getRemoteAddr() + " : Benchmark Execution process started. User Name - "
			+ (String) request.getSession().getAttribute("authenticated_user") + " and Batch Name - "
			+ executionBean.getBatchName());

		this.functionalExecutionService.executeBatchTest(executionBean);
		return modelAndView;
	}

	/**
	 * Starts UI ExecutionBean.
	 *
	 * @param executionBean
	 *            the execution bean
	 * @param request
	 *            the request
	 * @param errors
	 *            the errors
	 * @param modelMap
	 *            the model map
	 * @return the model and view
	 * @throws InterruptedException
	 *             the interrupted exception
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 * @throws JSONException
	 *             the JSON exception
	 */
	@RequestMapping(value = "/startUIExecution")
	public ModelAndView startUIExecution(@ModelAttribute("executionBean") ExecutionBean executionBean,
		final HttpServletRequest request, final Errors errors, final RedirectAttributes modelMap) throws InterruptedException,
		IOException, JSONException {
		executionBean.setExecutorTypeEnum(ExecutorTypeEnum.TEST_SCRIPT_TYPE_UI);
		final String userName = (String) request.getSession().getAttribute("authenticated_user");
		this.uIExecutionValidator.validate(executionBean, errors);
		if (errors.hasErrors()) {
			return new ModelAndView("uiexecution", "executionBean", executionBean);
		} else {

			final String excelSheetNameConso = executionBean.getExcelFileName();
			final String[] excelSheetNameArray = excelSheetNameConso.split(",");
			final List<String> excelSheetNameList = Arrays.asList(excelSheetNameArray);

			String excelSheetNameNew = "";
			for (final String excelSheet : excelSheetNameList) {
				excelSheetNameNew = excelSheetNameNew + excelSheet + ";";
			}

			executionBean.setExcelFileNameNew(excelSheetNameNew);
			final ModelAndView modelAndView = new ModelAndView(new RedirectView("results"));
			modelMap.addFlashAttribute("isFromExecution", "Y");
			final WaittimeConfigForm waittimeConfigForm = waittimeConfigService.getWaittimeConfigForUser(userName);
			executionBean.setWaittimeConfigForm(waittimeConfigForm);

			final List<Devices> deviceList = deviceService.getAllDevices(userName);

			final List<DeviceConfigForm> deviceConfigFormList = new ArrayList<DeviceConfigForm>();

			if (deviceList != null && deviceList.size() != 0) {
				for (final Devices d : deviceList) {
					final DeviceConfigForm deviceConfigForm = new DeviceConfigForm(d.getDeviceName(), d.getUdid(), d.getGridType(),
						d.getDeviceOs());
					deviceConfigFormList.add(deviceConfigForm);
				}
			}

			executionBean.setDeviceList(deviceConfigFormList);
			executionBean = this.executionBeanBuilder.buildUIExecutionBean(executionBean, request.getSession());
			logger.info(request.getRemoteAddr() + " : UI Execution process started. User Name - "
				+ (String) request.getSession().getAttribute("authenticated_user") + " and Batch Name - "
				+ executionBean.getBatchName());
			this.uiExecutionService.executeBatchTest(executionBean);
			return modelAndView;
		}
	}

	/**
	 * Gets the grid types.
	 *
	 * @param request
	 *            the request
	 * @return the grid types
	 * @throws ServletException
	 *             the servlet exception
	 */
	@RequestMapping(value = "/getGridTypes", method = RequestMethod.GET)
	public @ResponseBody String getGridTypes(final HttpServletRequest request) throws ServletException {
		String json = null;
		try {
			final String subOrganizationName = (String) request.getSession().getAttribute("authenticated_user_subOrganization");
			final List<SubOrganization> subOrganisationList = subOrganizationService.getSuborganizationByBName(subOrganizationName);
			long subOrgId = 0;

			for (final SubOrganization subOrganization : subOrganisationList) {
				if (subOrganization.getName().equals(subOrganizationName)) {
					subOrgId = subOrganization.getId();
				}
			}
			final ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
			final List<Grid> gridTypeObjList = gridService.getGridDetailsBySubOrgId(subOrgId);
			final List<String> gridTypeList = getGridTypeList(gridTypeObjList);
			json = ow.writeValueAsString(gridTypeList);
		} catch (final JsonGenerationException e) {
			logger.error(e.getMessage());
		} catch (final JsonMappingException e) {
			logger.error(e.getMessage());
		} catch (final IOException e) {
			logger.error(e.getMessage());
		}
		return json;
	}

	/**
	 * Gets the grid types for ui.
	 *
	 * @param request
	 *            the request
	 * @return the grid types for ui
	 * @throws ServletException
	 *             the servlet exception
	 */
	@RequestMapping(value = "/getGridTypesForUI", method = RequestMethod.GET)
	public @ResponseBody String getGridTypesForUI(final HttpServletRequest request) throws ServletException {
		String json = null;
		try {
			final String subOrganizationName = (String) request.getSession().getAttribute("authenticated_user_subOrganization");
			final List<SubOrganization> subOrganisationList = subOrganizationService.getSuborganizationByBName(subOrganizationName);
			long subOrgId = 0;

			for (final SubOrganization subOrganization : subOrganisationList) {
				if (subOrganization.getName().equals(subOrganizationName)) {
					subOrgId = subOrganization.getId();
				}
			}
			final ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
			final List<Grid> gridTypeObjList = gridService.getGridDetailsBySubOrgId(subOrgId);

			final List<String> gridTypeListRet = new ArrayList<String>();
			final List<String> gridTypeList = getGridTypeList(gridTypeObjList);

			for (final String gridTypeListStr : gridTypeList) {
				if (!gridTypeListStr.contains("perfecto")) {
					gridTypeListRet.add(gridTypeListStr);
				}
			}

			json = ow.writeValueAsString(gridTypeListRet);
		} catch (final JsonGenerationException e) {
			logger.error(e.getMessage());
		} catch (final JsonMappingException e) {
			logger.error(e.getMessage());
		} catch (final IOException e) {
			logger.error(e.getMessage());
		}
		return json;
	}

	/**
	 * Gets the grid details.
	 *
	 * @param selectedGrid
	 *            the selected grid
	 * @param request
	 *            the request
	 * @return the grid details
	 * @throws ServletException
	 *             the servlet exception
	 */
	@RequestMapping(value = "/getGridDetails/{selectedGrid}")
	public @ResponseBody Grid getGridDetails(@PathVariable(value = "selectedGrid") final String selectedGrid,
		final HttpServletRequest request) throws ServletException {

		Grid gridReturn = new Grid();
		try {
			final String gridType = selectedGrid.split("TYPE : ")[1];

			final String subOrganizationName = (String) request.getSession().getAttribute("authenticated_user_subOrganization");
			final List<SubOrganization> subOrganisationList = subOrganizationService.getSuborganizationByBName(subOrganizationName);
			long subOrgId = 0;

			for (final SubOrganization subOrganization : subOrganisationList) {
				if (subOrganization.getName().equals(subOrganizationName)) {
					subOrgId = subOrganization.getId();
				}
			}
			final List<Grid> gridList = gridService.getGridDetailsBySubOrgId(subOrgId);
			for (final Grid grid : gridList) {
				if (grid.getGridType().equals(gridType)) {
					gridReturn = grid;
				}
			}
		} catch (final Exception e) {
			logger.error(e.getMessage());
		}
		return gridReturn;
	}

	/**
	 * Gets the grid type list.
	 *
	 * @param gridObjList
	 *            the grid obj list
	 * @return the grid type list
	 */
	public List<String> getGridTypeList(final List<Grid> gridObjList) {
		final List<String> gridTypeList = new ArrayList<String>();
		for (final Grid grid : gridObjList) {
			gridTypeList.add("TYPE : " + grid.getGridType() + " : URL - " + grid.getGridUrl());
		}
		return gridTypeList;
	}

	/**
	 * Gets ExecutionBean Bean.
	 *
	 * @return the executionBean
	 */
	public ExecutionBean getExecutionBean() {
		return this.executionBean;
	}

	/**
	 * Sets ExecutionBean Bean.
	 *
	 * @param executionBean
	 *            the executionBean to set
	 */
	public void setExecutionBean(final ExecutionBean executionBean) {
		this.executionBean = executionBean;
	}

	/**
	 * Gets the delayed nano seconds.
	 *
	 * @param executionBean
	 *            the execution bean
	 * @return the delayed nano seconds
	 */
	private long getDelayedNanoSeconds(final ExecutionBean executionBean, final HttpServletRequest request) {
		long nanosecond = 0;
		try {
			final String textTime = executionBean.getScheduledDate() + " " + executionBean.getScheduledHour() + ":"
				+ executionBean.getScheduledMin() + ":00";
			final SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");
			final Date date = sdf.parse(textTime);
			final Timestamp scheduledTimestamp = new Timestamp(date.getTime());
			final Date currentDate = new java.util.Date();
			final Timestamp currentTimestamp = new Timestamp(currentDate.getTime());
			final long diffNano = scheduledTimestamp.getTime() - currentTimestamp.getTime();
			if (diffNano < 0) {
				logger.error(request.getRemoteAddr()
					+ " : User have chosen an invalid scheduled date. Scheduler won't work. User Name - "
					+ (String) request.getSession().getAttribute("authenticated_user") + ", Batch Name - "
					+ executionBean.getBatchName() + ", Current Timestamp - " + currentTimestamp + " and Scheduled Timestamp - "
					+ scheduledTimestamp);
				nanosecond = 0;
			} else {
				logger.info(request.getRemoteAddr() + " : User have scheduled this batch. User Name - "
					+ (String) request.getSession().getAttribute("authenticated_user") + ", Batch Name - "
					+ executionBean.getBatchName() + ", Current Timestamp - " + currentTimestamp + " and Scheduled Timestamp - "
					+ scheduledTimestamp);
				nanosecond = diffNano;
			}
		} catch (final ParseException e) {
			logger.error(e.getMessage());
		}
		return nanosecond;
	}

	@Override
	public void setServletContext(final ServletContext servletContext) {
		this.servletContext = servletContext;
	}

}
