/**
 * 
 */
package com.capgemini.ip.mavuno.validator;

import org.springframework.stereotype.Service;
import org.springframework.validation.Errors;
import org.springframework.validation.ValidationUtils;
import org.springframework.validation.Validator;

import com.capgemini.ip.mavuno.persistence.entity.User;
import com.capgemini.ip.mavuno.service.bean.executor.ExecutionBean;

/**
 * @author nwahane
 * 
 */
@Service("executionValidator")
public class ExecutionValidator implements Validator {

    @Override
    public boolean supports(final Class aClass) {
        // just validate the Login instances
        return User.class.isAssignableFrom(aClass);
    }

    /*
     * (non-Javadoc) To validate the Login for for required attributes
     * 
     * @see org.springframework.validation.Validator#validate(java.lang.Object,
     * org.springframework.validation.Errors)
     */
    @Override
    public void validate(final Object obj, final Errors errors) {

        ExecutionBean executionBean = (ExecutionBean) obj;
        if (executionBean.getHost().equals("")) {
            ValidationUtils.rejectIfEmptyOrWhitespace(errors, "host", "required-username", "Please Enter Grid URL");
        } else if (executionBean.getBatchName().equals("")) {
            ValidationUtils.rejectIfEmptyOrWhitespace(errors, "batchName", "required-batchname",
                "Please Select an Excel File and Submit");
        } else if (executionBean.getTestCaseNames().equals("")) {
            ValidationUtils.rejectIfEmptyOrWhitespace(errors, "testCaseNames", "required-testcase",
                "Please Select a Test Case From Recorded TestCase List to Execute");
        } else if (executionBean.getReferenceBrowser() == null) {
            ValidationUtils.rejectIfEmptyOrWhitespace(errors, "selectedBroswer", "required-browser",
                "Please Select Target Browser - OS Combination From Grid");
        }

    }

}
