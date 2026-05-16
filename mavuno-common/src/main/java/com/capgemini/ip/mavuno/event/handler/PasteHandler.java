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
public class PasteHandler implements EventHandler {

    /** The logger. */
    private final Logger logger = Logger.getLogger(PasteHandler.class);

    /** The common err message. */
    private final String commonErrMessage = "Unable to paste text to element ";

    /*
     * (non-Javadoc)
     *
     * @see
     * com.capgemini.ip.mavuno.handler.EventHandler#handleEvent(com.capgemini
     * .ip.mavuno.handler.EventContext)
     */

    @Override
    public void handleEvent(final EventContext eventContext) throws MavunoException {
        boolean flag = true;
        try {
            eventContext.setTakeScreenShot(eventContext.isScreenshotRequired());
            final String searchData = eventContext.getSearchData();
            String data = eventContext.getClipboard().get(searchData);
            if (data == null) {
                data = "";
            }
            final WebElement webElement = eventContext.getWebElement();
            if (webElement != null) {
                enterTextValue(webElement, data);
            } else {
                flag = false;
                eventContext.getResultMap().put(eventContext.getStep(), new Result("Fail", commonErrMessage));
                logger.error(commonErrMessage);
            }
        } catch (final Exception e) {
            flag = false;
            logger.error(commonErrMessage);
            eventContext.getResultMap().put(eventContext.getStep(), new Result("Fail", commonErrMessage));
            throw new MavunoException(e);
        } finally {
            if (flag) {
                eventContext.getResultMap().put(eventContext.getStep(), new Result("Pass", "Paste a value to element"));
            } else {
                eventContext.getResultMap().put(eventContext.getStep(), new Result("Fail", commonErrMessage));
                logger.error(commonErrMessage);
            }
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
        if (eventContext.getEventEnum().equals(EventEnum.paste)) {
            return true;
        }
        return false;
    }

    /**
     * Enter text value.
     *
     * @param element
     *            the element
     * @param data
     *            the data
     */
    private void enterTextValue(final WebElement element, final String data) {
        element.clear();
        element.sendKeys("");
        if (data != null && data.length() > 0) {
            element.sendKeys(data);
        }
    }

}
