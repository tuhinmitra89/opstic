package com.capgemini.ip.mavuno.controller;

import java.io.IOException;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.openqa.selenium.remote.RemoteWebDriver;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.capgemini.ip.mavuno.service.driver.DriverCreator;

/**
 * The Class RecordingController.
 */
@Controller
public class RecordingController {

    /** The driver creator. */
    @Autowired
    private DriverCreator driverCreator;

    /**
     * New recording.
     *
     * @param response
     *            the response
     * @return the model and view
     * @throws IOException
     *             Signals that an I/O exception has occurred.
     */
    @RequestMapping(value = "/recordNew")
    public ModelAndView newRecording(final HttpServletResponse response) throws IOException {
        return new ModelAndView("newRecording");
    }

    /**
     * Start new recording.
     *
     * @param request
     *            the request
     * @param response
     *            the response
     * @return the model and view
     * @throws IOException
     *             Signals that an I/O exception has occurred.
     */
    @RequestMapping(value = "/startNewRecoding")
    public ModelAndView startNewRecording(final HttpServletRequest request, final HttpServletResponse response) throws IOException {

        return new ModelAndView();
    }

    /**
     * Stop new recording.
     *
     * @param request
     *            the request
     * @param response
     *            the response
     * @return the model and view
     * @throws IOException
     *             Signals that an I/O exception has occurred.
     */
    @RequestMapping(value = "/stopNewRecoding")
    public ModelAndView stopNewRecording(final HttpServletRequest request, final HttpServletResponse response) throws IOException {
        if (request.getSession().getAttribute("recordingDriver") != null) {
            RemoteWebDriver driver = (RemoteWebDriver) request.getSession().getAttribute("recordingDriver");
            driver.quit();
        }
        return new ModelAndView();
    }
}
