package com.capgemini.ip.mavuno.service.enums;

/**
 * The Enum ExecutorTypeEnum.
 */
public enum ExecutorTypeEnum {

	/** The test script type functional. */
	TEST_SCRIPT_TYPE_FUNCTIONAL("FUN"),
	/** The test script type functional ui. */
	TEST_SCRIPT_TYPE_FUNCTIONAL_UI("FUI"),
	/** The test script type ui. */
	TEST_SCRIPT_TYPE_UI("UI"), TEST_SCRIPT_TYPE_BENCHMRK("BENCH"),

	/** The test script type validate. */
	TEST_SCRIPT_TYPE_VALIDATE("VALIDATE");

	/** The value. */
	private String value;

	/**
	 * Instantiates a new executor type enum.
	 *
	 * @param type
	 *            the type
	 */
	ExecutorTypeEnum(final String type) {
		this.value = type;
	}

	/**
	 * Gets the value.
	 *
	 * @return the value
	 */
	public String getValue() {
		return this.value;
	}

	/**
	 * From value.
	 *
	 * @param value
	 *            the value
	 * @return the executor type enum
	 */
	public static ExecutorTypeEnum fromValue(final String value) {
		for (final ExecutorTypeEnum v : values()) {
			if (v.getValue().equalsIgnoreCase(value)) {
				return v;
			}
		}
		throw new IllegalArgumentException();
	}
}
