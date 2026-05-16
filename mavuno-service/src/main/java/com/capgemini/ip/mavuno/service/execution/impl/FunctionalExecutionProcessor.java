package com.capgemini.ip.mavuno.service.execution.impl;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.PrintStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import javax.imageio.ImageIO;

import org.apache.log4j.Logger;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Point;
import org.openqa.selenium.UnhandledAlertException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.phantomjs.PhantomJSDriverService;
import org.openqa.selenium.remote.BrowserType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

import com.capgemini.ip.mavuno.alm.ALMIntegrationService;
import com.capgemini.ip.mavuno.event.handler.BaseURLHandler;
import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.persistence.entity.Batch;
import com.capgemini.ip.mavuno.persistence.entity.Execution;
import com.capgemini.ip.mavuno.persistence.entity.ExecutionDetails;
import com.capgemini.ip.mavuno.persistence.entity.TestCaseDetails;
import com.capgemini.ip.mavuno.service.bean.executor.MavunoWebDriver;
import com.capgemini.ip.mavuno.service.bean.executor.SingleThreadExecutionBean;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.comparator.UIComparisionService;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.service.driver.DriverCreator;
import com.capgemini.ip.mavuno.service.enums.EventEnum;
import com.capgemini.ip.mavuno.service.enums.ExecutionOriginatorEnum;
import com.capgemini.ip.mavuno.service.enums.ExecutorTypeEnum;
import com.capgemini.ip.mavuno.service.execution.AlmSettingBO;
import com.capgemini.ip.mavuno.service.execution.BatchExecutionBO;
import com.capgemini.ip.mavuno.service.execution.ExecutionDetailsBO;
import com.capgemini.ip.mavuno.service.execution.TestCaseBO;
import com.capgemini.ip.mavuno.service.executor.Executor;
import com.capgemini.ip.mavuno.service.keyword.KeywordExecutionService;
import com.capgemini.ip.mavuno.utilities.DateUtility;
import com.capgemini.ip.mavuno.utilities.HTMLReportWriter;
import com.capgemini.ip.mavuno.utilities.MavunoUtilities;
import com.x5.template.Chunk;
import com.x5.template.Theme;


/**
 * The Class FunctionalExecutionProcessor.
 */
@Service("functionalExecutionProcessor")
@Scope("prototype")
public class FunctionalExecutionProcessor {

	/** The logger. */
	private static final Logger logger = Logger.getLogger(FunctionalExecutionProcessor.class);

	/** The ui comparision service. */
	@Autowired
	private UIComparisionService uiComparisionService;

	/** The batch execution bo. */
	@Autowired
	private BatchExecutionBO batchExecutionBO;

	/** The keyword execution service. */
	@Autowired
	@Qualifier("keyWordExecutionService")
	private KeywordExecutionService keywordExecutionService;

	/** The executor. */
	private Executor executor;

	/** The base url handler. */
	@Autowired
	@Qualifier("baseURLHandler")
	private BaseURLHandler baseURLHandler;

	/** The driver creator impl. */
	@Autowired
	private DriverCreator driverCreatorImpl;


	/** The mavuno utilities. */
	@Autowired
	private MavunoUtilities mavunoUtilities;

	/** The html ReportWriter. */
	@Autowired
	private HTMLReportWriter htmlReportWriter;

	@Autowired
	private ALMIntegrationService almIntegrationService;

	@Autowired
	private AlmSettingBO almSettingBO;

	@Autowired
	private TestCaseBO testCaseBO;

	@Autowired
	ExecutionDetailsBO executionDetailsBO;

	/**
	 * @param executor
	 *            the executor to set
	 */
	public void setExecutor(final Executor executor) {
		this.executor = executor;
	}

