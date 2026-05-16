package com.capgemini.ip.mavuno.persistence.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Lob;
import javax.persistence.Table;


/**
 * The Class StepDOM.
 */
@Entity
@Table(name = "DOM_OBJECTS")
public class StepDOM implements Serializable {


    /** The id. */
    @Column(name = "DOM_ID")
    @javax.persistence.Id
    private String id;

    // priivate List<String> domList;
    /** The dom list. */
    @Lob
    @Column(name = "DOM_LIST", columnDefinition = "mediumblob")
    private byte[] domList;

    /**
     * Gets the id.
     *
     * @return the id
     */
    public String getId() {
        return this.id;
    }

    /**
     * Sets the id.
     *
     * @param id
     *            the new id
     */
    public void setId(final String id) {
        this.id = id;
    }

    /**
     * Gets the dom list.
     *
     * @return the dom list
     */
    public byte[] getDomList() {
        return this.domList;
    }

    /**
     * Sets the dom list.
     *
     * @param domList
     *            the new dom list
     */
    public void setDomList(final byte[] domList) {
        this.domList = domList;
    }

}
