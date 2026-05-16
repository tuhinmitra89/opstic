package com.capgemini.ip.mavuno.service.bean.form;

/**
 * The Class WaittimeConfigForm.
 */
public class WaittimeConfigForm {

	/** The id. */
	private Long id;

	/** The user id. */
	private Long userId;

	/** The driver implicit waittime. */
	private int driverImplicitWaittime;

	/** The childwindow waittime. */
	private int childwindowWaittime;

	/** The navigatetourl waittime. */
	private int navigatetourlWaittime;

	/** The element retry waittime. */
	private int elementRetryWaittime;

	/** The baseurl waittime. */
	private int baseurlWaittime;

	/** Email notifications */
	private boolean emailIndicator;

	private boolean parallelExecutionIndicator;


	/**
	 * Gets the id.
	 *
	 * @return the id
	 */
	public Long getId() {
		return id;
	}

	/**
	 * Sets the id.
	 *
	 * @param id
	 *            the new id
	 */
	public void setId(final Long id) {
		this.id = id;
	}

	/**
	 * Gets the user id.
	 *
	 * @return the user id
	 */
	public Long getUserId() {
		return userId;
	}

	/**
	 * Sets the user id.
	 *
	 * @param userId
	 *            the new user id
	 */
	public void setUserId(final Long userId) {
		this.userId = userId;
	}

	/**
	 * Gets the driver implicit waittime.
	 *
	 * @return the driver implicit waittime
	 */
	public int getDriverImplicitWaittime() {
		return driverImplicitWaittime;
	}

	/**
	 * Sets the driver implicit waittime.
	 *
	 * @param driverImplicitWaittime
	 *            the new driver implicit waittime
	 */
	public void setDriverImplicitWaittime(final int driverImplicitWaittime) {
		this.driverImplicitWaittime = driverImplicitWaittime;
	}

	/**
	 * Gets the childwindow waittime.
	 *
	 * @return the childwindow waittime
	 */
	public int getChildwindowWaittime() {
		return childwindowWaittime;
	}

	/**
	 * Sets the childwindow waittime.
	 *
	 * @param childwindowWaittime
	 *            the new childwindow waittime
	 */
	public void setChildwindowWaittime(final int childwindowWaittime) {
		this.childwindowWaittime = childwindowWaittime;
	}

	/**
	 * Gets the navigatetourl waittime.
	 *
	 * @return the navigatetourl waittime
	 */
	public int getNavigatetourlWaittime() {
		return navigatetourlWaittime;
	}

	/**
	 * Sets the navigatetourl waittime.
	 *
	 * @param navigatetourlWaittime
	 *            the new navigatetourl waittime
	 */
	public void setNavigatetourlWaittime(final int navigatetourlWaittime) {
		this.navigatetourlWaittime = navigatetourlWaittime;
	}

	/**
	 * Gets the element retry waittime.
	 *
	 * @return the element retry waittime
	 */
	public int getElementRetryWaittime() {
		return elementRetryWaittime;
	}

	/**
	 * Sets the element retry waittime.
	 *
	 * @param elementRetryWaittime
	 *            the new element retry waittime
	 */
	public void setElementRetryWaittime(final int elementRetryWaittime) {
		this.elementRetryWaittime = elementRetryWaittime;
	}

	/**
	 * Gets the baseurl waittime.
	 *
	 * @return the baseurl waittime
	 */
	public int getBaseurlWaittime() {
		return baseurlWaittime;
	}

	/**
	 * Sets the baseurl waittime.
	 *
	 * @param baseurlWaittime
	 *            the new baseurl waittime
	 */
	public void setBaseurlWaittime(final int baseurlWaittime) {
		this.baseurlWaittime = baseurlWaittime;
	}

	/**
	 * Checks if is email indicator.
	 *
	 * @return true, if is email indicator
	 */
	public boolean isEmailIndicator() {
		return emailIndicator;
	}

	/**
	 * Sets the email indicator.
	 *
	 * @param emailIndicator
	 *            the new email indicator
	 */
	public void setEmailIndicator(final boolean emailIndicator) {
		this.emailIndicator = emailIndicator;
	}

	/**
	 * Checks if is parallel execution indicator.
	 *
	 * @return true, if is parallel execution indicator
	 */
	public boolean isParallelExecutionIndicator() {
		return parallelExecutionIndicator;
	}

	/**
	 * Sets the parallel execution indicator.
	 *
	 * @param parallelExecutionIndicator
	 *            the new parallel execution indicator
	 */
	public void setParallelExecutionIndicator(final boolean parallelExecutionIndicator) {
		this.parallelExecutionIndicator = parallelExecutionIndicator;
	}
}
