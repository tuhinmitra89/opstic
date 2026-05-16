package com.capgemini.ip.mavuno.validator.authorization;

import org.apache.commons.lang3.StringUtils;
import org.springframework.validation.Errors;
import org.springframework.validation.ValidationUtils;
import org.springframework.validation.Validator;

import com.capgemini.ip.mavuno.persistence.entity.User;
import com.capgemini.ip.mavuno.service.bean.form.ResetPasswordForm;

/**
 * The Class LoginValidator.
 */
public class LoginValidator implements Validator {

	/*
	 * (non-Javadoc)
	 * 
	 * @see org.springframework.validation.Validator#supports(java.lang.Class)
	 */
	@Override
	public boolean supports(final Class<?> aClass) {
		return User.class.isAssignableFrom(aClass);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see org.springframework.validation.Validator#validate(java.lang.Object,
	 * org.springframework.validation.Errors)
	 */
	@Override
	public void validate(final Object obj, final Errors errors) {
		final User user = (User) obj;
		if (StringUtils.isEmpty(user.getUsername()) && StringUtils.isEmpty(user.getPassword())) {
			ValidationUtils.rejectIfEmptyOrWhitespace(errors, "username", "required-username", "Please enter username");
			ValidationUtils.rejectIfEmptyOrWhitespace(errors, "password", "required-password", "Please enter password");
		} else if (StringUtils.isEmpty(user.getUsername())) {
			ValidationUtils.rejectIfEmptyOrWhitespace(errors, "username", "required-username", "Please enter username");
		} else if (StringUtils.isEmpty(user.getPassword())) {
			ValidationUtils.rejectIfEmptyOrWhitespace(errors, "password", "required-password", "Please enter password");
		}

	}

	/*
	 * (non-Javadoc) To validate the Login for for required attributes
	 * 
	 * @see org.springframework.validation.Validator#validate(java.lang.Object,
	 * org.springframework.validation.Errors)
	 */

	/**
	 * Validate reset password.
	 *
	 * @param resetPwdObj
	 *            the reset pwd obj
	 * @param errors
	 *            the errors
	 */
	public void validateResetPassword(final ResetPasswordForm resetPwdObj, final Errors errors) {
		if (StringUtils.isEmpty(resetPwdObj.getUsername())) {
			ValidationUtils.rejectIfEmptyOrWhitespace(errors, "username", "required-username", "Please enter username");
		}
		if (StringUtils.isEmpty(resetPwdObj.getCurrentPassword())) {
			ValidationUtils.rejectIfEmptyOrWhitespace(errors, "currentPassword", "required-currentPassword",
				"Please enter current password");
		}
		if (StringUtils.isEmpty(resetPwdObj.getNewPassword())) {
			ValidationUtils.rejectIfEmptyOrWhitespace(errors, "newPassword", "required-newPassword", "Please enter password");
		}
		if (StringUtils.isEmpty(resetPwdObj.getConfirmPassword())) {
			ValidationUtils.rejectIfEmptyOrWhitespace(errors, "confirmPassword", "required-confirmPassword",
				"Please enter password");
		}
		if (resetPwdObj.getNewPassword().equals(resetPwdObj.getUsername())) {
			errors.rejectValue("newPassword", "mismatch", "Password should not be same with your UserName");
		}
		if (resetPwdObj.getNewPassword().equals(resetPwdObj.getCurrentPassword())) {
			errors.rejectValue("newPassword", "required-newPassword", "New password and current password are equal");
		}
		if (!resetPwdObj.getNewPassword().equals(resetPwdObj.getConfirmPassword())) {
			errors.rejectValue("confirmPassword", "required-confirmPassword", "New password and confirm password are not equal");
		}
	}

	/**
	 * Validate forgot password.
	 *
	 * @param resetPwdObj
	 *            the reset pwd obj
	 * @param errors
	 *            the errors
	 */
	public void validateForgotPassword(final ResetPasswordForm resetPwdObj, final Errors errors) {
		if (StringUtils.isEmpty(resetPwdObj.getUsername())) {
			ValidationUtils.rejectIfEmptyOrWhitespace(errors, "username", "required-username", "Please enter username");
		}
		if (StringUtils.isEmpty(resetPwdObj.getNewPassword())) {
			ValidationUtils.rejectIfEmptyOrWhitespace(errors, "newPassword", "required-newPassword", "Please enter password");
		}
		if (StringUtils.isEmpty(resetPwdObj.getConfirmPassword())) {
			ValidationUtils.rejectIfEmptyOrWhitespace(errors, "confirmPassword", "required-confirmPassword",
				"Please enter password");
		}
		if (resetPwdObj.getNewPassword().equals(resetPwdObj.getUsername())) {
			errors.rejectValue("newPassword", "mismatch", "Password should not be same with your UserName");
		}
		if (!resetPwdObj.getNewPassword().equals(resetPwdObj.getConfirmPassword())) {
			errors.rejectValue("confirmPassword", "required-confirmPassword", "New password and confirm password are not equal");
		}
	}


	/**
	 * Validate unlock user.
	 *
	 * @param user
	 *            the user
	 * @param errors
	 *            the errors
	 */
	public void validateUnlockUser(final User user, final Errors errors) {
		if (StringUtils.isEmpty(user.getUsername())) {
			ValidationUtils.rejectIfEmptyOrWhitespace(errors, "username", "required-username", "Please enter username");
		}
		if (StringUtils.isEmpty(user.getPassword())) {
			ValidationUtils.rejectIfEmptyOrWhitespace(errors, "password", "required-password", "Please enter password");
		}
		if (StringUtils.isEmpty(user.getEmailId())) {
			ValidationUtils.rejectIfEmptyOrWhitespace(errors, "emailId", "required-email", "Please enter email");
		}
		if (StringUtils.isEmpty(user.getFirstname())) {
			ValidationUtils.rejectIfEmptyOrWhitespace(errors, "firstname", "required-firstname", "Please enter firstname");
		}
		if (StringUtils.isEmpty(user.getLastname())) {
			ValidationUtils.rejectIfEmptyOrWhitespace(errors, "lastname", "required-lastname", "Please enter lastname");
		}
	}
}
