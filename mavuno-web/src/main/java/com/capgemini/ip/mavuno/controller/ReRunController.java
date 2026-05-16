package com.capgemini.ip.mavuno.controller;

import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.io.FileUtils;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.servlet.view.RedirectView;

import com.capgemini.ip.mavuno.persistence.entity.AlmSetting;
import com.capgemini.ip.mavuno.persistence.entity.Batch;
import com.capgemini.ip.mavuno.persistence.entity.Devices;
import com.capgemini.ip.mavuno.persistence.entity.Execution;
import com.capgemini.ip.mavuno.persistence.entity.TestCaseDetails;
import com.capgemini.ip.mavuno.persistence.service.DeviceService;
import com.capgemini.ip.mavuno.persistence.service.GridService;
import com.capgemini.ip.mavuno.persistence.service.SubOrganizationService;
import com.capgemini.ip.mavuno.persistence.service.WaittimeConfigService;
import com.capgemini.ip.mavuno.service.bean.GridBrowserVO;
import com.capgemini.ip.mavuno.service.bean.executor.BenchMarkBatchBean;
import com.capgemini.ip.mavuno.service.bean.executor.BenchMarkStepUIComaprisonBean;
import com.capgemini.ip.mavuno.service.bean.executor.BenchmarkExecutionBean;
import com.capgemini.ip.mavuno.service.bean.executor.ExecutionBean;
import com.capgemini.ip.mavuno.service.bean.executor.OSBrowserBean;
import com.capgemini.ip.mavuno.service.bean.form.DeviceConfigForm;
import com.capgemini.ip.mavuno.service.bean.form.WaittimeConfigForm;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.service.enums.ExecutorTypeEnum;
import com.capgemini.ip.mavuno.service.excelreaderutils.ExcelReaderUtil;
import com.capgemini.ip.mavuno.service.excelreaderutils.ExcelSheetObj;
import com.capgemini.ip.mavuno.service.excelreaderutils.ExcelUtilHomeFormBean;
import com.capgemini.ip.mavuno.service.execution.AlmSettingBO;
import com.capgemini.ip.mavuno.service.execution.BatchExecutionBO;
import com.capgemini.ip.mavuno.service.execution.BatchExecutionService;
import com.capgemini.ip.mavuno.service.execution.ExecutionDetailsBO;
import com.capgemini.ip.mavuno.service.execution.ExecutionService;
import com.capgemini.ip.mavuno.service.execution.TestCaseBO;
import com.capgemini.ip.mavuno.service.executor.ExecutionBeanBuilder;
import com.capgemini.ip.mavuno.utilities.BrowserOSMatrixUtility;
import com.capgemini.ip.mavuno.validator.ExecutionValidator;

/**
 * <p>
 * <b> TODO : Insert description of the class's responsibility/role. </b>
 * </p>
 */

@Controller
public class ReRunController {

	/** The Constant logger. */
	private static final Logger logger = Logger.getLogger(ReRunController.class);

	/** The batch execution bo. */
	@Autowired
	BatchExecutionBO batchExecutionBO;

	/** The re ob. */
	@Autowired
	@Qualifier("reRunBatch")
	BatchExecutionService reOb;

	/** The sub organization service. */
	@Autowired
	private SubOrganizationService subOrganizationService;

	/** The servlet context. */
	private ServletContext servletContext;

	/** The device service. */
	@Autowired
	private DeviceService deviceService;

	/** The grid service. */
	@Autowired
	private GridService gridService;

	/** The execution validator. */
	@Autowired
	@Qualifier("executionValidator")
	ExecutionValidator executionValidator;

	/** The waittime config service. */
	@Autowired
	private WaittimeConfigService waittimeConfigService;

	/** The execution bean builder. */
	@Autowired
	@Qualifier("executionBeanBuilder")
	private ExecutionBeanBuilder executionBeanBuilder;

	/** The functional execution service. */
	@Autowired
	@Qualifier("functionalExecutionService")
	private ExecutionService functionalExecutionService;

	/** The execution details bo. */
	@Autowired
	private ExecutionDetailsBO executionDetailsBO;

	@Autowired
	private AlmSettingBO almSettingBO;

	@Autowired
	private TestCaseBO testCaseBO;

	/**
	 * Start re run.
	 *
	 * @param httprequest
	 *            the httprequest
	 * @param response
	 *            the response
	 * @param modelMap
	 *            the model map
	 * @return the model and view
	 */

