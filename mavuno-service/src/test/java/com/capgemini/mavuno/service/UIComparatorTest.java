package com.capgemini.mavuno.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.easymock.EasyMock;
import org.json.JSONArray;
import org.json.JSONException;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Ignore;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.powermock.api.mockito.PowerMockito;
import org.powermock.core.classloader.annotations.PrepareForTest;
import org.powermock.modules.junit4.PowerMockRunner;

import com.capgemini.ip.mavuno.event.handler.EventContext;
import com.capgemini.ip.mavuno.service.bean.executor.SingleThreadExecutionBean;
import com.capgemini.ip.mavuno.service.bean.node.Element;
import com.capgemini.ip.mavuno.service.comparator.UIComparator;
import com.capgemini.ip.mavuno.service.comparator.UIComparisionServiceImpl;
import com.capgemini.ip.mavuno.utilities.ElementBuilder;

@Ignore
@RunWith(PowerMockRunner.class)
@PrepareForTest({UIComparator.class, ElementBuilder.class, UIComparisionServiceImpl.class})
public class UIComparatorTest {

    private UIComparator uiComparator;
    private EventContext eventContext;
    private SingleThreadExecutionBean singleThreadExecutionBean;
    private UIComparisionServiceImpl uiComparisionService;
    List<String> refJsonList = new ArrayList<String>();
    List<String> targetJsonList = new ArrayList<String>();

    Map<String, List<String>> accumulatedDOMIssues = new HashMap<String, List<String>>();
    List<String> accumulatedDOMIssuesList = new ArrayList<String>();
    Map<String, List<String>> accumulatedTextIssues = new HashMap<String, List<String>>();
    List<String> accumulatedTextIssuesList = new ArrayList<String>();
    Map<String, List<String>> accumulatedTextSizeIssues = new HashMap<String, List<String>>();
    List<String> accumulatedTextSizeIssuesList = new ArrayList<String>();
    Map<String, List<String>> resultMap = new HashMap<String, List<String>>();
    Map<String, List<String>> resultMap1 = new HashMap<String, List<String>>();
    Map<String, List<String>> resultMap2 = new HashMap<String, List<String>>();
    List<Map<String, List<String>>> resultList = new ArrayList<Map<String, List<String>>>();
    Map<String, Element> compareMap = new HashMap<String, Element>();
    Map<String, Element> compareTextMap = new HashMap<String, Element>();
    List<String> targetDomList = new ArrayList<String>();
    List<String> referenceDomList = new ArrayList<String>();

    @Before
    public void setUp() throws JSONException {
        uiComparator = new UIComparator();
        refJsonList.add("ref1");
        targetJsonList.add("tar1");

        targetDomList.add("targetDomList");
        referenceDomList.add("referenceDomList");

        eventContext = new EventContext();
        eventContext.setScreenshotpath("D://Mavuno//Upload//tumitra//TUMITRAUI20150316160837523_latestUIResults//3//screenshots");
        eventContext.setTestcaseName("Chrome33_Windows 7");
        eventContext.setStep(10);
        eventContext.setKeyWord("enter");

        singleThreadExecutionBean = new SingleThreadExecutionBean();
        singleThreadExecutionBean.setUiStepsCount(10);

        uiComparisionService = PowerMockito.mock(UIComparisionServiceImpl.class);
        // uiComparator.setUiComparisionService(uiComparisionService);
        uiComparator.setSingleThreadExecutionBean(singleThreadExecutionBean);

        accumulatedDOMIssuesList.add("accumulatedDOMIssues1");
        accumulatedDOMIssuesList.add("accumulatedDOMIssues1");
        accumulatedDOMIssues.put("1", accumulatedDOMIssuesList);

        accumulatedTextIssuesList.add("accumulatedTextIssues2");
        accumulatedTextIssuesList.add("accumulatedTextIssues2");
        accumulatedTextIssues.put("2", accumulatedTextIssuesList);

        accumulatedTextSizeIssuesList.add("accumulatedTextSizeIssues3");
        accumulatedTextSizeIssuesList.add("accumulatedTextSizeIssues3");
        accumulatedTextSizeIssues.put("3", accumulatedTextSizeIssuesList);

        resultList.add(accumulatedDOMIssues);
        resultList.add(accumulatedTextIssues);
        resultList.add(accumulatedTextSizeIssues);

        final Element compMapEle = new Element();
        compMapEle.setName("compMapEle");
        compMapEle.setId("1");
        compareMap.put("1", compMapEle);

        final Element compTextMapEle = new Element();
        compTextMapEle.setName("compTextMapEle");
        compTextMapEle.setId("2");
        compareTextMap.put("2", compTextMapEle);


    }

    @Test
    public void testUIComparator() throws Exception {
        PowerMockito.mockStatic(ElementBuilder.class);
        PowerMockito.when(uiComparisionService.compare(refJsonList, targetJsonList)).thenReturn(resultList);
        PowerMockito.when(ElementBuilder.buildDOMMap(EasyMock.anyObject(JSONArray.class))).thenReturn(compareMap);
        PowerMockito.when(ElementBuilder.buildTextMap(EasyMock.anyObject(JSONArray.class))).thenReturn(compareTextMap);
        uiComparator.compare(eventContext, targetJsonList, refJsonList, singleThreadExecutionBean);
        Assert.assertEquals(singleThreadExecutionBean.getUiStepsCount(), 10);
        PowerMockito.verifyStatic();
        // TBD-File logic yet to be checked.
    }
}
