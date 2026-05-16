package com.capgemini.ip.mavuno.validator.authorization;


import org.springframework.validation.Errors;
import org.springframework.validation.ValidationUtils;
import org.springframework.validation.Validator;

import com.capgemini.ip.mavuno.service.bean.form.ContractForm;

/**
 * The Class ContractValidator.
 */
public class ContractValidator implements Validator {

    /*
     * (non-Javadoc)
     * 
     * @see org.springframework.validation.Validator#supports(java.lang.Class)
     */
    @Override
    public boolean supports(final Class<?> arg0) {
        // TODO Auto-generated method stub
        return false;
    }

    /*
     * (non-Javadoc)
     * 
     * @see org.springframework.validation.Validator#validate(java.lang.Object,
     * org.springframework.validation.Errors)
     */
    @Override
    public void validate(final Object obj, final Errors errors) {
        final ContractForm contractForm = (ContractForm) obj;
        if (contractForm.getUserCapacity() <= 0) {
            ValidationUtils.rejectIfEmptyOrWhitespace(errors, "userCapacity", "required-capacity", "Please enter numeric value");
        }

    }
}
