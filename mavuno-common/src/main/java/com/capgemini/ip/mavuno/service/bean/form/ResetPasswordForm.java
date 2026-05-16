package com.capgemini.ip.mavuno.service.bean.form;

/**
 * The Class ResetPasswordForm.
 */
public class ResetPasswordForm {

	/** The username. */
	private String username;

	/** The current password. */
	private String currentPassword;

	/** The new password. */
	private String newPassword;

	/** The confirm password. */
	private String confirmPassword;

	/** The encrypted data. */
	private String encryptedData;

	/** The form forgot password page. */
	private boolean formForgotPasswordPage;

	/**
	 * Gets the encrypted data.
	 *
	 * @return the encrypted data
	 */
	public String getEncryptedData() {
		return this.encryptedData;
	}

	/**
	 * Sets the encrypted data.
	 *
	 * @param encryptedData
	 *            the new encrypted data
	 */
	public void setEncryptedData(final String encryptedData) {
		this.encryptedData = encryptedData;
	}

	/**
	 * Gets the username.
	 *
	 * @return the username
	 */
	public String getUsername() {
		return this.username;
	}

	/**
	 * Sets the username.
	 *
	 * @param username
	 *            the username to set
	 */
	public void setUsername(final String username) {
		this.username = username;
	}

	/**
	 * Gets the current password.
	 *
	 * @return the currentPassword
	 */
	public String getCurrentPassword() {
		return this.currentPassword;
	}

	/**
	 * Sets the current password.
	 *
	 * @param currentPassword
	 *            the currentPassword to set
	 */
	public void setCurrentPassword(final String currentPassword) {
		this.currentPassword = currentPassword;
	}

	/**
	 * Gets the new password.
	 *
	 * @return the newPassword
	 */
	public String getNewPassword() {
		return this.newPassword;
	}

	/**
	 * Sets the new password.
	 *
	 * @param newPassword
	 *            the newPassword to set
	 */
	public void setNewPassword(final String newPassword) {
		this.newPassword = newPassword;
	}

	/**
	 * Gets the confirm password.
	 *
	 * @return the confirmPassword
	 */
	public String getConfirmPassword() {
		return this.confirmPassword;
	}

	/**
	 * Sets the confirm password.
	 *
	 * @param confirmPassword
	 *            the confirmPassword to set
	 */
	public void setConfirmPassword(final String confirmPassword) {
		this.confirmPassword = confirmPassword;
	}

	public boolean isFormForgotPasswordPage() {
		return formForgotPasswordPage;
	}

	public void setFormForgotPasswordPage(final boolean formForgotPasswordPage) {
		this.formForgotPasswordPage = formForgotPasswordPage;
	}
}
