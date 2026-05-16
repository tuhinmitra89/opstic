package com.capgemini.ip.mavuno.event.handler;

import java.awt.Robot;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringWriter;
import java.net.URL;
import java.util.concurrent.Callable;

import org.apache.commons.io.IOUtils;
import org.apache.http.HttpHost;
import org.apache.http.HttpResponse;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.message.BasicHttpEntityEnclosingRequest;
import org.apache.log4j.Logger;
import org.json.JSONException;
import org.json.JSONObject;
import org.openqa.selenium.Platform;
import org.openqa.selenium.remote.BrowserType;
import org.openqa.selenium.remote.HttpCommandExecutor;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import Client.Robotil;

import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.service.bean.AuthenticationPopupBean;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.service.enums.ExecutionOriginatorEnum;
import com.capgemini.ip.mavuno.utilities.MavunoKeyBoard;

/**
 * The Class AuthenticationPopupExecutor.
 *
 * @author marathod
 */
@Component
@Scope("prototype")
public class AuthenticationPopupExecutor implements Callable<String> {

    /** The logger. */
    private final Logger logger = Logger.getLogger(AuthenticationPopupExecutor.class);

    /** The Constant ROBOTIL_PORT. */
    private static final Integer ROBOTIL_PORT = 6666;

    /** The authentication popup bean. */
    private AuthenticationPopupBean authenticationPopupBean;

    /**
     * Sets the authentication popup bean.
     *
     * @param authenticationPopupBean
     *            the authenticationPopupBean to set
     */
    public void setAuthenticationPopupBean(final AuthenticationPopupBean authenticationPopupBean) {
        this.authenticationPopupBean = authenticationPopupBean;
    }

    /**
     * Runs the thread to execute authentication of login credentials.
     *
     * @throws MavunoException
     *             the mavuno exception
     */
    public synchronized void run() throws MavunoException {
        final EventContext eventContext = authenticationPopupBean.getEventContext();
        final String userName = authenticationPopupBean.getUserName();
        final String password = authenticationPopupBean.getPassword();
        final long waitTime = authenticationPopupBean.getWaitTime();
        try {
            logger.info(Thread.currentThread().getName() + " is running...");
            Thread.sleep(waitTime);
            if (eventContext.getExecutionOriginatorEnum() != null
                && eventContext.getExecutionOriginatorEnum().equals(ExecutionOriginatorEnum.VALIDATION)) {
                executeOnLocalMachine(userName, password);
            } else {
                executeOnGrid(eventContext.getWebDriver(), userName, password);
            }
            logger.info(Thread.currentThread().getName() + " is finished...");
        } catch (final Exception e) {
            logger.error("An exception occured during execution in thread. The exception is " + e.getMessage());
            throw new MavunoException(e);
        }
    }

    /*
     * (non-Javadoc)
     *
     * @see java.util.concurrent.Callable#call()
     */
    @Override
    public String call() throws Exception {
        String status = "success";
        try {
            run();
        } catch (final Exception e) {
            logger.error("An unexpected exception occured during execution in thread. The exception is " + e.getMessage());
            status = "failed";
        }
        return new String(status);
    }


    /**
     * Executes the keyboard functionality on local machine.
     *
     * @param userName
     *            the user name
     * @param password
     *            the password
     * @throws MavunoException
     *             the mavuno exception
     */
    private void executeOnLocalMachine(final String userName, final String password) throws MavunoException {
        try {
            final Robot robot = new Robot();
            final MavunoKeyBoard mavunoKeyBoard = new MavunoKeyBoard(robot);
            mavunoKeyBoard.type(userName);
            Thread.sleep(KeyConstants.WAITTIME_FOR_AUTHENTICATIONPOPUP_EXECUTOR * 1000);
            robot.keyPress(KeyEvent.VK_TAB);
            mavunoKeyBoard.type(password);
            Thread.sleep(KeyConstants.WAITTIME_FOR_AUTHENTICATIONPOPUP_EXECUTOR * 1000);
            robot.keyPress(KeyEvent.VK_ENTER);
        } catch (final Exception e) {
            logger.error("An exception occured during execution in thread on Local Machine. The exception is " + e.getMessage());
            throw new MavunoException(e);
        }
    }

