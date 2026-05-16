package com.capgemini.ip.mavuno.utilities;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.capgemini.ip.mavuno.service.bean.node.Element;
import com.capgemini.ip.mavuno.service.bean.node.Issue;


public class SiblingGraphTest {

    private final String HORIZONTAL = "HORIZONTAL";
    private final String VERTICLE = "VERTICLE";
    private final String EDGES = "EDGES";
    private final String LEFT = "LEFT";
    private final String RIGHT = "RIGHT";
    private final String ABOVE = "ABOVE";
    private final String BELOW = "BELOW";
    private final String TOP_ALIGN = "TOP_ALIGN";
    private final String BOTTOM_ALIGN = "BOTTOM_ALIGN";
    private final String LEFT_ALIGN = "LEFT_ALIGN";
    private final String RIGHT_ALIGN = "RIGHT_ALIGN";
    private final String TOP_EDGE = "TOP_EDGE";
    private final String BOTTOM_EDGE = "BOTTOM_EDGE";
    private final String LEFT_EDGE = "LEFT_EDGE";
    private final String RIGHT_EDGE = "RIGHT_EDGE";
    private final String HORIZONTAL_CONTAINED = "HORIZONTAL_CONTAINED";
    private final String HORIZONTAL_CONTAINS = "HORIZONTAL_CONTAINS";
    private final String VERTICLE_CONTAINED = "VERTICLE_CONTAINED";
    private final String VERTICLE_CONTAINS = "VERTICLE_CONTAINS";

    private final Element currEle;

    private final Map<String, Map<String, List<Issue>>> masterSiblingMap = new HashMap<String, Map<String, List<Issue>>>();

    public SiblingGraphTest(final Element ele) {
        this.currEle = ele;
    }

    public void addElement(final Element ele) {

        if (!this.currEle.getPath().equals(ele.getPath())) {
            final Map<String, List<Issue>> eleMap = new HashMap<String, List<Issue>>();

            final List<String> horizontalStrList = new ArrayList<String>();
            final List<Issue> horizontalList = horizontalLayoutCheck(ele, horizontalStrList);
            if (horizontalList.size() > 0) {
                eleMap.put(this.HORIZONTAL, horizontalList);
            }

            final List<String> verticalStrList = new ArrayList<String>();
            final List<Issue> verticleList = verticleLayoutCheck(ele, verticalStrList);
            if (verticleList.size() > 0) {
                eleMap.put(this.VERTICLE, verticleList);
            }

            final List<Issue> edgeList = edgeLayoutCheck(ele, horizontalStrList, verticalStrList);
            if (edgeList.size() > 0) {
                eleMap.put(this.EDGES, edgeList);
            }

            this.masterSiblingMap.put(ele.getPath(), eleMap);
        }
    }

    private List<Issue> horizontalLayoutCheck(final Element ele, final List<String> horizontalStrList) {

        final List<Issue> horizontalCheck = new ArrayList<Issue>();

        if (this.currEle.getY1() == ele.getY1()) {
            horizontalStrList.add(this.TOP_ALIGN);
            horizontalCheck.add(new Issue(this.TOP_ALIGN));
        }

        if (this.currEle.getY2() == ele.getY2()) {
            horizontalStrList.add(this.BOTTOM_ALIGN);
            horizontalCheck.add(new Issue(this.BOTTOM_ALIGN));
        }

        if (this.currEle.getX1() > ele.getX1() && this.currEle.getX2() > ele.getX2()) {
            final int shift = (this.currEle.getX1() - ele.getX1()) * 100 / (this.currEle.getX2() - ele.getX1());
            horizontalStrList.add(this.RIGHT);
            horizontalCheck.add(new Issue(this.RIGHT, shift));
        }
        if (this.currEle.getX1() < ele.getX1() && this.currEle.getX2() < ele.getX2()) {
            final int shift = (ele.getX1()) - this.currEle.getX1() * 100 / (ele.getX2() - this.currEle.getX1());
            horizontalStrList.add(this.LEFT);
            horizontalCheck.add(new Issue(this.LEFT, shift));
        }
        if (this.currEle.getX1() > ele.getX1() && this.currEle.getX2() < ele.getX2()) {
            final int shift = (this.currEle.getX1() - ele.getX1()) * 100 / (ele.getX2() - ele.getX1());
            horizontalStrList.add(this.HORIZONTAL_CONTAINED);
            horizontalCheck.add(new Issue(this.HORIZONTAL_CONTAINED, shift));
        }

        if (this.currEle.getX1() < ele.getX1() && this.currEle.getX2() > ele.getX2()) {
            final int shift = (ele.getX1() - this.currEle.getX1()) * 100 / (this.currEle.getX2() - this.currEle.getX1());
            horizontalStrList.add(this.HORIZONTAL_CONTAINS);
            horizontalCheck.add(new Issue(this.HORIZONTAL_CONTAINS, shift));
        }


        return horizontalCheck;
    }

