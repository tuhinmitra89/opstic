package com.capgemini.ip.mavuno.processor;

import java.io.File;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.easymock.EasyMock;
import org.junit.Before;
import org.junit.Ignore;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.remote.BrowserType;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.powermock.api.easymock.PowerMock;
import org.powermock.core.classloader.annotations.PrepareForTest;
import org.powermock.modules.junit4.PowerMockRunner;

import com.capgemini.ip.mavuno.event.handler.EventContext;
import com.capgemini.ip.mavuno.event.processor.ScreenShotProcessorImpl;
import com.capgemini.ip.mavuno.utilities.MavunoUtilities;
import com.capgemini.ip.mavuno.utilities.WebPageSnap;

@Ignore
@RunWith(PowerMockRunner.class)
@PrepareForTest({ScreenShotProcessorImpl.class, File.class})
public class ScreenShotProcessorImplTest {
    private RemoteWebDriver driver;
    private ScreenShotProcessorImpl screenShotProcessorImpl;
    private final Set<String> windowHandlers = new HashSet<String>();
    private MavunoUtilities mavunoUtilities;
    private File file1, parentFile;
    private Capabilities capabilities;
    private WebPageSnap webPageSnap;

    @Before
    public void setUp() throws Exception {
        screenShotProcessorImpl = new ScreenShotProcessorImpl();
        mavunoUtilities = EasyMock.createMock(MavunoUtilities.class);
        driver = EasyMock.createMock(RemoteWebDriver.class);
        capabilities = EasyMock.createMock(Capabilities.class);
        windowHandlers.add("window1");
        windowHandlers.add("window2");
        file1 = PowerMock.createMock(File.class);
        parentFile = PowerMock.createMock(File.class);
        webPageSnap = EasyMock.createMock(WebPageSnap.class);
        screenShotProcessorImpl.setWebPageSnap(webPageSnap);
        screenShotProcessorImpl.setMavunoUtilities(mavunoUtilities);

    }

    @Test
    public void testHappyPathForScreenShotProcessor() throws Exception {

        final EventContext eventContext = verifyScreenShotProcessorForHappyPath();

        mavunoUtilities.delay(50, TimeUnit.MILLISECONDS);

        EasyMock.expectLastCall();

        EasyMock.expect(
            ((JavascriptExecutor) driver)
                .executeScript("try{document.documentElement.style.overflow = 'hidden';document.body.scroll = 'no';}catch(e){} "))
            .andReturn(true);

        PowerMock.expectNew(
            File.class,
            "screenshotpath" + File.separator + "results" + File.separator + "screenshot" + File.separator
                + "Scroll_TestCase_stepscroll.png").andReturn(file1);

        EasyMock.expect(file1.getParentFile()).andReturn(parentFile).anyTimes();

        EasyMock.expect(parentFile.exists()).andReturn(false);

        EasyMock.expect(parentFile.mkdirs()).andReturn(true);

        EasyMock.expect(((JavascriptExecutor) driver).executeScript("try{window.scrollTo(0,0)}catch(e){}")).andReturn(true);

        mavunoUtilities.delay(50, TimeUnit.MILLISECONDS);

        EasyMock.expectLastCall();

        EasyMock.expect(driver.getCapabilities()).andReturn(capabilities);

        EasyMock.expect(capabilities.getBrowserName()).andReturn(BrowserType.CHROME);

        webPageSnap.GetEntireScreenshot(driver, "screenshotpath" + File.separator + "results" + File.separator + "screenshot"
            + File.separator + "Scroll_TestCase_stepscroll.png");

        EasyMock.expectLastCall();

        EasyMock.expect(
            ((JavascriptExecutor) driver)
                .executeScript("try{document.documentElement.style.overflow = 'auto';document.body.scroll = 'yes';}catch(e){}"))
            .andReturn(true);

        PowerMock.replay(parentFile, File.class);

        PowerMock.replay(file1);

        EasyMock.replay(driver, mavunoUtilities, capabilities, webPageSnap);

        screenShotProcessorImpl.captureScreenShot(eventContext);

        PowerMock.verify(parentFile, File.class);

        PowerMock.verify(file1);

        EasyMock.verify(driver, mavunoUtilities, capabilities, webPageSnap);

    }

    private EventContext verifyScreenShotProcessorForHappyPath() {
        final EventContext eventContext = new EventContext();
        eventContext.setWebDriver(driver);
        eventContext.setScreenshotpath("screenshotpath");
        eventContext.setWindowHandlers(windowHandlers);
        eventContext.setCurrentWindowHandlers(windowHandlers);
        eventContext.setStep(new Integer(9));
        eventContext.setTakeScreenShot(true);
        eventContext.setScroll(true);
        eventContext.setScrollStep("scroll");
        eventContext.setTestcaseName("Scroll_TestCase");
        return eventContext;
    }

}
