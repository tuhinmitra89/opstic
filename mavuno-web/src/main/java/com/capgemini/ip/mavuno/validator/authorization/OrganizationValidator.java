package com.capgemini.ip.mavuno.validator.authorization;

import org.apache.commons.lang3.StringUtils;
import org.springframework.validation.Errors;
import org.springframework.validation.ValidationUtils;
import org.springframework.validation.Validator;

import com.capgemini.ip.mavuno.persistence.entity.Organization;

/**
 * The Class OrganizationValidator.
 */
public class OrganizationValidator implements Validator {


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
        final Organization organization = (Organization) obj;
        if (StringUtils.isEmpty(organization.getName())) {
            ValidationUtils.rejectIfEmptyOrWhitespace(errors, "name", "required-userId", "Please enter username");

        }

    }

}
