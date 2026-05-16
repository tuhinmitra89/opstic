package com.capgemini.ip.mavuno.alm;

import java.net.HttpURLConnection;
import java.util.HashMap;
import java.util.Map;

import org.apache.log4j.Logger;
import org.springframework.stereotype.Service;

import com.capgemini.ip.mavuno.alm.utils.Constants;
import com.capgemini.ip.mavuno.alm.utils.Response;
import com.capgemini.ip.mavuno.alm.utils.RestConnector;

/**
 * The Class ALMEntityServiceImpl.
 *
 * @author marathod
 */
@Service("almEntityService")
public class ALMEntityServiceImpl implements ALMEntityService {

	/** The Constant logger. */
	private static final Logger logger = Logger.getLogger(ALMEntityServiceImpl.class);

	/*
	 * (non-Javadoc)
	 *
	 * @see com.capgemini.ip.mavuno.alm.ALMEntityService#createEntity(java.lang.
	 * String, java.lang.String, java.lang.String)
	 */
	@Override
	public String createEntity(final RestConnector connector, final String collectionUrl, final String postedEntityXml)
		throws Exception {
		final Map<String, String> requestHeaders = new HashMap<String, String>();
		requestHeaders.put("Content-Type", "application/xml");
		requestHeaders.put("Accept", "application/xml");
		final Response response = connector.httpPost(collectionUrl, postedEntityXml.getBytes(), requestHeaders);
		final Exception failure = response.getFailure();
		if (failure != null) {
			throw failure;
		}
		final String entityUrl = response.getResponseHeaders().get("Location").iterator().next();
		return entityUrl;
	}

	/*
	 * (non-Javadoc)
	 *
	 * @see com.capgemini.ip.mavuno.alm.ALMEntityService#deleteEntity(java.lang.
	 * String, java.lang.String)
	 */
	@Override
	public String deleteEntity(final RestConnector connector, final String entityUrl) throws Exception {
		// As we can see from the implementation below, to delete an entity
		// is simply to use HTTP delete on its url.
		final Map<String, String> requestHeaders = new HashMap<String, String>();
		requestHeaders.put("Accept", "application/xml");

		final Response serverResponse = connector.httpDelete(entityUrl, requestHeaders);
		if (serverResponse.getStatusCode() != HttpURLConnection.HTTP_OK) {
			throw new Exception(serverResponse.toString());
		}

		return serverResponse.toString();
	}

	/*
	 * (non-Javadoc)
	 *
	 * @see com.capgemini.ip.mavuno.alm.ALMEntityService#updateEntity(java.lang.
	 * String, java.lang.String, java.lang.String)
	 */
	@Override
	public Response updateEntity(final RestConnector connector, final String entityUrl, final String updatedEntityXml)
		throws Exception {
		final Map<String, String> requestHeaders = new HashMap<String, String>();
		requestHeaders.put("Content-Type", "application/xml");
		requestHeaders.put("Accept", "application/xml");

		final Response putResponse = connector.httpPut(entityUrl, updatedEntityXml.getBytes(), requestHeaders);

		if (putResponse.getStatusCode() != HttpURLConnection.HTTP_OK) {
			throw new Exception(putResponse.toString());
		}

		return putResponse;
	}

	/*
	 * (non-Javadoc)
	 *
	 * @see com.capgemini.ip.mavuno.alm.ALMEntityService#lock(java.lang.String,
	 * java.lang.String)
	 */
	@Override
	public String lock(final RestConnector connector, final String entityUrl) throws Exception {
		final Map<String, String> requestHeaders = new HashMap<String, String>();
		requestHeaders.put("Accept", "application/xml");

		final Response lockResponse = connector.httpPost(entityUrl + "/lock", null, requestHeaders);
		if (lockResponse.getStatusCode() != HttpURLConnection.HTTP_OK) {
			throw new Exception(lockResponse.toString());
		}
		return lockResponse.toString();
	}

