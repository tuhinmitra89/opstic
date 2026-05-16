package com.capgemini.ip.mavuno.handler;


import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import org.easymock.EasyMock;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Ignore;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.powermock.api.easymock.PowerMock;
import org.powermock.core.classloader.annotations.PrepareForTest;
import org.powermock.modules.junit4.PowerMockRunner;
import org.springframework.context.ApplicationContext;
import org.springframework.core.io.Resource;

import com.capgemini.ip.mavuno.event.handler.EventContext;
import com.capgemini.ip.mavuno.event.handler.ScrollHandler;
import com.capgemini.ip.mavuno.event.processor.ScreenShotProcessor;
import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.mock.MockWebElement;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.enums.EventEnum;
import com.capgemini.ip.mavuno.service.enums.ExecutorTypeEnum;
import com.capgemini.ip.mavuno.utilities.ApplicationContextProvider;
import com.capgemini.ip.mavuno.utilities.MavunoUtilities;

@Ignore
@RunWith(PowerMockRunner.class)
@PrepareForTest({ ScrollHandler.class, BufferedReader.class })
public class ScrollHandlerTest {
    private RemoteWebDriver driver;
    private ScrollHandler scrollHandler;
    private MockWebElement webElement;
    private MavunoUtilities mavunoUtilities;
    private ApplicationContextProvider applicationContextProvider;
    private ApplicationContext applicationContext;
    private Resource resource;
    private InputStream inputStream;
    private BufferedReader reader;
    private InputStreamReader inputStreamReader;
    private ScreenShotProcessor screenShotProcessor;
    private final Map<String, Long> elementMap = new HashMap<String, Long>();
    private final Set<String> windowHandles = new HashSet<String>();
    private final Map<Integer, Result> resultMap = new HashMap<Integer, Result>();

    @Before
    public void setUp() throws Exception {
        scrollHandler = new ScrollHandler();
        screenShotProcessor = EasyMock.createMock(ScreenShotProcessor.class);
        driver = EasyMock.createMock(RemoteWebDriver.class);
        mavunoUtilities = EasyMock.createMock(MavunoUtilities.class);
        applicationContextProvider = EasyMock.createMock(ApplicationContextProvider.class);
        applicationContext = EasyMock.createMock(ApplicationContext.class);
        resource = EasyMock.createMock(Resource.class);
        inputStream = EasyMock.createMock(InputStream.class);
        reader = PowerMock.createMock(BufferedReader.class);
        inputStreamReader = PowerMock.createMock(InputStreamReader.class);
        webElement = new MockWebElement();
        elementMap.put("selenium_clientHeight", 10L);
        elementMap.put("selenium_scrollHeight", 7L);
        elementMap.put("selenium_scrollTop", 5L);
        elementMap.put("k", 3L);
        windowHandles.add("window1");
        final Result result1, result2;
        result1 = new Result("Pass", "Scrolled element successfully");
        result2 = new Result("Fail", "Unable Scroll element ");
        resultMap.put(1, result1);
        resultMap.put(2, result2);
        scrollHandler.setScreenShotProcessor(screenShotProcessor);
        scrollHandler.setMavunoUtilities(mavunoUtilities);
        scrollHandler.setApplicationContextProvider(applicationContextProvider);
    }

