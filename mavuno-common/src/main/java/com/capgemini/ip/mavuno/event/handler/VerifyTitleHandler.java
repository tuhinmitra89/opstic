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
public class VerifyTitleHandler implements EventHandler {

    /*
     * (non-Javadoc)
     * 
     * @see
     * com.capgemini.ip.mavuno.handler.EventHandler#handleEvent(com.capgemini
     * .ip.mavuno.handler.EventContext)
     */
    public void handleEvent(EventContext eventContext) throws MavunoException {
        // TODO Auto-generated method stub
        RemoteWebDriver driver = eventContext.getWebDriver();
        String actualTitle = driver.getTitle().trim();
        String expectedTitle = eventContext.getSearchData();
        if (actualTitle.equalsIgnoreCase(expectedTitle.trim())) {
            eventContext.getResultMap().put(eventContext.getStep(), new Result("Pass", "Actual title is same as expected title."));
        } else {
            eventContext.getResultMap().put(eventContext.getStep(), new Result("Fail", "Actual title is not as expected title."));
        }


    }

    /*
     * (non-Javadoc)
     * 
     * @see
     * com.capgemini.ip.mavuno.handler.EventHandler#isExecutableEvent(com.capgemini
     * .ip.mavuno.handler.EventContext)
     */
    public boolean isExecutableEvent(EventContext eventContext) throws MavunoException {
        if (eventContext.getEventEnum().equals(EventEnum.verifytitle)) {
            return true;
        }
        return false;
    }

}
