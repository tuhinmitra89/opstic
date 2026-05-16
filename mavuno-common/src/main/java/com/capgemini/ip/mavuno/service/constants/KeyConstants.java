package com.capgemini.ip.mavuno.service.constants;

/**
 * The Interface KeyConstants.
 */
public interface KeyConstants {

	/** The reference. */
	static String REFERENCE = "reference";

	/** The compare. */
	static String COMPARE = "compare";

	/** The reference driver. */
	static String REFERENCE_DRIVER = "referenceDriver";

	/** The compare driver. */
	static String COMPARE_DRIVER = "compareDriver";

	/** The parent edge mismatch. */
	static String PARENT_EDGE_MISMATCH = "Edges relative to parent element are mismatching.";

	/** The parent edge missing. */
	static String PARENT_EDGE_MISSING = "Edges relative to parent are missing in comparision to reference browser.";

	/** The parent edge added. */
	static String PARENT_EDGE_ADDED = "Edges relative to parent are added in comparision to reference browser.";

	/** The siblings layout mismatch. */
	static String SIBLINGS_LAYOUT_MISMATCH = "Layout relative to siblings are not matching in comparision to reference browser";

	/** The text mismatch. */
	static String TEXT_MISMATCH = "Text mis-match for the node in comparision to reference browser";

	/** The text sizemismatch. */
	static String TEXT_SIZEMISMATCH = "Text size mis-match for the node in comparision to reference browser";

	/** The dimensions mismatch. */
	static String DIMENSIONS_MISMATCH = "Height or width mis-match for the node in comparision to reference browser";

	/** The form factor seperator. */
	static String FORM_FACTOR_SEPERATOR = "x";

	/** The execution not started. */
	static String EXECUTION_NOT_STARTED = "NOT STARTED"; // this is initial
	// status.
	/** The execution initialized. */
	static String EXECUTION_INITIALIZED = "INITIALIZED"; // this is when
	// reference begins
	/** The execution started. */
	static String EXECUTION_STARTED = "STARTED"; // this is when actual
	// execution starts on target,
	// it is for both reference
	// and target
	/** The execution queued up. */
	static String EXECUTION_QUEUED_UP = "QUEUED"; // this is when execution in
	// waiting mode
	/** The execution running. */
	static String EXECUTION_RUNNING = "RUNNING"; // this is when actual
	// execution is going on
	/** The execution completed. */
	static String EXECUTION_COMPLETED = "COMPLETED"; // after completion of
	// execution.
	/** The execution completed EXCEPTION. */
	static String EXECUTION_COMPLETED_EXCEPTION = "COMPLETED WITH EXCEPTION";
	// in case of any failure
	/** The execution failed. */
	static String EXECUTION_EXCEPTION = "EXCEPTION"; // in case execution is
	// failed
	/** The execution killed. */
	static String EXECUTION_KILLED = "KILLED";// IN CASE BATCH/TEST CASE IS
	// KILLED.

	/** Target partially killed. */
	static String EXECUTION_PARTIALLY_KILLED = "PARTIALLY KILLED";

	/** The test script type functional. */
	static String TEST_SCRIPT_TYPE_FUNCTIONAL = "FUN";

	/** The test script type functional ui. */
	static String TEST_SCRIPT_TYPE_FUNCTIONAL_UI = "FUI";

	/** The test script type benchmrk. */
	static String TEST_SCRIPT_TYPE_BENCHMRK = "BENCH";

	/** The test script type ui. */
	static String TEST_SCRIPT_TYPE_UI = "UI";

	/** The max records on page. */
	static int MAX_RECORDS_ON_PAGE = 20;

	/** The testcase informative total rows. */
	static int TESTCASE_INFORMATIVE_TOTAL_ROWS = 8;

	/** The resetpassword expiry timeinseconds. */
	static int RESETPASSWORD_EXPIRY_TIMEINSECONDS = 900;

	// all waittimes are in seconds
	/** The default implicit waittime for driver. ##### */
	static int DEFAULT_IMPLICIT_WAITTIME_FOR_DRIVER = 30;

	/** The waittime for gotochildwindow handler. ##### */
	static int WAITTIME_FOR_GOTOCHILDWINDOW_HANDLER = 15;

	/** The maximum waittime for each element validation. */
	static int DEFAULT_IMPLICIT_WAITTIME_FOR_DRIVER_FOR_VALIDATION = 15;

