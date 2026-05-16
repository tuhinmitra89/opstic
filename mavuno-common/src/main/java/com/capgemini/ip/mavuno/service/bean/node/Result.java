package com.capgemini.ip.mavuno.service.bean.node;

import com.capgemini.ip.mavuno.service.constants.KeyConstants;

public class Result {

	private String status;
	private String message;

	private String environmentalError;

	public Result(final String status, final String msg) {
		this.status = status;
		this.message = msg;
		this.environmentalError = KeyConstants.NO_ENVIRONMENTAL_ERROR;
	}

	public Result(final String status, final String msg, final String environmentalError) {
		this.status = status;
		this.message = msg;
		this.environmentalError = environmentalError;
	}

	/**
	 * @return the status
	 */
	public String getStatus() {
		return status;
	}

	/**
	 * @param status
	 *            the status to set
	 */
	public void setStatus(final String status) {
		this.status = status;
	}

	/**
	 * @return the message
	 */
	public String getMessage() {
		return message;
	}

	/**
	 * @param message
	 *            the message to set
	 */
	public void setMessage(final String message) {
		this.message = message;
	}

	public String getEnvironmentalError() {
		return environmentalError;
	}

	public void setEnvironmentalError(final String environmentalError) {
		this.environmentalError = environmentalError;
	}

}
