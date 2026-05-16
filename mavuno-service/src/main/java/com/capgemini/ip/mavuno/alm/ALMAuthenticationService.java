package com.capgemini.ip.mavuno.alm;

import com.capgemini.ip.mavuno.alm.utils.RestConnector;

/**
 * The Interface ALMAuthenticationService.
 *
 * @author marathod
 */
public interface ALMAuthenticationService {

    /**
     * Login.
     *
     * @param connector
     *            the connector
     * @return true, if successful
     * @throws Exception
     *             the exception
     */
    boolean login(final RestConnector connector) throws Exception;

    /**
     * Checks if is authenticated.
     *
     * @param connector
     *            the connector
     * @return the string
     * @throws Exception
     *             the exception
     */
    String isAuthenticated(final RestConnector connector) throws Exception;

    /**
     * Logout.
     *
     * @param connector
     *            the connector
     * @return true, if successful
     * @throws Exception
     *             the exception
     */
    boolean logout(final RestConnector connector) throws Exception;
}