	@RequestMapping(value = "/reRunBenchBatch")
	public ModelAndView reRunBenchBatch(final HttpServletRequest httprequest, final HttpServletResponse response,
		final RedirectAttributes modelMap) {
		final BrowserOSMatrixUtility matrixPopulator = new BrowserOSMatrixUtility();
		ExecutionBean executionBean = new ExecutionBean();
		try {

			final String parentBatchName = httprequest.getParameter("parentReferencebatcName");
			final String batchName = httprequest.getParameter("benchBatchName");

			final String userName = (String) httprequest.getSession().getAttribute("authenticated_user");
			executionBean.setUserName(userName);
			servletContext = httprequest.getServletContext();

			final String uploadPath = servletContext.getInitParameter("uploadPath");
			executionBean.setUploadPath(uploadPath);

			final Batch bat = batchExecutionBO.getBatchDetailsByName(parentBatchName);
			executionBean.setHost(bat.getGridUrl());

			final String SOURCE_FOLDER = uploadPath + File.separator + userName + File.separator + bat.getBatchName();
			final File sourceFolder = new File(SOURCE_FOLDER);

			if (sourceFolder.isDirectory()) {
				executionBean.setBatchName(batchName);
				executionBean = reOb.reExecute(batchExecutionBO, bat, executionBean, bat.getBatchId());
				executionBean.setHtmlChunk(matrixPopulator.populateBrowserOSCombinationMatrix(httprequest));

				final List<OSBrowserBean> oSBrowserBeanList = matrixPopulator
					.populateBrowserOSCombinationMatrixModified(httprequest);
				executionBean.setoSBrowserBeanList(oSBrowserBeanList);

				if (executionBean.getHost().contains("perfecto")) {
					executionBean.setGridType(":" + "Perfecto");
				} else {
					executionBean.setGridType(":" + "Selenium");
				}
				final List<DeviceConfigForm> perfectoDevices = new ArrayList<DeviceConfigForm>();

				if (executionBean.getGridType().equals(":Perfecto")) {
					final List<Devices> devicesList = deviceService.getAllDevices(userName);
					for (final Devices devices : devicesList) {
						if (devices.getGridType().equalsIgnoreCase("Perfecto")) {
							perfectoDevices.add(new DeviceConfigForm(devices.getDeviceName(), devices.getUdid(), devices
								.getGridType(), devices.getDeviceOs()));
						}
					}
				}

				executionBean.setPerfectoDeviceList(perfectoDevices);
				logger.info(httprequest.getRemoteAddr() + " : Rerun Execution process started. User Name - "
					+ (String) httprequest.getSession().getAttribute("authenticated_user"));
				startBenchMarkExecution(bat, executionBean, httprequest);
			}

			final ModelAndView modelAndView = new ModelAndView(new RedirectView("results"));
			modelMap.addFlashAttribute("isFromExecution", "Y");
			return modelAndView;
		} catch (final Exception e) {
			ReRunController.logger.error(e.getMessage());
			final ModelAndView modelAndView = new ModelAndView(new RedirectView("results"));
			modelMap.addFlashAttribute("isFromExecution", "Y");
			modelMap.addFlashAttribute("error", "Y");
			return modelAndView;
		}
	}


