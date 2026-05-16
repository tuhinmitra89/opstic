package com.capgemini.ip.mavuno.event.handler;

import org.apache.log4j.Logger;
import org.openqa.selenium.remote.BrowserType;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.capgemini.ip.mavuno.exception.MavunoException;

/**
 * The Class SecurityCertificateHandler.
 */
public class SecurityCertificateHandler implements EventHandler {

    /** The logger. */
    private final Logger logger = Logger.getLogger(SecurityCertificateHandler.class);

    /** The common err message. */
    private final String commonErrMessage = "Unable to find the 'overridelink' element, to be clicked for proceeding.";

    /*
     * (non-Javadoc)
     * 
     * @see
     * com.capgemini.ip.mavuno.event.handler.EventHandler#handleEvent(com.capgemini
     * .ip.mavuno.event.handler.EventContext)
     */
    @Override
    public void handleEvent(final EventContext eventContext) throws MavunoException {

        logger.info("SecurityCertificateHandler.handleEvent() called.");
        eventContext.setTakeScreenShot(false);
        final RemoteWebDriver driver = eventContext.getWebDriver();
        try {
            while (true) {
                if (driver.getCapabilities().getBrowserName().equalsIgnoreCase(BrowserType.IE)
                    && driver.getTitle().equalsIgnoreCase("Certificate Error: Navigation Blocked")) {
                    logger.info("SecurityCertificateHandler --> loop executed");
                    final String script = "document.getElementById('overridelink').click();";
                    driver.navigate().to("javascript:" + script);
                } else {
                    logger.info("SecurityCertificateHandler --> break loop");
                    break;
                }
            }
        } catch (final Exception e) {
            logger.error(commonErrMessage);
            throw new MavunoException(e);
        }
        logger.info("SecurityCertificateHandler.handleEvent() finished.");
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
        logger.info("SecurityCertificateHandler isExecutableEvent not supported!!");
        return false;
    }
}
