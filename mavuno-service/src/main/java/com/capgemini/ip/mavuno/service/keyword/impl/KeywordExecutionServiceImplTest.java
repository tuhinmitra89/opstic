package com.capgemini.ip.mavuno.service.keyword.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.easymock.EasyMock;
import org.junit.Before;
import org.junit.Ignore;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.powermock.api.mockito.PowerMockito;
import org.powermock.core.classloader.annotations.PrepareForTest;
import org.powermock.modules.junit4.PowerMockRunner;

import com.capgemini.ip.mavuno.service.bean.node.TestStep;

/**
 * The Class KeywordExecutionServiceImplTest.
 */
@Ignore
@RunWith(PowerMockRunner.class)
@PrepareForTest(By.class)
public class KeywordExecutionServiceImplTest {

    /** The driver. */
    private WebDriver driver;

    /** The test step. */
    private TestStep testStep;

    /** The web element. */
    private WebElement webElement;

    /** The by. */
    private By by;

    /** The list wb elements. */
    List<WebElement> listWbElements = new ArrayList<WebElement>();

    /** The key map. */
    Map<String, String> keyMap = new HashMap<String, String>();

    /** The id. */
    String id = "1";

    /** The keyword execution service impl. */
    private KeywordExecutionServiceImpl keywordExecutionServiceImpl;

    /**
     * Sets the up.
     */
    @Before
    public void setUp() {
        driver = EasyMock.createMock(WebDriver.class);
        by = EasyMock.createMock(By.class);
        webElement = EasyMock.createMock(WebElement.class);
        testStep = EasyMock.createMock(TestStep.class);
        // keywordExecutionServiceImpl = new KeywordExecutionServiceImpl();
        testStep.setId("1");
        listWbElements.add(webElement);
        keyMap.put("1", "Jan");
        keyMap.put("2", "Feb");
    }

    /**
     * Test get step details.
     *
     * @throws Exception
     *             the exception
     */
    @Test
    public void testGetStepDetails() throws Exception {
        final KeywordExecutionServiceImpl keywordExecutionServiceImpl = EasyMock
            .createMockBuilder(KeywordExecutionServiceImpl.class)
            .addMockedMethod(KeywordExecutionServiceImpl.class.getDeclaredMethod("getStepDetails", TestStep.class, WebDriver.class))
            .createMock();
        EasyMock.expect(testStep.getId()).andReturn(id);
        PowerMockito.mockStatic(By.class);
        PowerMockito.when(By.id(id)).thenReturn(by);
        // By by = EasyMock.createMock(By.class);
        // EasyMock.expect(By.id(EasyMock.anyString())).andReturn(EasyMock.anyObject(By.class));
        EasyMock.expect(driver.findElements(by)).andReturn(listWbElements);
        EasyMock.expect(keywordExecutionServiceImpl.getStepDetails(testStep, driver)).andReturn(keyMap);
        EasyMock.replay(driver, testStep, by, webElement, keywordExecutionServiceImpl);

        // keywordExecutionServiceImpl.getStepDetails(testStep, driver);
        // PowerMock.replay(By.class);
        EasyMock.verify(driver, testStep, by, webElement, keywordExecutionServiceImpl);


    }
}