	/**
	 * Start re run.
	 *
	 * @param executionBean
	 *            the execution bean
	 * @param httprequest
	 *            the httprequest
	 * @param response
	 *            the response
	 * @param modelMap
	 *            the model map
	 * @return the model and view
	 */
	@RequestMapping(value = "/reRunBatch")
	public ModelAndView startReRun(@ModelAttribute("executionBean") ExecutionBean executionBean,
		final HttpServletRequest httprequest, final HttpServletResponse response, final RedirectAttributes modelMap) {
		final ModelAndView modelAndView = new ModelAndView(new RedirectView("results"));
		final BrowserOSMatrixUtility matrixPopulator = new BrowserOSMatrixUtility();
		executionBean = new ExecutionBean();
		try {
			final String userName = (String) httprequest.getSession().getAttribute("authenticated_user");
			executionBean.setUserName(userName);
			servletContext = httprequest.getServletContext();

			final String uploadPath = servletContext.getInitParameter("uploadPath");
			executionBean.setUploadPath(uploadPath);

			final String s = httprequest.getParameter("batchId");
			final Integer batchId = Integer.parseInt(s);
			final Batch bat = batchExecutionBO.getBatchTestScriptDetail(batchId);
			final List<TestCaseDetails> testCaseList = testCaseBO.getTestCaseList(batchId);


			if (bat.getAlmTestSetId() != 0) {
				executionBean.setShowAlm(true);
				executionBean.setIsAlmSynced("Y");
				executionBean.setAlmTestSetId(String.valueOf(bat.getAlmTestSetId()));
				if (testCaseList.get(0).getTestCaseFolder() != null) {
					executionBean.setTestCaseFolderName(testCaseList.get(0).getTestCaseFolder());
				}
			} else {
				final AlmSetting almSetting = almSettingBO.isUserAdminALMEnabled(userName);
				if (almSetting.getAlmSettingId() != 0) {
					executionBean.setShowAlm(true);
				} else {
					executionBean.setShowAlm(false);
				}
			}
			executionBean.setHost(bat.getGridUrl());
			final String SOURCE_FOLDER = uploadPath + File.separator + userName + File.separator + bat.getBatchName();
			final File sourceFolder = new File(SOURCE_FOLDER);

			if (bat.getBatchType().equals(ExecutorTypeEnum.TEST_SCRIPT_TYPE_BENCHMRK.getValue())) {
				final ExcelUtilHomeFormBean excelUtilHomeFormBean = new ExcelUtilHomeFormBean();
				final File[] matchingFiles = sourceFolder.listFiles(new FilenameFilter() {
					@Override
					public boolean accept(final File dir, final String name) {
						return name.endsWith(".xls");
					}
				});

				String excelName = "";
				final String destinationBatch = batchExecutionBO.getBatchNameForBenchReRun(bat.getBatchName());
				final File dir = new File(uploadPath + File.separator + userName + File.separator + destinationBatch);
				if (!dir.exists()) {
					dir.mkdirs();
				} else {
					final List<File> fileList = new ArrayList<File>(Arrays.asList(dir.listFiles()));
					for (final File file : fileList) {
						file.delete();
					}
					dir.delete();
					dir.mkdirs();
				}

				String fileNameCons = "";
				final List<File> excelFileList = Arrays.asList(matchingFiles);
				for (final File fileObject : excelFileList) {
					FileUtils.copyFileToDirectory(new File(sourceFolder + File.separator + fileObject.getName()), dir);
					fileNameCons = fileNameCons + fileObject.getName() + ",";
					excelName = fileObject.getName();
				}
				excelUtilHomeFormBean.setBenchBatchName(destinationBatch);
				final ExcelSheetObj excelSheetObj = new ExcelSheetObj();
				final ExcelReaderUtil excelReaderUtil = new ExcelReaderUtil();
				final List<String> excelTabNamesList = excelReaderUtil.getExcelTabNames(uploadPath + File.separator + userName
					+ File.separator + destinationBatch + File.separator + excelName);
				excelSheetObj.setTabNameList(excelTabNamesList);
				excelSheetObj.setExcelSheetPath(uploadPath + File.separator + userName + File.separator + destinationBatch
					+ File.separator + excelName);
				excelSheetObj.setExcelSheetName(excelName);
				excelSheetObj.setNoOfTabs(excelTabNamesList.size());
				excelSheetObj.setExcelTabObjList(excelReaderUtil.getExcelTabList(uploadPath + File.separator + userName
					+ File.separator + destinationBatch + File.separator + excelName));
				excelUtilHomeFormBean.setIsMacroInd("N");
				excelUtilHomeFormBean.setExcelSheetObj(excelSheetObj);
				excelUtilHomeFormBean.setShowExcelDetails("Y");

				excelUtilHomeFormBean.setIsInBenchmarkFlow("Y");
				excelUtilHomeFormBean.setBenchBatchName(destinationBatch);
				excelUtilHomeFormBean.setParentReferencebatcName(bat.getBatchName());

				final List<BenchmarkExecutionBean> benchMarkExeList = benchMarkExeList(batchExecutionBO
					.getExecutionListForBench(batchId));
				excelUtilHomeFormBean.setBenchmarkExecutionBeanList(benchMarkExeList);
				return new ModelAndView("excelUtilHomeBench", "excelUtilHomeFormBean", excelUtilHomeFormBean);
			}

			if (sourceFolder.isDirectory()) {
				executionBean = reOb.createBatch(sourceFolder, executionBean, batchExecutionBO, bat, uploadPath);
				executionBean = reOb.reExecute(batchExecutionBO, bat, executionBean, batchId);
				executionBean.setHtmlChunk(matrixPopulator.populateBrowserOSCombinationMatrix(httprequest));

				final List<OSBrowserBean> oSBrowserBeanList = matrixPopulator
					.populateBrowserOSCombinationMatrixModified(httprequest);
				executionBean.setoSBrowserBeanList(oSBrowserBeanList);

				if (executionBean.getHost().contains("perfecto")) {
					executionBean.setGridType(":" + "Perfecto");
				} else {
					executionBean.setGridType(":" + "Selenium");
				}
				final List<DeviceConfigForm> perfectoDevices = new ArrayList<DeviceConfigForm>();

				if (executionBean.getGridType().equals(":Perfecto")) {
					final List<Devices> devicesList = deviceService.getAllDevices(userName);
					for (final Devices devices : devicesList) {
						if (devices.getGridType().equalsIgnoreCase("Perfecto")) {
							perfectoDevices.add(new DeviceConfigForm(devices.getDeviceName(), devices.getUdid(), devices
								.getGridType(), devices.getDeviceOs()));
						}
					}
				}

				executionBean.setPerfectoDeviceList(perfectoDevices);
				logger.info(httprequest.getRemoteAddr() + " : Rerun Execution process started. User Name - "
					+ (String) httprequest.getSession().getAttribute("authenticated_user"));
				if (executionBean.getExecutorTypeEnum().equals(ExecutorTypeEnum.TEST_SCRIPT_TYPE_FUNCTIONAL)) {
					return new ModelAndView("reRunFExecution", "executionBean", executionBean);
				} else if (executionBean.getExecutorTypeEnum().equals(ExecutorTypeEnum.TEST_SCRIPT_TYPE_FUNCTIONAL_UI)) {
					return new ModelAndView("reRunFUIExecution", "executionBean", executionBean);
				} else {
					return new ModelAndView("reRunUIExecution", "executionBean", executionBean);
				}
			} else {
				modelMap.addFlashAttribute("error", "Y");
				return modelAndView;
			}
		} catch (final Exception e) {
			ReRunController.logger.error(e.getMessage());
			modelMap.addFlashAttribute("error", "Y");
			return modelAndView;
		}
	}

