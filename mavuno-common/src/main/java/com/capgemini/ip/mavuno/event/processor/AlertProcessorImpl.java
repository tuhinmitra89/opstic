package com.capgemini.ip.mavuno.event.processor;

import java.util.Map;

import org.apache.log4j.Logger;
import org.openqa.selenium.Alert;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.capgemini.ip.mavuno.event.handler.EventContext;
import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;

/**
 * The Class AlertProcessorImpl.
 *
 * @author marathod
 */
public class AlertProcessorImpl implements AlertProcessor {

    /** The logger. */
    private final Logger logger = Logger.getLogger(AlertProcessorImpl.class);

    /**
     * Checks if is alert present.
     *
     * @param alertData
     *            the alert data
     * @return true, if is alert present
     */
    private boolean isAlertPresent(final String alertData) {
        if (alertData != null) {
            if (alertData.startsWith(KeyConstants.MAVUNO_ALERT)) {
                return true;
            }
        }
        return false;
    }

    /*
     * (non-Javadoc)
     * 
     * @see
     * com.capgemini.ip.mavuno.event.processor.AlertProcessor#process(com.capgemini
     * .ip.mavuno.event.handler.EventContext)
     */
    @Override
    public void process(final EventContext eventContext) throws MavunoException {
        String alertData = eventContext.getAlertText();
        final RemoteWebDriver driver = eventContext.getWebDriver();
        final Integer step = eventContext.getStep();
        final Map<Integer, Result> resultMap = eventContext.getResultMap();
        try {

            Result result = null;
            String status = "Pass";
            String message = "";

            if (isAlertPresent(alertData)) {
                alertData = alertData.substring(alertData.indexOf('{') + 1, alertData.indexOf('}'));
                final Alert alert = driver.switchTo().alert();
                final String alertMsg = alert.getText();
                this.logger.info("Found Alert for step " + step + " Message " + alertMsg);

                if (eventContext.getResultMap().get(step) != null) {
                    result = resultMap.get(step);
                    status = result.getStatus();
                    message = result.getMessage();
                }

                if (alertMsg.equals(alertData)) {
                    resultMap.put(step, new Result(status, message + ", Alert Message Matched."));
                } else {
                    resultMap.put(step, new Result(status, message + ", Found another Message as '" + alertMsg + "'."));
                }
                if (eventContext.getAlertType().toString().equalsIgnoreCase("accept")) {
                    alert.accept();
                } else if (eventContext.getAlertType().toString().equalsIgnoreCase("dismiss")) {
                    alert.dismiss();
                }
            }
        } catch (final Exception e) {
            this.logger.error(e);
        }
    }

}
