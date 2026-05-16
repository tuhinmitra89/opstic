package com.capgemini.ip.mavuno.listener;

import java.io.File;
import java.io.IOException;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.net.UnknownHostException;

import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;

import org.apache.commons.io.FileUtils;
import org.apache.log4j.Logger;

/**
 * Mavuno Context Listener is used to prevent war deployment if it is not being
 * deployed from authenticated machine.
 * 
 * @author Mahendra Rathod.
 * 
 */
public class MavunoContextListener implements ServletContextListener {

    /** The logger. */
    private static final Logger LOG = Logger.getLogger(MavunoContextListener.class);

    /** The Constant checkMacAddressForDeployment. */
    private static final boolean checkMacAddressForDeployment = false;

    /**
     * private enum MacAddressEnum used to configure as many number of mac
     * address as the admin needs.
     * 
     */
    private enum MacAddressEnum {


        /** The SERVE r1. */
        SERVER1("00-23-24-5A-3D-6A"), /** The SERVE r2. */
        SERVER2("70-F3-95-0A-D9-6F"), /** The SERVE r3. */
        SERVER3("00-24-7E-0C-0C-A4");

        /** The mac address. */
        private final String macAddress;

        /**
         * Constructor.
         *
         * @param macAddress
         *            the mac address
         */
        private MacAddressEnum(final String macAddress) {
            this.macAddress = macAddress;
        }

        /**
         * Gets the mac address.
         *
         * @return String
         */
        private String getMacAddress() {
            return this.macAddress;
        }

        /**
         * Checks if the current machine's mac address exists in defined enums
         * or not.
         *
         * @param actualMacAddress
         *            the actual mac address
         * @return boolean
         */
        private static boolean isValidMacAddress(final String actualMacAddress) {
            for (MacAddressEnum address : MacAddressEnum.values()) {
                if (address.getMacAddress().equals(actualMacAddress)) {
                    return true;
                }
            }
            return false;
        }
    }

    /*
     * (non-Javadoc)
     * 
     * @see
     * javax.servlet.ServletContextListener#contextInitialized(javax.servlet
     * .ServletContextEvent)
     */
    @Override
    public void contextInitialized(final ServletContextEvent event) {
        LOG.info("MavunoContextListener started");
        if (MavunoContextListener.checkMacAddressForDeployment) {
            if (!MacAddressEnum.isValidMacAddress(getMacAddress())) {
                ServletContext context = event.getServletContext();
               String directoryPath = context.getRealPath("/");
                LOG.info("directoryPath : " + directoryPath);
                try {
                    File warFile = new File(directoryPath);
                    LOG.info("deleting " + directoryPath);
                    FileUtils.deleteDirectory(warFile);
                    LOG.info(directoryPath + "deleted !!");
                } catch (IOException ioe) {
                    ioe.printStackTrace();
                    LOG.info("Mavuno deployment failed. Contact your system administrator to resolve the problem.");
                } finally {
                    System.exit(-1);
                }
            }
        }
    }

    /*
     * (non-Javadoc)
     * 
     * @see
     * javax.servlet.ServletContextListener#contextDestroyed(javax.servlet.
     * ServletContextEvent)
     */
    @Override
    public void contextDestroyed(final ServletContextEvent event) {
        LOG.info("MavunoContextListener destroyed");
    }

    /**
     * Gets the current machine's mac address.
     *
     * @return String
     */
    private String getMacAddress() {
        InetAddress ip;
        try {
            ip = InetAddress.getLocalHost();
            final NetworkInterface network = NetworkInterface.getByInetAddress(ip);
            final byte[] mac = network.getHardwareAddress();
            final StringBuilder sb = new StringBuilder();
            for (int i = 0; i < mac.length; i++) {
                sb.append(String.format("%02X%s", mac[i], (i < mac.length - 1) ? "-" : ""));
            }
            this.LOG.info("MAC address : " + sb.toString());
            return sb.toString();

        } catch (final UnknownHostException uhe) {
            this.LOG.error(uhe.getMessage());
            uhe.printStackTrace();
        } catch (final SocketException se) {
            this.LOG.error(se.getMessage());
            se.printStackTrace();
        }
        return "";
    }
}
