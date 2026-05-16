/**
 *
 */
package com.capgemini.ip.mavuno.utilities;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.context.ApplicationContext;
import org.springframework.core.io.Resource;
import org.springframework.web.context.support.WebApplicationContextUtils;

import com.capgemini.ip.mavuno.service.bean.executor.BrowserBean;
import com.capgemini.ip.mavuno.service.bean.executor.OSBrowserBean;
import com.capgemini.ip.mavuno.service.bean.executor.SelectedBrowserOS;
import com.google.common.base.Charsets;
import com.google.common.io.Files;
import com.x5.template.Chunk;
import com.x5.template.Theme;

/**
 * The Class BrowserOSMatrixUtility.
 *
 * @author nwahane
 */
public class BrowserOSMatrixUtility {

	/** The logger. */
	private final Logger logger = Logger.getLogger(BrowserOSMatrixUtility.class);

	/**
	 * The method used to populate the Browser and OS matirx on page load.
	 *
	 * @param request
	 *            the request
	 * @return the string
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 * @throws JSONException
	 *             the JSON exception
	 */
	@SuppressWarnings("unchecked")
	public String populateBrowserOSCombinationMatrix(final HttpServletRequest request) throws IOException, JSONException {
		ApplicationContext applicationContext = null;

		applicationContext = WebApplicationContextUtils.getWebApplicationContext(request.getSession().getServletContext());

		final Resource chtmlTemplate = applicationContext.getResource("classpath:com/capgemini/ip/mavuno/templates");

		final Resource jsonTemplate = applicationContext.getResource("classpath:com/capgemini/ip/mavuno/json/Browser_OS_Table.js");


		// construct the complete absolute path of the file
		String chtmlFilePath = null;
		try {
			chtmlFilePath = chtmlTemplate.getFile().getAbsolutePath();

		} catch (final IOException e1) {
			logger.error(e1);
		}

		final String themeLayers = "";
		final Theme theme = new Theme(chtmlFilePath, themeLayers);
		final Chunk html = theme.makeChunk("tableTemplate#browserMatrixChunk");
		try {
			final String fileReader = Files.toString(jsonTemplate.getFile(), Charsets.UTF_8);
			final JSONObject jsonObject = new JSONObject(fileReader);
			final String[] browserNames = new String[jsonObject.length()];
			int j = 0;
			int selectBoxID = 10000;
			final Iterator<String> itr = jsonObject != null ? jsonObject.sortedKeys() : null;
			if (itr != null) {
				while (itr.hasNext()) {
					final String key = itr.next();
					// redefined for new execution page look
					final StringBuilder builder = new StringBuilder();
					builder.append(getBrowserSpecificHTML(key, selectBoxID));
					final JSONArray jsonArr = jsonObject.getJSONArray(key);
					for (int i = 0; i < jsonArr.length(); i++) {
						final JSONObject obj = jsonArr.getJSONObject(i);
						if (obj.getBoolean("showCheckbox")) {
							builder.append("<td><input class='css-checkbox' data-browserVersionDropDownId =" + selectBoxID
								+ " onclick='startExecutionButtonVisibility()' type='checkbox' id='" + obj.getString("id")
								+ "'/><label for='" + obj.getString("id") + "' class='css-label'>&nbsp;</label></td>");
						} else {
							builder.append("<td></td>");
						}
					}
					browserNames[j] = builder.toString();
					j++;
					selectBoxID++;
				}
				html.set("browserlist", browserNames);
			}
		} catch (final FileNotFoundException e) {
			logger.error(e);
		}
		populateBrowserOSCombinationMatrixModified(request);
		return html.toString();
	}

