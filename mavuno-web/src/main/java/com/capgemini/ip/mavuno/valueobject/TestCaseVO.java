package com.capgemini.ip.mavuno.valueobject;

import java.util.List;


/**
 * The Class TestCaseVO.
 */
public class TestCaseVO {

    /** The reference object. */
    private TargetExecutionVO referenceObject;

    /** The target list. */
    private List<TargetExecutionVO> targetList;

    /**
     * Gets the reference object.
     *
     * @return the reference object
     */
    public TargetExecutionVO getReferenceObject() {
        return referenceObject;
    }

    /**
     * Sets the reference object.
     *
     * @param referenceObject
     *            the new reference object
     */
    public void setReferenceObject(final TargetExecutionVO referenceObject) {
        this.referenceObject = referenceObject;
    }

    /**
     * Gets the target list.
     *
     * @return the target list
     */
    public List<TargetExecutionVO> getTargetList() {
        return targetList;
    }

    /**
     * Sets the target list.
     *
     * @param targetList
     *            the new target list
     */
    public void setTargetList(final List<TargetExecutionVO> targetList) {
        this.targetList = targetList;
    }
}
