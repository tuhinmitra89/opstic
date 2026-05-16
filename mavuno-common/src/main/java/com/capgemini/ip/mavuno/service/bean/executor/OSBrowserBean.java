package com.capgemini.ip.mavuno.service.bean.executor;

import java.util.List;

/**
 * The Class OSBrowserBean.
 */
public class OSBrowserBean {

    /** The os name. */
    private String osName;

    /** The img name. */
    private String imgName;

    /**
     * Gets the img name.
     *
     * @return the img name
     */
    public String getImgName() {
        return imgName;
    }

    /**
     * Sets the img name.
     *
     * @param imgName
     *            the new img name
     */
    public void setImgName(final String imgName) {
        this.imgName = imgName;
    }

    /** The brow bean list. */
    List<BrowserBean> browBeanList;

    /**
     * Gets the os name.
     *
     * @return the os name
     */
    public String getOsName() {
        return osName;
    }

    /**
     * Sets the os name.
     *
     * @param osName
     *            the new os name
     */
    public void setOsName(final String osName) {
        this.osName = osName;
    }

    /**
     * Gets the brow bean list.
     *
     * @return the brow bean list
     */
    public List<BrowserBean> getBrowBeanList() {
        return browBeanList;
    }

    /**
     * Sets the brow bean list.
     *
     * @param browBeanList
     *            the new brow bean list
     */
    public void setBrowBeanList(final List<BrowserBean> browBeanList) {
        this.browBeanList = browBeanList;
    }

}
