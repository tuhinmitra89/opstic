package com.capgemini.ip.mavuno.event.handler;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebElement;

import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.enums.EventEnum;

/**
 * The Class TabHandler.
 */
public class TabHandler implements EventHandler {

    /** The logger. */
    private final Logger logger = Logger.getLogger(TabHandler.class);

    /** The common err message. */
    private final String commonErrMessage = "Unable to execute Tab event";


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
            final WebElement webElement = eventContext.getWebElement();
            if (webElement != null) {
                webElement.sendKeys("\uE004");
                isSuccess = true;
            }
            if (isSuccess) {
                eventContext.getResultMap().put(eventContext.getStep(), new Result("Pass", "Tab event executed Successfully"));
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
     * @see com.capgemini.ip.mavuno.event.handler.EventHandler#isExecutableEvent
     * (com.capgemini.ip.mavuno.event.handler.EventContext)
     */
    @Override
    public boolean isExecutableEvent(final EventContext eventContext) throws MavunoException {
        if (eventContext.getEventEnum().equals(EventEnum.presstabkey)) {
            return true;
        }
        return false;
    }

}
