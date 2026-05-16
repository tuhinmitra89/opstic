package com.capgemini.ip.mavuno.alm;

import com.capgemini.ip.mavuno.alm.utils.Response;
import com.capgemini.ip.mavuno.alm.utils.RestConnector;

/**
 * The Interface ALMEntityService.
 *
 * @author marathod
 */
public interface ALMEntityService {

    /**
     * Creates the entity.
     *
     * @param connector
     *            the connector
     * @param collectionUrl
     *            the collection url
     * @param postedEntityXml
     *            the posted entity xml
     * @return the string
     * @throws Exception
     *             the exception
     */
    String createEntity(final RestConnector connector, final String collectionUrl, final String postedEntityXml) throws Exception;

    /**
     * Delete entity.
     *
     * @param connector
     *            the connector
     * @param entityUrl
     *            the entity url
     * @return the string
     * @throws Exception
     *             the exception
     */
    String deleteEntity(final RestConnector connector, final String entityUrl) throws Exception;

    /**
     * Update entity.
     *
     * @param connector
     *            the connector
     * @param entityUrl
     *            the entity url
     * @param updatedEntityXml
     *            the updated entity xml
     * @return the response
     * @throws Exception
     *             the exception
     */
    Response updateEntity(final RestConnector connector, final String entityUrl, final String updatedEntityXml) throws Exception;

    /**
     * Read entity.
     *
     * @param connector
     *            the connector
     * @param entityUrl
     *            the entity url
     * @return the response
     * @throws Exception
     *             the exception
     */
    Response readEntity(final RestConnector connector, final String entityUrl) throws Exception;

    /**
     * Lock.
     *
     * @param connector
     *            the connector
     * @param entityUrl
     *            the entity url
     * @return the string
     * @throws Exception
     *             the exception
     */
    String lock(final RestConnector connector, final String entityUrl) throws Exception;

    /**
     * Unlock.
     *
     * @param connector
     *            the connector
     * @param entityUrl
     *            the entity url
     * @return true, if successful
     * @throws Exception
     *             the exception
     */
    boolean unlock(final RestConnector connector, final String entityUrl) throws Exception;

    /**
     * Checkout.
     *
     * @param connector
     *            the connector
     * @param entityUrl
     *            the entity url
     * @param comment
     *            the comment
     * @param version
     *            the version
     * @return the string
     * @throws Exception
     *             the exception
     */
    String checkout(final RestConnector connector, final String entityUrl, final String comment, final int version)
        throws Exception;

    /**
     * Checkin.
     *
     * @param connector
     *            the connector
     * @param entityUrl
     *            the entity url
     * @param comment
     *            the comment
     * @param overrideLastVersion
     *            the override last version
     * @return true, if successful
     * @throws Exception
     *             the exception
     */
    boolean checkin(final RestConnector connector, final String entityUrl, final String comment, final boolean overrideLastVersion)
        throws Exception;

}
