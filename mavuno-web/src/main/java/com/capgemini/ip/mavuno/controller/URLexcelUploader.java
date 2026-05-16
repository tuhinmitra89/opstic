package com.capgemini.ip.mavuno.controller;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.context.ServletContextAware;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;
import org.springframework.web.servlet.ModelAndView;

import com.capgemini.ip.mavuno.service.bean.executor.ExecutionBean;
import com.capgemini.ip.mavuno.service.bean.executor.OSBrowserBean;
import com.capgemini.ip.mavuno.service.bean.executor.UITestCaseSuit;
import com.capgemini.ip.mavuno.service.bean.executor.UITestCaseSuitHolder;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.service.execution.BatchExecutionBO;
import com.capgemini.ip.mavuno.utilities.BrowserOSMatrixUtility;
import com.capgemini.ip.mavuno.utilities.UIExcelUrlsReader;

/**
 * The Class URLexcelUploader.
 */
@Controller
public class URLexcelUploader implements ServletContextAware {

	/** The logger. */
	private final Logger logger = Logger.getLogger(URLexcelUploader.class);

	/** The execution bean. */
	@Autowired
	ExecutionBean executionBean;

	/** The batch execution bo. */
	@Autowired
	BatchExecutionBO batchExecutionBO;

	/** The servlet context. */
	private ServletContext servletContext;

	/**
	 * Upload excel.
	 *
	 * @param request
	 *            the request
	 * @param httprequest
	 *            the httprequest
	 * @param response
	 *            the response
	 * @return the model and view
	 */
	@RequestMapping(value = "/uploadUrlExcel", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ModelAndView uploadExcel(final MultipartHttpServletRequest request, final HttpServletRequest httprequest,
		final HttpServletResponse response) {

		final String userName = (String) httprequest.getSession().getAttribute("authenticated_user");

		// final String excelUploadPath = servletContext.getRealPath("/") +
		// servletContext.getInitParameter("uploadPath");
		final String excelUploadPath = servletContext.getInitParameter("uploadPath");
		final UIExcelUrlsReader uiUrlReader = new UIExcelUrlsReader();
		final BrowserOSMatrixUtility matrixPopulator = new BrowserOSMatrixUtility();
		final Iterator<String> itr = request.getFileNames();
		final MultipartFile mpf = request.getFile(itr.next());
		if (!mpf.isEmpty()) {
			try {
				executionBean.setBatchName(batchExecutionBO.getBatchName(userName, KeyConstants.TEST_SCRIPT_TYPE_UI));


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

				// executionBean.setuITestCaseSuitList(uiUrlReader.readUrls(userName,
				// excelUploadPath, executionBean));

				final List<UITestCaseSuitHolder> uiTestCaseSuitHolderList = uiUrlReader.readUrlsTestCaseSuitList(userName,
					excelUploadPath, executionBean);
				executionBean.setUiTestCaseSuitHolderList(uiTestCaseSuitHolderList);
				executionBean.setCreateUITestCaseSuitMap(createUITestCaseSuitMap(uiTestCaseSuitHolderList));
				executionBean.setHtmlChunk(matrixPopulator.populateBrowserOSCombinationMatrix(httprequest));

				final List<OSBrowserBean> oSBrowserBeanList = matrixPopulator
					.populateBrowserOSCombinationMatrixModified(httprequest);
				executionBean.setoSBrowserBeanList(oSBrowserBeanList);

			} catch (final Exception e) {
				logger.error(e.getMessage());
			}
		}

		return new ModelAndView("uploadedURLResponse", "executionBean", executionBean);
	}

	private Map<Integer, UITestCaseSuit> createUITestCaseSuitMap(final List<UITestCaseSuitHolder> uitestCaseHolderList) {
		final Map<Integer, UITestCaseSuit> uiTestCaseSuitMap = new HashMap<Integer, UITestCaseSuit>();
		for (final UITestCaseSuitHolder uiTestCaseHolderObj : uitestCaseHolderList) {
			for (final UITestCaseSuit uiTestCaseSuitObj : uiTestCaseHolderObj.getUiTestCaseSuitList()) {
				uiTestCaseSuitMap.put(uiTestCaseSuitObj.getId(), uiTestCaseSuitObj);
			}
		}
		return uiTestCaseSuitMap;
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

	// @Override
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
