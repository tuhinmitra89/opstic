package com.capgemini.ip.mavuno.service.bean.executor;

import java.util.List;

/**
 * <p>
 * <b> TODO : Insert description of the class's responsibility/role. </b>
 * </p>
 */
public class PageResultBean {

    /** The page. */
    private int page; // current page

    /** The total. */
    private int total; // total pages

    /** The records. */
    private long records; // total records

    /** The rows. */
    private List<?> rows; // actual results.

    /**
     * Gets the page.
     *
     * @return the page
     */
    public int getPage() {
        return this.page;
    }

    /**
     * Sets the page.
     *
     * @param page
     *            the new page
     */
    public void setPage(final int page) {
        this.page = page;
    }

    /**
     * Gets the total.
     *
     * @return the total
     */
    public int getTotal() {
        return this.total;
    }

    /**
     * Sets the total.
     *
     * @param total
     *            the new total
     */
    public void setTotal(final int total) {
        this.total = total;
    }

    /**
     * Gets the records.
     *
     * @return the records
     */
    public long getRecords() {
        return this.records;
    }

    /**
     * Sets the records.
     *
     * @param records
     *            the new records
     */
    public void setRecords(final long records) {
        this.records = records;
    }

    /**
     * Gets the rows.
     *
     * @return the rows
     */
    public List<?> getRows() {
        return this.rows;
    }

    /**
     * Sets the rows.
     *
     * @param rows
     *            the new rows
     */
    public void setRows(final List<?> rows) {
        this.rows = rows;
    }

}
