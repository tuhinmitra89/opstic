package com.capgemini.ip.mavuno.handler;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import org.easymock.EasyMock;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Ignore;
import org.junit.Test;
import org.openqa.selenium.WebDriver.TargetLocator;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.capgemini.ip.mavuno.event.handler.EventContext;
import com.capgemini.ip.mavuno.event.handler.GoToChildWindowHandler;
import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.mock.MockWebElement;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.enums.ElementAttributeEnum;
import com.capgemini.ip.mavuno.service.enums.EventEnum;
import com.capgemini.ip.mavuno.utilities.MavunoUtilities;

@Ignore
public class GoToChildWindowHandlerTest {

    private RemoteWebDriver driver;
    private GoToChildWindowHandler goToChildWindowHandler;
    private MockWebElement webElement;
    private final Map<Integer, Result> resultMap = new HashMap<Integer, Result>();
    private MavunoUtilities mavunoUtilities;


    @Before
    public void setUp() throws Exception {
        goToChildWindowHandler = new GoToChildWindowHandler();
        driver = EasyMock.createMock(RemoteWebDriver.class);
        webElement = new MockWebElement();
        goToChildWindowHandler.setMavunoUtilities(mavunoUtilities);
    }

    @After
    public void tearDown() throws Exception {
        // Do Nothing.
    }


    @Test
    public void testHappyPathForGoToChildWindowHandler() throws Exception {
        final EventContext eventContext = createGoToChildWindowEventContext();

        EasyMock.expect(driver.getWindowHandle()).andReturn("ChildWindow");

        final Set<String> windowHandles = new HashSet<String>();
        windowHandles.add("ParentWindow");
        windowHandles.add("ChildWindow");

        EasyMock.expect(driver.getWindowHandles()).andReturn(windowHandles);
        EasyMock.expect(driver.switchTo()).andReturn(EasyMock.createMock(TargetLocator.class));

        EasyMock.replay(driver);

        goToChildWindowHandler.handleEvent(eventContext);

        EasyMock.verify(driver);
        Assert.assertEquals(eventContext.getResultMap().get(1).getStatus(), "Pass");
        Assert.assertEquals(eventContext.getResultMap().get(1).getMessage(), "Focus moved to referred window.");

    }


    @Test
    public void testUnhappyPathGoToChildWindowHandler() throws Exception {
        final EventContext eventContext = createGoToChildWindowEventContext();

        EasyMock.expect(driver.getWindowHandle()).andReturn("ChildWindow");

        final Set<String> windowHandles = new HashSet<String>();

        EasyMock.expect(driver.getWindowHandles()).andReturn(windowHandles);
        EasyMock.expect(driver.switchTo()).andReturn(EasyMock.createMock(TargetLocator.class));

        EasyMock.replay(driver);

        goToChildWindowHandler.handleEvent(eventContext);
        Assert.assertEquals(eventContext.getResultMap().get(1).getStatus(), "Fail");
        Assert.assertEquals(eventContext.getResultMap().get(1).getMessage(), "Could not goto referred window.");

    }

    @Test
    public void testHappyPathIsExecutableEvent() throws MavunoException {
        final EventContext eventContext = new EventContext();
        eventContext.setEventEnum(EventEnum.gotochildwindow);
        final Boolean isExecutableEvent = goToChildWindowHandler.isExecutableEvent(eventContext);
        Assert.assertNotNull(isExecutableEvent);
        Assert.assertEquals(isExecutableEvent, true);

    }

    @Test
    public void testNonHappyPathIsExecutableEvent() throws MavunoException {
        final EventContext eventContext = new EventContext();
        eventContext.setEventEnum(EventEnum.alert);
        final Boolean isExecutableEvent = goToChildWindowHandler.isExecutableEvent(eventContext);
        Assert.assertNotNull(isExecutableEvent);
        Assert.assertEquals(isExecutableEvent, false);

    }


    private EventContext createGoToChildWindowEventContext() {
        final EventContext eventContext = new EventContext();
        eventContext.setWebDriver(driver);
        eventContext.setElementAttributeEnum(ElementAttributeEnum.path);
        eventContext.setEventEnum(EventEnum.gotochildwindow);
        eventContext.setKeyWord("gotochildwindow");
        eventContext.setSearchValue("HTML/BODY[1]/DIV[1]/INPUT[1]");
        eventContext.setSearchBy("xpath");
        eventContext.setStep(new Integer(1));
        eventContext.setResultMap(resultMap);
        eventContext.setWebElement(webElement);
        eventContext.setPreviousWindow(new ArrayList<String>());
        eventContext.setWaitTime(1);
        return eventContext;
    }

}
