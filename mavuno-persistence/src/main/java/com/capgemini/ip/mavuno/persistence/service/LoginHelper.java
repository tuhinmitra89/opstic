package com.capgemini.ip.mavuno.persistence.service;


import java.sql.Timestamp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.capgemini.ip.mavuno.persistence.entity.User;
import com.capgemini.ip.mavuno.service.bean.form.ResetPasswordForm;
import com.capgemini.ip.mavuno.service.encryption.EncryptionService;

/**
 * The Class LoginHelper.
 */
@Service
public class LoginHelper {

	/** The user service. */
	@Autowired
	private UserService userService;

	/** The encryption service. */
	@Autowired
	EncryptionService encryptionService;

	/**
	 * Authenticate user.
	 *
	 * @param user
	 *            the user
	 * @return true, if successful
	 */
	public boolean authenticateUser(final User user) {
		boolean isAuthenticated = false;
		final User userDomain = this.userService.getUserByUsername(user.getUsername());
		if (userDomain != null && this.encryptionService.matches(user.getPassword(), userDomain.getPassword())) {
			user.setLoginIndicator(userDomain.isLoginIndicator());
			user.setUsername(userDomain.getUsername());
			user.setId(userDomain.getId());
			user.setFirstname(userDomain.getFirstname());
			user.setLastname(userDomain.getLastname());
			user.setEmailId(userDomain.getEmailId());
			user.setPassword(userDomain.getPassword());
			user.setRole(userDomain.getRole());
			if (userDomain.getSubOrganization() != null) {
				user.setSubOrganization(userDomain.getSubOrganization());
			}
			user.setLockIndicator(userDomain.isLockIndicator());
			user.setOtpLinkIndicator(userDomain.isOtpLinkIndicator());
			user.setOtpLinkGeneratedTime(userDomain.getOtpLinkGeneratedTime());
			user.setOtpLinkRequestedTime(userDomain.getOtpLinkGeneratedTime());
			user.setSessionId(userDomain.getSessionId());
			user.setLoginAttemptCount(0);
			isAuthenticated = true;
		} else {
			if (userDomain != null) {
				user.setLockIndicator(updateLockIndicator(userDomain));
				user.setLoginIndicator(userDomain.isLoginIndicator());
			}
			user.setRole(user.getRole());
			user.setSubOrganization(user.getSubOrganization());
			this.updateLoginAttemptCount(user);

		}
		return isAuthenticated;
	}

	/**
	 * Gets the user service.
	 *
	 * @return the userService
	 */
	public UserService getUserService() {
		return this.userService;
	}

	/**
	 * Sets the user service.
	 *
	 * @param userService
	 *            the userService to set
	 */
	public void setUserService(final UserService userService) {
		this.userService = userService;
	}

	/**
	 * Proccess logout.
	 *
	 * @param username
	 *            the username
	 */
	public void proccessLogout(final String username) {
		final User userDomain = this.userService.getUserByUsername(username);
		if (userDomain != null) {
			userDomain.setLoginIndicator(false);
			this.userService.updateUser(userDomain);
		}
	}


	/**
	 * Update login attempt count.
	 *
	 * @param user
	 *            the user
	 */
	public void updateLoginAttemptCount(final User user) {
		final User userDomain = this.userService.getUserByUsername(user.getUsername());
		if (userDomain != null) {
			userDomain.setLoginAttemptCount(userDomain.getLoginAttemptCount() + 1);

			userDomain.setLockIndicator(updateLockIndicator(userDomain));

			this.userService.updateUser(userDomain);
		}
	}

	/**
	 * Update lock indicator.
	 *
	 * @param user
	 *            the user
	 * @return true, if successful
	 */
	public boolean updateLockIndicator(final User user) {
		if (user != null && user.getLoginAttemptCount() >= 3) {
			return true;
		}
		return false;
	}


	/**
	 * Update user.
	 *
	 * @param user
	 *            the user
	 */
	public void updateUser(final User user) {
		final User userDomain = this.userService.getUserByUsername(user.getUsername());
		userDomain.setLoginIndicator(true);
		userDomain.setUsername(userDomain.getUsername());
		userDomain.setId(userDomain.getId());
		userDomain.setFirstname(userDomain.getFirstname());
		userDomain.setLastname(userDomain.getLastname());
		userDomain.setEmailId(userDomain.getEmailId());
		userDomain.setPassword(userDomain.getPassword());
		userDomain.setRole(userDomain.getRole());
		userDomain.setLockIndicator(userDomain.isLockIndicator());
		userDomain.setOtpLinkIndicator(userDomain.isOtpLinkIndicator());
		userDomain.setOtpLinkGeneratedTime(userDomain.getOtpLinkGeneratedTime());
		userDomain.setOtpLinkRequestedTime(userDomain.getOtpLinkGeneratedTime());
		userDomain.setSessionId(user.getSessionId());
		userDomain.setLoginAttemptCount(0);
		userDomain.setLastLoginTimestamp(new Timestamp(System.currentTimeMillis()));
		this.userService.updateUser(userDomain);
	}

	/**
	 * Update password.
	 *
	 * @param resetPasswordForm
	 *            the reset password form
	 * @return the string
	 */
	public String updatePassword(final ResetPasswordForm resetPasswordForm) {
		String status = "failed";
		final User userDomain = this.userService.getUserByUsername(resetPasswordForm.getUsername());
		if (userDomain != null && this.encryptionService.matches(resetPasswordForm.getCurrentPassword(), userDomain.getPassword())) {
			userDomain.setPassword(this.encryptionService.encode(resetPasswordForm.getNewPassword()));
			userDomain.setLockIndicator(false);
			userDomain.setLoginAttemptCount(0);
			this.userService.updateUser(userDomain);
			status = "success";
		}
		return status;
	}

	public String updateForgottenPassword(final ResetPasswordForm resetPasswordForm) {
		String status = "failed";
		final User userDomain = this.userService.getUserByUsername(resetPasswordForm.getUsername());
		if (userDomain != null) {
			userDomain.setPassword(this.encryptionService.encode(resetPasswordForm.getNewPassword()));
			userDomain.setLockIndicator(false);
			userDomain.setLoginAttemptCount(0);
			userDomain.setExpirationLink(null);
			this.userService.updateUser(userDomain);
			status = "success";
		}
		return status;
	}

}
