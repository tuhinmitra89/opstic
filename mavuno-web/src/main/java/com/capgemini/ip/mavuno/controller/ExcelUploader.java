package com.capgemini.ip.mavuno.controller;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.context.ServletContextAware;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;
import org.springframework.web.servlet.ModelAndView;

import com.capgemini.ip.mavuno.persistence.entity.Devices;
import com.capgemini.ip.mavuno.persistence.entity.SubOrganization;
import com.capgemini.ip.mavuno.persistence.service.DeviceService;
import com.capgemini.ip.mavuno.persistence.service.SubOrganizationService;
import com.capgemini.ip.mavuno.service.bean.GridMachineVO;
import com.capgemini.ip.mavuno.service.bean.executor.ExecutionBean;
import com.capgemini.ip.mavuno.service.bean.executor.OSBrowserBean;
import com.capgemini.ip.mavuno.service.bean.form.DeviceConfigForm;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.service.execution.AlmSettingBO;
import com.capgemini.ip.mavuno.service.execution.BatchExecutionBO;
import com.capgemini.ip.mavuno.utilities.BrowserOSMatrixUtility;
import com.capgemini.ip.mavuno.utilities.TestSuiteReader;

/**
 * The Class ExcelUploader.
 */
@Controller
public class ExcelUploader implements ServletContextAware {

	/** The logger. */
	private final Logger logger = Logger.getLogger(ExcelUploader.class);

	/** The execution bean. */
	@Autowired
	ExecutionBean executionBean;

	/** The batch execution bo. */
	@Autowired
	BatchExecutionBO batchExecutionBO;

	@Autowired
	DeviceService deviceService;

	@Autowired
	AlmSettingBO almSettingBO;

	/** The servlet context. */
	private ServletContext servletContext;

	@Autowired
	private SubOrganizationService subOrgService;


