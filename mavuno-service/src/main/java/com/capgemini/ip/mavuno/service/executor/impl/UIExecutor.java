package com.capgemini.ip.mavuno.service.executor.impl;

import java.io.File;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;
import org.json.JSONObject;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.BrowserType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.capgemini.ip.mavuno.event.handler.BaseURLHandler;
import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.persistence.entity.Execution;
import com.capgemini.ip.mavuno.service.bean.executor.MavunoWebDriver;
import com.capgemini.ip.mavuno.service.bean.node.Element;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.service.dom.DomAnalyzer;
import com.capgemini.ip.mavuno.service.dom.DomComparator;
import com.capgemini.ip.mavuno.service.driver.DriverCreator;
import com.capgemini.ip.mavuno.service.enums.ExecutionOriginatorEnum;
import com.capgemini.ip.mavuno.service.execution.BatchExecutionBO;
import com.capgemini.ip.mavuno.service.execution.TestCaseBO;
import com.capgemini.ip.mavuno.service.executor.Executor;
import com.capgemini.ip.mavuno.service.pixelcomparison.impl.PixelComparisonHandler;
import com.capgemini.ip.mavuno.utilities.ElementBuilder;
import com.capgemini.ip.mavuno.utilities.ElementHighlighter;
import com.capgemini.ip.mavuno.utilities.TextComparator;
import com.capgemini.ip.mavuno.utilities.WebPageSnap;
import com.capgemini.ip.mavuno.utilities.XPathFinder;
import com.google.common.io.Files;
import com.x5.template.Chunk;
import com.x5.template.Theme;

/**
 * The Class UIExecutor.
 */
@Component
@Scope("prototype")
public class UIExecutor extends Executor {

	/** The logger. */
	private static final Logger logger = Logger.getLogger(UIExecutor.class);

	/** The batch execution bo. */
	@Autowired
	private BatchExecutionBO batchExecutionBO;

	/** The x path finder. */
	@Autowired
	private XPathFinder xPathFinder;

	/** The base url handler. */
	@Autowired
	@Qualifier("baseURLHandler")
	private BaseURLHandler baseURLHandler;

	/** The driver creator impl. */
	@Autowired
	private DriverCreator driverCreatorImpl;

	/** The web page snap. */
	@Autowired
	private WebPageSnap webPageSnap;

	@Autowired
	private ElementHighlighter elementHighlighter;

	@Autowired
	private TestCaseBO testCaseBO;

