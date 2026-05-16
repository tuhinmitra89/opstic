package com.capgemini.ip.mavuno.service.bean.form;

public class AlmSettingForm {

	/** The qc login name. */
	private String qcLoginName;

	/** The qc password. */
	private String qcPassword;

	/** The qc domain name. */
	private String qcDomainName;

	/** The qc project name. */
	private String qcProjectName;

	/** The qc url. */
	private String qcUrl;

	/** ALM setting id. */
	private String qcAlmSettingIdForOptik;

	/** The qc active. */
	private String qcActive;

	/** The enable qc. */
	private boolean hasAlmCredentials;

	private String message;

	/**
	 * @return the qcUrl
	 */
	public String getQcUrl() {
		return qcUrl;
	}

	/**
	 * @param qcUrl
	 *            the qcUrl to set
	 */
	public void setQcUrl(final String qcUrl) {
		this.qcUrl = qcUrl;
	}


	/**
	 * @return the qcLoginName
	 */
	public String getQcLoginName() {
		return qcLoginName;
	}

	/**
	 * @param qcLoginName
	 *            the qcLoginName to set
	 */
	public void setQcLoginName(final String qcLoginName) {
		this.qcLoginName = qcLoginName;
	}

	/**
	 * @return the qcPassword
	 */
	public String getQcPassword() {
		return qcPassword;
	}

	/**
	 * @param qcPassword
	 *            the qcPassword to set
	 */
	public void setQcPassword(final String qcPassword) {
		this.qcPassword = qcPassword;
	}

	/**
	 * @return the qcDomainName
	 */
	public String getQcDomainName() {
		return qcDomainName;
	}

	/**
	 * @param qcDomainName
	 *            the qcDomainName to set
	 */
	public void setQcDomainName(final String qcDomainName) {
		this.qcDomainName = qcDomainName;
	}

	/**
	 * @return the qcProjectName
	 */
	public String getQcProjectName() {
		return qcProjectName;
	}

	/**
	 * @param qcProjectName
	 *            the qcProjectName to set
	 */
	public void setQcProjectName(final String qcProjectName) {
		this.qcProjectName = qcProjectName;
	}

	/**
	 * @return the qcActive
	 */
	public String getQcActive() {
		return qcActive;
	}

	/**
	 * @param qcActive
	 *            the qcActive to set
	 */
	public void setQcActive(final String qcActive) {
		this.qcActive = qcActive;
	}

	public boolean isHasAlmCredentials() {
		return hasAlmCredentials;
	}

	public void setHasAlmCredentials(final boolean hasAlmCredentials) {
		this.hasAlmCredentials = hasAlmCredentials;
	}

	public String getQcAlmSettingIdForOptik() {
		return qcAlmSettingIdForOptik;
	}

	public void setQcAlmSettingIdForOptik(final String qcAlmSettingIdForOptik) {
		this.qcAlmSettingIdForOptik = qcAlmSettingIdForOptik;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(final String message) {
		this.message = message;
	}
}
