package com.capgemini.ip.mavuno.persistence.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.capgemini.ip.mavuno.persistence.entity.SubOrganization;
import com.capgemini.ip.mavuno.service.bean.form.ContractForm;

/**
 * The Class ContractService.
 */
@Service
public class ContractService {

    /** The sub organization service. */
    @Autowired
    private SubOrganizationService subOrganizationService;

    /** The organization service. */
    @Autowired
    private OrganizationService organizationService;

    /**
     * Gets the sub organization service.
     *
     * @return the subOrganizationService
     */
    public SubOrganizationService getSubOrganizationService() {
        return this.subOrganizationService;
    }

    /**
     * Sets the sub organization service.
     *
     * @param subOrganizationService
     *            the subOrganizationService to set
     */
    public void setSubOrganizationService(final SubOrganizationService subOrganizationService) {
        this.subOrganizationService = subOrganizationService;
    }

    /**
     * Gets the organization service.
     *
     * @return the organizationService
     */
    public OrganizationService getOrganizationService() {
        return this.organizationService;
    }

    /**
     * Sets the organization service.
     *
     * @param organizationService
     *            the organizationService to set
     */
    public void setOrganizationService(final OrganizationService organizationService) {
        this.organizationService = organizationService;
    }

    /**
     * Creates the contract.
     *
     * @param contractForm
     *            the contract form
     */
    public void createContract(final ContractForm contractForm) {
        final SubOrganization subOrganization = this.subOrganizationService.getSubOrganizationById(contractForm
            .getSubOrganization());
        subOrganization.setMaxUserCount(contractForm.getUserCapacity());
        this.subOrganizationService.updateContract(subOrganization);
    }

}
