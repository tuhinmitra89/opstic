package com.capgemini.ip.mavuno.handler;

import java.util.HashMap;
import java.util.Map;

import org.easymock.EasyMock;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Ignore;
import org.junit.Test;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.capgemini.ip.mavuno.event.handler.EventContext;
import com.capgemini.ip.mavuno.event.handler.SelectDropDownHandler;
import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.mock.MockWebElement;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.enums.ElementAttributeEnum;
import com.capgemini.ip.mavuno.service.enums.EventEnum;

@Ignore
public class SelectDropDownHandlerTest {

	private RemoteWebDriver driver;
	private SelectDropDownHandler selectDropDownHandler;
	private MockWebElement select;

	private final Map<Integer, Result> resultMap = new HashMap<Integer, Result>();


	@Before
	public void setUp() throws Exception {
		selectDropDownHandler = new SelectDropDownHandler();
		driver = EasyMock.createMock(RemoteWebDriver.class);
		select = new MockWebElement();
		select.setTagName("select");
		select.createWebElementList();
		select.createNewAttributeMap();
		select.addAttribute("multiple", "true");
	}


	@Test
	public void testHappyPathForSelectDropDownHandler() throws Exception {
		final EventContext eventContext = createSelectEventContextForHappyPathUsingXpath();

		final MockWebElement option1 = new MockWebElement();
		option1.setSelected(true);
		option1.setTagName("option");
		option1.setText("ABC");
		select.addWebElement(option1);

		final MockWebElement option2 = new MockWebElement();
		option2.setSelected(false);
		option2.setTagName("option");
		option2.setText("DEF");
		select.addWebElement(option2);

		selectDropDownHandler.handleEvent(eventContext);
		Assert.assertEquals(eventContext.getResultMap().get(1).getStatus(), "Pass");
		Assert.assertEquals(eventContext.getResultMap().get(1).getMessage(), "Selected element successfully.");

	}

	@Test
	public void testHappyPathUsingSelectByValueJs() throws Exception {
		final EventContext eventContext = createSelectEventContextForHappyPathUsingXpath();

		final String selectByValueJs = "try{for(var i=0; i<arguments[0].options.length; i++)"
			+ "{if ( arguments[0].options[i].text == 'ABC') {arguments[0].selectedIndex = i;"
			+ "if ('createEvent' in document) {var evt = document.createEvent('HTMLEvents');"
			+ "evt.initEvent('change', false, true);arguments[0].dispatchEvent(evt);}"
			+ "else{arguments[0].fireEvent('onchange');}}}" + "if(arguments[0].options[arguments[0].selectedIndex].text == 'ABC')"
			+ "{return true;} " + "else{return false;}}" + "catch(e){return false;}";

		EasyMock.expect(((JavascriptExecutor) driver).executeScript(selectByValueJs, select)).andReturn(true);

		EasyMock.replay(driver);

		selectDropDownHandler.handleEvent(eventContext);
		Assert.assertEquals(eventContext.getResultMap().get(1).getStatus(), "Pass");
		Assert.assertEquals(eventContext.getResultMap().get(1).getMessage(), "Selected element successfully.");

	}

	@Test
	public void testHappyPathUsingSelectByValueAndIndexJs() throws Exception {
		final EventContext eventContext = createSelectEventContextForHappyPathUsingXpath();

		final String selectByValueJs = "try{for(var i=0; i<arguments[0].options.length; i++)"
			+ "{if ( arguments[0].options[i].text == 'ABC') {arguments[0].selectedIndex = i;"
			+ "if ('createEvent' in document) {var evt = document.createEvent('HTMLEvents');"
			+ "evt.initEvent('change', false, true);arguments[0].dispatchEvent(evt);}"
			+ "else{arguments[0].fireEvent('onchange');}}}" + "if(arguments[0].options[arguments[0].selectedIndex].text == 'ABC')"
			+ "{return true;} " + "else{return false;}}" + "catch(e){return false;}";

		EasyMock.expect(((JavascriptExecutor) driver).executeScript(selectByValueJs, select)).andReturn(false);

		final String selectByIndexJs = "try{el.selectedIndex=0;if ('createEvent' in document) "
			+ "{var evt = document.createEvent('HTMLEvents');" + "evt.initEvent('change', false, true);"
			+ "arguments[0].dispatchEvent(evt);}" + "else{arguments[0].fireEvent('onchange');}" + "if(el.selectedIndex == 0)"
			+ "{return true;} " + "else{return false;}}" + "catch(e)" + "{return false;}";

		EasyMock.expect(((JavascriptExecutor) driver).executeScript(selectByIndexJs, select)).andReturn(true);

		EasyMock.replay(driver);

		selectDropDownHandler.handleEvent(eventContext);
		Assert.assertEquals(eventContext.getResultMap().get(1).getStatus(), "Pass");
		Assert.assertEquals(eventContext.getResultMap().get(1).getMessage(), "Selected element successfully.");

	}

