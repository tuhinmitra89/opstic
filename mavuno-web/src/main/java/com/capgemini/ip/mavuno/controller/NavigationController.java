package com.capgemini.ip.mavuno.controller;

/**
 * This controller is used for initial Navigations.
 */

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.capgemini.ip.mavuno.persistence.entity.User;
import com.capgemini.ip.mavuno.persistence.service.UserService;
import com.capgemini.ip.mavuno.utilities.ApplicationContextProvider;
import com.capgemini.ip.mavuno.validator.authorization.LoginValidator;

/**
 * The Class NavigationController.
 */
@Controller
public class NavigationController {

    /** The application context provider. */
    @Autowired
    private ApplicationContextProvider applicationContextProvider;

    /** The user service. */
    @Autowired
    private UserService userService;

    /** The login validator. */
    @Autowired
    private LoginValidator loginValidator;

    /**
     * Home page.
     *
     * @return the model and view
     */
    @RequestMapping(value = "/", method = RequestMethod.GET)
    public ModelAndView homePage() {
        return new ModelAndView("landing", "user", new User());
    }

    /**
     * Index page.
     *
     * @param request
     *            the request
     * @return the model and view
     */
    @RequestMapping(value = "/home", method = RequestMethod.GET)
    public ModelAndView indexPage(final HttpServletRequest request) {
        return new ModelAndView("home");
    }

    /**
     * Login page.
     *
     * @param user
     *            the user
     * @param bindingResult
     *            the binding result
     * @return the model and view
     */
    @RequestMapping(value = "/landing", method = RequestMethod.GET)
    public ModelAndView loginPage(@ModelAttribute("user") final User user, final BindingResult bindingResult) {
        return new ModelAndView("landing", "user", new User());
    }

    /**
     * Unlock user page.
     *
     * @param user
     *            the user
     * @param bindingResult
     *            the binding result
     * @param request
     *            the request
     * @return the model and view
     */
    @RequestMapping(value = "/viewUnlockUser", method = RequestMethod.GET)
    public ModelAndView unlockUserPage(@ModelAttribute final User user, final BindingResult bindingResult,
        final HttpServletRequest request) {
        return new ModelAndView("unlockUser", "user", user);
    }

    /**
     * Unlock user.
     *
     * @param user
     *            the user
     * @param bindingResult
     *            the binding result
     * @param request
     *            the request
     * @param map
     *            the map
     * @param errors
     *            the errors
     * @return the model and view
     */
//    @RequestMapping(value = "/unlockUser", method = RequestMethod.POST)
//    public ModelAndView unlockUser(@ModelAttribute final User user, final BindingResult bindingResult,
//        final HttpServletRequest request, final ModelMap map, final Errors errors) {
//        String status = "failed";
//        loginValidator.validateUnlockUser(user, errors);
//        if (errors.getErrorCount() <= 0) {
//            status = userService.unlockUser(user);
//        }
//        if (status.equalsIgnoreCase("success")) {
//            map.addAttribute("successView", "User unlocked successfully");
//            return new ModelAndView("landing", "user", new User());
//        } else {
//            if (errors.getErrorCount() > 0) {
//                errors.rejectValue("", "", "UserId and/or Password is incorrect");
//            } else if (status.equalsIgnoreCase("unlocked")) {
//                errors.rejectValue("", "", "User is not Locked. Please try to Login with your Existing Password");
//            }
//            return new ModelAndView("unlockUser", "user", user);
//        }
//    }
    @RequestMapping(value = "/unlockUser", method = RequestMethod.GET)
    public ModelAndView unlockUser(@RequestParam(value = "id", required = true) final Long id, final RedirectAttributes redirectAttributes){
    this.userService.unlockUser(id);
    redirectAttributes.addFlashAttribute("successView", "User Unlocked successfully");
    return new ModelAndView("redirect:listUser");
    }

    /**
     * Gets the application context provider.
     *
     * @return the applicationContextProvider
     */
    public ApplicationContextProvider getApplicationContextProvider() {
        return applicationContextProvider;
    }

    /**
     * Sets the application context provider.
     *
     * @param applicationContextProvider
     *            the applicationContextProvider to set
     */
    public void setApplicationContextProvider(final ApplicationContextProvider applicationContextProvider) {
        this.applicationContextProvider = applicationContextProvider;
    }


}
