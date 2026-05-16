package com.capgemini.ip.mavuno.utilities;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;

import com.capgemini.ip.mavuno.service.bean.node.Element;

public class SiblingGraph {

    private final Logger logger = Logger.getLogger(SiblingGraph.class);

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

    private final Map<String, Map<String, List<String>>> masterSiblingMap = new HashMap<String, Map<String, List<String>>>();

    public SiblingGraph(final Element ele) {
        this.currEle = ele;
    }

    public void addElement(final Element ele) {

        if (!this.currEle.getPath().equals(ele.getPath())) {
            final Map<String, List<String>> eleMap = new HashMap<String, List<String>>();

            final List<String> horizontalList = horizontalLayoutCheck(ele);
            if (horizontalList.size() > 0) {
                eleMap.put(this.HORIZONTAL, horizontalList);
            }

            final List<String> verticleList = verticleLayoutCheck(ele);
            if (verticleList.size() > 0) {
                eleMap.put(this.VERTICLE, verticleList);
            }

            final List<String> edgeList = edgeLayoutCheck(ele, horizontalList, verticleList);
            if (edgeList.size() > 0) {
                eleMap.put(this.EDGES, edgeList);
            }

            this.masterSiblingMap.put(ele.getPath(), eleMap);
        }
    }

    private List<String> horizontalLayoutCheck(final Element ele) {

        final List<String> horizontalCheck = new ArrayList<String>();

        if (this.currEle.getY1() == ele.getY1()) {
            horizontalCheck.add(this.TOP_ALIGN);
        }
        if (this.currEle.getY2() == ele.getY2()) {
            horizontalCheck.add(this.BOTTOM_ALIGN);
        }
        if (this.currEle.getX1() > ele.getX1() && this.currEle.getX2() > ele.getX2()) {
            horizontalCheck.add(this.RIGHT);
        }
        if (this.currEle.getX1() < ele.getX1() && this.currEle.getX2() < ele.getX2()) {
            horizontalCheck.add(this.LEFT);
        }
        if (this.currEle.getX1() > ele.getX1() && this.currEle.getX2() < ele.getX2()) {
            horizontalCheck.add(this.HORIZONTAL_CONTAINED);
        }
        if (this.currEle.getX1() < ele.getX1() && this.currEle.getX2() > ele.getX2()) {
            horizontalCheck.add(this.HORIZONTAL_CONTAINS);
        }

        return horizontalCheck;
    }

    private List<String> verticleLayoutCheck(final Element ele) {

        final List<String> verticleCheck = new ArrayList<String>();

        if (this.currEle.getX1() == ele.getX1()) {
            verticleCheck.add(this.LEFT_ALIGN);
        }
        if (this.currEle.getX2() == ele.getX2()) {
            verticleCheck.add(this.RIGHT_ALIGN);
        }
        if (this.currEle.getY1() > ele.getY1() && this.currEle.getY2() > ele.getY2()) {
            verticleCheck.add(this.BELOW);
        }
        if (this.currEle.getY1() < ele.getY1() && this.currEle.getY2() < ele.getY2()) {
            verticleCheck.add(this.ABOVE);
        }
        if (this.currEle.getY1() > ele.getY1() && this.currEle.getY2() <= ele.getY2()) {
            verticleCheck.add(this.VERTICLE_CONTAINED);
        }
        if (this.currEle.getY1() <= ele.getY1() && this.currEle.getY2() > ele.getY2()) {
            verticleCheck.add(this.VERTICLE_CONTAINS);
        }

        return verticleCheck;
    }

    private List<String> edgeLayoutCheck(final Element ele, final List<String> horizontalList, final List<String> verticleList) {

        final List<String> edgeCheck = new ArrayList<String>(); // Can have
                                                                // only one
        // edge matching to
        // a sibling.

        if (horizontalList != null && verticleList != null) {
            if ((ele.getY2() == this.currEle.getY1())
                && ((verticleList.contains(this.LEFT_ALIGN) && verticleList.contains(this.RIGHT_ALIGN)) || (verticleList
                    .contains(this.VERTICLE_CONTAINED) || verticleList.contains(this.VERTICLE_CONTAINS)))) {
                edgeCheck.add(this.TOP_EDGE);
            }
            if ((ele.getY1() == this.currEle.getY2())
                && ((verticleList.contains(this.LEFT_ALIGN) && verticleList.contains(this.RIGHT_ALIGN)) || (verticleList
                    .contains(this.VERTICLE_CONTAINED) || verticleList.contains(this.VERTICLE_CONTAINS)))) {
                edgeCheck.add(this.BOTTOM_EDGE);
            }
            if ((ele.getX2() == this.currEle.getX1())
                && ((horizontalList.contains(this.TOP_ALIGN) && horizontalList.contains(this.BOTTOM_ALIGN)) || (horizontalList
                    .contains(this.HORIZONTAL_CONTAINED) || horizontalList.contains(this.HORIZONTAL_CONTAINS)))) {
                edgeCheck.add(this.LEFT_EDGE);
            }
            if ((ele.getX1() == this.currEle.getX2())
                && ((horizontalList.contains(this.TOP_ALIGN) && horizontalList.contains(this.BOTTOM_ALIGN)) || (horizontalList
                    .contains(this.HORIZONTAL_CONTAINED) || horizontalList.contains(this.HORIZONTAL_CONTAINS)))) {
                edgeCheck.add(this.RIGHT_EDGE);
            }
        }

        return edgeCheck;

    }

