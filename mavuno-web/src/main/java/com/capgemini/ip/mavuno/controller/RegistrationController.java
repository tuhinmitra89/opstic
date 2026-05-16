package com.capgemini.ip.mavuno.controller;

import java.util.Arrays;
import java.util.List;

import javax.mail.MessagingException;
import javax.servlet.ServletException;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.capgemini.ip.mavuno.persistence.entity.User;
import com.capgemini.ip.mavuno.persistence.interfaces.UserDAO;
import com.capgemini.ip.mavuno.persistence.interfaces.WaittimeConfigDAO;
import com.capgemini.ip.mavuno.persistence.service.UserService;
import com.capgemini.ip.mavuno.service.email.EmailNotificationService;


/**
 * The Class RegistrationController.
 */
@Controller
public class RegistrationController {
    /** The logger. */
    private static final Logger logger = Logger.getLogger(RegistrationController.class);
    /** The user service. */
    @Autowired
    private UserService userService;

    /** The mavuno email service. */
    @Autowired
    private EmailNotificationService emailNotificationService;

    /** The user dao. */
    @Autowired
    private UserDAO userDAO;
    /** The waittime config dao. */
    @Autowired
    WaittimeConfigDAO waittimeConfigDAO;


    /**
     * Register.
     *
     * @param requestParam
     *            the request param
     * @return the string
     * @throws ServletException
     *             the servlet exception
     * @throws MessagingException
     *             the messaging exception
     */
    @RequestMapping(value = "/registerPage/{requestParam:.+}", method = RequestMethod.GET)
    public @ResponseBody String register(@PathVariable(value = "requestParam") final String requestParam) throws ServletException,
        MessagingException {

        final String[] paramArray = requestParam.split("~~~");
        final List<String> paramList = Arrays.asList(paramArray);
        final User userRes = new User();
        userRes.setFirstname(paramList.get(0));
        userRes.setLastname(paramList.get(1));
        userRes.setEmailId(paramList.get(2));
        if (paramList.size() > 3) {
            userRes.setComments(paramList.get(3));
        }
        final String status = this.userService.registerUser(userRes);
        final User globalAdminUser = userDAO.getGlobalAdminUser();
        final Long globalAdminUserId = globalAdminUser.getId();
        final boolean isEmailNotify = waittimeConfigDAO.getWaittimeConfig(globalAdminUserId).isEmailIndicator();
        if (status.equals("This Email id is already registered with us.")) {
            logger.info("User already exists..........");
        } else {
            if (isEmailNotify) {
                emailNotificationService.sendRegisterEmail(userRes);
                logger.info("Mail sent!!!");
            } else {
                return "Email functionality is disabled!";
            }
        }
        return status;

    }
}
