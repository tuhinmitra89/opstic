package com.capgemini.ip.mavuno.event.handler;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebElement;

import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.enums.EventEnum;

/**
 * <p>
 * <b> TODO : Insert description of the class's responsibility/role. </b>
 * </p>
 */
public class VerifyElementPresentHandler implements EventHandler {

    /** The logger. */
    private final Logger logger = Logger.getLogger(VerifyElementPresentHandler.class);

    /** The common err message. */
    private final String commonErrMessage = "element not present";

    /*
     * (non-Javadoc)
     *
     * @see
     * com.capgemini.ip.mavuno.handler.EventHandler#handleEvent(com.capgemini
     * .ip.mavuno.handler.EventContext)
     */

    @Override
    public void handleEvent(final EventContext eventContext) throws MavunoException {
        // TODO Auto-generated method stub
        eventContext.setTakeScreenShot(eventContext.isScreenshotRequired());
        boolean flag = false;
        try {
            final WebElement webElement = eventContext.getWebElement();
            if (webElement != null) {
                flag = webElement.isDisplayed();
            }
            if (flag) {
                eventContext.getResultMap().put(eventContext.getStep(), new Result("Pass", "element present"));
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
        if (eventContext.getEventEnum().equals(EventEnum.verifyelementpresent)) {
            return true;
        }
        return false;
    }

}
