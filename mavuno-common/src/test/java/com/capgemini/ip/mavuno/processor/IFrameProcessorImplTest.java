package com.capgemini.ip.mavuno.processor;

import org.easymock.EasyMock;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver.TargetLocator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.capgemini.ip.mavuno.event.handler.EventContext;
import com.capgemini.ip.mavuno.event.processor.IFrameProcessorImpl;
import com.capgemini.ip.mavuno.service.enums.ElementAttributeEnum;
import com.capgemini.ip.mavuno.utilities.MavunoUtilities;
import com.capgemini.ip.mavuno.utilities.MavunoUtilitiesImpl;

public class IFrameProcessorImplTest {

    private RemoteWebDriver driver;
    private MavunoUtilities mavunoUtilities;
    private EventContext eventContext;
    private IFrameProcessorImpl iframeProcessorImpl;
    private WebElement webElement;
    private final String[] formattedXpath = new String[2];
    private TargetLocator targetLocator;
    private MavunoUtilitiesImpl mavunoUtilitiesImpl;

    @Before
    public void setUp() throws Exception {

        driver = EasyMock.createMock(RemoteWebDriver.class);
        webElement = EasyMock.createMock(WebElement.class);
        targetLocator = EasyMock.createMock(TargetLocator.class);
        mavunoUtilitiesImpl = EasyMock.createMock(MavunoUtilitiesImpl.class);

        iframeProcessorImpl = new IFrameProcessorImpl();

        eventContext = new EventContext();
        eventContext.setSearchValue("IFRAMERUN");
        eventContext.setElementAttributeEnum(ElementAttributeEnum.path);
        eventContext.setWebDriver(driver);
        eventContext.setFrameFlag(true);

        mavunoUtilities = EasyMock.createMock(MavunoUtilities.class);
        formattedXpath[0] = "formattedXpath";
        formattedXpath[1] = "elementPath";

        iframeProcessorImpl.setMavunoUtilities(mavunoUtilities);


    }

    @Test
    public void testIFrameProcessorImpl() throws Exception {

        EasyMock.expect(mavunoUtilities.buildXpathForIFrame("IFRAMERUN")).andReturn(formattedXpath);

        EasyMock.expect(mavunoUtilities.findElementByXpath("formattedXpath", driver, eventContext)).andReturn(webElement);

        EasyMock.expect(driver.switchTo()).andReturn(targetLocator);

        EasyMock.expect(targetLocator.frame(webElement)).andReturn(driver);

        EasyMock.replay(driver, mavunoUtilities, webElement, targetLocator);

        iframeProcessorImpl.switchToIFrame(eventContext);

        EasyMock.verify(driver, mavunoUtilities, webElement, targetLocator);


    }

    @Test
    public void testSwitchToIFrame() throws Exception {

        EasyMock.expect(mavunoUtilitiesImpl.buildXpathForIFrame("HTML/BODY[1]/DIV[1]/INPUT[1]")).andReturn(formattedXpath);

        EasyMock.replay(mavunoUtilitiesImpl, driver);

        final String[] xpathValue = iframeProcessorImpl.switchToIFrame("HTML/BODY[1]/DIV[1]/INPUT[1]", driver, mavunoUtilitiesImpl);

        EasyMock.verify(driver, mavunoUtilitiesImpl);

        Assert.assertNotNull(xpathValue);

        Assert.assertEquals(xpathValue[0], "formattedXpath");

        Assert.assertEquals(xpathValue[1], "elementPath");

    }

    @Test
    public void testSwitchToDefaultContent() throws Exception {

        EasyMock.expect(driver.switchTo()).andReturn(targetLocator);

        EasyMock.expect(targetLocator.defaultContent()).andReturn(driver);

        EasyMock.replay(driver, targetLocator);

        iframeProcessorImpl.switchToDefaultContent(eventContext);

        EasyMock.verify(driver, targetLocator);
    }

    @Test
    public void testSwitchToDefaultContentWithDriver() throws Exception {

        EasyMock.expect(driver.switchTo()).andReturn(targetLocator);

        EasyMock.expect(targetLocator.defaultContent()).andReturn(driver);

        EasyMock.replay(driver, targetLocator);

        iframeProcessorImpl.switchToDefaultContent(driver);

        EasyMock.verify(driver, targetLocator);
    }
}
