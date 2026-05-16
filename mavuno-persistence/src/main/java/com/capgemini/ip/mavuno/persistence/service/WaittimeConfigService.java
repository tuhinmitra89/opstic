package com.capgemini.ip.mavuno.persistence.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.capgemini.ip.mavuno.persistence.entity.User;
import com.capgemini.ip.mavuno.persistence.entity.WaittimeConfig;
import com.capgemini.ip.mavuno.persistence.interfaces.UserDAO;
import com.capgemini.ip.mavuno.persistence.interfaces.WaittimeConfigDAO;
import com.capgemini.ip.mavuno.service.bean.form.WaittimeConfigForm;

/**
 * The Class WaittimeConfigService.
 */
@Service
public class WaittimeConfigService {

    /** The user dao. */
    @Autowired
    private UserDAO userDAO;

    /** The waittime config dao. */
    @Autowired
    WaittimeConfigDAO waittimeConfigDAO;

    /**
     * Sets the waittime config for user.
     *
     * @param userName
     *            the user name
     * @param waittimeConfigForm
     *            the waittime config form
     */
    public void setWaittimeConfigForUser(final String userName, final WaittimeConfigForm waittimeConfigForm) {
        boolean isWaittimeConfigPresent = true;
        final User user = userDAO.getUserByUsername(userName);
        WaittimeConfig waittimeConfig = waittimeConfigDAO.getWaittimeConfig(user.getId());
        if (waittimeConfig == null) {
            waittimeConfig = new WaittimeConfig();
            isWaittimeConfigPresent = false;
        }
        waittimeConfig = buildWaittimeConfig(waittimeConfig, waittimeConfigForm, user);
        waittimeConfigDAO.setWaittimeConfigForUser(waittimeConfig, isWaittimeConfigPresent);
    }

    /**
     * Gets the waittime config for user.
     *
     * @param userName
     *            the user name
     * @return the waittime config for user
     */
    public WaittimeConfigForm getWaittimeConfigForUser(final String userName) {
        final User user = userDAO.getUserByUsername(userName);
        final WaittimeConfig waittimeConfig = waittimeConfigDAO.getWaittimeConfig(user.getId());
        if (waittimeConfig == null) {
            final User adminUser = userDAO.getAdminUser(user);
            if (adminUser == null) {
                final User globalAdminUser = userDAO.getGlobalAdminUser();
                return setWaittimeConfigForm(waittimeConfigDAO.getWaittimeConfig(globalAdminUser.getId()));
            } else {
                final WaittimeConfig adminWaittimeConfig = waittimeConfigDAO.getWaittimeConfig(adminUser.getId());
                if (adminWaittimeConfig == null) {
                    final User globalAdminUser = userDAO.getGlobalAdminUser();
                    return setWaittimeConfigForm(waittimeConfigDAO.getWaittimeConfig(globalAdminUser.getId()));
                } else {
                    return setWaittimeConfigForm(adminWaittimeConfig);
                }
            }
        } else {
            return setWaittimeConfigForm(waittimeConfig);
        }
    }

    /**
     * Sets the waittime config form.
     *
     * @param waittimeConfig
     *            the waittime config
     * @return the waittime config form
     */
    private WaittimeConfigForm setWaittimeConfigForm(final WaittimeConfig waittimeConfig) {
        final WaittimeConfigForm waittimeConfigForm = new WaittimeConfigForm();
        waittimeConfigForm.setBaseurlWaittime(waittimeConfig.getBaseurlWaittime());
        waittimeConfigForm.setChildwindowWaittime(waittimeConfig.getChildwindowWaittime());
        waittimeConfigForm.setDriverImplicitWaittime(waittimeConfig.getDriverImplicitWaittime());
        waittimeConfigForm.setNavigatetourlWaittime(waittimeConfig.getNavigatetourlWaittime());
        waittimeConfigForm.setElementRetryWaittime(waittimeConfig.getElementRetryWaittime());
        waittimeConfigForm.setEmailIndicator(waittimeConfig.isEmailIndicator());
        waittimeConfigForm.setParallelExecutionIndicator(waittimeConfig.isParallelExecutionIndicator());
        return waittimeConfigForm;
    }

    /**
     * Builds the waittime config.
     *
     * @param waittimeConfig
     *            the waittime config
     * @param waittimeConfigForm
     *            the waittime config form
     * @param user
     *            the user
     * @return the waittime config
     */
    private WaittimeConfig buildWaittimeConfig(final WaittimeConfig waittimeConfig, final WaittimeConfigForm waittimeConfigForm,
        final User user) {
        waittimeConfig.setUser(user);
        waittimeConfig.setBaseurlWaittime(waittimeConfigForm.getBaseurlWaittime());
        waittimeConfig.setChildwindowWaittime(waittimeConfigForm.getChildwindowWaittime());
        waittimeConfig.setDriverImplicitWaittime(waittimeConfigForm.getDriverImplicitWaittime());
        waittimeConfig.setNavigatetourlWaittime(waittimeConfigForm.getNavigatetourlWaittime());
        waittimeConfig.setElementRetryWaittime(waittimeConfigForm.getElementRetryWaittime());
        waittimeConfig.setEmailIndicator(waittimeConfigForm.isEmailIndicator());
        waittimeConfig.setParallelExecutionIndicator(waittimeConfigForm.isParallelExecutionIndicator());
        return waittimeConfig;
    }

}