	/**
	 * Upload excel.
	 *
	 * @param request
	 *            the request
	 * @param httprequest
	 *            the httprequest
	 * @param response
	 *            the response
	 * @param batch_type
	 *            the batch_type
	 * @return the model and view
	 */
	@RequestMapping(value = "/uploadExcel/{batch_type}", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ModelAndView uploadExcel(final MultipartHttpServletRequest request, final HttpServletRequest httprequest,
		final HttpServletResponse response, @PathVariable(value = "batch_type") String batch_type) {

		final String gridTypeAndGridValue = batch_type.split("-gridtypeseperator-")[1];
		batch_type = batch_type.split("-gridtypeseperator-")[0];
		final String gridType = gridTypeAndGridValue.split("-gridvalueseperator-")[0];
		final String gridValue = gridTypeAndGridValue.split("-gridvalueseperator-")[1];
		final String userName = (String) httprequest.getSession().getAttribute("authenticated_user");

		try {

			final String excelUploadPath = servletContext.getInitParameter("uploadPath");
			final TestSuiteReader testSuiteReader = new TestSuiteReader();

			final BrowserOSMatrixUtility matrixPopulator = new BrowserOSMatrixUtility();
			executionBean.setHtmlChunk(matrixPopulator.populateBrowserOSCombinationMatrix(httprequest));
			final List<OSBrowserBean> oSBrowserBeanList = matrixPopulator.populateBrowserOSCombinationMatrixModified(httprequest);
			executionBean.setoSBrowserBeanList(oSBrowserBeanList);

			final Iterator<String> itr = request.getFileNames();
			final MultipartFile mpf = request.getFile(itr.next());

			if (!mpf.isEmpty()) {
				if (KeyConstants.TEST_SCRIPT_TYPE_FUNCTIONAL.equals(batch_type)) {
					executionBean.setBatchName(batchExecutionBO.getBatchName(userName, KeyConstants.TEST_SCRIPT_TYPE_FUNCTIONAL));
				} else if (KeyConstants.TEST_SCRIPT_TYPE_BENCHMRK.equals(batch_type)) {
					executionBean.setBatchName(batchExecutionBO.getBatchName(userName, KeyConstants.TEST_SCRIPT_TYPE_BENCHMRK));
				} else {
					executionBean
						.setBatchName(batchExecutionBO.getBatchName(userName, KeyConstants.TEST_SCRIPT_TYPE_FUNCTIONAL_UI));
				}

			}

			String excelSheetNames = "";
			for (final Iterator<String> iterator = request.getFileNames(); iterator.hasNext();) {
				try {
					final MultipartFile mulipartFileObj = request.getFile(iterator.next());
					final byte[] bytes = mulipartFileObj.getBytes();
					final File dir = new File(excelUploadPath + File.separator + userName + File.separator
						+ executionBean.getBatchName());
					if (!dir.exists()) {
						dir.mkdirs();
					}

					// Create the file on specified context param location
					final File uploadedFileLocation = new File(dir.getAbsolutePath() + File.separator
						+ mulipartFileObj.getOriginalFilename());
					final BufferedOutputStream stream = new BufferedOutputStream(new FileOutputStream(uploadedFileLocation));
					stream.write(bytes);
					stream.close();

					excelSheetNames = excelSheetNames + mulipartFileObj.getOriginalFilename() + ";";

				} catch (final Exception e) {
					logger.error(e.getMessage());
				}
			}
			executionBean.setExcel_File_Name(mpf.getOriginalFilename());
			executionBean.setExcelFileNameNew(excelSheetNames);

			// executionBean.setTestSuitsCaseList(testSuiteReader.readTestSuite(userName,
			// excelUploadPath, executionBean));
			executionBean.setTestCaseHolderList(testSuiteReader.readTestSuiteList(userName, excelUploadPath, executionBean));

			executionBean.setGridType(gridType);
			final List<DeviceConfigForm> perfectoDevices = new ArrayList<DeviceConfigForm>();

			final String subOrganizationName = (String) request.getSession().getAttribute("authenticated_user_subOrganization");
			final List<SubOrganization> subOrganisationList = subOrgService.getSuborganizationByBName(subOrganizationName);
			long subOrgId = 0;

			for (final SubOrganization subOrganization : subOrganisationList) {
				if (subOrganization.getName().equals(subOrganizationName)) {
					subOrgId = subOrganization.getId();
				}
			}

			if (gridType.equals("Perfecto")) {
				final List<Devices> devicesList = deviceService.getAllDevicesBySubOrganizationIdAndGridType(subOrgId, gridType);
				for (final Devices devices : devicesList) {
					if (devices.getGridType().equals(gridType)) {
						perfectoDevices.add(new DeviceConfigForm(devices.getDeviceName(), devices.getUdid(), devices.getGridType(),
							devices.getDeviceOs()));
					}
				}
			}

			executionBean.setPerfectoDeviceList(perfectoDevices);

			if (gridType.equalsIgnoreCase("Selenium")) {
				final String hubUrl = "http://" + gridValue + "/grid/console";
				final List<GridMachineVO> gridMachineVOList = batchExecutionBO.getGridMachines(hubUrl);
				executionBean.setGridMachineVOList(gridMachineVOList);
			} else {
				executionBean.setGridMachineVOList(new ArrayList<GridMachineVO>());
			}

		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		}
		return new ModelAndView("fileUploadResponse", "executionBean", executionBean);
	}

	/**
	 * Gets the execution bean.
	 *
	 * @return the executionBean
	 */
	public ExecutionBean getExecutionBean() {
		return executionBean;
	}

	/**
	 * Sets the execution bean.
	 *
	 * @param executionBean
	 *            the executionBean to set
	 */
	public void setExecutionBean(final ExecutionBean executionBean) {
		this.executionBean = executionBean;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * org.springframework.web.context.ServletContextAware#setServletContext
	 * (javax.servlet.ServletContext)
	 */
	@Override
	public void setServletContext(final ServletContext servletContext) {
		this.servletContext = servletContext;
	}

}