	/**
	 * Start bench mark execution.
	 *
	 * @param batch
	 *            the batch
	 * @param executionBean
	 *            the execution bean
	 * @param httprequest
	 *            the httprequest
	 */
	private void startBenchMarkExecution(final Batch batch, ExecutionBean executionBean, final HttpServletRequest httprequest) {
		try {
			executionBean.setExecutorTypeEnum(ExecutorTypeEnum.TEST_SCRIPT_TYPE_BENCHMRK);
			final String userName = (String) httprequest.getSession().getAttribute("authenticated_user");

			executionBean.setReferenceExecutionRequired(true);
			executionBean.setAutoExecuteFailedTestcases(false);
			executionBean.setRootBatchName(batch.getBatchName());

			final WaittimeConfigForm waittimeConfigForm = waittimeConfigService.getWaittimeConfigForUser(userName);
			executionBean.setWaittimeConfigForm(waittimeConfigForm);

			String selectedBrowser = "";
			final List<String> testCaseList = new ArrayList<String>();
			String referenceBrowserVersion = "";

			final List<Execution> executionList = batchExecutionBO.getExecutionListForBench(batch.getBatchId());
			for (final Execution execution : executionList) {
				if (!execution.isRefExeInd()) {
					final String os = execution.getOs();
					final String browser = execution.getBrowser();
					final String browserName = browser.split("-")[0];
					final String browserVersion = browser.split("-")[1];
					final String udid = execution.getUdid();
					selectedBrowser = selectedBrowser + os + "," + browserName + "," + browserVersion + "," + udid + ","
						+ execution.getExecutionId() + ":";
				} else {
					final String browser = execution.getBrowser();
					final String browserName = browser.split("-")[0];
					final String browserVersion = browser.split("-")[1];
					referenceBrowserVersion = referenceBrowserVersion + execution.getTestScriptName() + "---RBVC---" + browserName
						+ "_" + browserVersion + ",";
				}
				final String testCaseName = execution.getExcelSheetName() + "---ENS---" + execution.getTestScriptName();
				if (!testCaseList.contains(testCaseName)) {
					testCaseList.add(testCaseName);
				}
			}
			executionBean.setTestCaseList(testCaseList);
			executionBean.setSelectedBroswer(selectedBrowser);
			executionBean.setReferenceExecutionRequired(false);
			executionBean.setMasterReferenceBrowserVersionCombo("0");
			executionBean.setReferenceBrowserVersionCombo(referenceBrowserVersion);
			executionBean.setHasBenchMarkReference(true);
			if (batch.getRootBatchName().length() > 0) {
				executionBean.setBenchMarkReferenceName(batch.getRootBatchName());
			} else {
				executionBean.setBenchMarkReferenceName(batch.getBatchName());
			}
			executionBean = this.executionBeanBuilder.buildExecutionBean(executionBean, httprequest.getSession());

			this.functionalExecutionService.executeBatchTest(executionBean);
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		}
	}

