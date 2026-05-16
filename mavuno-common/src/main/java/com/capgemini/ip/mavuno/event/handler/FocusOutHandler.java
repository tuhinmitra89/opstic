package com.capgemini.ip.mavuno.event.handler;

import java.io.BufferedReader;
import java.io.InputStreamReader;

import org.apache.log4j.Logger;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;

import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.enums.EventEnum;
import com.capgemini.ip.mavuno.utilities.ApplicationContextProvider;

/**
 * The Class FocusOutHandler.
 */
public class FocusOutHandler implements EventHandler {

    /** The logger. */
    private final Logger logger = Logger.getLogger(FocusOutHandler.class);

    /** The common err message. */
    private final String commonErrMessage = "Unable to focus out";

    /** The application context provider. */
    @Autowired
    private ApplicationContextProvider applicationContextProvider;

    /*
     * (non-Javadoc)
     *
     * @see
     * com.capgemini.ip.mavuno.event.handler.EventHandler#handleEvent(com.capgemini
     * .ip.mavuno.event.handler.EventContext)
     */
    @Override
    public void handleEvent(final EventContext eventContext) throws MavunoException {
        try {
            eventContext.setTakeScreenShot(eventContext.isScreenshotRequired());
            boolean isSuccess = false;
            String injectionScript;
            final WebElement webElement = eventContext.getWebElement();
            final WebDriver driver = eventContext.getWebDriver();
            if (webElement != null) {
                final Resource template = applicationContextProvider.getApplicationContext().getResource(
                    "classpath:com/capgemini/ip/mavuno/scripts/focusOut.js");
                final BufferedReader reader = new BufferedReader(new InputStreamReader(template.getInputStream()));
                final StringBuilder out = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    out.append(line);
                }
                injectionScript = out.toString();
                reader.close();
                isSuccess = (Boolean) ((JavascriptExecutor) driver).executeScript(injectionScript, webElement);
            }
            if (isSuccess) {
                eventContext.getResultMap().put(eventContext.getStep(), new Result("Pass", "Focus removed Successfully"));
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
     * com.capgemini.ip.mavuno.event.handler.EventHandler#isExecutableEvent(
     * com.capgemini.ip.mavuno.event.handler.EventContext)
     */
    @Override
    public boolean isExecutableEvent(final EventContext eventContext) throws MavunoException {
        if (eventContext.getEventEnum().equals(EventEnum.focusout)) {
            return true;
        }
        return false;
    }

    /**
     * Sets the application context provider.
     *
     * @param applicationContextProvider
     *            the applicationContextProvider to set
     */
    public void setApplicationContextProvider(final ApplicationContextProvider applicationContextProvider) {
        this.applicationContextProvider = applicationContextProvider;
    }
}