    /**
     * @return the masterSiblingMap
     */
    public Map<String, Map<String, List<String>>> getMasterSiblingMap() {
        return this.masterSiblingMap;
    }

    @Override
    public boolean equals(final Object obj) {
        boolean check = false;

        if (obj instanceof SiblingGraph) {
            final SiblingGraph ele = (SiblingGraph) obj;
            if (this.masterSiblingMap != null) {
                if (ele.masterSiblingMap != null) {
                    if (this.masterSiblingMap.keySet() != null) {
                        final Iterator<String> it = this.masterSiblingMap.keySet().iterator();
                        outerLoop: while (it.hasNext()) {
                            final String xpath = it.next();
                            if (ele.masterSiblingMap.containsKey(xpath)) {
                                if (this.masterSiblingMap.get(xpath).containsKey(this.EDGES)) {
                                    if (ele.masterSiblingMap.get(xpath).containsKey(this.EDGES)
                                        && (ele.masterSiblingMap.get(xpath).get(this.EDGES).get(0).equals(this.masterSiblingMap
                                            .get(xpath).get(this.EDGES).get(0)))) {
                                        check = true;
                                        break outerLoop;
                                    } else {
                                        check = false;
                                        if (!ele.masterSiblingMap.get(xpath).containsKey(this.EDGES)) {
                                            // System.out.println("Edge Mismatch Element does not contain key EDGES for "
                                            // +
                                            // this.masterSiblingMap.get(xpath).get(EDGES).get(0));
                                            this.logger.info("Edge Mismatch Element does not contain key EDGES for "
                                                + this.masterSiblingMap.get(xpath).get(this.EDGES).get(0));
                                        } else {
                                            // System.out.println("Edge Mismatch Element "
                                            // +
                                            // ele.masterSiblingMap.get(xpath).get(EDGES).get(0)
                                            // + " Current " +
                                            // this.masterSiblingMap.get(xpath).get(EDGES).get(0));
                                            this.logger.info("Edge Mismatch Element "
                                                + ele.masterSiblingMap.get(xpath).get(this.EDGES).get(0) + " Current "
                                                + this.masterSiblingMap.get(xpath).get(this.EDGES).get(0));
                                        }

                                        break outerLoop;
                                    }
                                } else {
                                    if (this.masterSiblingMap.get(xpath).containsKey(this.HORIZONTAL)
                                        && ele.masterSiblingMap.get(xpath).containsKey(this.HORIZONTAL)) {
                                        final Iterator<String> itHori = this.masterSiblingMap.get(xpath).get(this.HORIZONTAL)
                                            .iterator();
                                        while (itHori.hasNext()) {
                                            final String nextMatch = itHori.next();
                                            if (!(ele.masterSiblingMap.get(xpath).get(this.HORIZONTAL).contains(nextMatch))) {
                                                // System.out.println("Horizontal Mismatch IE does not have "+
                                                // nextMatch);
                                                // this.logger.info("Horizontal Mismatch IE does not have "
                                                // + nextMatch);
                                                check = false;
                                                break outerLoop;
                                            }
                                        }

                                        check = true;
                                    }

                                    if (this.masterSiblingMap.get(xpath).containsKey(this.VERTICLE)
                                        && ele.masterSiblingMap.get(xpath).containsKey(this.VERTICLE)) {
                                        final Iterator<String> itHori = this.masterSiblingMap.get(xpath).get(this.VERTICLE)
                                            .iterator();
                                        while (itHori.hasNext()) {
                                            final String nextMatch = itHori.next();
                                            if (!(ele.masterSiblingMap.get(xpath).get(this.VERTICLE).contains(nextMatch))) {
                                                // System.out.println("Verticle Mismatch IE does not have "+
                                                // nextMatch);
                                                // this.logger.info("Verticle Mismatch IE does not have "
                                                // + nextMatch);
                                                check = false;
                                                break outerLoop;
                                            }
                                        }

                                        check = true;
                                    }
                                }

                            }
                        }
                    }
                } else {
                    // System.out.println("IE does not have sibling map for " +
                    // this.masterSiblingMap.toString());
                    this.logger.info("IE does not have sibling map for " + this.masterSiblingMap.toString());
                    return false;
                }
            }
        }
        return check;
    }

}