	/**
	 * Process.
	 */
	public void process() {

		final long startTime = System.currentTimeMillis();
		final Date date = new Date();
		final SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		final String uploadPath = executor.getSingleThreadExecutionBean().getUploadPath() + File.separator + "template";
		String uiHtmlPath = "";

		final StringBuilder screenShotPath = new StringBuilder();
		screenShotPath.setLength(0);

		screenShotPath.append(executor.getSingleThreadExecutionBean().getUploadPath()).append(File.separator);
		screenShotPath.append(executor.getSingleThreadExecutionBean().getUserName()).append(File.separator);
		screenShotPath.append(executor.getSingleThreadExecutionBean().getBatchName()).append(File.separator);
		screenShotPath.append(executor.getSingleThreadExecutionBean().getTestName()).append(File.separator);
		screenShotPath.append(executor.getSingleThreadExecutionBean().getOs()).append("_");
		screenShotPath.append(executor.getSingleThreadExecutionBean().getBrowser()).append("_");
		screenShotPath.append(executor.getSingleThreadExecutionBean().getVersion()).append("_");
		screenShotPath.append(executor.getSingleThreadExecutionBean().getExecutionId());

		if (executor.getSingleThreadExecutionBean().isHasBenchMarkReference()) {
			copyImagesFromBenchToDestination(executor.getSingleThreadExecutionBean());
		}

		uiHtmlPath = screenShotPath.toString() + "/results/";

		final StringBuilder refPixelComScrnShotPath = new StringBuilder();
		refPixelComScrnShotPath.setLength(0);
		refPixelComScrnShotPath.append(executor.getSingleThreadExecutionBean().getUploadPath()).append(File.separator);
		refPixelComScrnShotPath.append(executor.getSingleThreadExecutionBean().getUserName()).append(File.separator);
		refPixelComScrnShotPath.append(executor.getSingleThreadExecutionBean().getBatchName()).append(File.separator);
		refPixelComScrnShotPath.append(executor.getSingleThreadExecutionBean().getTestName()).append(File.separator);


		MavunoWebDriver driver = null;
		PhantomJSDriverService service = null;
		boolean isHeadlessBrowser = false;
		final boolean isEitherPassed = false;
		final boolean isEitherFailed = false;
		boolean exceptionFlag = false;
		long endTime = 0;
		Map<Integer, Result> stepResult = new LinkedHashMap<Integer, Result>();
		boolean isUITest = false;

		try {
			if (checkIfExecutionKilled(executor)) {
				return;
			}

			batchExecutionBO.updateTestScriptStatus(executor.getSingleThreadExecutionBean(), KeyConstants.EXECUTION_RUNNING);
			final TestCaseDetails testCaseDetails = testCaseBO.getTestCaseDetails(executor.getSingleThreadExecutionBean()
				.getBatchId(), executor.getSingleThreadExecutionBean().getTestName());
			final Batch batch = batchExecutionBO.getBatchTestScriptDetail(executor.getSingleThreadExecutionBean().getBatchId());

			if (batch.getIsAlmSynced().equalsIgnoreCase("Y")) {
				final String browserCombination = executor.getSingleThreadExecutionBean().getBrowser()
					+ executor.getSingleThreadExecutionBean().getOs() + executor.getSingleThreadExecutionBean().getVersion();

				final String runId = almIntegrationService.createNewRun(executor.getSingleThreadExecutionBean().getUserName(),
					String.valueOf(testCaseDetails.getTestInstanceId()), browserCombination, executor
						.getSingleThreadExecutionBean().getTestName(), String.valueOf(batch.getAlmTestSetId()), String
						.valueOf(testCaseDetails.getTestCaseId()), DateUtility.getCurrentDBTimeStamp(), String
						.valueOf(testCaseDetails.getTestConfigurationId()));

				final int executionId = executor.getSingleThreadExecutionBean().getExecutionId();
				batchExecutionBO.updateRunIdForExecution(executionId, new Long(runId));
			}

			if (executor.getSingleThreadExecutionBean().getOs().equalsIgnoreCase("Headless")) {
				isHeadlessBrowser = true;
				final String phantomJsFilePath = executor.getSingleThreadExecutionBean().getUploadPath() + File.separator
					+ "PhantomDriver\\phantomjs-1.9.8.exe";
				service = new PhantomJSDriverService.Builder().usingPhantomJSExecutable(new File(phantomJsFilePath))
					.usingAnyFreePort().build();
				service.start();
				driver = driverCreatorImpl.getWebDriver(service.getUrl().toString(), executor.getSingleThreadExecutionBean()
					.getBrowser(), "Windows 7", executor.getSingleThreadExecutionBean().getVersion(), executor
					.getSingleThreadExecutionBean().getWidth(), executor.getSingleThreadExecutionBean().getHeight(), executor
					.getSingleThreadExecutionBean().getBatchId(), executor.getSingleThreadExecutionBean().getExecutionId(),
					executor.getWaittimeConfigForm().getDriverImplicitWaittime(), executor.getSingleThreadExecutionBean()
					.getTargetDevice(), executor.getDeviceList(), executor.getPerfectoUserName(), executor
					.getPerfectoPassword(), executor.getDeviceUdid());
			} else {
				driver = driverCreatorImpl.getWebDriver(executor.getSingleThreadExecutionBean().getHost(), executor
					.getSingleThreadExecutionBean().getBrowser(), executor.getSingleThreadExecutionBean().getOs(), executor
					.getSingleThreadExecutionBean().getVersion(), executor.getSingleThreadExecutionBean().getWidth(), executor
					.getSingleThreadExecutionBean().getHeight(), executor.getSingleThreadExecutionBean().getBatchId(), executor
					.getSingleThreadExecutionBean().getExecutionId(), executor.getWaittimeConfigForm().getDriverImplicitWaittime(),
					executor.getSingleThreadExecutionBean().getTargetDevice(), executor.getDeviceList(), executor
					.getPerfectoUserName(), executor.getPerfectoPassword(), executor.getDeviceUdid());
			}

			if (driver == null) {
				logger.error("Selenium webdriver could not be created.");
				throw new MavunoException("Selenium webdriver could not be created.");
			}

			driver.setReferenceBrowser(executor.getReferenceBrowser());
			driver.setReferenceBrowserVersion(executor.getReferenceVersion());
			driver.setReferenceOS(executor.getReferenceOS());

			logger
			.info("Getting driver for TestScript " + executor.getSingleThreadExecutionBean().getTestName()
				+ " AND Operating System " + executor.getSingleThreadExecutionBean().getOs() + " AND browser "
				+ executor.getSingleThreadExecutionBean().getBrowser() + "_"
				+ executor.getSingleThreadExecutionBean().getVersion());

			// BASE URL HANDLING TASK
			baseURLHandler.handleEvent(executor.getSingleThreadExecutionBean().getUrl(), driver,
				ExecutionOriginatorEnum.MAVUNOEXECUTION, executor.getWaittimeConfigForm().getBaseurlWaittime(),
				executor.getBrowserSequence());

			try {
				if (driver.getCapabilities().getBrowserName().equalsIgnoreCase(BrowserType.IE)) {
					driver.manage().window().setPosition(new Point(0, 0));
				}
			} catch (final UnhandledAlertException uae) {
				mavunoUtilities.handleUnhandleAlertExeption(uae, driver);
			}
			if (executor.getSingleThreadExecutionBean().getTestScriptType().equals(KeyConstants.TEST_SCRIPT_TYPE_FUNCTIONAL_UI)
				|| executor.getSingleThreadExecutionBean().getTestScriptType().equals(KeyConstants.TEST_SCRIPT_TYPE_BENCHMRK)
				&& executor.getSingleThreadExecutionBean().isHasBenchMarkReference()) {
				isUITest = true;
			}
			boolean isReferenceRequired = false;
			if (executor.getSingleThreadExecutionBean().getTestScriptType().equals(ExecutorTypeEnum.TEST_SCRIPT_TYPE_FUNCTIONAL)
				&& executor.isReferenceRequired()) {
				isReferenceRequired = true;
			}
			boolean isForMobile = false;
			if (executor.getSingleThreadExecutionBean().getTargetDevice() != null
				&& executor.getSingleThreadExecutionBean().getTargetDevice().length() > 0) {
				isForMobile = true;
				if (isUITest) {
					isUITest = isUIRequiredForTargetMobileDevice(driver, executor.getSingleThreadExecutionBean().getBatchId(),
						executor.getSingleThreadExecutionBean().getTestName());
				}
			}
			stepResult = keywordExecutionService.executeSeries(driver, executor.getTestStepMap(), screenShotPath.toString(),
				executor.getSingleThreadExecutionBean().getTestName(), executor.getInjectionScript(),
				executor.getSingleThreadExecutionBean(), executor.getReferenceOS(), executor.getReferenceBrowser(),
				executor.getReferenceVersion(), isUITest, stepResult, executor.getWaittimeConfigForm(), isReferenceRequired,
				refPixelComScrnShotPath.toString(), isForMobile, isHeadlessBrowser);
			try {
				driver.quit();
				if (executor.getSingleThreadExecutionBean().getOs().equalsIgnoreCase("Headless") && service != null) {
					service.stop();
				}
			} catch (final Exception e) {
				logger.error("Exception occured. The exception is " + e.getMessage());
			}
			endTime = System.currentTimeMillis();

		} catch (final Throwable e) {
			endTime = System.currentTimeMillis();
			exceptionFlag = true;
			errorLogWriter(screenShotPath, e);
			try {
				if (executor.getSingleThreadExecutionBean().getOs().equalsIgnoreCase("Headless") && service != null) {
					service.stop();
				}
				if (driver != null) {
					try {
						driver.quit();
					} catch (final Exception e1) {
						logger.error("Exception occured. The exception is " + e1.getMessage());
					}
					driver = null;
				}
			} catch (final Exception exp) {
				logger.error(exp.getMessage(), exp);
			}
		} finally {
			try {
				createSummary(stepResult, driver, endTime, isEitherPassed, isEitherFailed, uiHtmlPath, screenShotPath, uploadPath,
					startTime, sdf, date, isUITest, exceptionFlag, executor.getSingleThreadExecutionBean());
			} catch (final Exception e) {
				errorLogWriter(screenShotPath, e);
			}
			try {
			} catch (final Exception e) {
				logger.error(e.getMessage(), e);
			}
		}
	}

