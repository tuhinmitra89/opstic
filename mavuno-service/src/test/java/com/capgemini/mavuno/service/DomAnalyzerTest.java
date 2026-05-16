package com.capgemini.mavuno.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Ignore;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.powermock.core.classloader.annotations.PrepareForTest;
import org.powermock.modules.junit4.PowerMockRunner;

import com.capgemini.ip.mavuno.service.bean.node.Dimension;
import com.capgemini.ip.mavuno.service.bean.node.Element;
import com.capgemini.ip.mavuno.service.bean.node.ParentRelativeLayout;
import com.capgemini.ip.mavuno.service.bean.node.Position;
import com.capgemini.ip.mavuno.service.dom.DomAnalyzer;

@Ignore
@RunWith(PowerMockRunner.class)
@PrepareForTest(DomAnalyzer.class)
public class DomAnalyzerTest {
    private final Map<String, String> matchedMap = new HashMap<String, String>();
    private final Map<String, Element> comparisionMap = new HashMap<String, Element>();
    private final Map<String, Element> referenceMap = new HashMap<String, Element>();
    private final Map<String, List<String>> positionList = new HashMap<String, List<String>>();
    List<String> listStrings = new ArrayList<String>();
    private Element element, compElement, comparePositionEle, refElement, parentElementComp, parentElementRef;
    private DomAnalyzer domAnalyzer, domAnalyzerSpy;
    private Position complElePosition, refElePosition, parentElementCompPosition, parentElementRefPosition;
    private Dimension compDimension, refDimension;
    private ParentRelativeLayout parentRelativeLayoutComMap, parentRelativeLayoutRefMap;

    @Before
    public void setUp() {
        matchedMap.put("1", "jan");
        matchedMap.put("2", "feb");
        matchedMap.put("3", "mar");

        element = new Element();

        comparePositionEle = new Element();
        element.setName("elementName");
        element.setId("1");

        refElement = new Element();
        compElement = new Element();
        parentElementComp = new Element();
        parentElementRef = new Element();

        complElePosition = new Position();
        refElePosition = new Position();
        parentElementCompPosition = new Position();
        parentElementRefPosition = new Position();
        complElePosition.setX(10);
        complElePosition.setY(20);
        compElement.setPosition(complElePosition);
        refElePosition.setX(20);
        refElePosition.setY(40);
        refElement.setPosition(refElePosition);
        parentElementCompPosition.setX(40);
        parentElementCompPosition.setY(50);
        parentElementComp.setPosition(parentElementCompPosition);
        parentElementRefPosition.setX(50);
        parentElementRefPosition.setY(60);
        parentElementRef.setPosition(parentElementRefPosition);
        parentElementComp.setPath("Path-ParentComp");
        compElement.setParentEle(parentElementComp);
        refElement.setParentEle(parentElementRef);
        parentElementRef.setPath("Path-PER");

        compDimension = new Dimension();
        compDimension.setH(20);
        compDimension.setW(30);
        compElement.setDimension(compDimension);
        refDimension = new Dimension();
        refDimension.setH(30);
        refDimension.setW(40);
        refElement.setDimension(refDimension);
        refElement.setPath("PATH-REF-ELE");

        compElement.setId("CE-id");
        compElement.setName("CE-Name");
        comparisionMap.put("1", compElement);
        parentRelativeLayoutComMap = new ParentRelativeLayout(51, 10, 59, 110, 810, 510, 190, 910);
        parentRelativeLayoutRefMap = new ParentRelativeLayout(11, 20, 29, 130, 610, 410, 290, 930);

        comparisionMap.get("1").setParentLayout(parentRelativeLayoutComMap);
        compElement.setId("RE-id");
        compElement.setName("RE-Name");
        compElement.setPath("PATH-COMP");
        referenceMap.put("jan", refElement);
        referenceMap.get("jan").setParentLayout(parentRelativeLayoutRefMap);

        listStrings.add("addString");
        positionList.put("1", listStrings);
        domAnalyzer = new DomAnalyzer();

    }

    @Test
    public void testDomAnalyzer() throws Exception {

        domAnalyzer.compareDomTree(referenceMap, comparisionMap, matchedMap, positionList);
        Assert.assertEquals(positionList.get("1").size(), 4);
        Assert.assertEquals(positionList.get("1").get(1),
            "Height or width mismatch for the node in comparision to reference browser");
        Assert.assertEquals(positionList.get("1").get(2), "Edges relative to parent element is mismatching.");
        Assert.assertEquals(positionList.get("1").get(3),
            "Layout relative to siblings is not matching in comparision to reference browser");
    }
}