	/*
	 * (non-Javadoc)
	 *
	 * @see java.lang.Runnable#run()
	 */
	@Override
	public void run() {


		final String path = getSingleThreadExecutionBean().getUploadPath() + File.separator
			+ getSingleThreadExecutionBean().getUserName() + File.separator + getSingleThreadExecutionBean().getBatchName()
			+ File.separator + "UIResults" + File.separator;
		MavunoWebDriver driver = null;
		try {

			if (!checkIfExecutionKilled(this)) {
				batchExecutionBO.updateTestScriptStatus(getSingleThreadExecutionBean(), KeyConstants.EXECUTION_RUNNING);

				// Before starting execution of target browsers for
				// UI comparison of the test case, the status of all
				// the test case
				// is updated as RUNNING.
				testCaseBO.updateTestCaseStatus(getSingleThreadExecutionBean().getTestName(), getSingleThreadExecutionBean()
					.getBatchId(), KeyConstants.EXECUTION_RUNNING, KeyConstants.TEST_SCRIPT_TYPE_UI);

				driver = driverCreatorImpl.getWebDriver(getSingleThreadExecutionBean().getHost(), getSingleThreadExecutionBean()
					.getBrowser(), getSingleThreadExecutionBean().getOs(), getSingleThreadExecutionBean().getVersion(),
					getSingleThreadExecutionBean().getWidth(), getSingleThreadExecutionBean().getHeight(),
					getSingleThreadExecutionBean().getBatchId(), getSingleThreadExecutionBean().getExecutionId(), 0, "",
					getSingleThreadExecutionBean().getDeviceList());

				if (driver == null) {
					logger.error("Selenium webdriver could not be created for UI executor ");
					throw new MavunoException("Selenium webdriver could not be created.");
				}
				driver.setReferenceBrowser(referenceBrowser);
				driver.setReferenceBrowserVersion(referenceVersion);
				driver.setReferenceOS(referenceOS);

				logger.info("Getting driver for TestScript " + getSingleThreadExecutionBean().getTestName()
					+ " AND Operating System " + getSingleThreadExecutionBean().getOs() + " AND browser "
					+ getSingleThreadExecutionBean().getBrowser() + "_" + getSingleThreadExecutionBean().getVersion());

				final String waitTime = getSingleThreadExecutionBean().getWaitTime();
				int uiWaitTime = KeyConstants.WAITTIME_FOR_BASEURL_HANDLER_DEFAULT;
				if (waitTime != null && waitTime != "" && waitTime.length() > 0 && !waitTime.equals("0")) {
					uiWaitTime = Integer.parseInt(waitTime);
				}

				executeBaseUrl(getSingleThreadExecutionBean().getUrl(), driver, uiWaitTime);
				List<String> domJsonList = null;
				Map<String, Element> compareMap = null;
				Map<String, Element> refMap = null;
				Map<String, Element> compareTextMap = null;
				Map<String, Element> refTextMap = null;

				final JSONObject json = new JSONObject();
				// AS WE ALWAYS NEED COMPLETE DOM THEN SEND ISREFERENCE= false;
				domJsonList = xPathFinder.getFinalDom(driver, getInjectionScript(), true, null, null, false); // NEED
				// COMPLETE DOM FOR UI.
				json.put("comList", domJsonList);
				if (domJsonList != null) {
					compareMap = ElementBuilder.buildDOMMap(json.getJSONArray("comList"));
					compareTextMap = ElementBuilder.buildTextMap(json.getJSONArray("comList"));
				}
				refMap = ElementBuilder.buildDOMMap(refDomList);
				refTextMap = ElementBuilder.buildTextMap(refDomList);

				if (compareMap != null && refMap != null) {
					final Map<String, List<String>> accumulatedDOMIssues = new HashMap<String, List<String>>();
					final Map<String, List<String>> accumulatedTextIssues = new HashMap<String, List<String>>();
					final Map<String, List<String>> accumulatedTextSizeIssues = new HashMap<String, List<String>>();

					final DomComparator domComparator = new DomComparator();
					final DomAnalyzer domAnalyzer = new DomAnalyzer();
					final TextComparator textCom = new TextComparator();

					final Map<String, String> matchedMap = domComparator.matchDoms(refMap, compareMap, finalRefPaths);
					domAnalyzer.compareDomTree(refMap, compareMap, matchedMap, accumulatedDOMIssues);
					textCom.matchDomText(refTextMap, compareTextMap, matchedMap, accumulatedTextIssues);
					textCom.matchDomTextSize(refTextMap, compareTextMap, matchedMap, accumulatedTextSizeIssues);
					final String screenShotPath = path + stepCount + File.separator + "screenshots" + File.separator;

					final File screenShotFile = new File(screenShotPath);

					if (!screenShotFile.exists()) {
						screenShotFile.mkdirs();
					}
					if (driver instanceof JavascriptExecutor) {
						((JavascriptExecutor) driver).executeScript(getScrollScript() + "return unloadScrollBars();");
					}

					/*
					 * final AccessibilityScanner scanner = new
					 * AccessibilityScanner(driver); final Map<String, Object>
					 * audit_report = scanner.runAccessibilityAudit();
					 *
					 * if (audit_report.containsKey("error")) { final
					 * List<Result> errors = (List<Result>)
					 * audit_report.get("error");
					 * System.err.println(audit_report); }
					 */

					if (driver.getCapabilities().getBrowserName().equalsIgnoreCase(BrowserType.CHROME)) {
						webPageSnap = getWebPageSnap();
						webPageSnap.GetEntireScreenshot(driver, screenShotPath + getSingleThreadExecutionBean().getBrowser()
							+ getSingleThreadExecutionBean().getVersion() + "_" + getSingleThreadExecutionBean().getOs() + "_"
							+ getSingleThreadExecutionBean().getExecutionId() + ".png");
					} else if (driver.getCapabilities().getBrowserName().equalsIgnoreCase(BrowserType.SAFARI)) {
						webPageSnap = getWebPageSnap();
						webPageSnap.getFullScreenShot(driver, screenShotPath + getSingleThreadExecutionBean().getBrowser()
							+ getSingleThreadExecutionBean().getVersion() + "_" + getSingleThreadExecutionBean().getOs() + "_"
							+ getSingleThreadExecutionBean().getExecutionId() + ".png");
					} else {
						final byte[] srcBytes = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
						Files.write(srcBytes, new File(screenShotPath + getSingleThreadExecutionBean().getBrowser()
							+ getSingleThreadExecutionBean().getVersion() + "_" + getSingleThreadExecutionBean().getOs() + "_"
							+ getSingleThreadExecutionBean().getExecutionId() + ".png"));
					}
					try {
						driver.quit();
					} catch (final Exception e) {
						logger.error("Exception occured. The exception is " + e.getMessage());
					}
					final String imagePath = screenShotPath + getSingleThreadExecutionBean().getBrowser()
						+ getSingleThreadExecutionBean().getVersion() + "_" + getSingleThreadExecutionBean().getOs() + "_"
						+ getSingleThreadExecutionBean().getExecutionId() + ".png";

					// Pixel Comparison Changes.
					// Pixel Comparison Start :::

					final String fileName = getSingleThreadExecutionBean().getBrowser()
						+ getSingleThreadExecutionBean().getVersion() + "_" + getSingleThreadExecutionBean().getOs() + "_"
						+ getSingleThreadExecutionBean().getExecutionId();

					final PixelComparisonHandler pixelCompHand = new PixelComparisonHandler();
					pixelCompHand.getTransitionDifferenceInXFormat(screenShotPath, imagePath, fileName);
					// pixelCompHand.getDifferenceInBlack(screenShotPath,
					// imagePath, fileName);
					pixelCompHand.getTransitionDifferenceAndWrite(screenShotPath, imagePath, fileName);

					final String themeLayersPixel2 = "";

					final Theme themePixel2 = new Theme(getResultTemplatePath(), themeLayersPixel2);
					final Chunk htmlChunkPixel2 = themePixel2.makeChunk("uiPixelTransition#uiPixelTransitionChunk");
					htmlChunkPixel2.set("formFactor", getSingleThreadExecutionBean().getFormFactor());
					htmlChunkPixel2.set("referenceOs", referenceOS);
					htmlChunkPixel2.set("targetOs", getSingleThreadExecutionBean().getOs());
					htmlChunkPixel2.set("referenceBrowser", referenceBrowser + " - " + referenceVersion);
					htmlChunkPixel2.set("targetBrowser", getSingleThreadExecutionBean().getBrowser() + " - "
						+ getSingleThreadExecutionBean().getVersion());
					htmlChunkPixel2.set("pixelImg", "../screenshots/TScreenshots/TFormatScreenshot_"
						+ getSingleThreadExecutionBean().getBrowser() + getSingleThreadExecutionBean().getVersion() + "_"
						+ getSingleThreadExecutionBean().getOs() + "_" + getSingleThreadExecutionBean().getExecutionId() + "_1"
						+ ".png");

					final File htmlFilePixel2 = new File(getSingleThreadExecutionBean().getUploadPath() + File.separator
						+ getSingleThreadExecutionBean().getUserName() + File.separator
						+ getSingleThreadExecutionBean().getBatchName() + File.separator + "UIResults" + File.separator + stepCount
						+ File.separator + "htmls" + File.separator + getSingleThreadExecutionBean().getBrowser()
						+ getSingleThreadExecutionBean().getVersion() + "_" + getSingleThreadExecutionBean().getOs() + "_"
						+ getSingleThreadExecutionBean().getExecutionId() + "_TScreenshots.html");
					final File parentDirPixel2 = htmlFilePixel2.getParentFile();
					if (!parentDirPixel2.exists()) {
						parentDirPixel2.mkdirs();
					}
					parentDirLoc(htmlFilePixel2);
					final FileOutputStream fsPixel2 = new FileOutputStream(htmlFilePixel2);
					fsPixel2.write(htmlChunkPixel2.toString().getBytes());
					fsPixel2.close();

					// Pixel Comparison End :::


					for (final String entry : accumulatedDOMIssues.keySet()) {
						final List<String> issueList = accumulatedDOMIssues.get(entry);
						final Element ele = compareMap.get(entry);
						elementHighlighter.markXpath(ele, imagePath, issueList);

					}

					for (final String entry : accumulatedTextIssues.keySet()) {
						final List<String> issueList = accumulatedTextIssues.get(entry);
						final Element ele = compareTextMap.get(entry);
						elementHighlighter.markXpath(ele, imagePath, issueList);

					}

					for (final String entry : accumulatedTextSizeIssues.keySet()) {
						final List<String> issueList = accumulatedTextIssues.get(entry);
						final Element ele = compareTextMap.get(entry);
						elementHighlighter.markXpath(ele, imagePath, issueList);

					}

					final String themeLayers = "";

					final String comparableImg = "../screenshots/" + getSingleThreadExecutionBean().getBrowser()
						+ getSingleThreadExecutionBean().getVersion() + "_" + getSingleThreadExecutionBean().getOs() + "_"
						+ getSingleThreadExecutionBean().getExecutionId() + ".png";

					final String imagePathNew = comparableImg.split(".png")[0];

					final int lastIndexOfBackSlash = comparableImg.lastIndexOf("/");
					final String imageName = comparableImg.substring(lastIndexOfBackSlash + 1, imagePathNew.length());
					String folderPath = imagePathNew.substring(0, lastIndexOfBackSlash);
					folderPath = folderPath + "/" + "DomImages";

					final String comparableImgVer = folderPath + "/" + imageName;

					final Theme theme = new Theme(getResultTemplatePath(), themeLayers);
					final Chunk htmlChunk = theme.makeChunk("uiComparision#uiComparisionChunk");
					htmlChunk.set("formFactor", getSingleThreadExecutionBean().getFormFactor());
					htmlChunk.set("referenceOs", referenceOS);
					htmlChunk.set("targetOs", getSingleThreadExecutionBean().getOs());
					htmlChunk.set("referenceBrowser", referenceBrowser + " - " + referenceVersion);
					htmlChunk.set("targetBrowser", getSingleThreadExecutionBean().getBrowser() + " - "
						+ getSingleThreadExecutionBean().getVersion());
					htmlChunk.set("referenceImg", "../screenshots/Reference.png");
					htmlChunk.set("comparableImg", comparableImg);
					htmlChunk.set("comparableImgVer", comparableImgVer);


					final File htmlFile = new File(getSingleThreadExecutionBean().getUploadPath() + File.separator
						+ getSingleThreadExecutionBean().getUserName() + File.separator
						+ getSingleThreadExecutionBean().getBatchName() + File.separator + "UIResults" + File.separator + stepCount
						+ File.separator + "htmls" + File.separator + getSingleThreadExecutionBean().getBrowser()
						+ getSingleThreadExecutionBean().getVersion() + "_" + getSingleThreadExecutionBean().getOs() + "_"
						+ getSingleThreadExecutionBean().getExecutionId() + ".html");
					final File parentDir = htmlFile.getParentFile();
					if (!parentDir.exists()) {
						parentDir.mkdirs();
					}
					parentDirLoc(htmlFile);
					final FileOutputStream fs = new FileOutputStream(htmlFile);
					fs.write(htmlChunk.toString().getBytes());
					fs.close();
				}
				batchExecutionBO.updateTestScriptStatus(getSingleThreadExecutionBean(), KeyConstants.EXECUTION_COMPLETED);
			} else {
				throw new Exception();
			}
		} catch (final Exception e) {
			batchExecutionBO.updateTestScriptStatus(getSingleThreadExecutionBean(), KeyConstants.EXECUTION_EXCEPTION);
			logger.error(e.getMessage(), e);
			try {
				final File fstream = new File(path + File.separator + getSingleThreadExecutionBean().getTestName() + File.separator
					+ "Error.log");
				if (!fstream.getParentFile().exists()) {
					fstream.getParentFile().mkdirs();
				}
				e.printStackTrace(new PrintStream(fstream));
			} catch (final Exception e1) {
				logger.error("Error during exception logging");
				logger.error(e1.getMessage(), e1);
			}
		}
		return;
	}

