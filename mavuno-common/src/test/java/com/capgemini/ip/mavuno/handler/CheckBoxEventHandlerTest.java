package com.capgemini.ip.mavuno.handler;

import java.util.HashMap;
import java.util.Map;

import org.easymock.EasyMock;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.capgemini.ip.mavuno.event.handler.CheckBoxEventHandler;
import com.capgemini.ip.mavuno.event.handler.ClickEventHandler;
import com.capgemini.ip.mavuno.event.handler.EventContext;
import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.enums.ElementAttributeEnum;
import com.capgemini.ip.mavuno.service.enums.EventEnum;
import com.capgemini.ip.mavuno.utilities.MavunoUtilities;

// TODO: Auto-generated Javadoc
/**
 * The Class CheckBoxEventHandlerTest.
 */

public class CheckBoxEventHandlerTest {

    /** The mavuno utilities. */
    private MavunoUtilities mavunoUtilities;

    /** The driver. */
    private RemoteWebDriver driver;

    /** The check box event handler. */
    private CheckBoxEventHandler checkBoxEventHandler;

    /** The web element. */
    private WebElement webElement;

    private ClickEventHandler clickEventHandler;


    /** The result map. */
    private final Map<Integer, Result> resultMap = new HashMap<Integer, Result>();


    /**
     * Sets the up.
     * 
     * @throws Exception
     *             the exception
     */
    @Before
    public void setUp() throws Exception {
        checkBoxEventHandler = new CheckBoxEventHandler();
        driver = EasyMock.createMock(RemoteWebDriver.class);
        mavunoUtilities = EasyMock.createMock(MavunoUtilities.class);
        webElement = EasyMock.createMock(WebElement.class);
        clickEventHandler = EasyMock.createMock(ClickEventHandler.class);
        checkBoxEventHandler.setClickEventHandler(clickEventHandler);
    }

    /**
     * Tear down.
     * 
     * @throws Exception
     *             the exception
     */
    @After
    public void tearDown() throws Exception {
        // Do Nothing.
    }

    /**
     * Test happy path checkbox event.
     * 
     * @throws Exception
     *             the exception
     */
    @Test
    public void testHappyPathCheckboxEvent() throws Exception {
        final EventContext eventContext = createCheckboxEventContextForHappyPathUsingXpath();
        EasyMock.expect(
            clickEventHandler.executeClick(EasyMock.anyObject(WebElement.class), EasyMock.anyObject(RemoteWebDriver.class),
                EasyMock.anyObject(EventContext.class))).andReturn(true);
        mavunoUtilities.scrollElementForIE(EasyMock.anyObject(WebElement.class), EasyMock.anyObject(RemoteWebDriver.class));
        EasyMock.expectLastCall();
        EasyMock.expect(webElement.isSelected()).andReturn(true);
        EasyMock.replay(webElement);
        EasyMock.replay(driver, mavunoUtilities);
        checkBoxEventHandler.handleEvent(eventContext);
        Assert.assertEquals(eventContext.getResultMap().get(1).getStatus(), "Pass");
        Assert.assertEquals(eventContext.getResultMap().get(1).getMessage(), "Event Perform on checkbox successfully");
    }

    /**
     * Test non happy path checkbox event.
     * 
     * @throws Exception
     *             the exception
     */
    @Test
    public void testNonHappyPathCheckboxEvent() throws Exception {
        final EventContext eventContext = createCheckboxEventContextForNonHappyPath();
        EasyMock.replay(driver);
        checkBoxEventHandler.handleEvent(eventContext);
        EasyMock.verify(driver);
        Assert.assertEquals(eventContext.getResultMap().get(0).getStatus(), "Fail");
        Assert.assertEquals(eventContext.getResultMap().get(0).getMessage(), "Unable to perform event on checkbox");
    }

    /**
     * Test happy path is executable event.
     * 
     * @throws MavunoException
     *             the mavuno exception
     */
    @Test
    public void testHappyPathIsExecutableEvent() throws MavunoException {
        final EventContext eventContext = new EventContext();
        eventContext.setEventEnum(EventEnum.checkbox);
        final Boolean isExecutableEvent = checkBoxEventHandler.isExecutableEvent(eventContext);
        Assert.assertNotNull(isExecutableEvent);
        Assert.assertEquals(isExecutableEvent, true);

    }

    /**
     * Test non happy path is executable event.
     * 
     * @throws MavunoException
     *             the mavuno exception
     */
    @Test
    public void testNonHappyPathIsExecutableEvent() throws MavunoException {
        final EventContext eventContext = new EventContext();
        eventContext.setEventEnum(EventEnum.alert);
        final Boolean isExecutableEvent = checkBoxEventHandler.isExecutableEvent(eventContext);
        Assert.assertNotNull(isExecutableEvent);
        Assert.assertEquals(isExecutableEvent, false);
    }

    /**
     * Creates the checkbox event context for happy path using xpath.
     * 
     * @return the event context
     */
    private EventContext createCheckboxEventContextForHappyPathUsingXpath() {
        final EventContext eventContext = new EventContext();
        eventContext.setFrameFlag(true);
        eventContext.setWebDriver(driver);
        eventContext.setElementAttributeEnum(ElementAttributeEnum.path);
        eventContext.setSearchData("check");
        eventContext.setEventEnum(EventEnum.checkbox);
        eventContext.setKeyWord("checkbox");
        eventContext.setSearchValue("HTML/BODY[1]/DIV[1]/INPUT[1]");
        eventContext.setSearchBy("xpath");
        eventContext.setStep(new Integer(1));
        eventContext.setResultMap(resultMap);
        eventContext.setWebElement(webElement);
        return eventContext;
    }


    /**
     * Creates the checkbox event context for non happy path.
     * 
     * @return the event context
     */
    private EventContext createCheckboxEventContextForNonHappyPath() {
        final EventContext eventContext = new EventContext();
        eventContext.setFrameFlag(false);
        eventContext.setWebDriver(driver);
        eventContext.setElementAttributeEnum(ElementAttributeEnum.path);
        eventContext.setSearchData("uncheck");
        eventContext.setEventEnum(EventEnum.checkbox);
        eventContext.setKeyWord("checkbox");
        eventContext.setSearchValue("HTML/BODY[1]/DIV[1]/INPUT[1]");
        eventContext.setSearchBy("xpath");
        eventContext.setStep(new Integer(0));
        eventContext.setResultMap(resultMap);
        eventContext.setWebElement(null);
        return eventContext;
    }
}