	@Test
	public void testUnHappyPathUsingSelectByValueAndIndexJs() throws Exception {
		final EventContext eventContext = createSelectEventContextForHappyPathUsingXpath();

		final String selectByValueJs = "try{for(var i=0; i<arguments[0].options.length; i++)"
			+ "{if ( arguments[0].options[i].text == 'ABC') {arguments[0].selectedIndex = i;"
			+ "if ('createEvent' in document) {var evt = document.createEvent('HTMLEvents');"
			+ "evt.initEvent('change', false, true);arguments[0].dispatchEvent(evt);}"
			+ "else{arguments[0].fireEvent('onchange');}}}" + "if(arguments[0].options[arguments[0].selectedIndex].text == 'ABC')"
			+ "{return true;} " + "else{return false;}}" + "catch(e){return false;}";

		EasyMock.expect(((JavascriptExecutor) driver).executeScript(selectByValueJs, select)).andReturn(false);

		final String selectByIndexJs = "try{el.selectedIndex=0;if ('createEvent' in document) "
			+ "{var evt = document.createEvent('HTMLEvents');" + "evt.initEvent('change', false, true);"
			+ "arguments[0].dispatchEvent(evt);}" + "else{arguments[0].fireEvent('onchange');}" + "if(el.selectedIndex == 0)"
			+ "{return true;} " + "else{return false;}}" + "catch(e)" + "{return false;}";

		EasyMock.expect(((JavascriptExecutor) driver).executeScript(selectByIndexJs, select)).andReturn(false);

		EasyMock.replay(driver);

		selectDropDownHandler.handleEvent(eventContext);
		Assert.assertEquals(eventContext.getResultMap().get(1).getStatus(), "Fail");
		Assert.assertEquals(eventContext.getResultMap().get(1).getMessage(), "Unable to select");

	}

	@Test
	public void testHappyPathForSelectDropDownHandlerWithEmptySearchData() throws Exception {
		final EventContext eventContext = createSelectEventContextForUnHappyPathWithEmptySearchData();

		final MockWebElement option1 = new MockWebElement();
		option1.setSelected(true);
		option1.setTagName("option");
		option1.setText("ABC");
		select.addWebElement(option1);

		final MockWebElement option2 = new MockWebElement();
		option2.setSelected(false);
		option2.setTagName("option");
		option2.setText("DEF");
		select.addWebElement(option2);

		selectDropDownHandler.handleEvent(eventContext);
		Assert.assertEquals(eventContext.getResultMap().get(0).getStatus(), "Pass");
		Assert.assertEquals(eventContext.getResultMap().get(0).getMessage(), "Selected element successfully.");

	}

	@Test
	public void testHappyPathUsingSelectByValueJsWithEmptySearchData() throws Exception {
		final EventContext eventContext = createSelectEventContextForUnHappyPathWithEmptySearchData();

		final String selectByValueJs = "try{for(var i=0; i<arguments[0].options.length; i++)"
			+ "{if ( arguments[0].options[i].text == '') {arguments[0].selectedIndex = i;"
			+ "if ('createEvent' in document) {var evt = document.createEvent('HTMLEvents');"
			+ "evt.initEvent('change', false, true);arguments[0].dispatchEvent(evt);}"
			+ "else{arguments[0].fireEvent('onchange');}}}" + "if(arguments[0].options[arguments[0].selectedIndex].text == '')"
			+ "{return true;} " + "else{return false;}}" + "catch(e){return false;}";

		EasyMock.expect(((JavascriptExecutor) driver).executeScript(selectByValueJs, select)).andReturn(true);

		EasyMock.replay(driver);

		selectDropDownHandler.handleEvent(eventContext);
		Assert.assertEquals(eventContext.getResultMap().get(0).getStatus(), "Pass");
		Assert.assertEquals(eventContext.getResultMap().get(0).getMessage(), "Selected element successfully.");

	}