	/**
	 * Check if execution killed.
	 *
	 * @param executor
	 *            the executor
	 * @return true, if successful
	 */
	private boolean checkIfExecutionKilled(final Executor executor) {

		final int executionId = executor.getSingleThreadExecutionBean().getExecutionId();
		final Execution executionResult = batchExecutionBO.getExecution(executionId);

		if (executionResult != null) {
			if (executionResult.getExeStatus().equals(KeyConstants.EXECUTION_KILLED)) {
				return true;
			} else {
				return false;
			}
		}
		return true;
	}

	/**
	 * Execute base url.
	 *
	 * @param baseUrl
	 *            the base url
	 * @param driver
	 *            the driver
	 * @param waitTime
	 *            the wait time
	 * @throws Exception
	 *             the exception
	 */
	private void executeBaseUrl(final String baseUrl, final WebDriver driver, final int waitTime) throws Exception {
		baseURLHandler.handleEvent(baseUrl, driver, waitTime, ExecutionOriginatorEnum.MAVUNOEXECUTION);
	}

	/**
	 * Parent dir loc.
	 *
	 * @param htmlFile
	 *            the html file
	 * @throws Exception
	 *             the exception
	 */
	private void parentDirLoc(final File htmlFile) throws Exception {
		final File parentDir = htmlFile.getParentFile();
		if (!parentDir.exists()) {
			parentDir.mkdirs();
		}
	}