	/** The waittime for navigatetourl handler. ##### */
	static int WAITTIME_FOR_NAVIGATETOURL_HANDLER = 5;

	/** The waittime after performing javascript scroll. */
	static int WAITTIME_AFTER_PERFORMING_JAVASCRIPT_SCROLL = 50;

	/** The waittime for findelement after first try. ##### */
	static int WAITTIME_FOR_FINDELEMENT_AFTER_FIRST_TRY = 10;

	/** The waittime for scroll handler. */
	static int WAITTIME_FOR_SCROLL_HANDLER = 50;

	/** The waittime for baseurl handler default. ##### */
	static int WAITTIME_FOR_BASEURL_HANDLER_DEFAULT = 10;

	/** The waittime for authenticationpopup executor. */
	static int WAITTIME_FOR_AUTHENTICATIONPOPUP_EXECUTOR = 1;

	/** The waittime for screenshot processor. */
	static int WAITTIME_FOR_SCREENSHOT_PROCESSOR = 50;

	/** The waittime for script timeout. */
	static int WAITTIME_FOR_SCRIPT_TIMEOUT = 2;

	/** The waittime for result builder. */
	static int WAITTIME_FOR_RESULT_BUILDER = 2;

	/** The alert text array. */
	static String[] ALERT_TEXT_ARRAY = { "Do you want to view only the webpage content that was delivered securely?",
		"The Active-X control is installing... After installation, please click the OK button." };

	/** The scroll constant. */
	static String SCROLL_CONSTANT = "_Scroll_";

	/** The starting regex for copied value. */
	static String STARTING_REGEX_FOR_COPIED_VALUE = "${_";

	/** The ending regex for copied value. */
	static String ENDING_REGEX_FOR_COPIED_VALUE = "_}$";

	/** The mavuno xpath divider. */
	static String MAVUNO_XPATH_DIVIDER = "mavunoxpathdivider";

	/** The mavuno select divider. */
	static String MAVUNO_SELECT_DIVIDER = "-mavunoselectdivider-";

	/** The mavuno alert with element. */
	static String MAVUNO_ALERT_WITH_ELEMENT = "@MavunoAlert";

	/** The mavuno alert. */
	static String MAVUNO_ALERT = "MavunoAlert";

	/** The execution is in the process of being killed. */
	static String EXECUTION_KILLING = "KILLING";

	/** The mavuno loop divider. */
	static String MAVUNO_LOOP_DIVIDER = "-divloop-";

	/** The max coloumn count. */
	static int MAX_COLOUMN_COUNT = 9;

	/** The email notification switch. */
	static boolean EMAIL_NOTIFICATION_SWITCH = true;

	/** The dummy testcase name. */
	static String DUMMY_TESTCASE_NAME = "";

	/** The mavuno iframe constant. */
	static String MAVUNO_IFRAME_CONSTANT = "IFRAME(xpath=";

	/** The no environmental error. */
	static String NO_ENVIRONMENTAL_ERROR = "Not Available";

	/** The optik url divider. */
	static String OPTIK_URL_DIVIDER = "-optikurldivider-";

	/** The execute js by index constant. */
	static String EXECUTE_JS_BY_INDEX_CONSTANT = "@INDEX@";

	/** The execute js return fail string constant. */
	static String EXECUTE_JS_RETURN_FAIL_STRING_CONSTANT = "@FAIL@";

	/** The execute js by arguments constant. */
	static String EXECUTE_JS_BY_ARGUMENTS_CONSTANT = "arguments";

	/** The optik recorder title with version. */
	static String OPTIK_RECORDER_TITLE_WITH_VERSION = "OPTIK Recorder (v1.6.10)";

	/** The Constant KEYWORD_LIST. */
	public static final String[] KEYWORD_LIST = { "click", "select", "entertextandtab", "verifyelementtextpresent", "checkbox",
		"executejs", "verifyelementpresent", "verifyelementtextcontain", "hover", "back", "tollcheck", "copy", "paste", "browse",
		"alert", "navigatetourl", "closenavigatedurl", "linkscript", "startloop", "endloop", "presstabkey", "pressenterkey",
		"focusout", "authcredentials", "submit", "entertext", "verifytitle", "gotochildwindow", "backtoparent" };

	/** The Constant BOOLEAN_KEYWORD_LIST. */
	public static final String[] BOOLEAN_KEYWORD_LIST = { "Y", "N" };
}
