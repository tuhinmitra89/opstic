package com.capgemini.ip.mavuno.recorder.utilities;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

import org.apache.log4j.Logger;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchWindowException;
import org.openqa.selenium.UnhandledAlertException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.capgemini.ip.mavuno.event.processor.IFrameProcessorImpl;
import com.capgemini.ip.mavuno.utilities.MavunoUtilitiesImpl;

/**
 * The Class InsertField.
 */
public class InsertField {
    /** The logger. */
    private static final Logger logger = Logger.getLogger("com.capgemini.ip.mavuno.recorder.utilities.InsertField");

    /**
     * Start field.
     *
     * @param driver the driver
     */
    public static void startField(final WebDriver driver) {
        synchronized (driver) {
            try {
                final InputStream inputStream = InsertField.class.getClassLoader().getResourceAsStream(
                    RecorderConstants.FIELD_JS_PATH);
                final String fieldContents = getStringFromInputStream(inputStream);
                ((JavascriptExecutor) driver).executeScript(fieldContents);
            } catch (final UnhandledAlertException e) {
                throw new UnhandledAlertException("UnhandledAlertException", e.getAlertText());
            } catch (final Throwable e1) {
                e1.printStackTrace();
                logger.error(e1.getMessage(), e1);
            }
        }
    }

    /**
     * Execute script.
     *
     * @param driver the driver
     * @param xpath the xpath
     */
    public static void executeScript(final WebDriver driver, final String xpath) {
        synchronized (driver) {
            try {
                final IFrameProcessorImpl iFrameProcessorImpl = new IFrameProcessorImpl();
                final MavunoUtilitiesImpl mavunoUtilitiesImpl = new MavunoUtilitiesImpl();
                removeExecutionScript(driver);
                if (xpath.startsWith("IFRAME")) {
                    final String[] path;
                    path = iFrameProcessorImpl.switchToIFrame(xpath, driver, mavunoUtilitiesImpl);
                    Thread.sleep(1000);
                    executeScript("var mrh = document.getElementById('mavunoRecHid'); if(mrh) { mrh.value=''; }", driver);
                    ((JavascriptExecutor) driver)
                        .executeScript(" try{var iFrame = document.evaluate('"
                            + path[0]
                            + "',document, null, XPathResult.FIRST_ORDERED_NODE_TYPE, null).singleNodeValue}catch(e){};try{iFrame.contentDocument.evaluate('"
                            + path[1]
                            + "', iFrame.contentDocument, null, XPathResult.FIRST_ORDERED_NODE_TYPE, null).singleNodeValue.click();}catch(e){}");
                    iFrameProcessorImpl.switchToDefaultContent(driver);
                } else {
                    final WebElement ele = mavunoUtilitiesImpl.findElementByXpath(xpath, (RemoteWebDriver) driver);
                    Thread.sleep(1000);
                    executeScript("var mrh = document.getElementById('mavunoRecHid'); if(mrh) { mrh.value=''; }", driver);
                    ((JavascriptExecutor) driver).executeScript("try{arguments[0].click()}catch(e){};", ele);
                }
                includeExecutionScript(driver);
            } catch (final UnhandledAlertException e) {
                throw new UnhandledAlertException("UnhandledAlertException", e.getAlertText());
            } catch (final Throwable e1) {
                e1.printStackTrace();
                logger.error(e1.getMessage());
            }
        }
    }

    /**
     * Execute script.
     *
     * @param javascript the javascript
     * @param driver the driver
     * @return the string
     */
    public static String executeScript(final String javascript, final WebDriver driver) {
        String returnString = "";
        synchronized (driver) {
            try {
                returnString = (String) ((JavascriptExecutor) driver).executeScript(javascript);
            } catch (final UnhandledAlertException e) {
                throw new UnhandledAlertException("UnhandledAlertException", e.getAlertText());
            } catch (final Throwable e1) {
                e1.printStackTrace();
                logger.error(e1.getMessage() + " Pattern 2  javascript: " + javascript, e1);
            }
        }
        return returnString;
    }


    /**
     * Insert highlighter.
     *
     * @param driver the driver
     */
    public static void insertHighlighter(final WebDriver driver) {
        synchronized (driver) {
            try {
                final InputStream inputStream = InsertField.class.getClassLoader().getResourceAsStream(
                    RecorderConstants.HIGHLIGHTER_JS_PATH);
                final String fieldContents = getStringFromInputStream(inputStream);
                ((JavascriptExecutor) driver).executeScript(fieldContents);
            } catch (final UnhandledAlertException e) {
                throw new UnhandledAlertException("UnhandledAlertException", e.getAlertText());
            } catch (final Throwable e1) {
                e1.printStackTrace();
                logger.error(e1.getMessage(), e1);
            }
        }
    }

    /**
     * Execute stop event js.
     *
     * @param driver the driver
     */
    public static void executeStopEventJS(final WebDriver driver) {
        synchronized (driver) {
            try {
                final InputStream inputStream = InsertField.class.getClassLoader().getResourceAsStream(
                    RecorderConstants.STOPEVENT_JS_PATH);
                StartExecution.attachFileContents = getStringFromInputStream(inputStream);
                ((JavascriptExecutor) driver).executeScript(StartExecution.attachFileContents);
            } catch (final UnhandledAlertException e) {
                throw new UnhandledAlertException("UnhandledAlertException", e.getAlertText());
            } catch (final Throwable e1) {
                e1.printStackTrace();
                logger.error(e1.getMessage(), e1);
            }
        }
    }

    /**
     * Removes the execution script.
     *
     * @param driver the driver
     */
    public static void removeExecutionScript(final WebDriver driver) {
        synchronized (driver) {
            try {
                executeScript("var mrh = document.getElementById('mavunoRecHid'); if(mrh) { mrh.value=''; }", driver);
                executeScript("var srh = document.getElementById('stpRecHid'); if(srh) { srh.value='stop'; }", driver);
                executeScript("var highlight = document.getElementById('highlight'); if(highlight) { highlight.value='stop'; }",
                    driver);
            } catch (final UnhandledAlertException e) {
                throw new UnhandledAlertException("UnhandledAlertException", e.getAlertText());
            }

        }
    }

    /**
     * Include execution script.
     *
     * @param driver the driver
     */
    public static void includeExecutionScript(final WebDriver driver) {
        synchronized (driver) {
            try {
                startField(driver);
                executeStopEventJS(driver);
                insertHighlighter(driver);
                executeScript("document.getElementById(\"stpRecHid\").value=\"start\"", driver);
                executeScript("document.getElementById(\"highlight\").value=\"start\"", driver);
            } catch (final UnhandledAlertException e) {
                throw new UnhandledAlertException("UnhandledAlertException", e.getAlertText());
            } catch (final NoSuchWindowException e) {
                logger.error(e.getMessage());
            }

        }
    }

    /**
     * Gets the string from input stream.
     *
     * @param is the is
     * @return the string from input stream
     */
    private static String getStringFromInputStream(final InputStream is) {

        BufferedReader br = null;
        final StringBuilder sb = new StringBuilder();

        String line;
        try {

            br = new BufferedReader(new InputStreamReader(is));
            while ((line = br.readLine()) != null) {
                sb.append(line);
            }

        } catch (final IOException e) {
            logger.error(e.getMessage(), e);
        } finally {
            if (br != null) {
                try {
                    br.close();
                } catch (final IOException e) {
                    logger.error(e.getMessage(), e);
                }
            }
        }

        return sb.toString();

    }
}
