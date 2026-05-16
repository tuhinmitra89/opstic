package com.capgemini.ip.mavuno.handler;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import org.easymock.EasyMock;
import org.easymock.EasyMockSupport;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver.Navigation;
import org.openqa.selenium.WebDriver.Options;
import org.openqa.selenium.WebDriver.TargetLocator;
import org.openqa.selenium.WebDriver.Window;
import org.openqa.selenium.remote.BrowserType;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.capgemini.ip.mavuno.event.handler.EventContext;
import com.capgemini.ip.mavuno.event.handler.NavigateToUrlHandler;
import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.mock.MockWebElement;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.enums.ElementAttributeEnum;
import com.capgemini.ip.mavuno.service.enums.EventEnum;
import com.capgemini.ip.mavuno.utilities.MavunoUtilities;

public class NavigateToUrlHandlerTest extends EasyMockSupport {
    private RemoteWebDriver driver;
    private NavigateToUrlHandler navigateToUrlHandler;
    private MockWebElement webElement;
    private final Map<Integer, Result> resultMap = new HashMap<Integer, Result>();
    private final Set<String> tabs = new HashSet<String>();
    private MavunoUtilities mavunoUtilities;

    @Before
    public void setUp() throws Exception {
        navigateToUrlHandler = new NavigateToUrlHandler();
        driver = EasyMock.createMock(RemoteWebDriver.class);
        tabs.add("window1");
        tabs.add("window2");
        webElement = new MockWebElement();
        navigateToUrlHandler.setMavunoUtilities(mavunoUtilities);
    }

    @After
    public void tearDown() throws Exception {
        // Do Nothing.
    }

    // @Ignore
    @Test
    public void testHappyPathForNavigateToUrlHandler() throws Exception {
        final EventContext eventContext = createHappyPathForNavigatedToUrlHandler();

        final Options options = EasyMock.createMock(Options.class);
        final Window window = EasyMock.createMock(Window.class);
        final Dimension dimension = EasyMock.createMock(Dimension.class);

        EasyMock.expect(driver.manage()).andReturn(options);
        EasyMock.expect(options.window()).andReturn(window);
        EasyMock.expect(window.getSize()).andReturn(dimension);
        final String script = "window.open();";

        EasyMock.expect(((JavascriptExecutor) driver).executeScript(script)).andReturn(true);
        EasyMock.expect(driver.getWindowHandles()).andReturn(tabs);
        EasyMock.expect(driver.switchTo()).andReturn(EasyMock.createMock(TargetLocator.class));

        final Capabilities capabilities = EasyMock.createMock(Capabilities.class);
        EasyMock.expect(driver.getCapabilities()).andReturn(capabilities);
        EasyMock.expect(capabilities.getBrowserName()).andReturn(BrowserType.CHROME);

        final Navigation navigate = EasyMock.createMock(Navigation.class);
        EasyMock.expect(driver.navigate()).andReturn(navigate);
        navigate.to(EasyMock.anyObject(String.class));
        EasyMock.expectLastCall();
        EasyMock.replay(capabilities);
        EasyMock.replay(navigate);

        EasyMock.replay(window);
        EasyMock.replay(options);
        EasyMock.replay(driver);

        navigateToUrlHandler.handleEvent(eventContext);

        verifyAll();

        Assert.assertEquals(eventContext.getResultMap().get(1).getStatus(), "Pass");
        Assert.assertEquals(eventContext.getResultMap().get(1).getMessage(), "Navigated to specified URL.");

    }

    @Test
    public void testHappyPathIsExecutableEvent() throws MavunoException {
        final EventContext eventContext = new EventContext();
        eventContext.setEventEnum(EventEnum.navigatetourl);
        final Boolean isExecutableEvent = navigateToUrlHandler.isExecutableEvent(eventContext);
        Assert.assertNotNull(isExecutableEvent);
        Assert.assertEquals(isExecutableEvent, true);

    }

    @Test
    public void testNonHappyPathIsExecutableEvent() throws MavunoException {
        final EventContext eventContext = new EventContext();
        eventContext.setEventEnum(EventEnum.alert);
        final Boolean isExecutableEvent = navigateToUrlHandler.isExecutableEvent(eventContext);
        Assert.assertNotNull(isExecutableEvent);
        Assert.assertEquals(isExecutableEvent, false);

    }

    private EventContext createHappyPathForNavigatedToUrlHandler() {
        final EventContext eventContext = new EventContext();
        eventContext.setWebDriver(driver);
        eventContext.setElementAttributeEnum(ElementAttributeEnum.path);
        eventContext.setEventEnum(EventEnum.navigatetourl);
        eventContext.setKeyWord("navigatetourl");
        eventContext.setSearchValue("HTML/BODY[1]/DIV[1]/INPUT[1]");
        eventContext.setSearchBy("xpath");
        eventContext.setSearchData("navigate");
        eventContext.setStep(new Integer(1));
        eventContext.setResultMap(resultMap);
        eventContext.setWebElement(webElement);
        eventContext.setPreviousWindow(new ArrayList<String>());
        eventContext.getPreviousWindow().add("ParentWindow");
        eventContext.getPreviousWindow().add("NavigatedURLWindow");
        eventContext.setWaitTime(1);
        return eventContext;
    }
}