	public boolean copyImagesFromBenchToDestination(final SingleThreadExecutionBean singleThreadExecutionBean) {
		final StringBuilder sourceScreenshotPath = new StringBuilder();
		sourceScreenshotPath.setLength(0);

		sourceScreenshotPath.append(singleThreadExecutionBean.getUploadPath()).append(File.separator);
		sourceScreenshotPath.append(singleThreadExecutionBean.getUserName()).append(File.separator);
		sourceScreenshotPath.append(singleThreadExecutionBean.getBenchMarkReferenceName()).append(File.separator);
		sourceScreenshotPath.append(singleThreadExecutionBean.getTestName()).append(File.separator);
		sourceScreenshotPath.append(executor.getSingleThreadExecutionBean().getOs()).append("_");
		sourceScreenshotPath.append(executor.getSingleThreadExecutionBean().getBrowser()).append("_");
		sourceScreenshotPath.append(executor.getSingleThreadExecutionBean().getVersion()).append("_");
		sourceScreenshotPath.append(executor.getSingleThreadExecutionBean().getParentExecutionId()).append(File.separator);
		sourceScreenshotPath.append("results").append(File.separator);
		sourceScreenshotPath.append("screenshot");

		final StringBuilder destinationScreenshotPath = new StringBuilder();
		destinationScreenshotPath.setLength(0);

		destinationScreenshotPath.append(executor.getSingleThreadExecutionBean().getUploadPath()).append(File.separator);
		destinationScreenshotPath.append(executor.getSingleThreadExecutionBean().getUserName()).append(File.separator);
		destinationScreenshotPath.append(executor.getSingleThreadExecutionBean().getBatchName()).append(File.separator);
		destinationScreenshotPath.append(executor.getSingleThreadExecutionBean().getTestName()).append(File.separator);

		final File testCaseFolderInDestination = new File(destinationScreenshotPath.toString());
		if (!testCaseFolderInDestination.exists()) {
			testCaseFolderInDestination.mkdir();
		}

		destinationScreenshotPath.append("Reference");

		final File referenceFolderInDestination = new File(destinationScreenshotPath.toString());
		if (!referenceFolderInDestination.exists()) {
			referenceFolderInDestination.mkdir();
		}

		destinationScreenshotPath.append(File.separator);
		destinationScreenshotPath.append("results");

		final File resultsFolderInDestination = new File(destinationScreenshotPath.toString());
		if (!resultsFolderInDestination.exists()) {
			resultsFolderInDestination.mkdir();
		}

		destinationScreenshotPath.append(File.separator);
		destinationScreenshotPath.append("screenshot");

		final File screenshotFolderInDestination = new File(destinationScreenshotPath.toString());
		if (!screenshotFolderInDestination.exists()) {
			screenshotFolderInDestination.mkdir();
		}

		destinationScreenshotPath.append(File.separator);
		destinationScreenshotPath.append(executor.getSingleThreadExecutionBean().getOs()).append("_");
		destinationScreenshotPath.append(executor.getSingleThreadExecutionBean().getBrowser()).append("_");
		destinationScreenshotPath.append(executor.getSingleThreadExecutionBean().getVersion()).append("_");
		destinationScreenshotPath.append(executor.getSingleThreadExecutionBean().getExecutionId());

		final File screenshotFolderInDestinationNew = new File(destinationScreenshotPath.toString());
		if (!screenshotFolderInDestinationNew.exists()) {
			screenshotFolderInDestinationNew.mkdir();
		}

		try {
			final File srcDir = new File(sourceScreenshotPath.toString());

			for (final File file : srcDir.listFiles()) {
				try {
					final BufferedImage img = ImageIO.read(file);
					final String imgName = file.getName();
					final String finalPath = destinationScreenshotPath.toString() + File.separator + imgName;
					final File desDir = new File(finalPath);
					ImageIO.write(img, "png", desDir);
				} catch (final IOException e) {
					logger.error(e.getMessage(), e);
				}
			}
			return true;
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
			return false;
		}
	}

