package com.capgemini.ip.mavuno.event.handler;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Map;

import org.apache.log4j.Logger;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;

import com.capgemini.ip.mavuno.event.processor.ScreenShotProcessor;
import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.service.enums.EventEnum;
import com.capgemini.ip.mavuno.service.enums.ExecutorTypeEnum;
import com.capgemini.ip.mavuno.utilities.ApplicationContextProvider;
import com.capgemini.ip.mavuno.utilities.MavunoUtilities;

/**
 * <p>
 * <b> TODO : Insert description of the class's responsibility/role. </b>
 * </p>
 */
public class ScrollHandler implements EventHandler {

    /** The logger. */
    private final Logger logger = Logger.getLogger(ScrollHandler.class);

    /** The common err message. */
    private final String commonErrMessage = "Unable Scroll element ";

    /** The screen shot processor. */
    @Autowired
    private ScreenShotProcessor screenShotProcessor;

    /** The mavuno utilities. */
    @Autowired
    MavunoUtilities mavunoUtilities;

    /*
     * (non-Javadoc)
     *
     * @see
     * com.capgemini.ip.mavuno.handler.EventHandler#handleEvent(com.capgemini
     * .ip.mavuno.handler.EventContext)
     */

    /** The application context provider. */
    @Autowired
    ApplicationContextProvider applicationContextProvider;

    /*
     * (non-Javadoc)
     *
     * @see
     * com.capgemini.ip.mavuno.event.handler.EventHandler#handleEvent(com.capgemini
     * .ip.mavuno.event.handler.EventContext)
     */
    @Override
    public void handleEvent(final EventContext eventContext) throws MavunoException {

        eventContext.setScroll(true);
        final RemoteWebDriver driver = eventContext.getWebDriver();
        final String screenShotPath = eventContext.getScreenshotpath();
        final String testCaseName = eventContext.getTestcaseName();
        try {
            boolean flag = false;
            final WebElement webElement = eventContext.getWebElement();
            if (webElement != null) {
                if (webElement.getTagName().equalsIgnoreCase("textarea")) {
                    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollTop = arguments[0].scrollHeight;", webElement);
                    if (eventContext.isScreenshotRequired()) {
                        eventContext.setCurrentWindowHandlers(eventContext.getWebDriver().getWindowHandles());
                        eventContext.setScroll(false);
                        eventContext.setTakeScreenShot(eventContext.isScreenshotRequired());
                        screenShotProcessor.captureScreenShot(eventContext);
                    }
                } else {
                    scrollAction(webElement, driver, screenShotPath, testCaseName, eventContext);
                }

                flag = true;
            }
            if (flag) {
                eventContext.getResultMap().put(eventContext.getStep(), new Result("Pass", "Scrolled element successfully"));
            } else {
                eventContext.getResultMap().put(eventContext.getStep(), new Result("Fail", commonErrMessage));
            }
        } catch (final Exception e) {
            logger.error(commonErrMessage);
            eventContext.getResultMap().put(eventContext.getStep(), new Result("Fail", commonErrMessage));
            throw new MavunoException(e);
        }
    }

    /*
     * (non-Javadoc)
     *
     * @see
     * com.capgemini.ip.mavuno.handler.EventHandler#isExecutableEvent(com.capgemini
     * .ip.mavuno.handler.EventContext)
     */
    @Override
    public boolean isExecutableEvent(final EventContext eventContext) throws MavunoException {
        if (eventContext.getEventEnum().equals(EventEnum.scroll)) {
            return true;
        }
        return false;
    }

    /**
     * Scroll action.
     *
     * @param webElement
     *            the web element
     * @param driver
     *            the driver
     * @param screenShotPath
     *            the screen shot path
     * @param testCaseName
     *            the test case name
     * @param eventContext
     *            the event context
     * @throws IOException
     *             Signals that an I/O exception has occurred.
     */
    @SuppressWarnings("unchecked")
    private void scrollAction(final WebElement webElement, final RemoteWebDriver driver, final String screenShotPath,
        final String testCaseName, final EventContext eventContext) throws IOException {

        int parentLevel = 0;
        int scrollHeight = 0, scrollTop = 0, elementHeight = 0;
        int j = 0;
        final StringBuffer javascript = new StringBuffer();
        String injectionScript = "";
        javascript.append("arguments[0]");

        final Resource template = applicationContextProvider.getApplicationContext().getResource(
            "classpath:com/capgemini/ip/mavuno/scripts/scrollExecutor.js");
        final BufferedReader reader = new BufferedReader(new InputStreamReader(template.getInputStream()));
        final StringBuilder out = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            out.append(line);
        }
        injectionScript = out.toString();
        reader.close();
        injectionScript = injectionScript
            + " elementIdForSelinium = arguments[0]; getScrollValues(); return selenium_parameterMap;";

        final Map<String, Long> elementMap = (Map<String, Long>) ((JavascriptExecutor) driver).executeScript(injectionScript,
            webElement);

        elementHeight = elementMap.get("selenium_clientHeight").intValue();
        scrollHeight = elementMap.get("selenium_scrollHeight").intValue();
        scrollTop = elementMap.get("selenium_scrollTop").intValue();
        parentLevel = elementMap.get("k").intValue();

        for (int n = 0; n <= parentLevel - 1; n++) {
            javascript.append(".parentNode");
        }
        do {
            ((JavascriptExecutor) driver).executeScript(javascript + ".scrollTop =" + scrollTop + ";", webElement);
            if (!"".equals(screenShotPath)
                && (eventContext.getExecutorTypeEnum() == null || !eventContext.getExecutorTypeEnum().equals(
                    ExecutorTypeEnum.TEST_SCRIPT_TYPE_VALIDATE))) {
                final int k = eventContext.getStep() - KeyConstants.TESTCASE_INFORMATIVE_TOTAL_ROWS;
                eventContext.setScrollStep(k + KeyConstants.SCROLL_CONSTANT + j++);
                try {
                    eventContext.setCurrentWindowHandlers(eventContext.getWebDriver().getWindowHandles());
                    if (eventContext.isScreenshotRequired()) {
                        screenShotProcessor.captureScreenShot(eventContext);
                    }
                } catch (final MavunoException e) {
                    logger.error(e);
                }
            }
            scrollTop = scrollTop + elementHeight;
        } while (scrollTop <= scrollHeight);
    }

    /**
     * @param mavunoUtilities
     *            the mavunoUtilities to set
     */
    public void setMavunoUtilities(final MavunoUtilities mavunoUtilities) {
        this.mavunoUtilities = mavunoUtilities;
    }

    /**
     * @param applicationContextProvider
     *            the applicationContextProvider to set
     */
    public void setApplicationContextProvider(final ApplicationContextProvider applicationContextProvider) {
        this.applicationContextProvider = applicationContextProvider;
    }

    /**
     * @param screenShotProcessor
     *            the screenShotProcessor to set
     */
    public void setScreenShotProcessor(final ScreenShotProcessor screenShotProcessor) {
        this.screenShotProcessor = screenShotProcessor;
    }
}
