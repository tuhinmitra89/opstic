package com.capgemini.ip.mavuno.handler;

import java.util.HashMap;
import java.util.Map;

import org.easymock.EasyMock;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Ignore;
import org.junit.Test;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.capgemini.ip.mavuno.event.handler.EventContext;
import com.capgemini.ip.mavuno.event.handler.VerifyElementTextPresentHandler;
import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.mock.MockWebElement;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.enums.ElementAttributeEnum;
import com.capgemini.ip.mavuno.service.enums.EventEnum;
import com.capgemini.ip.mavuno.utilities.MavunoUtilities;

public class VerifyElementTextPresentHandlerTest {
    private RemoteWebDriver driver;
    private VerifyElementTextPresentHandler verifyElementTextPresentHandler;
    private final Map<Integer, Result> resultMap = new HashMap<Integer, Result>();
    private MockWebElement webElement;
    private MavunoUtilities mavunoUtilities;
    Map<String, String> attributeMap = new HashMap<String, String>();


    @Before
    public void setUp() throws Exception {
        verifyElementTextPresentHandler = new VerifyElementTextPresentHandler();
        driver = EasyMock.createMock(RemoteWebDriver.class);
        mavunoUtilities = EasyMock.createMock(MavunoUtilities.class);
        webElement = new MockWebElement();
        verifyElementTextPresentHandler.setMavunoUtilities(mavunoUtilities);
    }

    @Test
    public void testHappyPathForVerifyElementTextContain() throws Exception {

        final EventContext eventContext = verifyTextContainHandlerForHappyPath();

        webElement.setText("expectedText");

        EasyMock.expect(mavunoUtilities.removeEncodedText(eventContext.getSearchData(), driver)).andReturn("expectedText");

        EasyMock.expect(mavunoUtilities.getTextbyJS(webElement, driver)).andReturn("actualTextByJS");

        EasyMock.replay(driver, mavunoUtilities);

        verifyElementTextPresentHandler.handleEvent(eventContext);

        EasyMock.verify(driver, mavunoUtilities);

        Assert.assertNotNull(eventContext.getResultMap());

        Assert.assertEquals(eventContext.getResultMap().get(1).getStatus(), "Pass");

        Assert.assertEquals(eventContext.getResultMap().get(1).getMessage(), "Text matches with  expectedText");


    }

    @Test
    public void testNonHappyPathForVerifyElementTextContain() throws Exception {

        final EventContext eventContext = verifyTextContainHandlerForHappyPath();

        webElement.setText("WebElement_Text");

        EasyMock.expect(mavunoUtilities.removeEncodedText(eventContext.getSearchData(), driver)).andReturn("expectedText");

        EasyMock.expect(mavunoUtilities.getTextbyJS(webElement, driver)).andReturn("actualTextByJS");

        EasyMock.replay(driver, mavunoUtilities);

        verifyElementTextPresentHandler.handleEvent(eventContext);

        EasyMock.verify(driver, mavunoUtilities);

        Assert.assertNotNull(eventContext.getResultMap());

        Assert.assertEquals(eventContext.getResultMap().get(1).getStatus(), "Fail");

        Assert.assertEquals(eventContext.getResultMap().get(1).getMessage(),
            "Recorded text is: expectedText and retrived text is:WebElement_Text");


    }

    @Test
    public void testVerifyElementTextContainForTextByJS() throws Exception {

        final EventContext eventContext = verifyTextContainHandlerForHappyPath();

        webElement.setText("aabc");

        EasyMock.expect(mavunoUtilities.removeEncodedText(eventContext.getSearchData(), driver)).andReturn("actualTextByJS");

        EasyMock.expect(mavunoUtilities.getTextbyJS(webElement, driver)).andReturn("actualTextByJS");

        EasyMock.replay(driver, mavunoUtilities);

        verifyElementTextPresentHandler.handleEvent(eventContext);

        EasyMock.verify(driver, mavunoUtilities);

        Assert.assertNotNull(eventContext.getResultMap());

        Assert.assertEquals(eventContext.getResultMap().get(1).getStatus(), "Pass");

        Assert.assertEquals(eventContext.getResultMap().get(1).getMessage(), "Text matches with actualTextByJS");


    }

    @Ignore
    @Test(expected = MavunoException.class)
    public void testVerifyElementTextContainForException() throws Exception {

        final EventContext eventContext = verifyTextContainHandlerForHappyPath();

        EasyMock.expect(mavunoUtilities.removeEncodedText(eventContext.getSearchData(), driver)).andReturn("actualTextByJS");

        EasyMock.expect(mavunoUtilities.getTextbyJS(webElement, driver)).andReturn("actualTextByJS");

        EasyMock.replay(driver, mavunoUtilities);

        verifyElementTextPresentHandler.handleEvent(eventContext);

        EasyMock.verify(driver, mavunoUtilities);

        Assert.assertNotNull(eventContext.getResultMap());


    }

    @Test
    public void testHappyPathIsExecutableEvent() throws MavunoException {
        final EventContext eventContext = new EventContext();
        eventContext.setEventEnum(EventEnum.verifyelementtextpresent);
        final Boolean isExecutableEvent = verifyElementTextPresentHandler.isExecutableEvent(eventContext);
        Assert.assertNotNull(isExecutableEvent);
        Assert.assertEquals(isExecutableEvent, true);

    }

    @Test
    public void testNonHappyPathIsExecutableEvent() throws MavunoException {
        final EventContext eventContext = new EventContext();
        eventContext.setEventEnum(EventEnum.alert);
        final Boolean isExecutableEvent = verifyElementTextPresentHandler.isExecutableEvent(eventContext);
        Assert.assertNotNull(isExecutableEvent);
        Assert.assertEquals(isExecutableEvent, false);
    }

    private EventContext verifyTextContainHandlerForHappyPath() {
        final EventContext eventContext = new EventContext();
        eventContext.setWebDriver(driver);
        eventContext.setElementAttributeEnum(ElementAttributeEnum.path);
        eventContext.setEventEnum(EventEnum.verifyelementtextpresent);
        eventContext.setKeyWord("verifyelementtextpresent");
        eventContext.setSearchData("textContain");
        eventContext.setSearchValue("HTML/BODY[1]/DIV[1]/INPUT[1]");
        eventContext.setSearchBy("xpath");
        eventContext.setStep(new Integer(1));
        eventContext.setResultMap(resultMap);
        webElement.setDisplayed(true);
        eventContext.setWebElement(webElement);
        return eventContext;
    }

}
