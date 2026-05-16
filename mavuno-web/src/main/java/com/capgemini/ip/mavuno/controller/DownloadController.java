package com.capgemini.ip.mavuno.controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.context.ApplicationContext;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.context.support.WebApplicationContextUtils;
import org.springframework.web.servlet.ModelAndView;

/**
 * The Class DownloadController.
 */
@Controller
public class DownloadController {

    /** Size of a byte buffer to read/write file. */
    private static final int BUFFER_SIZE = 4096;


    /**
     * Start recording.
     *
     * @param request
     *            the request
     * @param response
     *            the response
     * @return the model and view
     * @throws IOException
     *             Signals that an I/O exception has occurred.
     */
    @RequestMapping(value = "/download")
    public ModelAndView startRecording(final HttpServletRequest request, final HttpServletResponse response) throws IOException {

        ApplicationContext applicationContext = null;

        applicationContext = WebApplicationContextUtils.getWebApplicationContext(request.getSession().getServletContext());

        final Resource template = applicationContext.getResource("classpath:com/capgemini/ip/mavuno/download/Mavuno-Recorder.zip");

        // construct the complete absolute path of the file
        final String fullPath = template.getFile().getAbsolutePath();
        final File downloadFile = new File(fullPath);
        final FileInputStream inputStream = new FileInputStream(downloadFile);

        // set content attributes for the response
        response.setContentType("application/zip");
        response.setContentLength((int) downloadFile.length());

        // set headers for the response
        final String headerKey = "Content-Disposition";
        final String headerValue = String.format("attachment; filename=\"%s\"", downloadFile.getName());
        response.setHeader(headerKey, headerValue);

        // get output stream of the response
        final OutputStream outStream = response.getOutputStream();
        final byte[] buffer = new byte[DownloadController.BUFFER_SIZE];
        int bytesRead = -1;
        // write bytes read from the input stream into the output stream
        while ((bytesRead = inputStream.read(buffer)) != -1) {
            outStream.write(buffer, 0, bytesRead);
        }
        inputStream.close();
        outStream.close();

        return null;
    }
}
