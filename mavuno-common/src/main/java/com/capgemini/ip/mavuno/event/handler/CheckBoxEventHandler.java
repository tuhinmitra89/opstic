package com.capgemini.ip.mavuno.event.handler;

import java.io.IOException;

import org.apache.log4j.Logger;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.springframework.beans.factory.annotation.Autowired;

import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.enums.EventEnum;

public class CheckBoxEventHandler implements EventHandler {

    /** The logger. */
    private static final Logger logger = Logger.getLogger(CheckBoxEventHandler.class);

    /** The common err message. */
    private final String commonErrMessage = "Unable to perform event on checkbox";


    /** The click event handler. */
    @Autowired
    private ClickEventHandler clickEventHandler;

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
            final RemoteWebDriver driver = eventContext.getWebDriver();
            final String data = eventContext.getSearchData();
            boolean flag = false;
            final WebElement webElement = eventContext.getWebElement();
            if (webElement != null) {
                flag = executeCheckBoxEvent(webElement, driver, data, eventContext);
            }
            if (flag) {
                eventContext.getResultMap().put(eventContext.getStep(),
                    new Result("Pass", "Event Perform on checkbox successfully"));
            } else {
                eventContext.getResultMap().put(eventContext.getStep(), new Result("Fail", commonErrMessage));
                logger.error(commonErrMessage);
            }
        } catch (final Exception e) {
            logger.error(commonErrMessage);
            eventContext.getResultMap().put(eventContext.getStep(), new Result("Fail", commonErrMessage));
            throw new MavunoException(e);
        }
    }

    /**
     * Execute check box event.
     * 
     * @param ele
     *            the ele
     * @param driver
     *            the driver
     * @param data
     *            the data
     * @param eventContext
     *            the event context
     * @return true, if successful
     * @throws IOException
     *             Signals that an I/O exception has occurred.
     */
    private boolean executeCheckBoxEvent(final WebElement ele, final RemoteWebDriver driver, final String data,
        final EventContext eventContext) throws IOException {
        boolean isSelected;
        if (eventContext.isFrameFlag()) {
            isSelected = ele.isSelected();
        } else {
            isSelected = checkboxJS(ele, driver);
        }

        if (isSelected && data.equals("check")) {
            return true;
        } else if (!isSelected && data.equals("uncheck")) {
            return true;
        }

        if (data.equals("toggle")) {
            return clickEventHandler.executeClick(ele, driver, eventContext);
        } else if (!isSelected && data.equals("check")) {
            return clickEventHandler.executeClick(ele, driver, eventContext);
        } else if (isSelected && data.equals("uncheck")) {
            return clickEventHandler.executeClick(ele, driver, eventContext);
        }
        return false;
    }

    /*
     * (non-Javadoc)
     * 
     * @see
     * com.capgemini.ip.mavuno.event.handler.EventHandler#isExecutableEvent
     * (com.capgemini.ip.mavuno.event.handler.EventContext)
     */
    @Override
    public boolean isExecutableEvent(final EventContext eventContext) throws MavunoException {
        if (eventContext.getEventEnum().equals(EventEnum.checkbox)) {
            return true;
        }
        return false;
    }

    /**
     * Sets the click event handler.
     * 
     * @param clickEventHandler
     *            the new click event handler
     */
    public void setClickEventHandler(final ClickEventHandler clickEventHandler) {
        this.clickEventHandler = clickEventHandler;
    }

    /**
     * Checkbox js.
     * 
     * @param element
     *            the element
     * @param driver
     *            the driver
     * @return true, if successful
     */
    private boolean checkboxJS(final WebElement element, final WebDriver driver) {
        try {
            final boolean flag = (Boolean) ((JavascriptExecutor) driver).executeScript(
                "try{if(arguments[0].checked){return true;}else{return false;}}catch(e){return false;}", element);
            return flag;
        } catch (final Exception e) {
            return element.isSelected();
        }
    }

}
