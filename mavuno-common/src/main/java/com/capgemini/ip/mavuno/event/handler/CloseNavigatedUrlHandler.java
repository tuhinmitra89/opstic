package com.capgemini.ip.mavuno.event.handler;

import org.openqa.selenium.remote.RemoteWebDriver;

import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.enums.EventEnum;

/**
 * <p>
 * <b> TODO : Insert description of the class's responsibility/role. </b>
 * </p>
 */
public class CloseNavigatedUrlHandler implements EventHandler {

    /*
     * (non-Javadoc)
     * 
     * @see
     * com.capgemini.ip.mavuno.event.handler.EventHandler#handleEvent(com.capgemini
     * .ip.mavuno.event.handler.EventContext)
     */
    public void handleEvent(final EventContext eventContext) throws MavunoException {
        // TODO Auto-generated method stub
        final RemoteWebDriver driver = eventContext.getWebDriver();
        String parentHandler = null;
        try {
            driver.close();
            int size = eventContext.getPreviousWindow().size();
            // Since indexing starts from 0 to n-1 we have to subtract 2 from
            // size to find the right index above the last child window
            size = size - 2;
            if (size >= 0) {
                parentHandler = eventContext.getPreviousWindow().get(size);
            }
        } catch (final Exception e) {
            int size = eventContext.getPreviousWindow().size();
            // Since indexing starts from 0 to n-1 we have to subtract 2 from
            // size to find the right index above the last child window
            size = size - 2;
            if (size >= 0) {
                parentHandler = eventContext.getPreviousWindow().get(size);
            }
        }
        if (parentHandler != null) {
            driver.switchTo().window(parentHandler);

            // remove the child window handler from list
            eventContext.getPreviousWindow().remove(eventContext.getPreviousWindow().size() - 1);
            eventContext.getResultMap().put(eventContext.getStep(), new Result("Pass", "Focus moved to referred window."));
        } else {
            eventContext.getResultMap().put(eventContext.getStep(), new Result("Fail", "Could not move to referred window."));
        }
    }

    /*
     * (non-Javadoc)
     * 
     * @see
     * com.capgemini.ip.mavuno.event.handler.EventHandler#isExecutableEvent
     * (com.capgemini.ip.mavuno.event.handler.EventContext)
     */
    public boolean isExecutableEvent(final EventContext eventContext) throws MavunoException {
        // TODO Auto-generated method stub
        if (eventContext.getEventEnum().equals(EventEnum.closenavigatedurl)) {
            return true;
        }
        return false;
    }

}