    @Test
    public void testHappyPathForScrollHandler() throws Exception {

        final EventContext eventContext = verifyScrollHandlerForHappyPath();

        EasyMock.expect(applicationContextProvider.getApplicationContext()).andReturn(applicationContext);

        EasyMock.expect(applicationContext.getResource(EasyMock.anyString())).andReturn(resource);

        EasyMock.expect(resource.getInputStream()).andReturn(inputStream).anyTimes();

        PowerMock.expectNew(InputStreamReader.class, inputStream).andReturn(inputStreamReader);

        PowerMock.expectNew(BufferedReader.class, inputStreamReader).andReturn(reader);

        EasyMock.expect(reader.readLine()).andReturn("a");

        EasyMock.expect(reader.readLine()).andReturn(null);

        reader.close();

        PowerMock.expectLastCall();

        final String injectionScript = "a elementIdForSelinium = arguments[0]; getScrollValues(); return selenium_parameterMap;";

        EasyMock.expect(((JavascriptExecutor) driver).executeScript(injectionScript, webElement)).andReturn(elementMap);

        EasyMock.expect(
            ((JavascriptExecutor) driver).executeScript("arguments[0].parentNode.parentNode.parentNode.parentNode.scrollTop =5;",
                webElement)).andReturn(true);

        EasyMock.expect(driver.getWindowHandles()).andReturn(windowHandles);


        screenShotProcessor.captureScreenShot(eventContext);

        EasyMock.expectLastCall();

        EasyMock.replay(driver, mavunoUtilities, applicationContextProvider, applicationContext, resource, inputStream);

        PowerMock.replay(reader, BufferedReader.class);

        PowerMock.replay(inputStreamReader, InputStreamReader.class);

        scrollHandler.handleEvent(eventContext);

        EasyMock.verify(driver, mavunoUtilities, applicationContextProvider, applicationContext, resource, inputStream);

        PowerMock.verify(reader);

        PowerMock.verify(inputStreamReader);

        Assert.assertNotNull(resultMap);

        Assert.assertEquals(eventContext.getResultMap().get(1).getStatus(), "Pass");

        Assert.assertEquals(eventContext.getResultMap().get(1).getMessage(), "Scrolled element successfully");

    }

    @Test
    public void testNonHappyPathForScrollHandler() throws Exception {

        final EventContext eventContext = verifyNonHappyScrollHandlerForHappyPath();

        scrollHandler.handleEvent(eventContext);

        Assert.assertNotNull(resultMap);

        Assert.assertEquals(eventContext.getResultMap().get(2).getStatus(), "Fail");

        Assert.assertEquals(eventContext.getResultMap().get(2).getMessage(), "Unable Scroll element ");

    }

    @Test
    public void testHappyPathIsExecutableEvent() throws MavunoException {
        final EventContext eventContext = new EventContext();
        eventContext.setEventEnum(EventEnum.scroll);
        final Boolean isExecutableEvent = scrollHandler.isExecutableEvent(eventContext);
        Assert.assertNotNull(isExecutableEvent);
        Assert.assertEquals(isExecutableEvent, true);

    }

    @Test
    public void testNonHappyPathIsExecutableEvent() throws MavunoException {
        final EventContext eventContext = new EventContext();
        eventContext.setEventEnum(EventEnum.alert);
        final Boolean isExecutableEvent = scrollHandler.isExecutableEvent(eventContext);
        Assert.assertNotNull(isExecutableEvent);
        Assert.assertEquals(isExecutableEvent, false);

    }

    private EventContext verifyScrollHandlerForHappyPath() {
        final EventContext eventContext = new EventContext();
        eventContext.setWebDriver(driver);
        eventContext.setEventEnum(EventEnum.scroll);
        eventContext.setScreenshotpath("screenshotpath");
        eventContext.setTestcaseName("Scroll_TestCase");
        eventContext.setStep(new Integer(9));
        eventContext.setResultMap(resultMap);
        eventContext.setExecutorTypeEnum(ExecutorTypeEnum.TEST_SCRIPT_TYPE_FUNCTIONAL);
        webElement.setDisplayed(true);
        eventContext.setWebElement(webElement);
        return eventContext;
    }

    private EventContext verifyNonHappyScrollHandlerForHappyPath() {
        final EventContext eventContext = new EventContext();
        eventContext.setWebDriver(driver);
        eventContext.setEventEnum(EventEnum.scroll);
        eventContext.setScreenshotpath("screenshotpath");
        eventContext.setTestcaseName("Scroll_TestCase");
        eventContext.setStep(new Integer(9));
        eventContext.setResultMap(resultMap);
        eventContext.setExecutorTypeEnum(ExecutorTypeEnum.TEST_SCRIPT_TYPE_FUNCTIONAL);
        webElement.setDisplayed(true);
        eventContext.setWebElement(null);
        return eventContext;
    }
}
