package com.capgemini.ip.mavuno.alm.utils;

/**
 * The Class Assert.
 * 
 * @author marathod
 */
public class Assert {

    /**
     * Assert true.
     *
     * @param errorMessage
     *            the error message
     * @param assertee
     *            the assertee
     */
    public static final void assertTrue(final String errorMessage, final boolean assertee) {
        if (!assertee) {
            throw new RuntimeException(errorMessage);
        }
    }

    /**
     * Assert equals.
     *
     * @param errorMessage
     *            the error message
     * @param expressionOne
     *            the expression one
     * @param expressionTwo
     *            the expression two
     */
    public static final void assertEquals(final String errorMessage, final String expressionOne, final String expressionTwo) {
        if (!expressionOne.equals(expressionTwo)) {
            throw new RuntimeException(errorMessage);
        }
    }

    /**
     * Assert equals.
     *
     * @param errorMessage
     *            the error message
     * @param expressionOne
     *            the expression one
     * @param expressionTwo
     *            the expression two
     */
    public static void assertEquals(final String errorMessage, final int expressionOne, final int expressionTwo) {
        if (expressionOne != expressionTwo) {
            throw new RuntimeException(errorMessage);
        }
    }

    /**
     * Assert null.
     *
     * @param errorMessage
     *            the error message
     * @param assertee
     *            the assertee
     */
    public static void assertNull(final String errorMessage, final String assertee) {
        if (assertee != null) {
            throw new RuntimeException(errorMessage);
        }
    }

    /**
     * Assert not null.
     *
     * @param errorMessage
     *            the error message
     * @param assertee
     *            the assertee
     */
    public static void assertNotNull(final String errorMessage, final String assertee) {
        if (assertee == null) {
            throw new RuntimeException(errorMessage);
        }
    }

}
