package com.capgemini.ip.mavuno.recorder.utilities;


import java.io.IOException;

import org.openqa.selenium.WebDriver;

/**
 * The Class StopExecution.
 */
public class StopExecution {

    /** The detattch file contents. */
    static String detattchFileContents = null;

    /**
     * Removes the script.
     *
     * @param driver
     *            the driver
     * @throws IOException
     *             Signals that an I/O exception has occurred.
     */
    public static void removeScript(final WebDriver driver) throws IOException {
        InsertField.removeExecutionScript(driver);
    }
}