	/*
	 * (non-Javadoc)
	 *
	 * @see
	 * com.capgemini.ip.mavuno.alm.ALMEntityService#unlock(java.lang.String,
	 * java.lang.String)
	 */
	@Override
	public boolean unlock(final RestConnector connector, final String entityUrl) throws Exception {
		return connector.httpDelete(entityUrl + "/lock", null).getStatusCode() == HttpURLConnection.HTTP_OK;
	}

	/**
	 * Generate single field update xml.
	 *
	 * @param entityName
	 *            the entity name
	 * @param field
	 *            the field name to update
	 * @param value
	 *            the new value to use
	 * @return an xml that can be used to update an entity's single given field
	 *         to given value
	 */
	private static String generateSingleFieldUpdateXml(final String entityName, final String field, final String value) {
		return "<Entities Type=\"" + entityName + "\"><Fields>" + Constants.generateFieldXml(field, value) + "</Fields></Entities>";
	}

	/*
	 * (non-Javadoc)
	 *
	 * @see
	 * com.capgemini.ip.mavuno.alm.ALMEntityService#checkout(java.lang.String,
	 * java.lang.String, java.lang.String, int)
	 */
	@Override
	public String checkout(final RestConnector connector, final String entityUrl, final String comment, final int version)
		throws Exception {
		final String commentXmlBit = comment != null && !comment.isEmpty() ? "<Comment>" + comment + "</Comment>" : "";

		final String versionXmlBit = version >= 0 ? "<Version>" + version + "</Version>" : "";

		final String xmlData = commentXmlBit + versionXmlBit;

		final String xml = xmlData.isEmpty() ? "" : "<CheckOutParameters>" + xmlData + "</CheckOutParameters>";

		final Map<String, String> requestHeaders = new HashMap<String, String>();
		requestHeaders.put("Content-Type", "application/xml");
		requestHeaders.put("Accept", "application/xml");

		final Response response = connector.httpPost(entityUrl + "/versions/check-out", xml.getBytes(), requestHeaders);

		if (response.getStatusCode() != HttpURLConnection.HTTP_OK) {
			throw new Exception(response.toString());
		}

		return response.toString();
	}

	/*
	 * (non-Javadoc)
	 *
	 * @see
	 * com.capgemini.ip.mavuno.alm.ALMEntityService#checkin(java.lang.String,
	 * java.lang.String, java.lang.String, boolean)
	 */
	@Override
	public boolean checkin(final RestConnector connector, final String entityUrl, final String comment,
		final boolean overrideLastVersion) throws Exception {
		final String commentXmlBit = comment != null && !comment.isEmpty() ? "<Comment>" + comment + "</Comment>" : "";

		final String overrideLastVersionBit = overrideLastVersion == true ? "<OverrideLastVersion>true</OverrideLastVersion>" : "";

		final String xmlData = commentXmlBit + overrideLastVersionBit;

		final String xml = xmlData.isEmpty() ? "" : "<CheckInParameters>" + xmlData + "</CheckInParameters>";

		final Map<String, String> requestHeaders = new HashMap<String, String>();
		requestHeaders.put("Content-Type", "application/xml");

		// just execute a post operation on the checkin resource of your entity
		final Response response = connector.httpPost(entityUrl + "/versions/check-in", xml.getBytes(), requestHeaders);

		final boolean ret = response.getStatusCode() == HttpURLConnection.HTTP_OK;

		return ret;
	}

	/*
	 * (non-Javadoc)
	 *
	 * @see
	 * com.capgemini.ip.mavuno.alm.ALMEntityService#readEntity(com.capgemini
	 * .ip.mavuno.alm.utils.RestConnector, java.lang.String)
	 */
	@Override
	public Response readEntity(final RestConnector connector, final String entityUrl) throws Exception {
		final Map<String, String> requestHeaders = new HashMap<String, String>();
		requestHeaders.put("Accept", "application/xml");

		final Response serverResponse = connector.httpGet(entityUrl, null, requestHeaders);
		return serverResponse;
	}
}
