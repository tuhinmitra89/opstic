package com.capgemini.ip.mavuno.alm.utils;

import java.util.Map;

/**
 *
 * These constants are used throughout the code to set the server to work with.
 * To execute this code, change these settings to fit those of your server.
 *
 * @author marathod
 */
public class Constants {

	/**
	 * Instantiates a new constants.
	 */
	private Constants() {}

	/** The Constant HOST. */
	public static final String HOST = "in-pnq-coe03";

	/** The Constant PORT. */
	public static final String PORT = "8080";

	/** The Constant USERNAME. */
	public static final String USERNAME = "marathod";

	/** The Constant PASSWORD. */
	public static final String PASSWORD = "Cap@1234";

	/** The Constant DOMAIN. */
	public static final String DOMAIN = "DEFAULT";

	/** The Constant PROJECT. */
	public static final String PROJECT = "POC";

	/** The Constant TEST_INSTANCE. */
	public static final String TEST_INSTANCE = "test-instance";

	/** The Constant RUN. */
	public static final String RUN = "run";

	/** The Constant RUN-STEPS. */
	public static final String RUNSTEPS = "run-step";

	/** The Constant DEFECT. */
	public static final String DEFECT = "defect";

	/**
	 * Supports running tests correctly on both versioned and non-versioned
	 * projects.
	 *
	 * @param entityType
	 *            the entity type
	 * @param domain
	 *            the domain
	 * @param project
	 *            the project
	 * @param connector
	 *            the connector
	 * @return true if entities of entityType support versioning
	 * @throws Exception
	 *             the exception
	 */
	public static boolean isVersioned(final String entityType, final String domain, final String project,
		final RestConnector connector) throws Exception {

		// final RestConnector con = RestConnector.getInstance();

		// TODO: Remove entities from url
		final String descriptorUrl = connector.buildUrl("rest/domains/" + domain + "/projects/" + project
			+ "/customization/entities/" + entityType);

		final String descriptorXml = connector.httpGet(descriptorUrl, null, null).toString();
		final EntityDescriptor descriptor = EntityMarshallingUtils.marshal(EntityDescriptor.class, descriptorXml);

		final boolean isVersioned = descriptor.getSupportsVC().getValue();

		return isVersioned;
	}

	/**
	 * Generate field xml.
	 *
	 * @return the string
	 */


	/**
	 * This string used to create new "requirement" type entities.
	 */
	public static final String entityToPostName = "req" + Double.toHexString(Math.random());

	/** The Constant entityToPostFieldName. */
	public static final String entityToPostFieldName = "type-id";

	/** The Constant entityToPostFieldValue. */
	public static final String entityToPostFieldValue = "1";

	/** The Constant entityToPostFormat. */
	public static final String entityToPostFormat = "<Entities Type=\"requirement\">" + "<Fields>"
		+ Constants.generateFieldXml("%s", "%s") + Constants.generateFieldXml("%s", "%s") + "</Fields>" + "</Entities>";

	/** The Constant entityToPostXml. */
	public static final String entityToPostXml = String.format(entityToPostFormat, "name", entityToPostName, entityToPostFieldName,
		entityToPostFieldValue);

	/** The Constant entityToPostFieldXml. */
	public static final CharSequence entityToPostFieldXml = generateFieldXml(Constants.entityToPostFieldName,
		Constants.entityToPostFieldValue);

	/** The Constant postEntityFormat. */
	public static final String postEntityFormat = "<Entities Type=\"requirement\">" + "<Fields>"
		+ Constants.generateFieldXml("%s", "%s") + Constants.generateFieldXml("%s", "%s") + "</Fields>" + "</Entities>";

	/**
	 * Generate entity xml.
	 *
	 * @param entityName
	 *            the entity name
	 * @param fieldMap
	 *            the field map
	 * @return the string
	 */
	public static String generateEntityXml(final String entityName, final Map<String, String> fieldMap) {
		final StringBuilder sbEntity = new StringBuilder();
		sbEntity.append("<Entity Type=\"").append(entityName).append("\">");
		sbEntity.append("<Fields>");
		for (final Map.Entry<String, String> entry : fieldMap.entrySet()) {
			sbEntity.append(generateFieldXml(entry.getKey(), entry.getValue()));
		}
		sbEntity.append("</Fields>");
		sbEntity.append("</Entity>");
		return sbEntity.toString();
	}

	/**
	 * Generate field xml.
	 *
	 * @param field
	 *            the field
	 * @param value
	 *            the value
	 * @return the string
	 */
	public static String generateFieldXml(final String field, final String value) {
		return "<Field Name=\"" + field + "\"><Value>" + value + "</Value></Field>";
	}

	/**
	 * Gets the entity id from url.
	 *
	 * @param entityUrl
	 *            the entity url
	 * @return the entity id from url
	 */
	public static String getEntityIdFromUrl(final String entityUrl) {
		return entityUrl.substring(entityUrl.lastIndexOf("/") + 1, entityUrl.length());
	}
}