	/**
	 * Sets the batch execution bo.
	 *
	 * @param batchExecutionBO
	 *            the batchExecutionBO to set
	 */
	public void setBatchExecutionBO(final BatchExecutionBO batchExecutionBO) {
		this.batchExecutionBO = batchExecutionBO;
	}

	/**
	 * Sets the driver creator impl.
	 *
	 * @param driverCreatorImpl
	 *            the driverCreatorImpl to set
	 */
	public void setDriverCreatorImpl(final DriverCreator driverCreatorImpl) {
		this.driverCreatorImpl = driverCreatorImpl;
	}

	/**
	 * Sets the base url handler.
	 *
	 * @param baseURLHandler
	 *            the baseURLHandler to set
	 */
	public void setBaseURLHandler(final BaseURLHandler baseURLHandler) {
		this.baseURLHandler = baseURLHandler;
	}

	/**
	 * Sets the x path finder.
	 *
	 * @param xPathFinder
	 *            the xPathFinder to set
	 */
	public void setxPathFinder(final XPathFinder xPathFinder) {
		this.xPathFinder = xPathFinder;
	}

	/**
	 * Gets the web page snap.
	 *
	 * @return the webPageSnap
	 */
	public WebPageSnap getWebPageSnap() {
		return webPageSnap;
	}

	/**
	 * Sets the web page snap.
	 *
	 * @param webPageSnap
	 *            the webPageSnap to set
	 */
	public void setWebPageSnap(final WebPageSnap webPageSnap) {
		this.webPageSnap = webPageSnap;
	}
}