	/**
	 * Populate browser os combination matrix modified.
	 *
	 * @param request
	 *            the request
	 * @return the list
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 * @throws JSONException
	 *             the JSON exception
	 */
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public List<OSBrowserBean> populateBrowserOSCombinationMatrixModified(final HttpServletRequest request) throws IOException,
		JSONException {

		ApplicationContext applicationContext = null;
		applicationContext = WebApplicationContextUtils.getWebApplicationContext(request.getSession().getServletContext());

		final Resource jsonTemplate = applicationContext.getResource("classpath:com/capgemini/ip/mavuno/json/BrowserOptionList.js");

		final List<OSBrowserBean> oSBrowserBeanList = new ArrayList<OSBrowserBean>();

		try {
			final String fileReader = Files.toString(jsonTemplate.getFile(), Charsets.UTF_8);
			final JSONObject jsonObject = new JSONObject(fileReader);

			final Iterator<String> iterator = jsonObject != null ? jsonObject.sortedKeys() : null;
			if (iterator != null) {
				while (iterator.hasNext()) {
					final String iteratorKey = iterator.next();

					final OSBrowserBean osBrowserObject = new OSBrowserBean();
					osBrowserObject.setOsName(iteratorKey);

					final List<BrowserBean> browserList = new ArrayList<BrowserBean>();

					final JSONArray jsonArray = jsonObject.getJSONArray(iteratorKey);

					for (int count = 0; count < jsonArray.length(); count++) {
						final JSONObject jsonObj = jsonArray.getJSONObject(count);

						final BrowserBean browserObj = new BrowserBean();
						browserObj.setBrowserName((String) jsonObj.get("browserName"));

						final String[] browserNames = ((String) jsonObj.get("browserVersion")).split(",");
						browserObj.setBrowserVersion(new ArrayList(Arrays.asList(browserNames)));

						if (browserObj.getBrowserName().equalsIgnoreCase("Chrome")) {
							browserObj.setBrowserImg("resources/images/chrome-icon.png");
						} else if (browserObj.getBrowserName().equalsIgnoreCase("Firefox")) {
							browserObj.setBrowserImg("resources/images/firefox-icon.png");
						} else if (browserObj.getBrowserName().equalsIgnoreCase("InternetExplorer")) {
							browserObj.setBrowserImg("resources/images/ie-icon.png");
						} else if (browserObj.getBrowserName().equalsIgnoreCase("Safari")) {
							browserObj.setBrowserImg("resources/images/Safari-icon.png");
						} else if (browserObj.getBrowserName().equalsIgnoreCase("Opera")) {
							browserObj.setBrowserImg("resources/images/Opera-icon.png");
						} else {
							browserObj.setBrowserImg("");
						}

						browserList.add(browserObj);
					}
					osBrowserObject.setBrowBeanList(browserList);

					if (osBrowserObject.getOsName().equalsIgnoreCase("Linux")) {
						osBrowserObject.setImgName("resources/images/linux.png");
					} else if (osBrowserObject.getOsName().equalsIgnoreCase("Mountain_Lion")
						|| osBrowserObject.getOsName().equalsIgnoreCase("Mavericks")
						|| osBrowserObject.getOsName().equalsIgnoreCase("Yosemite")
						|| osBrowserObject.getOsName().equalsIgnoreCase("Mac")) {
						osBrowserObject.setImgName("resources/images/mac.png");
					} else if (osBrowserObject.getOsName().equalsIgnoreCase("Windows 7")
						|| osBrowserObject.getOsName().equalsIgnoreCase("Windows 8")
						|| osBrowserObject.getOsName().equalsIgnoreCase("Windows XP")) {
						osBrowserObject.setImgName("resources/images/windows.png");
					} else if (osBrowserObject.getOsName().equalsIgnoreCase("Headless")) {
						osBrowserObject.setImgName("resources/images/headless.png");
					} else {
						osBrowserObject.setImgName("resources/images/Opera-icon.png");
					}
					oSBrowserBeanList.add(osBrowserObject);
				}
			}

		} catch (final Exception e) {
			logger.error(e);
		}
		return oSBrowserBeanList;
	}

	/**
	 * Gets the browser specific html.
	 *
	 * @param browserName
	 *            the browser name
	 * @param selectBoxID
	 *            the select box id
	 * @return the browser specific html
	 */
	private Object getBrowserSpecificHTML(final String browserName, final int selectBoxID) {
		final StringBuilder builder = new StringBuilder();
		String browserImage = "";
		String browserVersions = "";
		if (browserName.contains("Chrome")) {
			browserImage = "<img src='resources/images/chrome-icon.png' height='30px' width='30px' alt=''>";
			browserVersions = getChromeVersions();
		} else if (browserName.contains("FF")) {
			browserImage = "<img src='resources/images/firefox-icon.png' height='30px' width='30px' alt=''>";
			browserVersions = getFirefoxVersions();
		} else if (browserName.contains("IE")) {
			browserImage = "<img src='resources/images/ie-icon.png' height='30px' width='30px' alt=''>";
			browserVersions = getIEVersions();
		} else if (browserName.contains("Opera")) {
			browserImage = "<img src='resources/images/Opera-icon.png' height='30px' width='30px' alt=''>";
			browserVersions = getOperaVersions();
		} else if (browserName.contains("Safari")) {
			browserImage = "<img src='resources/images/Safari-icon.png' height='30px' width='30px' alt=''>";
			browserVersions = getSafariVersions();
		}

		builder.append("<td> " + browserImage + " </td>");
		builder.append("<td><select id='" + selectBoxID + "'>");
		builder.append(browserVersions);
		builder.append("</select></td>");

		return builder.toString();
	}