	@Test
	public void testUnHappyPathUsingSelectByValueJsWithEmptySearchData() throws Exception {
		final EventContext eventContext = createSelectEventContextForUnHappyPathWithEmptySearchData();

		final String selectByValueJs = "try{for(var i=0; i<arguments[0].options.length; i++)"
			+ "{if ( arguments[0].options[i].text == '') {arguments[0].selectedIndex = i;"
			+ "if ('createEvent' in document) {var evt = document.createEvent('HTMLEvents');"
			+ "evt.initEvent('change', false, true);arguments[0].dispatchEvent(evt);}"
			+ "else{arguments[0].fireEvent('onchange');}}}" + "if(arguments[0].options[arguments[0].selectedIndex].text == '')"
			+ "{return true;} " + "else{return false;}}" + "catch(e){return false;}";

		EasyMock.expect(((JavascriptExecutor) driver).executeScript(selectByValueJs, select)).andReturn(false);

		EasyMock.replay(driver);

		selectDropDownHandler.handleEvent(eventContext);
		Assert.assertEquals(eventContext.getResultMap().get(0).getStatus(), "Fail");
		Assert.assertEquals(eventContext.getResultMap().get(0).getMessage(), "Unable to select");

	}


	@Test
	public void testUnHappyPathForSelectDropDownHandler() throws Exception {
		final EventContext eventContext = createSelectEventContextForUnHappyPath();
		selectDropDownHandler.handleEvent(eventContext);
		Assert.assertEquals(eventContext.getResultMap().get(0).getStatus(), "Fail");
		Assert.assertEquals(eventContext.getResultMap().get(0).getMessage(), "Unable to select");

	}

	@Test
	public void testHappyPathIsExecutableEvent() throws MavunoException {
		final EventContext eventContext = new EventContext();
		eventContext.setEventEnum(EventEnum.select);
		final Boolean isExecutableEvent = selectDropDownHandler.isExecutableEvent(eventContext);
		Assert.assertNotNull(isExecutableEvent);
		Assert.assertEquals(isExecutableEvent, true);

	}

	@Test
	public void testNonHappyPathIsExecutableEvent() throws MavunoException {
		final EventContext eventContext = new EventContext();
		eventContext.setEventEnum(EventEnum.alert);
		final Boolean isExecutableEvent = selectDropDownHandler.isExecutableEvent(eventContext);
		Assert.assertNotNull(isExecutableEvent);
		Assert.assertEquals(isExecutableEvent, false);
	}

	private EventContext createSelectEventContextForHappyPathUsingXpath() {
		final EventContext eventContext = new EventContext();
		eventContext.setWebDriver(driver);
		eventContext.setElementAttributeEnum(ElementAttributeEnum.path);
		eventContext.setEventEnum(EventEnum.select);
		eventContext.setKeyWord("select");
		eventContext.setSearchValue("HTML/BODY[1]/DIV[1]/INPUT[1]");
		eventContext.setSearchBy("xpath");
		eventContext.setStep(new Integer(1));
		eventContext.setResultMap(resultMap);
		eventContext.setWebElement(select);
		eventContext.setSearchData("ABC-mavunoselectdivider-0");
		return eventContext;
	}


	private EventContext createSelectEventContextForUnHappyPathWithEmptySearchData() {
		final EventContext eventContext = new EventContext();
		eventContext.setWebDriver(driver);
		eventContext.setElementAttributeEnum(ElementAttributeEnum.path);
		eventContext.setEventEnum(EventEnum.select);
		eventContext.setKeyWord("select");
		eventContext.setSearchValue("HTML/BODY[1]/DIV[1]/INPUT[1]");
		eventContext.setSearchBy("xpath");
		eventContext.setStep(new Integer(0));
		eventContext.setResultMap(resultMap);
		eventContext.setWebElement(select);
		eventContext.setSearchData("");
		return eventContext;
	}

	private EventContext createSelectEventContextForUnHappyPath() {
		final EventContext eventContext = new EventContext();
		eventContext.setWebDriver(driver);
		eventContext.setElementAttributeEnum(ElementAttributeEnum.path);
		eventContext.setEventEnum(EventEnum.select);
		eventContext.setKeyWord("select");
		eventContext.setSearchValue("HTML/BODY[1]/DIV[1]/INPUT[1]");
		eventContext.setSearchBy("xpath");
		eventContext.setStep(new Integer(0));
		eventContext.setResultMap(resultMap);
		eventContext.setWebElement(null);
		return eventContext;
	}
}
