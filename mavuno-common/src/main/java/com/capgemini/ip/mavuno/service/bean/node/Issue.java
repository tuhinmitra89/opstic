package com.capgemini.ip.mavuno.service.bean.node;

public class Issue {

    private String alignment;
    private int deviation;

    public Issue(final String text, final int dev) {
        this.alignment = text;
        this.deviation = dev;
    }

    public Issue(final String text) {
        this.alignment = text;
    }

    /**
     * @return the alignment
     */
    public String getAlignment() {
        return this.alignment;
    }

    /**
     * @param alignment
     *            the alignment to set
     */
    public void setAlignment(final String alignment) {
        this.alignment = alignment;
    }

    /**
     * @return the deviation
     */
    public int getDeviation() {
        return this.deviation;
    }

    /**
     * @param deviation
     *            the deviation to set
     */
    public void setDeviation(final int deviation) {
        this.deviation = deviation;
    }

    @Override
    public boolean equals(final Object obj) {

        if (obj instanceof Issue) {
            final Issue issue = (Issue) obj;

            if (this.alignment != null && issue.getAlignment() != null && this.alignment.equals(issue.getAlignment())
                && (-5 <= (this.deviation - issue.getDeviation())) && ((this.deviation - issue.getDeviation()) <= 5)) {
                return true;
            }
        }

        return false;
    }

}
