package com.capgemini.ip.mavuno.event.processor;

import java.io.File;
import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.remote.BrowserType;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.springframework.beans.factory.annotation.Autowired;

import com.capgemini.ip.mavuno.event.handler.EventContext;
import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.utilities.MavunoUtilities;
import com.capgemini.ip.mavuno.utilities.WebPageSnap;
import com.google.common.io.Files;

/**
 * The Class ScreenShotProcessorImpl.
 */
public class ScreenShotProcessorImpl implements ScreenShotProcessor {

	/** The logger. */
	private final Logger logger = Logger.getLogger(ScreenShotProcessorImpl.class);

	/** The mavuno utilities. */
	@Autowired
	MavunoUtilities mavunoUtilities;

	/** The web page snap. */
	@Autowired
	WebPageSnap webPageSnap;

	/*
	 * (non-Javadoc)
	 *
	 * @see com.capgemini.ip.mavuno.event.processor.ScreenShotProcessor#
	 * captureScreenShot(com.capgemini.ip.mavuno.event.handler.EventContext)
	 */
	@Override
	public void captureScreenShot(final EventContext eventContext) throws MavunoException {
		final String screenShotPath = eventContext.getScreenshotpath();
		final RemoteWebDriver driver = eventContext.getWebDriver();
		final String stepName;
		if ((eventContext.isTakeScreenShot() || eventContext.isScroll() || eventContext.getResultMap().get(eventContext.getStep())
			.getStatus().equals("Fail"))
			&& screenShotPath != null
			&& !"".equals(screenShotPath)
			&& eventContext.getWindowHandlers().size() == eventContext.getCurrentWindowHandlers().size()
			&& !eventContext.isHeadlessBrowser()) {
			if (!eventContext.isScroll()) {
				stepName = ((Integer) (eventContext.getStep() - KeyConstants.TESTCASE_INFORMATIVE_TOTAL_ROWS)).toString();
			} else {
				stepName = eventContext.getScrollStep();
			}
			mavunoUtilities.delay(KeyConstants.WAITTIME_FOR_SCREENSHOT_PROCESSOR, TimeUnit.MILLISECONDS);
			if (!eventContext.isForMobile()) {
				((JavascriptExecutor) driver)
				.executeScript("try{document.documentElement.style.overflow = 'hidden';document.body.scroll = 'no';}catch(e){} ");
			}
			final String strScreenshotPath = screenShotPath + File.separator + "results" + File.separator + "screenshot"
				+ File.separator + eventContext.getTestcaseName() + "_step" + stepName + ".png";
			logger.info("strScreenshotPath : " + strScreenshotPath);
			final File screenShotFile = new File(strScreenshotPath);
			if (!screenShotFile.getParentFile().exists()) {
				screenShotFile.getParentFile().mkdirs();
			}

			try {

				/*
				 * final AccessibilityScanner scanner = new
				 * AccessibilityScanner(driver); final Map<String, Object>
				 * audit_report = scanner.runAccessibilityAudit();
				 *
				 * if (audit_report.containsKey("error")) { final List<Result>
				 * errors = (List<Result>) audit_report.get("error");
				 * System.err.println(audit_report); }
				 */

				((JavascriptExecutor) driver).executeScript("try{window.scrollTo(0,0)}catch(e){}");
				mavunoUtilities.delay(KeyConstants.WAITTIME_AFTER_PERFORMING_JAVASCRIPT_SCROLL, TimeUnit.MILLISECONDS);
				try {
					if (!driver.getCapabilities().getBrowserName().equalsIgnoreCase(BrowserType.IE)) {
						((JavascriptExecutor) driver)
						.executeScript("try{document.getElementById('appFooter1').className = 'appFooter';}catch(e){}");
					}
				} catch (final Exception e) {

				}
				byte[] srcBytes = null;
				if (driver.getCapabilities().getBrowserName().equalsIgnoreCase(BrowserType.CHROME)
					|| driver.getCapabilities().getBrowserName().equalsIgnoreCase(BrowserType.SAFARI)) {
					if (eventContext.isForMobile()) {
						webPageSnap.GetEntireScreenshotForMobile(driver, strScreenshotPath);
					} else {
						webPageSnap.GetEntireScreenshot(driver, strScreenshotPath);
					}
					// } else if
					// (driver.getCapabilities().getBrowserName().equalsIgnoreCase(BrowserType.SAFARI))
					// {
					// webPageSnap.getFullScreenShot(driver, strScreenshotPath);
				} else {
					srcBytes = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
					Files.write(srcBytes, new File(strScreenshotPath));
				}
			} catch (final Exception e) {
				logger.error("strScreenshotPath : " + strScreenshotPath);
				logger.error(e.getMessage(), e);
			} finally {
				if (!eventContext.isForMobile()) {
					((JavascriptExecutor) driver)
					.executeScript("try{document.documentElement.style.overflow = 'auto';document.body.scroll = 'yes';}catch(e){}");
				}
			}
		}
	}

	/**
	 * Sets the mavuno utilities.
	 *
	 * @param mavunoUtilities
	 *            the mavunoUtilities to set
	 */
	public void setMavunoUtilities(final MavunoUtilities mavunoUtilities) {
		this.mavunoUtilities = mavunoUtilities;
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