	/**
	 * Checks if is UI required for target mobile device.
	 *
	 * @param driver
	 *            the driver
	 * @param batchId
	 *            the batch id
	 * @param testCaseName
	 *            the test case name
	 * @return true, if is UI required for target mobile device
	 */
	private boolean isUIRequiredForTargetMobileDevice(final MavunoWebDriver driver, final int batchId, final String testCaseName) {
		final int refMobileBrowserWidth = batchExecutionBO.getReferenceMobileBrowserWidth(batchId, testCaseName);
		final int targetMobileBrowserWidth = ((Long) ((JavascriptExecutor) driver)
			.executeScript("return document.body.scrollWidth")).intValue();
		if (refMobileBrowserWidth == targetMobileBrowserWidth) {
			return true;
		}
		return false;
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
		final Execution execution = batchExecutionBO.getExecution(executionId);
		boolean isKilled = false;
		if (execution != null) {
			if (execution.getExeStatus().equals(KeyConstants.EXECUTION_KILLED)) {
				isKilled = true;
			}
		}
		return isKilled;
	}

	/**
	 * Check for if.
	 *
	 * @param i
	 *            the i
	 * @return true, if successful
	 */
	private boolean checkForIf(final Integer i) {
		if (executor.getTestStepMap().get(i - 1) != null) {
			if (executor.getTestStepMap().get(i - 1).getKeyWord().equalsIgnoreCase(EventEnum.startif.toString())) {
				return true;
			}
		}
		return false;
	}

