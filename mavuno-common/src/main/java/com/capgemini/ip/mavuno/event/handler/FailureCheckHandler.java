/**
 *
 */
package com.capgemini.ip.mavuno.event.handler;

import java.util.Map;
import java.util.Map.Entry;

import org.apache.log4j.Logger;

import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.constants.ExceptionConstants;
import com.capgemini.ip.mavuno.service.enums.EventEnum;

/**
 * The Class FailureChecktHandler.
 *
 * @author tumitra
 */
public class FailureCheckHandler implements EventHandler {

    /** The logger. */
    private final Logger logger = Logger.getLogger(FailureCheckHandler.class);

    /** The common message. */
    private final String commonMessage = "Failure check condition not satisfied, allowing further execution.";

    /** The common err message. */
    private final String commonErrMessage = "Failure check condition satisfied, not allowing further execution.";

    /*
     * (non-Javadoc)
     *
     * @see
     * com.capgemini.ip.mavuno.handler.EventHandler#handleEvent(com.capgemini
     * .ip.mavuno.handler.EventContext)
     */

    @Override
    public void handleEvent(final EventContext eventContext) throws MavunoException {
        eventContext.setTakeScreenShot(false);
        final Map<Integer, Result> resultMap = eventContext.getResultMap();
        int tollCount = 1;
        int stepsFailedCount = 0;
        try {
            tollCount = Integer.parseInt(eventContext.getSearchData());
        } catch (final NumberFormatException ne) {
            logger.error(ne);
        }
        for (final Entry<Integer, Result> entry : resultMap.entrySet()) {
            if (!entry.getValue().getStatus().equalsIgnoreCase("Pass")) {
                stepsFailedCount++;
            }
        }

        if (stepsFailedCount >= tollCount) {
            eventContext.getResultMap().put(eventContext.getStep(), new Result("Pass", commonErrMessage));
            logger.info(commonErrMessage);
            throw new MavunoException(ExceptionConstants.TOLL_EXCEPTION_CODE, ExceptionConstants.TOLL_EXCEPTION_MESSAGE);
        } else {
            eventContext.getResultMap().put(eventContext.getStep(), new Result("Pass", commonMessage));
            logger.info(commonMessage);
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
        if (eventContext.getEventEnum().equals(EventEnum.tollcheck)) {
            return true;
        }
        return false;
    }
}