	/**
	 * Compare bench batch.
	 *
	 * @param httprequest
	 *            the httprequest
	 * @param response
	 *            the response
	 * @return the model and view
	 */
	@RequestMapping(value = "compareBenchBatch", method = RequestMethod.GET)
	public ModelAndView compareBenchBatch(final HttpServletRequest httprequest, final HttpServletResponse response) {
		final String batchName = httprequest.getParameter("batchName");
		final Batch batch = batchExecutionBO.getBatchDetailsByName(batchName);
		final BenchMarkBatchBean benchMarkBatchBean;
		if (batch.getBatchType().equals(KeyConstants.TEST_SCRIPT_TYPE_BENCHMRK)) {
			benchMarkBatchBean = batchExecutionBO.getBenchMarkExecutionComparisonDetails(batch.getBatchId());
		} else {
			benchMarkBatchBean = batchExecutionBO.getFUIExecutionComparisonDetails(batch.getBatchId());
		}
		return new ModelAndView("compareBenchmarkExe", "benchMarkBatchBean", benchMarkBatchBean);
	}

	/**
	 * Show ui comaprison.
	 *
	 * @param httprequest
	 *            the httprequest
	 * @param response
	 *            the response
	 * @return the model and view
	 */
	@RequestMapping(value = "showUIComaprison", method = RequestMethod.GET)
	public ModelAndView showUIComaprison(final HttpServletRequest httprequest, final HttpServletResponse response) {
		final String executionDetailIdStr = httprequest.getParameter("executionDetailId");
		int executionDetailId = 0;
		if (executionDetailIdStr != null || executionDetailIdStr != "") {
			executionDetailId = Integer.parseInt(executionDetailIdStr);
		}
		final BenchMarkStepUIComaprisonBean benchMarkStepUIComaprisonBean = batchExecutionBO
			.getBenchMarkStepUIComaprisonBean(executionDetailId);
		return new ModelAndView("uiCompareBenchmarkExe", "benchMarkStepUIComaprisonBean", benchMarkStepUIComaprisonBean);
	}

	@RequestMapping(value = "/refreshGridView/{host}/{hubUrl}", method = RequestMethod.GET)
	public @ResponseBody List<GridBrowserVO> refreshGridView(@PathVariable(value = "host") final String host,
		@PathVariable(value = "hubUrl") final String hubUrl, final HttpServletRequest httprequest,
		final HttpServletResponse response) {
		final List<GridBrowserVO> gridBrowserVOList = batchExecutionBO.getRefreshGridBrowsers(host, hubUrl);
		return gridBrowserVOList;
	}

	/**
	 * Bench mark exe list.
	 *
	 * @param executionList
	 *            the execution list
	 * @return the list
	 */
	private List<BenchmarkExecutionBean> benchMarkExeList(final List<Execution> executionList) {
		final List<BenchmarkExecutionBean> benchmarkExecutionBeans = new ArrayList<BenchmarkExecutionBean>();
		for (final Execution execution : executionList) {
			if (!execution.isRefExeInd()) {
				final BenchmarkExecutionBean benchmarkExecutionBean = new BenchmarkExecutionBean();
				benchmarkExecutionBean.setBrowser(execution.getBrowser());
				benchmarkExecutionBean.setOs(execution.getOs());
				benchmarkExecutionBeans.add(benchmarkExecutionBean);
			}
		}
		return benchmarkExecutionBeans;
	}

	/**
	 * Start re run.
	 *
	 * @param httprequest
	 *            the httprequest
	 * @param response
	 *            the response
	 * @return the model and view
	 */
	@RequestMapping(value = "/cancelExecution")
	public ModelAndView startReRun(final HttpServletRequest httprequest, final HttpServletResponse response) {
		try {

			final String batchNameForCancelling = httprequest.getParameter("batchNameForCancelling");

			final String uploadPath = servletContext.getInitParameter("uploadPath");
			final String userName = (String) httprequest.getSession().getAttribute("authenticated_user");
			final String batchPath = uploadPath + File.separator + userName + File.separator + batchNameForCancelling;

			final File batchFolder = new File(batchPath);
			if (batchFolder.exists()) {
				final List<File> fileList = new ArrayList<File>(Arrays.asList(batchFolder.listFiles()));
				for (final File fileObj : fileList) {
					fileObj.delete();
				}
				batchFolder.delete();
			}
		} catch (final Exception e) {
			logger.error(e.getMessage());
		}
		return new ModelAndView(new RedirectView("results"));
	}
}