	/**
	 * Creates the summary.
	 *
	 * @param stepResult
	 *            the step result
	 * @param driver
	 *            the driver
	 * @param endTime
	 *            the end time
	 * @param isEitherPassed
	 *            the is either passed
	 * @param isEitherFailed
	 *            the is either failed
	 * @param uiHtmlPath
	 *            the ui html path
	 * @param screenShotPath
	 *            the screen shot path
	 * @param uploadPath
	 *            the upload path
	 * @param startTime
	 *            the start time
	 * @param sdf
	 *            the sdf
	 * @param date
	 *            the date
	 * @param isUITest
	 *            the is ui test
	 * @param exceptionFlag
	 *            the exception flag
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 */
	private void createSummary(final Map<Integer, Result> stepResult, final WebDriver driver, final long endTime,
		boolean isEitherPassed, boolean isEitherFailed, final String uiHtmlPath, final StringBuilder screenShotPath,
		final String uploadPath, final long startTime, final SimpleDateFormat sdf, final Date date, final boolean isUITest,
		final boolean exceptionFlag, final SingleThreadExecutionBean singleThreadExecutionBean) throws IOException {

		final Iterator<Integer> itr = stepResult.keySet() != null ? stepResult.keySet().iterator() : null;

		if (itr != null) {
			while (itr.hasNext()) {
				final Integer i = itr.next();
				final Result res = stepResult.get(i);
				logger.info("The test: " + res.getStatus() + " for browser: " + executor.getSingleThreadExecutionBean().getOs()
					+ "_" + executor.getSingleThreadExecutionBean().getBrowser() + " in step: " + i.intValue() + " with message: "
					+ res.getMessage());

				if (res.getStatus().equalsIgnoreCase("Pass") || checkForIf(i)) {
					isEitherPassed = true;
				} else {
					isEitherFailed = true;
				}
			}
		}
		if (executor.getSingleThreadExecutionBean().getTestScriptType().equals(KeyConstants.TEST_SCRIPT_TYPE_FUNCTIONAL_UI)
			|| executor.getSingleThreadExecutionBean().getTestScriptType().equals(KeyConstants.TEST_SCRIPT_TYPE_BENCHMRK)) {

			final Iterator<Integer> it = executor.getTestStepMap().keySet().iterator();
			final StringBuilder id = new StringBuilder();

			while (it.hasNext()) {
				final Integer i = it.next();
				id.setLength(0);

				if (executor.getTestStepMap().get(i).isUITest()) {

					String fileName = executor.getSingleThreadExecutionBean().getTestName() + "_step"
						+ (i - KeyConstants.TESTCASE_INFORMATIVE_TOTAL_ROWS) + ".png";

					/*
					 * final String fileNamePixel1 = "BHScreenshots_" +
					 * executor.getSingleThreadExecutionBean().getTestName() +
					 * "_step" + (i -
					 * KeyConstants.TESTCASE_INFORMATIVE_TOTAL_ROWS) + "_1.png";
					 */

					final String fileNamePixel2 = "TScreenshots_" + executor.getSingleThreadExecutionBean().getTestName() + "_step"
						+ (i - KeyConstants.TESTCASE_INFORMATIVE_TOTAL_ROWS) + "_1.png";

					if ("scroll".equals(executor.getTestStepMap().get(i).getKeyWord())) {
						final int stepnum = i - KeyConstants.TESTCASE_INFORMATIVE_TOTAL_ROWS;
						final File dir = new File(uiHtmlPath + "/screenshot/");
						final String[] FileNameList = dir.list(new FilenameFilter() {
							@Override
							public boolean accept(final File dir, final String name) {
								return name.matches(".*" + stepnum + "_Scroll_.*.png$");
							}
						});

						for (int k = 0; k < FileNameList.length; k++) {
							fileName = FileNameList[k];
						}
					}

					if (new File(uiHtmlPath + "screenshot" + File.separator + fileName).isFile()) {

						final String themeLayers = "";
						String referenceimg = "";
						if (singleThreadExecutionBean.isHasBenchMarkReference()) {
							final String folderPathName = singleThreadExecutionBean.getOs() + "_"
								+ singleThreadExecutionBean.getBrowser() + "_" + singleThreadExecutionBean.getVersion() + "_"
								+ singleThreadExecutionBean.getExecutionId();
							referenceimg = "../../../Reference/results/screenshot/" + folderPathName + "/" + fileName;
						} else {
							referenceimg = "../../../Reference/results/screenshot/" + fileName;
						}
						final String comparableImg = "../uiScreenShots/" + fileName;

						final String imagePathNew = comparableImg.split(".png")[0];

						final int lastIndexOfBackSlash = comparableImg.lastIndexOf("/");
						final String imageName = comparableImg.substring(lastIndexOfBackSlash + 1, imagePathNew.length());
						String folderPath = imagePathNew.substring(0, lastIndexOfBackSlash);
						folderPath = folderPath + "/" + "DomImages";

						final String comparableImgVer = folderPath + "/" + imageName;

						final Theme theme = new Theme(executor.getResultTemplatePath(), themeLayers);
						final Chunk htmlChunk = theme.makeChunk("functionalUIComparision#uiComparisionChunk");
						htmlChunk.set("referenceImg", referenceimg);
						htmlChunk.set("comparableImg", comparableImg);
						htmlChunk.set("comparableImgVer", comparableImgVer);


						if (executor.getReferenceOS().equals("Android")) {
							htmlChunk.set("referenceOs", executor.getSingleThreadExecutionBean().getRefDevice());
						} else {
							htmlChunk.set("referenceOs", executor.getReferenceOS());
						}
						if (executor.getSingleThreadExecutionBean().getOs().equals("Android")) {
							htmlChunk.set("targetOs", executor.getSingleThreadExecutionBean().getTargetDevice());
						} else {
							htmlChunk.set("targetOs", executor.getSingleThreadExecutionBean().getOs());
						}
						if (executor.getReferenceVersion() != null && executor.getReferenceVersion().length() > 0) {
							htmlChunk.set("referenceBrowser",
								executor.getReferenceBrowser() + " - " + executor.getReferenceVersion());
						} else {
							htmlChunk.set("referenceBrowser", executor.getReferenceBrowser());
						}
						if (executor.getSingleThreadExecutionBean().getVersion().equals("0")) {
							htmlChunk.set("targetBrowser", executor.getSingleThreadExecutionBean().getBrowser());
							htmlChunk.set("formFactor", "N/A");
						} else {
							htmlChunk.set("targetBrowser", executor.getSingleThreadExecutionBean().getBrowser() + " - "
								+ executor.getSingleThreadExecutionBean().getVersion());
							htmlChunk.set("formFactor", executor.getSingleThreadExecutionBean().getFormFactor());
						}

						final File htmlFile = new File(uiHtmlPath + "uiHTMLs" + File.separator + "step"
							+ (i - KeyConstants.TESTCASE_INFORMATIVE_TOTAL_ROWS) + ".html");

						final File parentDir = htmlFile.getParentFile();
						if (!parentDir.exists()) {
							parentDir.mkdirs();
						}
						final FileOutputStream fs = new FileOutputStream(htmlFile);
						fs.write(htmlChunk.toString().getBytes());
						fs.close();

						final String themeLayersPixel2 = "";
						final String comparableImgPixel2 = "../screenshot/TScreenshots/" + fileNamePixel2;
						final Theme themePixel2 = new Theme(executor.getResultTemplatePath(), themeLayersPixel2);
						final Chunk htmlChunkPixel2 = themePixel2.makeChunk("fuiPixelTransition#fuiPixelTransitionChunk");
						htmlChunkPixel2.set("pixelImg", comparableImgPixel2);
						if (executor.getReferenceOS().equals("Android")) {
							htmlChunkPixel2.set("referenceOs", executor.getSingleThreadExecutionBean().getRefDevice());
						} else {
							htmlChunkPixel2.set("referenceOs", executor.getReferenceOS());
						}
						if (executor.getSingleThreadExecutionBean().getOs().equals("Android")) {
							htmlChunkPixel2.set("targetOs", executor.getSingleThreadExecutionBean().getTargetDevice());
						} else {
							htmlChunkPixel2.set("targetOs", executor.getSingleThreadExecutionBean().getOs());
						}
						if (executor.getReferenceVersion() != null && executor.getReferenceVersion().length() > 0) {
							htmlChunkPixel2.set("referenceBrowser",
								executor.getReferenceBrowser() + " - " + executor.getReferenceVersion());
						} else {
							htmlChunkPixel2.set("referenceBrowser", executor.getReferenceBrowser());
						}
						if (executor.getSingleThreadExecutionBean().getVersion().equals("0")) {
							htmlChunkPixel2.set("targetBrowser", executor.getSingleThreadExecutionBean().getBrowser());
							htmlChunkPixel2.set("formFactor", "N/A");
						} else {
							htmlChunkPixel2.set("targetBrowser", executor.getSingleThreadExecutionBean().getBrowser() + " - "
								+ executor.getSingleThreadExecutionBean().getVersion());
							htmlChunkPixel2.set("formFactor", executor.getSingleThreadExecutionBean().getFormFactor());
						}

						final File htmlFilePixel2 = new File(uiHtmlPath + "uiHTMLs" + File.separator + "step"
							+ (i - KeyConstants.TESTCASE_INFORMATIVE_TOTAL_ROWS) + "_TScreenshots.html");

						final File parentDirPixel2 = htmlFilePixel2.getParentFile();
						if (!parentDirPixel2.exists()) {
							parentDirPixel2.mkdirs();
						}
						final FileOutputStream fsPixel2 = new FileOutputStream(htmlFilePixel2);
						fsPixel2.write(htmlChunkPixel2.toString().getBytes());
						fsPixel2.close();

					}
				}
			}
		}

		while (true) {
			mavunoUtilities.delay(KeyConstants.WAITTIME_FOR_RESULT_BUILDER, TimeUnit.SECONDS);
			if (executor.getSingleThreadExecutionBean().getUiStepsCount() <= 0) {
				logger.info(" Unfinished Business Count for Batch and Test "
					+ executor.getSingleThreadExecutionBean().getBatchName() + " "
					+ executor.getSingleThreadExecutionBean().getTestName() + " IS "
					+ executor.getSingleThreadExecutionBean().getUiStepsCount());

				final String htmlReportPath = screenShotPath + File.separator + "results";
				final String pageUpload = executor.getSingleThreadExecutionBean().getUploadPath() + File.separator
					+ executor.getSingleThreadExecutionBean().getUserName() + File.separator
					+ executor.getSingleThreadExecutionBean().getBatchName();
				htmlReportWriter.writeHTMLReport(uploadPath, htmlReportPath, executor.getResultTemplatePath(), stepResult, executor
					.getTestStepMap(), startTime, endTime, executor.getSingleThreadExecutionBean().getBrowser(), executor
					.getSingleThreadExecutionBean().getVersion(), executor.getSingleThreadExecutionBean().getOs(),
					sdf.format(date), executor.getSingleThreadExecutionBean().getTestName(), pageUpload, isUITest, executor
						.getSingleThreadExecutionBean().getFormFactor(), executor.getSingleThreadExecutionBean().getExecutionId(),
					singleThreadExecutionBean, executor.getSingleThreadExecutionBean().getTargetDevice());

				final Batch batch = batchExecutionBO.getBatchTestScriptDetail(executor.getSingleThreadExecutionBean().getBatchId());
				final Execution execution = batchExecutionBO.getExecution(executor.getSingleThreadExecutionBean().getExecutionId());
				final List<ExecutionDetails> executionDetailsList = executionDetailsBO.getExecutionDetailsList(execution
					.getExecutionId());

				if (batch.getIsAlmSynced().equalsIgnoreCase("Y")) {
					almIntegrationService.updateRunStepStatus(executor.getSingleThreadExecutionBean().getUserName(),
						execution.getRunId(), executionDetailsList);
				}

				if (exceptionFlag) {
					logger.info("KeyConstants.EXECUTION_EXCEPTION");
					batchExecutionBO.updateTestScriptStatus(executor.getSingleThreadExecutionBean(),
						KeyConstants.EXECUTION_EXCEPTION);
					if (batch.getIsAlmSynced().equalsIgnoreCase("Y")) {
						almIntegrationService.updateRunStatus(executor.getSingleThreadExecutionBean().getUserName(), execution,
							"Failed");
					}
				} else if (isEitherPassed && isEitherFailed || !isEitherPassed && isEitherFailed) {
					logger.info("KeyConstants.EXECUTION_COMPLETED_EXCEPTION");
					batchExecutionBO.updateTestScriptStatus(executor.getSingleThreadExecutionBean(),
						KeyConstants.EXECUTION_COMPLETED_EXCEPTION);
					if (batch.getIsAlmSynced().equalsIgnoreCase("Y")) {
						almIntegrationService.updateRunStatus(executor.getSingleThreadExecutionBean().getUserName(), execution,
							"Failed");
					}
				} else {
					logger.info("KeyConstants.EXECUTION_COMPLETED");
					batchExecutionBO.updateTestScriptStatus(executor.getSingleThreadExecutionBean(),
						KeyConstants.EXECUTION_COMPLETED);
					if (batch.getIsAlmSynced().equalsIgnoreCase("Y")) {
						almIntegrationService.updateRunStatus(executor.getSingleThreadExecutionBean().getUserName(), execution,
							"Passed");
					}
				}
				break;
			}
		}
	}

