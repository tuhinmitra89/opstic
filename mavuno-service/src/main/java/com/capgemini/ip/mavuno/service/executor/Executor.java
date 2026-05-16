package com.capgemini.ip.mavuno.service.executor;

import java.util.List;
import java.util.Map;

import org.json.JSONArray;

import com.capgemini.ip.mavuno.service.bean.executor.MavunoWebDriver;
import com.capgemini.ip.mavuno.service.bean.executor.SingleThreadExecutionBean;
import com.capgemini.ip.mavuno.service.bean.form.DeviceConfigForm;
import com.capgemini.ip.mavuno.service.bean.form.WaittimeConfigForm;
import com.capgemini.ip.mavuno.service.bean.node.TestStep;


/**
 * The Class Executor.
 */
public abstract class Executor implements Runnable {

	/** The ref dom list. */
	protected JSONArray refDomList;

	/** The final ref paths. */
	protected List<String> finalRefPaths;

	/** The test step map. */
	private Map<Integer, TestStep> testStepMap;

	/** The reference browser. */
	protected String referenceBrowser;

	/** The reference version. */
	protected String referenceVersion;

	/** The reference os. */
	protected String referenceOS;

	/** The step count. */
	protected String stepCount;
	// protected BatchExecutionBO batchExecutionBO;
	// protected XPathFinder xpathFinder;

	/** The reference driver. */
	private MavunoWebDriver referenceDriver;

	/** The single thread execution bean. */
	private SingleThreadExecutionBean singleThreadExecutionBean;

	/** The injection script. */
	private String injectionScript;

	/** The result template path. */
	private String resultTemplatePath;
	// KeywordExecutionService keywordExecutionService;

	/** The scroll_script. */
	private String scrollScript;

	/** The waittime config form. */
	private WaittimeConfigForm waittimeConfigForm;

	/** The is reference required. */
	private boolean isReferenceRequired;

	/** The ref device. */
	private String refDevice;

	private List<DeviceConfigForm> deviceList;

	/* PERFECTO CODE CHANGES */
	private String perfectoUserName;
	private String perfectoPassword;
	private String deviceUdid;

	private int browserSequence;

	public List<DeviceConfigForm> getDeviceList() {
		return deviceList;
	}

	public void setDeviceList(final List<DeviceConfigForm> deviceList) {
		this.deviceList = deviceList;
	}

	// This is not getter/setter method.
	/**
	 * Sets the common details.
	 *
	 * @param injectionScript
	 *            the injection script
	 * @param resultTemplatePath
	 *            the result template path
	 */
	public void setCommonDetails(final String injectionScript, final String resultTemplatePath) {

		this.injectionScript = injectionScript;
		this.resultTemplatePath = resultTemplatePath;
	}

	/**
	 * Gets the ref dom list.
	 *
	 * @return the ref dom list
	 */
	public JSONArray getRefDomList() {
		return this.refDomList;
	}

	/**
	 * Sets the ref dom list.
	 *
	 * @param refDomList
	 *            the new ref dom list
	 */
	public void setRefDomList(final JSONArray refDomList) {
		this.refDomList = refDomList;
	}

	/**
	 * Gets the final ref paths.
	 *
	 * @return the final ref paths
	 */
	public List<String> getFinalRefPaths() {
		return this.finalRefPaths;
	}

	/**
	 * Sets the final ref paths.
	 *
	 * @param finalRefPaths
	 *            the new final ref paths
	 */
	public void setFinalRefPaths(final List<String> finalRefPaths) {
		this.finalRefPaths = finalRefPaths;
	}

	/**
	 * Gets the test step map.
	 *
	 * @return the test step map
	 */
	public Map<Integer, TestStep> getTestStepMap() {
		return this.testStepMap;
	}

	/**
	 * Sets the test step map.
	 *
	 * @param testStepMap
	 *            the test step map
	 */
	public void setTestStepMap(final Map<Integer, TestStep> testStepMap) {
		this.testStepMap = testStepMap;
	}

	/**
	 * Gets the reference browser.
	 *
	 * @return the reference browser
	 */
	public String getReferenceBrowser() {
		return this.referenceBrowser;
	}

	/**
	 * Sets the reference browser.
	 *
	 * @param referenceBrowser
	 *            the new reference browser
	 */
	public void setReferenceBrowser(final String referenceBrowser) {
		this.referenceBrowser = referenceBrowser;
	}

	/**
	 * Gets the reference version.
	 *
	 * @return the reference version
	 */
	public String getReferenceVersion() {
		return this.referenceVersion;
	}

	/**
	 * Sets the reference version.
	 *
	 * @param referenceVersion
	 *            the new reference version
	 */
	public void setReferenceVersion(final String referenceVersion) {
		this.referenceVersion = referenceVersion;
	}

	/**
	 * Gets the reference os.
	 *
	 * @return the reference os
	 */
	public String getReferenceOS() {
		return this.referenceOS;
	}

	/**
	 * Sets the reference os.
	 *
	 * @param referenceOS
	 *            the new reference os
	 */
	public void setReferenceOS(final String referenceOS) {
		this.referenceOS = referenceOS;
	}

	/**
	 * Gets the reference driver.
	 *
	 * @return the reference driver
	 */
	public MavunoWebDriver getReferenceDriver() {
		return this.referenceDriver;
	}

