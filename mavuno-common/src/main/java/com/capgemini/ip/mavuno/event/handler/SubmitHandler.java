package com.capgemini.ip.mavuno.event.handler;

import java.io.IOException;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.springframework.beans.factory.annotation.Autowired;

import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.enums.EventEnum;
import com.capgemini.ip.mavuno.utilities.MavunoUtilities;

/**
 * <p>
 * <b> TODO : Insert description of the class's responsibility/role. </b>
 * </p>
 */
public class SubmitHandler implements EventHandler {

    /** The logger. */
    private static final Logger logger = Logger.getLogger(SubmitHandler.class);

    /** The common err message. */
    private final String commonErrMessage = "Submitted action failed";

    /*
     * (non-Javadoc)
     *
     * @see
     * com.capgemini.ip.mavuno.handler.EventHandler#handleEvent(com.capgemini
     * .ip.mavuno.handler.EventContext)
     */
    /** The mavuno utilities. */
    @Autowired
    private MavunoUtilities mavunoUtilities;

    /*
     * (non-Javadoc)
     *
     * @see
     * com.capgemini.ip.mavuno.event.handler.EventHandler#handleEvent(com.capgemini
     * .ip.mavuno.event.handler.EventContext)
     */
    @Override
    public void handleEvent(final EventContext eventContext) throws MavunoException {
        eventContext.setTakeScreenShot(eventContext.isScreenshotRequired());
        final RemoteWebDriver driver = eventContext.getWebDriver();
        try {
            boolean flag = false;
            final WebElement webElement = eventContext.getWebElement();
            if (webElement != null) {
                executeSubmit(webElement, driver);
                flag = true;
            }
            if (flag) {
                eventContext.getResultMap().put(eventContext.getStep(),
                    new Result("Pass", "Submitted action performed successfully"));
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
        if (eventContext.getEventEnum().equals(EventEnum.submit)) {
            return true;
        }
        return false;
    }

    /**
     * Execute submit.
     *
     * @param ele
     *            the ele
     * @param driver
     *            the driver
     * @throws IOException
     *             Signals that an I/O exception has occurred.
     */
    public void executeSubmit(final WebElement ele, final RemoteWebDriver driver) throws IOException {
        mavunoUtilities.scrollElementForIE(ele, driver);
        ele.submit();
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

}