	/**
	 * Gets the chrome versions.
	 *
	 * @return the chrome versions
	 */
	private String getChromeVersions() {
		final StringBuilder builder = new StringBuilder();
		builder.append("<option>32</option>");
		builder.append("<option>33</option>");
		builder.append("<option>34</option>");
		builder.append("<option>35</option>");
		builder.append("<option>36</option>");
		builder.append("<option>37</option>");
		builder.append("<option>38</option>");

		return builder.toString();
	}

	/**
	 * Gets the firefox versions.
	 *
	 * @return the firefox versions
	 */
	private String getFirefoxVersions() {
		final StringBuilder builder = new StringBuilder();
		builder.append("<option>26</option>");
		builder.append("<option>27</option>");
		builder.append("<option>28</option>");
		builder.append("<option>29</option>");
		builder.append("<option>30</option>");
		builder.append("<option>31</option>");
		builder.append("<option>32</option>");

		return builder.toString();
	}

	/**
	 * Gets the IE versions.
	 *
	 * @return the IE versions
	 */
	private String getIEVersions() {
		final StringBuilder builder = new StringBuilder();
		builder.append("<option>8</option>");
		builder.append("<option>9</option>");
		builder.append("<option>10</option>");

		return builder.toString();
	}

	/**
	 * Gets the safari versions.
	 *
	 * @return the safari versions
	 */
	private String getSafariVersions() {
		final StringBuilder builder = new StringBuilder();
		builder.append("<option>5</option>");
		builder.append("<option>6</option>");
		builder.append("<option>7</option>");

		return builder.toString();
	}

	/**
	 * Gets the opera versions.
	 *
	 * @return the opera versions
	 */
	private String getOperaVersions() {
		final StringBuilder builder = new StringBuilder();
		builder.append("<option>11</option>");
		builder.append("<option>12</option>");

		return builder.toString();
	}

	/**
	 * The method return a list of selected browser and other details
	 *
	 * @param request
	 * @param selectedBrowserArray
	 * @param selectedTestCaseArray
	 * @param selectedBrowserOS
	 * @return {@link SelectedBrowserOS}
	 * @throws IOException
	 * @throws JSONException
	 */
	@SuppressWarnings("unchecked")
	public List<SelectedBrowserOS> buildSelectedBroswerCombinationMatrix(final HttpSession session,
		final String[] selectedBrowserArray, SelectedBrowserOS selectedBrowserOS) throws IOException, JSONException {
		ApplicationContext applicationContext = null;
		applicationContext = WebApplicationContextUtils.getWebApplicationContext(session.getServletContext());
		final Resource jsonTemplate = applicationContext.getResource("classpath:com/capgemini/ip/mavuno/json/Browser_OS_Table.js");
		final List<SelectedBrowserOS> browserOSList = new ArrayList<SelectedBrowserOS>();
		try {
			final String fileReader = Files.toString(jsonTemplate.getFile(), Charsets.UTF_8);
			final JSONObject jsonObject = new JSONObject(fileReader);

			final Iterator<String> itr = jsonObject != null ? jsonObject.keys() : null;
			if (itr != null) {
				while (itr.hasNext()) {
					final String key = itr.next();
					final JSONArray jsonArr = jsonObject.getJSONArray(key);
					for (int i = 0; i < jsonArr.length(); i++) {
						selectedBrowserOS = new SelectedBrowserOS();
						final JSONObject obj = jsonArr.getJSONObject(i);
						final List<String> selectedBroweserList = Arrays.asList(selectedBrowserArray);
						selectedBroweserList.contains(obj.get("id").toString());
						if (selectedBroweserList.contains(obj.get("id").toString())) {
							selectedBrowserOS.setOperatingSystem(obj.get("os").toString());

							if (key.contains("-")) {
								final String[] tempString = key.split("-");
								selectedBrowserOS.setBroswerVersion(tempString[1]);
								selectedBrowserOS.setSelectedBroswer(tempString[0]);
							} else {
								selectedBrowserOS.setBroswerVersion(key);
								selectedBrowserOS.setSelectedBroswer(key);
							}
							browserOSList.add(selectedBrowserOS);
						}
					}
				}
			}
		} catch (final FileNotFoundException e) {
			logger.error(e);
		}

		return browserOSList;
	}

}
