package com.capgemini.ip.mavuno.service.executor;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpSession;

import org.apache.commons.lang3.StringUtils;
import org.apache.log4j.Logger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.web.context.support.WebApplicationContextUtils;

import com.capgemini.ip.mavuno.alm.ALMIntegrationService;
import com.capgemini.ip.mavuno.service.bean.executor.ExecutionBean;
import com.capgemini.ip.mavuno.service.bean.executor.SelectedBrowserOS;
import com.capgemini.ip.mavuno.service.bean.executor.UITestCaseSuit;
import com.capgemini.ip.mavuno.service.bean.executor.UITestCaseSuitHolder;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.service.execution.AlmSettingBO;
import com.capgemini.ip.mavuno.utilities.UIExcelUrlsReader;
import com.google.common.base.Charsets;
import com.google.common.io.Files;


/**
 * The Class ExecutionBeanBuilder.
 */
@Service("executionBeanBuilder")
public class ExecutionBeanBuilder {

	/** The logger. */
	private static final Logger logger = Logger.getLogger(ExecutionBeanBuilder.class);

	/** The ui Excel Urls Reader */

	@Autowired
	private UIExcelUrlsReader uiExcelReader;

	@Autowired
	ALMIntegrationService almIntegrationService;

	@Autowired
	AlmSettingBO almSettingBO;

	/**
	 * Build the Partially filled Bean with complete data for execution.
	 *
	 * @param executionBean
	 *            the execution bean
	 * @param session
	 *            the session
	 * @return the execution bean
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 * @throws JSONException
	 *             the JSON exception
	 */
	public ExecutionBean buildExecutionBean(final ExecutionBean executionBean, final HttpSession session) throws IOException,
		JSONException {

		final String userName = (String) session.getAttribute("authenticated_user");
		final String uploadPath = session.getServletContext().getInitParameter("uploadPath");
		if (StringUtils.isNotEmpty(executionBean.getTestCaseNames())) {
			final String[] selectedTestCaseArray = executionBean.getTestCaseNames().split(",");
			executionBean.setTestCaseList(Arrays.asList(selectedTestCaseArray));
		}
		if (StringUtils.isNotEmpty(executionBean.getReferenceBrowserVersionCombo())) {
			final String[] selectedRefComboArray = executionBean.getReferenceBrowserVersionCombo().split(",");
			executionBean.setReferenceBrowserVersionComboList(Arrays.asList(selectedRefComboArray));
		}
		executionBean.setUserName(userName);
		executionBean.setUploadPath(uploadPath);

		final List<SelectedBrowserOS> modifiedListOfBr = getModifiedSelectedBrList(executionBean.getSelectedBroswer());
		executionBean.setExecutionMatrixForEachTest(modifiedListOfBr);
		return executionBean;
	}

	/**
	 * Gets the modified selected br list.
	 *
	 * @param selecetBrowser
	 *            the selecet browser
	 * @return the modified selected br list
	 */
	private List<SelectedBrowserOS> getModifiedSelectedBrList(final String selecetBrowser) {

		final List<SelectedBrowserOS> returnList = new ArrayList<SelectedBrowserOS>();

		final String selectedBrowserObjArray[] = selecetBrowser.split(":");
		for (final String selBrowStr : selectedBrowserObjArray) {
			final String[] obStr = selBrowStr.split(",");
			final SelectedBrowserOS newSelObj = new SelectedBrowserOS();
			newSelObj.setOperatingSystem(obStr[0]);
			newSelObj.setBroswerVersion(obStr[2]);
			try {
				newSelObj.setUdid(obStr[3]);
			} catch (final Exception e) {
				newSelObj.setUdid(null);
				logger.error("Error in Line 115 of ExecutionBean Builder");
			}

			try {
				newSelObj.setParentExecutionId(Integer.parseInt(obStr[4]));
			} catch (final Exception e) {
				newSelObj.setParentExecutionId(0);
				logger.error("Error in Line 134 of ExecutionBean Builder");
			}

			returnList.add(newSelObj);

			final String browserName = obStr[1];
			if (browserName.equalsIgnoreCase("firefox")) {
				newSelObj.setSelectedBroswer("FF");
			} else if (browserName.equalsIgnoreCase("internetexplorer")) {
				newSelObj.setSelectedBroswer("IE");
			} else {
				newSelObj.setSelectedBroswer(browserName);
			}
			logger.info("BROWSER : " + newSelObj.getSelectedBroswer());
		}
		return returnList;
	}