    private List<Issue> verticleLayoutCheck(final Element ele, final List<String> verticalStrList) {

        final List<Issue> verticleCheck = new ArrayList<Issue>();

        if (this.currEle.getX1() == ele.getX1()) {
            verticalStrList.add(this.LEFT_ALIGN);
            verticleCheck.add(new Issue(this.LEFT_ALIGN));
        }


        if (this.currEle.getX2() == ele.getX2()) {
            verticalStrList.add(this.RIGHT_ALIGN);
            verticleCheck.add(new Issue(this.RIGHT_ALIGN));
        }


        if (this.currEle.getY1() > ele.getY1() && this.currEle.getY2() > ele.getY2()) {
            final int shift = (this.currEle.getY1() - ele.getY1()) * 100 / (this.currEle.getY2() - ele.getY1());
            verticalStrList.add(this.BELOW);
            verticleCheck.add(new Issue(this.BELOW, shift));
        }

        if (this.currEle.getY1() < ele.getY1() && this.currEle.getY2() < ele.getY2()) {
            final int shift = (ele.getY1()) - this.currEle.getY1() * 100 / (ele.getY2() - this.currEle.getY1());
            verticalStrList.add(this.ABOVE);
            verticleCheck.add(new Issue(this.ABOVE, shift));
        }

        if (this.currEle.getY1() > ele.getY1() && this.currEle.getY2() <= ele.getY2()) {
            final int shift = (this.currEle.getY1() - ele.getY1()) * 100 / (ele.getY2() - ele.getY1());
            verticalStrList.add(this.VERTICLE_CONTAINED);
            verticleCheck.add(new Issue(this.VERTICLE_CONTAINED, shift));
        }

        if (this.currEle.getY1() <= ele.getY1() && this.currEle.getY2() > ele.getY2()) {
            final int shift = (ele.getY1() - this.currEle.getY1()) * 100 / (this.currEle.getY2() - this.currEle.getY1());
            verticalStrList.add(this.VERTICLE_CONTAINS);
            verticleCheck.add(new Issue(this.VERTICLE_CONTAINS, shift));
        }

        return verticleCheck;
    }

    private List<Issue> edgeLayoutCheck(final Element ele, final List<String> horizontalList, final List<String> verticleList) {

        final List<Issue> edgeCheck = new ArrayList<Issue>(); // Can have only
                                                              // one
        // edge matching to
        // a sibling.

        if (horizontalList != null && verticleList != null) {
            if ((ele.getY2() == this.currEle.getY1())
                && ((verticleList.contains(this.LEFT_ALIGN) && verticleList.contains(this.RIGHT_ALIGN)) || (verticleList
                    .contains(this.VERTICLE_CONTAINED) || verticleList.contains(this.VERTICLE_CONTAINS)))) {
                edgeCheck.add(new Issue(this.TOP_EDGE));
            }
            if ((ele.getY1() == this.currEle.getY2())
                && ((verticleList.contains(this.LEFT_ALIGN) && verticleList.contains(this.RIGHT_ALIGN)) || (verticleList
                    .contains(this.VERTICLE_CONTAINED) || verticleList.contains(this.VERTICLE_CONTAINS)))) {
                edgeCheck.add(new Issue(this.BOTTOM_EDGE));
            }
            if ((ele.getX2() == this.currEle.getX1())
                && ((verticleList.contains(this.TOP_ALIGN) && verticleList.contains(this.BOTTOM_ALIGN)) || (verticleList
                    .contains(this.HORIZONTAL_CONTAINED) || verticleList.contains(this.HORIZONTAL_CONTAINS)))) {
                edgeCheck.add(new Issue(this.LEFT_EDGE));
            }
            if ((ele.getX1() == this.currEle.getX2())
                && ((verticleList.contains(this.TOP_ALIGN) && verticleList.contains(this.BOTTOM_ALIGN)) || (verticleList
                    .contains(this.HORIZONTAL_CONTAINED) || verticleList.contains(this.HORIZONTAL_CONTAINS)))) {
                edgeCheck.add(new Issue(this.RIGHT_EDGE));
            }
        }

        return edgeCheck;

    }

    /**
     * @return the masterSiblingMap
     */
    public Map<String, Map<String, List<Issue>>> getMasterSiblingMap() {
        return this.masterSiblingMap;
    }


}
