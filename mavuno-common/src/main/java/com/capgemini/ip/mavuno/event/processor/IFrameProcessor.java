package com.capgemini.ip.mavuno.event.processor;

import org.openqa.selenium.WebDriver;

import com.capgemini.ip.mavuno.event.handler.EventContext;
import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.utilities.MavunoUtilitiesImpl;
/**
 * The Interface IFrameProcessor.
 */
public interface IFrameProcessor {

    /**
     * <p>
     * <b> TODO : Insert description of the method's responsibility/role. </b>
     * </p>
     *
     * @param eventContext the event context
     * @throws MavunoException the mavuno exception
     */
    void switchToIFrame(EventContext eventContext) throws MavunoException;

    /**
     * Switch to default content.
     *
     * @param eventContext the event context
     * @throws MavunoException the mavuno exception
     */
    void switchToDefaultContent(EventContext eventContext) throws MavunoException;

    /**
     * Switch to i frame.
     *
     * @param xpath the xpath
     * @param driver the driver
     * @param mavunoUtilitiesImpl the mavuno utilities impl
     * @return the string[]
     * @throws MavunoException the mavuno exception
     */
    String[] switchToIFrame(String xpath, WebDriver driver, MavunoUtilitiesImpl mavunoUtilitiesImpl) throws MavunoException;

    /**
     * Switch to default content.
     *
     * @param driver the driver
     * @throws MavunoException the mavuno exception
     */
    void switchToDefaultContent(WebDriver driver) throws MavunoException;

}