	/**
	 * Error log writer.
	 *
	 * @param screenShotPath
	 *            the screen shot path
	 * @param e
	 *            the e
	 */
	private void errorLogWriter(final StringBuilder screenShotPath, final Throwable e) {
		logger.info("KeyConstants.EXECUTION_EXCEPTION");
		logger.error(e.getMessage(), e);
		batchExecutionBO.updateTestScriptStatus(executor.getSingleThreadExecutionBean(), KeyConstants.EXECUTION_EXCEPTION);
		try {
			final File fstream = new File(screenShotPath.toString() + File.separator + "Error_Target.log");
			if (!fstream.getParentFile().exists()) {
				fstream.getParentFile().mkdirs();
			}
			if (!fstream.isFile()) {
				e.printStackTrace(new PrintStream(fstream));
			}
		} catch (final Exception e1) {
			logger.error("Error during exception logging");
			logger.error(e1.getMessage(), e1);
		}
	}

	/**
	 * @param batchExecutionBO
	 *            the batchExecutionBO to set
	 */
	public void setBatchExecutionBO(final BatchExecutionBO batchExecutionBO) {
		this.batchExecutionBO = batchExecutionBO;
	}


	/**
	 * @param driverCreatorImpl
	 *            the driverCreatorImpl to set
	 */
	public void setDriverCreatorImpl(final DriverCreator driverCreatorImpl) {
		this.driverCreatorImpl = driverCreatorImpl;
	}


	/**
	 * @param baseURLHandler
	 *            the baseURLHandler to set
	 */
	public void setBaseURLHandler(final BaseURLHandler baseURLHandler) {
		this.baseURLHandler = baseURLHandler;
	}


	/**
	 * @param keywordExecutionService
	 *            the keywordExecutionService to set
	 */
	public void setKeywordExecutionService(final KeywordExecutionService keywordExecutionService) {
		this.keywordExecutionService = keywordExecutionService;
	}


	/**
	 * @param mavunoUtilities
	 *            the mavunoUtilities to set
	 */
	public void setMavunoUtilities(final MavunoUtilities mavunoUtilities) {
		this.mavunoUtilities = mavunoUtilities;
	}

	/**
	 * @param htmlReportWriter
	 *            the htmlReportWriter to set
	 */
	public void setHtmlReportWriter(final HTMLReportWriter htmlReportWriter) {
		this.htmlReportWriter = htmlReportWriter;
	}
}
