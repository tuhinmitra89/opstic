package com.capgemini.ip.mavuno.exception;

/**
 * The Class MavunoException.
 *
 * @author marathod
 */
public class MavunoException extends Exception {

    /**
     * serialVersionUID variable.
     */
    private static final long serialVersionUID = 2810927552035360882L;

    /** The exception code. */
    private int exceptionCode;

    /**
     * Gets the exception code.
     *
     * @return the exceptionCode
     */
    public int getExceptionCode() {
        return this.exceptionCode;
    }

    /**
     * Sets the exception code.
     *
     * @param exceptionCode
     *            the exceptionCode to set
     */
    public void setExceptionCode(final int exceptionCode) {
        this.exceptionCode = exceptionCode;
    }

    /**
     * Constructor with 0 argument.
     */
    public MavunoException() {
        super();
        // TODO Auto-generated constructor stub
    }

    /**
     * Constructor with 2 arguments of types String and Throwable.
     *
     * @param message
     *            the message
     * @param cause
     *            the cause
     */
    public MavunoException(final String message, final Throwable cause) {
        super(message, cause);
        // TODO Auto-generated constructor stub
    }

    /**
     * Constructor with 1 argument of type String.
     *
     * @param message
     *            the message
     */
    public MavunoException(final String message) {
        super(message);
        // TODO Auto-generated constructor stub
    }

    /**
     * Constructor with 1 argument of type Throwable.
     *
     * @param cause
     *            the cause
     */
    public MavunoException(final Throwable cause) {
        super(cause);
        // TODO Auto-generated constructor stub
    }

    /**
     * Constructor with 2 arguments of types int and String.
     *
     * @param exceptionCode
     *            the exception code
     * @param message
     *            the message
     */
    public MavunoException(final int exceptionCode, final String message) {
        super(message);
        this.exceptionCode = exceptionCode;
    }

    /**
     * Constructor with 2 arguments of types int and String.
     *
     * @param exceptionCode
     *            the exception code
     * @param message
     *            the message
     * @param cause
     *            the cause
     */
    public MavunoException(final int exceptionCode, final String message, final Throwable cause) {
        super(message, cause);
        this.exceptionCode = exceptionCode;
    }
}