	/**
	 * Sets the reference driver.
	 *
	 * @param referenceDriver
	 *            the new reference driver
	 */
	public void setReferenceDriver(final MavunoWebDriver referenceDriver) {
		this.referenceDriver = referenceDriver;
	}

	/*
	 * public BatchExecutionBO getBatchExecutionBO() { return
	 * this.batchExecutionBO; }
	 * 
	 * public void setBatchExecutionBO(final BatchExecutionBO batchExecutionBO)
	 * { this.batchExecutionBO = batchExecutionBO; }
	 */

	/**
	 * Gets the single thread execution bean.
	 *
	 * @return the single thread execution bean
	 */
	public SingleThreadExecutionBean getSingleThreadExecutionBean() {
		return this.singleThreadExecutionBean;
	}

	/**
	 * Sets the single thread execution bean.
	 *
	 * @param singleThreadExecutionBean
	 *            the new single thread execution bean
	 */
	public void setSingleThreadExecutionBean(final SingleThreadExecutionBean singleThreadExecutionBean) {
		this.singleThreadExecutionBean = singleThreadExecutionBean;
	}

	/**
	 * Gets the injection script.
	 *
	 * @return the injection script
	 */
	public String getInjectionScript() {
		return this.injectionScript;
	}

	/**
	 * Sets the injection script.
	 *
	 * @param injectionScript
	 *            the new injection script
	 */
	public void setInjectionScript(final String injectionScript) {
		this.injectionScript = injectionScript;
	}

	/**
	 * Gets the result template path.
	 *
	 * @return the result template path
	 */
	public String getResultTemplatePath() {
		return this.resultTemplatePath;
	}

	/**
	 * Sets the result template path.
	 *
	 * @param resultTemplatePath
	 *            the new result template path
	 */
	public void setResultTemplatePath(final String resultTemplatePath) {
		this.resultTemplatePath = resultTemplatePath;
	}

	/*
	 * public KeywordExecutionService getKeywordExecutionService() { return
	 * this.keywordExecutionService; }
	 * 
	 * public void setKeywordExecutionService(final KeywordExecutionService
	 * keywordExecutionService) { this.keywordExecutionService =
	 * keywordExecutionService; }
	 */
	/**
	 * Gets the step count.
	 *
	 * @return the step count
	 */
	public String getStepCount() {
		return this.stepCount;
	}

	/**
	 * Sets the step count.
	 *
	 * @param stepCount
	 *            the new step count
	 */
	public void setStepCount(final String stepCount) {
		this.stepCount = stepCount;
	}

	/**
	 * Gets the scroll_script.
	 *
	 * @return the scroll_script
	 */
	public String getScrollScript() {
		return this.scrollScript;
	}

	/**
	 * Sets the scroll_script.
	 *
	 * @param scroll_script
	 *            the scroll_script to set
	 */
	public void setScrollScript(final String scrollScript) {
		this.scrollScript = scrollScript;
	}

	/**
	 * Gets the waittime config form.
	 *
	 * @return the waittime config form
	 */
	public WaittimeConfigForm getWaittimeConfigForm() {
		return waittimeConfigForm;
	}

	/**
	 * Sets the waittime config form.
	 *
	 * @param waittimeConfigForm
	 *            the new waittime config form
	 */
	public void setWaittimeConfigForm(final WaittimeConfigForm waittimeConfigForm) {
		this.waittimeConfigForm = waittimeConfigForm;
	}

	/**
	 * Checks if is reference required.
	 *
	 * @return true, if is reference required
	 */
	public boolean isReferenceRequired() {
		return isReferenceRequired;
	}

	/**
	 * Sets the reference required.
	 *
	 * @param isReferenceRequired
	 *            the new reference required
	 */
	public void setReferenceRequired(final boolean isReferenceRequired) {
		this.isReferenceRequired = isReferenceRequired;
	}

	/**
	 * Gets the ref device.
	 *
	 * @return the ref device
	 */
	public String getRefDevice() {
		return refDevice;
	}

	/**
	 * Sets the ref device.
	 *
	 * @param refDevice
	 *            the new ref device
	 */
	public void setRefDevice(final String refDevice) {
		this.refDevice = refDevice;
	}

	public String getPerfectoUserName() {
		return perfectoUserName;
	}

	public void setPerfectoUserName(final String perfectoUserName) {
		this.perfectoUserName = perfectoUserName;
	}

	public String getPerfectoPassword() {
		return perfectoPassword;
	}

	public void setPerfectoPassword(final String perfectoPassword) {
		this.perfectoPassword = perfectoPassword;
	}

	public String getDeviceUdid() {
		return deviceUdid;
	}

	public void setDeviceUdid(final String deviceUdid) {
		this.deviceUdid = deviceUdid;
	}

	public int getBrowserSequence() {
		return browserSequence;
	}

	public void setBrowserSequence(final int browserSequence) {
		this.browserSequence = browserSequence;
	}

	/*
	 * public XPathFinder getXPathFinder() { return xpathFinder; }
	 * 
	 * public void setXPathFinder(XPathFinder xpathFinder) { this.xpathFinder =
	 * xpathFinder; }
	 */

}
