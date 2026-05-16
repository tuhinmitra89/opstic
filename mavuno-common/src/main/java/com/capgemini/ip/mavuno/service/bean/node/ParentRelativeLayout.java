package com.capgemini.ip.mavuno.service.bean.node;

import java.util.ArrayList;
import java.util.List;

public class ParentRelativeLayout {

    private final String TOP_EDGE = "TOP_EDGE";
    private final String BOTTOM_EDGE = "BOTTOM_EDGE";
    private final String RIGHT_EDGE = "RIGHT_EDGE";
    private final String LEFT_EDGE = "LEFT_EDGE";
    private final String EDGE = "EDGE";

    private int shiftPerTop;
    private int shiftPerBottom;
    private int shiftPerLeft;
    private int shiftPerRight;
    private final List<String> edgeList;

    public ParentRelativeLayout(final int parentX1, final int parentX2, final int parentY1, final int parentY2, final int eleX1,
        final int eleX2, final int eleY1, final int eleY2) {
        this.shiftPerTop = (eleY1 - parentY1) * 100 / (parentY2 - parentY1);
        this.shiftPerBottom = (parentY2 - eleY2) * 100 / (parentY2 - parentY1);
        this.shiftPerLeft = (eleX1 - parentX1) * 100 / (parentX2 - parentX1);
        this.shiftPerRight = (parentX2 - eleX2) * 100 / (parentX2 - parentX1);

        this.edgeList = new ArrayList<String>();

        if (this.shiftPerBottom <= 5) {
            this.edgeList.add(this.BOTTOM_EDGE);
        }

        if (this.shiftPerLeft <= 5) {
            this.edgeList.add(this.LEFT_EDGE);
        }

        if (this.shiftPerRight <= 5) {
            this.edgeList.add(this.RIGHT_EDGE);
        }

        if (this.shiftPerTop <= 5) {
            this.edgeList.add(this.TOP_EDGE);
        }
    }

    /**
     * @return the shiftPerTop
     */
    public int getShiftPerTop() {
        return this.shiftPerTop;
    }

    /**
     * @param shiftPerTop
     *            the shiftPerTop to set
     */
    public void setShiftPerTop(final int shiftPerTop) {
        this.shiftPerTop = shiftPerTop;
    }

    /**
     * @return the shiftPerBottom
     */
    public int getShiftPerBottom() {
        return this.shiftPerBottom;
    }

    /**
     * @param shiftPerBottom
     *            the shiftPerBottom to set
     */
    public void setShiftPerBottom(final int shiftPerBottom) {
        this.shiftPerBottom = shiftPerBottom;
    }

    /**
     * @return the shiftPerLeft
     */
    public int getShiftPerLeft() {
        return this.shiftPerLeft;
    }

    /**
     * @param shiftPerLeft
     *            the shiftPerLeft to set
     */
    public void setShiftPerLeft(final int shiftPerLeft) {
        this.shiftPerLeft = shiftPerLeft;
    }

    /**
     * @return the shiftPerRight
     */
    public int getShiftPerRight() {
        return this.shiftPerRight;
    }

    /**
     * @param shiftPerRight
     *            the shiftPerRight to set
     */
    public void setShiftPerRight(final int shiftPerRight) {
        this.shiftPerRight = shiftPerRight;
    }

    /**
     * @return the edgeList
     */
    public List<String> getEdgeList() {
        return this.edgeList;
    }
}