	/**
	 * Build the Partially filled Bean with complete data for execution.
	 *
	 * @param executionBean
	 *            the execution bean
	 * @param session
	 *            the session
	 * @return the execution bean
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 * @throws JSONException
	 *             the JSON exception
	 */
	public ExecutionBean buildUIExecutionBean(final ExecutionBean executionBean, final HttpSession session) throws IOException,
		JSONException {

		final String userName = (String) session.getAttribute("authenticated_user");
		// final String uploadPath =
		// session.getServletContext().getRealPath("/")
		// + session.getServletContext().getInitParameter("uploadPath");
		final String uploadPath = session.getServletContext().getInitParameter("uploadPath");
		// final UIExcelUrlsReader uiUrlReader = new UIExcelUrlsReader();

		// executionBean.setuITestCaseSuitList(uiExcelReader.readUrls(userName,
		// uploadPath, executionBean));

		final List<UITestCaseSuitHolder> uiTestCaseHolderList = uiExcelReader.readUrlsTestCaseSuitList(userName, uploadPath,
			executionBean);
		executionBean.setUiTestCaseSuitHolderList(uiTestCaseHolderList);
		executionBean.setCreateUITestCaseSuitMap(createUITestCaseSuitMap(uiTestCaseHolderList));

		// final String selectedBrowserArray[] =
		// executionBean.getSelectedBroswer().split(",");

		if (StringUtils.isNotEmpty(executionBean.getSelectedURLMapKeys())) {
			final String selectedUrlsKeysConso[] = executionBean.getSelectedURLMapKeys().split(",");
			final List<String> selectedUrlsKeysConsoList = Arrays.asList(selectedUrlsKeysConso);
			final List<String> selectedUrlsKeysList = new ArrayList<String>();
			for (final String str : selectedUrlsKeysConsoList) {
				selectedUrlsKeysList.add(str.split("---ENS---")[1]);
			}
			executionBean.setTestCaseList(selectedUrlsKeysList);
		}

		final String formFactor = executionBean.getFormFatcor();
		final String refBrowser = executionBean.getCombinedReferenceBrowserVer();

		final List<SelectedBrowserOS> modifiedListOfBr = getModifiedSelectedBrList(executionBean.getSelectedBroswer());
		executionBean.setExecutionMatrixForEachTest(modifiedListOfBr);

		final List<Integer> dimList = getDimentionList(formFactor);
		final List<String> refBrowserDtlsLst = getReferenceBrowserDtls(refBrowser);

		executionBean.setUserName(userName);
		executionBean.setUploadPath(uploadPath);

		executionBean.setWidth(dimList.get(0));
		executionBean.setHeight(dimList.get(1));
		if (refBrowserDtlsLst != null) {
			executionBean.setReferenceBrowser(refBrowserDtlsLst.get(0));
			executionBean.setReferenceBrowserVersion(Integer.parseInt(refBrowserDtlsLst.get(1)));
		} else {
			executionBean.setReferenceBrowser(refBrowser);
		}
		return executionBean;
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
	 * Get the Reference browser details as list(0-Browser Name, 1- Browser
	 * Version).
	 *
	 * @param refBrowser
	 *            the ref browser
	 * @return the reference browser dtls
	 */
	private List<String> getReferenceBrowserDtls(final String refBrowser) {
		List<String> refBrowserDtlsLst = null;
		if (refBrowser != null && refBrowser.contains("-")) {
			final String[] temp = refBrowser.split("-");
			refBrowserDtlsLst = Arrays.asList(temp);
		}
		return refBrowserDtlsLst;
	}

	/**
	 * Get the Dimention from String to List (1st Entity width, 2nd Entity
	 * Height).
	 *
	 * @param formFactor
	 *            the form factor
	 * @return the dimention list
	 */
	private List<Integer> getDimentionList(final String formFactor) {

		final List<Integer> dimList = new ArrayList<Integer>();
		int width = 1280, height = 960;
		if (formFactor != null && formFactor.toLowerCase().contains(KeyConstants.FORM_FACTOR_SEPERATOR)) {
			final String[] formfactVals = formFactor.split(KeyConstants.FORM_FACTOR_SEPERATOR);
			width = Integer.parseInt(formfactVals[0]);
			height = Integer.parseInt(formfactVals[1]);
		}
		dimList.add(width);
		dimList.add(height);

		return dimList;
	}

	/**
	 * Private method to build the selected browser OS combination.
	 *
	 * @param selectedBrowserArray
	 *            the selected browser array
	 * @param session
	 *            the session
	 * @return the selected browser os list
	 * @throws JSONException
	 *             the JSON exception
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 */
	@SuppressWarnings({ "unused", "unchecked", "rawtypes" })
	private List<SelectedBrowserOS> getSelectedBrowserOSList(final String selectedBrowserArray[], final HttpSession session)
		throws JSONException, IOException {
		ApplicationContext applicationContext = null;
		applicationContext = WebApplicationContextUtils.getWebApplicationContext(session.getServletContext());
		final Resource jsonTemplate = applicationContext.getResource("classpath:com/capgemini/ip/mavuno/json/Browser_OS_Table.js");
		/** Dodgy - Dead store to local variable error removed **/
		// String[] tempString = new String[2];
		final HashMap versionMatrix = getBrowserVersionMatrix(selectedBrowserArray);
		final String[] filteredReqID = filterID(selectedBrowserArray);
		String tmpBrowserVerson = "";

		final String fileReader = Files.toString(jsonTemplate.getFile(), Charsets.UTF_8);
		final JSONObject jsonObject = new JSONObject(fileReader);
		SelectedBrowserOS selectedBrowserOS;
		final List<SelectedBrowserOS> executionMatrixForEachTest = new ArrayList<SelectedBrowserOS>();


		final Iterator<String> itr = jsonObject != null ? jsonObject.keys() : null;
		if (itr != null) {

			while (itr.hasNext()) {
				final String key = itr.next();
				final JSONArray jsonArr = jsonObject.getJSONArray(key);
				// int specBrowserLocation = 0;

				for (int i = 0; i < jsonArr.length(); i++) {

					final JSONObject obj = jsonArr.getJSONObject(i);
					// List<String> selectedBroweserList =
					// Arrays.asList(selectedBrowserArray);
					final List<String> selectedBroweserList = Arrays.asList(filteredReqID);
					if (selectedBroweserList.contains(obj.get("id").toString())) {
						selectedBrowserOS = new SelectedBrowserOS();
						selectedBrowserOS.setOperatingSystem(obj.get("os").toString());
						if (key.contains("-")) {
							final String[] tempString = key.split("-");
							// selectedBrowserOS.setBroswerVersion(tempString[1]);

							// ## TO GET THE BROWSER VERSION FROM GUI #####
							tmpBrowserVerson = "" + versionMatrix.get(obj.get("id").toString());
							selectedBrowserOS.setBroswerVersion(tmpBrowserVerson);
							selectedBrowserOS.setSelectedBroswer(tempString[0]);
						} else {
							selectedBrowserOS.setBroswerVersion(null);
							selectedBrowserOS.setSelectedBroswer(key);
						}
						executionMatrixForEachTest.add(selectedBrowserOS);
					}
				}
			}

		}
		return executionMatrixForEachTest;
	}


	/**
	 * This method is used to parse the browser ids and to map corresponding
	 * browser versions with ids for execution page.
	 *
	 * @param arr
	 *            the arr
	 * @return HashMap
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public HashMap getBrowserVersionMatrix(final String[] arr) {
		final HashMap matrix = new HashMap<String, String>();
		String tmp = "";
		String[] tmpArr = null;

		for (int i = 0; i < arr.length; i++) {
			tmp = arr[i].toString();
			tmpArr = tmp.split(":");
			matrix.put(tmpArr[1], tmpArr[0]);
			tmpArr = null;
		}

		return matrix;
	}

	/**
	 * This method is used to parse the browser ids for the execution page.
	 *
	 * @param arr
	 *            the arr
	 * @return arr
	 */

	public String[] filterID(final String[] arr) {
		final String[] matrix = new String[arr.length];
		String tmp = "";
		String[] tmpArr;

		for (int i = 0; i < arr.length; i++) {
			tmp = arr[i].toString();
			tmpArr = tmp.split(":");
			matrix[i] = tmpArr[1];
			tmpArr = null;
		}

		return matrix;
	}

	/**
	 * @param uiExcelReader
	 *            the uiExcelReader to set
	 */
	public void setUiExcelReader(final UIExcelUrlsReader uiExcelReader) {
		this.uiExcelReader = uiExcelReader;
	}

}
