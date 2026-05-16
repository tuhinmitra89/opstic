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
@Service("uiExecutionValidator")
public class UIExecutionValidator implements Validator {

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
        if (executionBean.getReferenceOS().startsWith("Please")) {
            executionBean.setReferenceOS("");
            ValidationUtils.rejectIfEmptyOrWhitespace(errors, "referenceOS", "required-reference-os", "Please Select Reference OS");
        } else if (executionBean.getCombinedReferenceBrowserVer() == null
            || executionBean.getCombinedReferenceBrowserVer().startsWith("Please")) {
            executionBean.setCombinedReferenceBrowserVer("");
            ValidationUtils.rejectIfEmptyOrWhitespace(errors, "combinedReferenceBrowserVer",
                "required-getCombinedReferenceBrowserVer", "Please Select Reference Browser Version");
        } else if (executionBean.getFormFatcor() == null || executionBean.getFormFatcor().startsWith("Please")) {
            executionBean.setFormFatcor("");
            ValidationUtils.rejectIfEmptyOrWhitespace(errors, "formFatcor", "required-formFatcor", "Please Select FormFatcor");
        } else if (executionBean.getHost().equals("")) {
            ValidationUtils.rejectIfEmptyOrWhitespace(errors, "host", "required-username", "Please enter Grid URL");
        } else if (executionBean.getBatchName().equals("")) {
            ValidationUtils.rejectIfEmptyOrWhitespace(errors, "batchName", "required-batchname", "Please choose an excel file");
        } else if (executionBean.getSelectedURLMapKeys().equals("") || executionBean.getSelectedURLMapKeys() == null) {
            ValidationUtils.rejectIfEmptyOrWhitespace(errors, "selectedURLMapKeys", "required-test-url",
                "Please Select a Test URL From URL List To Execute");
        } else if (executionBean.getSelectedBroswer().equals("") || executionBean.getSelectedBroswer() == null) {
            ValidationUtils.rejectIfEmptyOrWhitespace(errors, "selectedBroswer", "required-reference-browser",
                "Please Select Target Browser - OS Combination From Grid");
        }

    }

}