    /**
     * Executes the keyboard functionality on remote grid.
     *
     * @param driver
     *            the driver
     * @param userName
     *            the user name
     * @param password
     *            the password
     * @throws MavunoException
     *             the mavuno exception
     */
    private void executeOnGrid(final RemoteWebDriver driver, final String userName, final String password) throws MavunoException {
        try {
            final String nodeIPAddress = getRemoteNodeIPAddressFromSeleniumGrid(driver);
            if (!nodeIPAddress.trim().equals("")) {
                final Robotil robotil = new Robotil(nodeIPAddress, AuthenticationPopupExecutor.ROBOTIL_PORT);
                if (driver.getCapabilities().getBrowserName().equalsIgnoreCase(BrowserType.FIREFOX)
                    || driver.getCapabilities().getPlatform().equals(Platform.MAC)) {
                    robotil.mouseClick(50, 150, InputEvent.BUTTON1_MASK);
                    Thread.sleep(KeyConstants.WAITTIME_FOR_AUTHENTICATIONPOPUP_EXECUTOR * 1000);
                }
                final MavunoKeyBoard mavunoKeyBoard = new MavunoKeyBoard(robotil);
                mavunoKeyBoard.type(userName);
                Thread.sleep(KeyConstants.WAITTIME_FOR_AUTHENTICATIONPOPUP_EXECUTOR * 1000);
                robotil.pressAndReleaseKey(KeyEvent.VK_TAB);
                mavunoKeyBoard.type(password);
                Thread.sleep(KeyConstants.WAITTIME_FOR_AUTHENTICATIONPOPUP_EXECUTOR * 1000);
                robotil.pressAndReleaseKey(KeyEvent.VK_ENTER);
            } else {
                throw new MavunoException("Remote Node IP Address on Selenium Grid is not found !!");
            }

        } catch (final Exception e) {
            logger.error("An exception occured during execution in thread on Remote Machine on Selenium Grid. The exception is "
                + e.getMessage());
            throw new MavunoException(e);
        }
    }

    /**
     * Gets the Remote machine ip address on selenium grid.
     *
     * @param driver
     *            the driver
     * @return the remote node ip address from selenium grid
     * @throws MavunoException
     *             the mavuno exception
     */
    private String getRemoteNodeIPAddressFromSeleniumGrid(final RemoteWebDriver driver) throws MavunoException {
        String nodeIPAddress = "";
        try {
            final HttpCommandExecutor ce = (HttpCommandExecutor) driver.getCommandExecutor();
            final String hostName = ce.getAddressOfRemoteServer().getHost();
            final int port = ce.getAddressOfRemoteServer().getPort();
            final HttpHost host = new HttpHost(hostName, port);
            final DefaultHttpClient client = new DefaultHttpClient();
            final URL sessionURL = new URL("http://" + hostName + ":" + port + "/grid/api/testsession?session="
                + driver.getSessionId());
            final BasicHttpEntityEnclosingRequest r = new BasicHttpEntityEnclosingRequest("POST", sessionURL.toExternalForm());
            final HttpResponse response = client.execute(host, r);
            final JSONObject object = extractObject(response);
            final URL myURL = new URL(object.getString("proxyId"));
            if (myURL.getHost() != null && myURL.getPort() != -1) {
                nodeIPAddress = myURL.getHost();
            }
        } catch (final Exception e) {
            logger.error("An exception occured while fetching remote Node IP Address from Selenium Grid. The execption is "
                + e.getMessage());
            throw new MavunoException(e);
        }
        return nodeIPAddress;
    }

    /**
     * Converts the HttpResponse into JSONObject.
     *
     * @param resp
     *            the resp
     * @return the JSON object
     * @throws IOException
     *             Signals that an I/O exception has occurred.
     * @throws JSONException
     *             the JSON exception
     */
    private static JSONObject extractObject(final HttpResponse resp) throws IOException, JSONException {
        final InputStream contents = resp.getEntity().getContent();
        final StringWriter writer = new StringWriter();
        IOUtils.copy(contents, writer, "UTF8");
        final JSONObject objToReturn = new JSONObject(writer.toString());
        return objToReturn;
    }
}
