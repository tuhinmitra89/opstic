package com.capgemini.mavuno.service;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpSession;

import org.easymock.EasyMock;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Ignore;
import org.junit.Test;

import com.capgemini.ip.mavuno.service.bean.executor.ExecutionBean;
import com.capgemini.ip.mavuno.service.bean.executor.SelectedBrowserOS;
import com.capgemini.ip.mavuno.service.bean.executor.UITestCaseSuit;
import com.capgemini.ip.mavuno.service.bean.executor.UITestCaseSuitHolder;
import com.capgemini.ip.mavuno.service.executor.ExecutionBeanBuilder;
import com.capgemini.ip.mavuno.utilities.UIExcelUrlsReader;

@Ignore
public class ExecutionBeanBuilderTest {

	HttpSession session;

	ServletContext servletContext;

	ExecutionBean executionBean;

	SelectedBrowserOS selectedBrowserOS;

	List<SelectedBrowserOS> modifiedListOfBr;

	ExecutionBeanBuilder executionBeanBuilder;

	UIExcelUrlsReader uiExcelReader;

	UITestCaseSuit uITestCaseSuit;

	List<UITestCaseSuit> uITestCaseSuitList;

	List<UITestCaseSuitHolder> uITestCaseSuitHolderList;


	@Before
	public void setUp() throws Exception {

		session = EasyMock.createMock(HttpSession.class);

		servletContext = EasyMock.createMock(ServletContext.class);

		uiExcelReader = EasyMock.createMock(UIExcelUrlsReader.class);

		executionBean = new ExecutionBean();

		executionBean.setSelectedBroswer("Windows7,firefox,25:Windows7,internetexplorer,9");

		executionBean.setTestCaseNames("Test1,Test2");

		executionBeanBuilder = new ExecutionBeanBuilder();

		executionBeanBuilder.setUiExcelReader(uiExcelReader);

		// uiUrlReader = new UIExcelUrlsReader();

		uITestCaseSuit = new UITestCaseSuit();

		uITestCaseSuit.setId(0);

		uITestCaseSuit.setTestDescription("Capgemini");

		uITestCaseSuit.setUrl("http://www.capgemini.com");

		uITestCaseSuit.setWaitTime("20");

		uITestCaseSuitList = new ArrayList<UITestCaseSuit>();

		uITestCaseSuitList.add(uITestCaseSuit);


	}

	@After
	public void tearDown() throws Exception {

	}

	@Test
	public void testBuildExecutionBean() throws Exception {

		EasyMock.expect(session.getAttribute("authenticated_user")).andReturn("testuser");

		EasyMock.expect(session.getServletContext()).andReturn(servletContext);

		EasyMock.expect(servletContext.getInitParameter("uploadPath")).andReturn("testpath");

		EasyMock.replay(servletContext);

		EasyMock.replay(session);

		modifiedListOfBr = executionBeanBuilder.buildExecutionBean(executionBean, session).getExecutionMatrixForEachTest();

		Assert.assertEquals(modifiedListOfBr.get(0).getSelectedBroswer(), "FF");
		Assert.assertEquals(modifiedListOfBr.get(0).getBroswerVersion(), "25");
		Assert.assertEquals(modifiedListOfBr.get(0).getOperatingSystem(), "Windows7");

		Assert.assertEquals(modifiedListOfBr.get(1).getSelectedBroswer(), "IE");
		Assert.assertEquals(modifiedListOfBr.get(1).getBroswerVersion(), "9");
		Assert.assertEquals(modifiedListOfBr.get(1).getOperatingSystem(), "Windows7");
	}

	// @Test
	public void testBuildUIExecutionBean() throws Exception {

		EasyMock.expect(session.getAttribute("authenticated_user")).andReturn("testuser");

		EasyMock.expect(session.getServletContext()).andReturn(servletContext);

		EasyMock.expect(servletContext.getInitParameter("uploadPath")).andReturn("testpath");

		EasyMock.replay(servletContext);

		EasyMock.replay(session);

		EasyMock.expect(uiExcelReader.readUrlsTestCaseSuitList("testuser", "testpath", executionBean)).andReturn(
			uITestCaseSuitHolderList);

		EasyMock.replay(uiExcelReader);

		executionBeanBuilder.buildUIExecutionBean(executionBean, session);
	}

}
