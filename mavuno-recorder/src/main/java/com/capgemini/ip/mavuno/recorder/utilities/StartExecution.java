package com.capgemini.ip.mavuno.recorder.utilities;

import java.awt.Color;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.swing.DefaultCellEditor;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.lang3.StringEscapeUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.log4j.Logger;
import org.json.JSONException;
import org.json.JSONObject;
import org.openqa.selenium.Alert;
import org.openqa.selenium.UnhandledAlertException;
import org.openqa.selenium.WebDriver;

import com.capgemini.ip.mavuno.recorder.enums.EventEnum;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;


/**
 * The Class StartExecution.
 */
public class StartExecution implements Runnable {

	/** The Constant logger. */
	private static final Logger logger = Logger.getLogger(StartExecution.class);

	/** The attach file contents. */
	static String attachFileContents = null;

	/** The json. */
	private JSONObject json = null;

	/** The child count. */
	public static int childCount = 0;

	/** The loop. */
	public static boolean loop = false;

	/** The json_send. */
	private JSONObject jsonSend = null;

	/** The id s. */
	private JTextField idS = null;

	/** The name s. */
	private JTextField nameS = null;

	/** The xpath s. */
	private JTextArea xpathS = null;

	/** The value s. */
	private JTextArea valueS = null;

	/** The tag s. */
	private JTextField tagS = null;

	/** The propagation flag. */
	public static boolean propagationFlag;

	/** The select tag. */
	@SuppressWarnings("rawtypes")
	JComboBox selectTag = null;

	/** The inject driver. */
	private WebDriver injectDriver = null;

	/** The ind button. */
	private final JButton indButton;

	/** The comments input texts. */
	private JTextField commentsInputTexts = null;

	/** The object key texts. */
	private JTextField objectKeyTexts = null;

	/** The models. */
	private DefaultTableModel models = null;

	/** The table wait times. */
	String tableWaitTimes = "";

	/** The ui checks. */
	boolean uiChecks = false;

	/** The screen shot checks. */
	boolean screenShotChecks = false;

	/** The failure checks. */
	boolean failureChecks = false;

	/** The is auto recordings. */
	boolean isAutoRecordings = false;

	/** The recording tables. */
	JTable recordingTables = null;

	/**
	 * Instantiates a new start execution.
	 *
	 * @param driver
	 *            the driver
	 * @param id
	 *            the id
	 * @param name
	 *            the name
	 * @param xpath
	 *            the xpath
	 * @param value
	 *            the value
	 * @param tag
	 *            the tag
	 * @param childCount
	 *            the child count
	 * @param selectTagcombo
	 *            the select tagcombo
	 * @param indicatorButton
	 *            the indicator button
	 * @param commentsInputText
	 *            the comments input text
	 * @param objectKeyText
	 *            the object key text
	 * @param model
	 *            the model
	 * @param waitTime
	 *            the wait time
	 * @param uiCheck
	 *            the ui check
	 * @param screenCheck
	 *            the screen check
	 * @param failureCheck
	 *            the failure check
	 * @param isAutoRecording
	 *            the is auto recording
	 * @param recordingTable
	 *            the recording table
	 */
	@SuppressWarnings("rawtypes")
	public StartExecution(final WebDriver driver, final JTextField id, final JTextField name, final JTextArea xpath,
		final JTextArea value, final JTextField tag, final int childCount, final JComboBox selectTagcombo,
		final JButton indicatorButton, final JTextField commentsInputText, final JTextField objectKeyText,
		final DefaultTableModel model, final String waitTime, final boolean uiCheck, final boolean screenCheck,
		final boolean failureCheck, final boolean isAutoRecording, final JTable recordingTable) {

		injectDriver = driver;
		idS = id;
		nameS = name;
		xpathS = xpath;
		valueS = value;
		tagS = tag;
		selectTag = selectTagcombo;
		indButton = indicatorButton;
		commentsInputTexts = commentsInputText;
		objectKeyTexts = objectKeyText;
		models = model;
		tableWaitTimes = waitTime;
		uiChecks = uiCheck;
		screenShotChecks = screenCheck;
		failureChecks = failureCheck;
		isAutoRecordings = isAutoRecording;
		recordingTables = recordingTable;
	}

	/**
	 * Instantiates a new start execution.
	 *
	 * @param driver
	 *            the driver
	 * @param id
	 *            the id
	 * @param name
	 *            the name
	 * @param xpath
	 *            the xpath
	 * @param value
	 *            the value
	 * @param tag
	 *            the tag
	 * @param childCount
	 *            the child count
	 * @param selectTagcombo
	 *            the select tagcombo
	 * @param indicatorButton
	 *            the indicator button
	 * @param commentsInputText
	 *            the comments input text
	 * @param objectKeyText
	 *            the object key text
	 * @param isAutoRecording
	 *            the is auto recording
	 */
	@SuppressWarnings("rawtypes")
	public StartExecution(final WebDriver driver, final JTextField id, final JTextField name, final JTextArea xpath,
		final JTextArea value, final JTextField tag, final int childCount, final JComboBox selectTagcombo,
		final JButton indicatorButton, final JTextField commentsInputText, final JTextField objectKeyText,
		final boolean isAutoRecording) {

		injectDriver = driver;
		idS = id;
		nameS = name;
		xpathS = xpath;
		valueS = value;
		tagS = tag;
		selectTag = selectTagcombo;
		indButton = indicatorButton;
		commentsInputTexts = commentsInputText;
		objectKeyTexts = objectKeyText;
		isAutoRecordings = isAutoRecording;
	}

	/**
	 * Run method.
	 */
	@Override
	public void run() {
		StartExecution.loop = true;
		String previousEvent = "";
		String event = "";
		jsonSend = new JSONObject();
		boolean isValidJson = true;

		try {
			InsertField.includeExecutionScript(injectDriver);

			Thread.sleep(500);

		} catch (final InterruptedException e) {

		}
		while (StartExecution.loop) {
			try {
				event = InsertField.executeScript(
					"var mrh = document.getElementById('mavunoRecHid'); if(mrh) { return mrh.value; } else { return ''; }",
					injectDriver);
				isValidJson = true;

				try {
					if (StringUtils.isNotBlank(event)) {
						try {
							json = new JSONObject(event);
						} catch (final JSONException e1) {
							logger.error(e1.getMessage() + " and String is" + event, e1);
							isValidJson = false;
							break;
						}
						if (!previousEvent.equals(event) && isValidJson) {
							try {
								selectTag.setSelectedIndex(0);
								objectKeyTexts.setEditable(false);
								idS.setEditable(false);
								nameS.setEditable(false);
								xpathS.setEditable(false);
								tagS.setEditable(false);
								tagS.setText(null);
								valueS.setText(null);
								idS.setText(null);
								idS.setText(null);
								nameS.setText(null);
								xpathS.setText(null);
								commentsInputTexts.setText(null);
								objectKeyTexts.setText(null);
								valueS.setText(null);
								valueS.setEditable(true);

								String objectKeyValue = null;

								if (!isBlankValueInJson(json.getString("path"))) {
									objectKeyValue = json.getString("path").split("mavunoxpathdivider")[0]
										.concat("mavunoxpathdivider");
								}
								if (!isBlankValueInJson(json.getString("class")) && !json.getString("class").trim().equals("null")
									&& !json.getString("class").trim().equals("undefined")) {
									objectKeyValue = objectKeyValue.concat(json.getString("class"));
								}


								if (!isBlankValueInJson(json.getString("id"))) {
									idS.setText(json.getString("id"));
								}
								if (!isBlankValueInJson(json.getString("name"))) {
									nameS.setText(json.getString("name"));
								}
								if (!isBlankValueInJson(json.getString("tagName"))) {
									tagS.setText(json.getString("tagName"));
									objectKeyValue = objectKeyValue.concat(json.getString("tagName"));
								}
								xpathS.setText(json.getString("path"));
								StartExecution.childCount = json.getInt("children");
								final JSONObject jb = json.getJSONObject("attributes");

								try {
									if (!(json.getString("tagName").equals("SELECT") || json.getString("tagName").equals("OPTION"))
										&& json.getString("text") != null) {
										final String text = StringEscapeUtils.escapeHtml4(json.getString("text").trim());
										final String decodedText = URLDecoder.decode(text, "UTF-8");
										valueS.setText(decodedText);
									} else if (jb.has("value") && jb.get("value") != null
										&& jb.getString("value").trim().length() > 0) {
										final String value = URLDecoder.decode(jb.getString("value").replace("+", "%2B"), "UTF-8");
										valueS.setText(value);
									}
								} catch (final UnsupportedEncodingException e) {
									logger.error(e.getMessage(), e);
								}

								objectKeyTexts.setText(new String(Base64.encodeBase64(objectKeyValue.concat(
									Integer.toString(StartExecution.childCount)).getBytes())));

								if (StringUtils.isBlank(valueS.getText())) {
									valueS.setText(null);
								}
								try {
									if (StartExecution.propagationFlag && json.getString("path") != null
										&& json.getString("path").length() > 0) {
										InsertField.executeScript(injectDriver, json.getString("path"));
									}
								} catch (final UnhandledAlertException e) {

									logger.error(e.getMessage(), e);
									Alert alert = null;
									String alertType = null;
									String alertText = e.getAlertText();
									if (alertText == null) {
										alert = injectDriver.switchTo().alert();
										alertText = alert.getText();
									}

									final Object[] options1 = { "Accept Alert", "Dismiss Alert" };
									final int result = JOptionPane.showOptionDialog(null, "Accept or Dismiss Alert",
										"Accept or Dismiss Alert", JOptionPane.YES_NO_OPTION, JOptionPane.PLAIN_MESSAGE, null,
										options1, null);
									if (result == JOptionPane.YES_OPTION) {
										alertType = "accept";
										if (alert != null) {
											alert.accept();
										}
									} else if (result == JOptionPane.NO_OPTION) {
										alertType = "dismiss";
										if (alert != null) {
											alert.dismiss();
										}
									}
									if (valueS.getText() != null && valueS.getText().length() > 0) {
										valueS.setText(valueS.getText() + KeyConstants.MAVUNO_ALERT_WITH_ELEMENT + "{" + alertText
											+ "}#selectedValue[" + alertType + "]");
									} else {
										valueS.setText(KeyConstants.MAVUNO_ALERT + "{" + alertText + "}#selectedValue[" + alertType
											+ "]");
									}

									valueS.setEditable(false);
								}

								jsonSend.put("id", idS.getText());
								jsonSend.put("name", nameS.getText());
								jsonSend.put("path", xpathS.getText());
								jsonSend.put("value", valueS.getText());
								jsonSend.put("tagName", tagS.getText());
								jsonSend.put("childCount", StartExecution.childCount);

								if (!isBlankValueInJson(json.getString("type")) && !isBlankValueInJson(json.getString("tagName"))) {
									if (json.getString("tagName").equalsIgnoreCase("input")) {
										if (json.getString("type").equalsIgnoreCase("text")
											|| json.getString("type").equalsIgnoreCase("email")
											|| json.getString("type").equalsIgnoreCase("number")
											|| json.getString("type").equalsIgnoreCase("password")
											|| json.getString("type").equalsIgnoreCase("search")
											|| json.getString("type").equalsIgnoreCase("tel")
											|| json.getString("type").equalsIgnoreCase("url")
											|| json.getString("type").equalsIgnoreCase("date")) {
											selectTag.setSelectedItem("EnterTextandTab");
										} else if (json.getString("type").equalsIgnoreCase("checkbox")) {
											selectTag.setSelectedItem("Checkbox");
										} else {
											selectTag.setSelectedItem("Click");
										}
									} else if (json.getString("tagName").equalsIgnoreCase("textarea")) {
										selectTag.setSelectedItem("EnterTextandTab");
									} else if (json.getString("tagName").equalsIgnoreCase("option")
										|| json.getString("tagName").equalsIgnoreCase("select")) {
										selectTag.setSelectedItem("DropDown");
									} else {
										selectTag.setSelectedItem("Click");
									}
								}

							} catch (final JSONException e) {
								logger.error(e.getMessage(), e);
							}

							if (isAutoRecordings) {
								if (tagS.getText().equalsIgnoreCase("Checkbox")) {
									valueS.setText("check");
								}
								final String stepdescriptionText = populateStepDescription(tagS.getText(), valueS.getText());
								setUpKeywordColumn(recordingTables, recordingTables.getColumnModel().getColumn(0));
								models.addRow(new Object[] { tagS.getText(), idS.getText(), nameS.getText(), xpathS.getText(),
									valueS.getText(), tableWaitTimes, stepdescriptionText, uiChecks, screenShotChecks,
									failureChecks, objectKeyTexts.getText(), "" });
							}
						}
						previousEvent = event;
						try {
							Thread.sleep(500);
						} catch (final InterruptedException e) {

						}
						if (indButton != null && xpathS.getText() != null && xpathS.getText().length() > 0) {
							indButton.setBackground(new Color(0, 204, 0));
						}
					} else {
						if (indButton != null && (xpathS.getText() == null || xpathS.getText().length() <= 0)) {
							indButton.setBackground(new Color(255, 0, 0));
						}

					}
				} catch (final Exception e2) {
					logger.error(e2.getMessage(), e2);
				}

			} catch (final Exception exp) {
				logger.error(exp);
			} finally {

			}
		}
	}

	/**
	 * Populate step description.
	 *
	 * @param keyWord
	 *            the key word
	 * @param value
	 *            the value
	 * @return the string
	 */
	private String populateStepDescription(final String keyWord, final String value) {
		final EventEnum eventEnum = EventEnum.valueOf(keyWord.toLowerCase().trim().replaceAll("\\s+", ""));
		String stepdescriptionText = "";
		switch (eventEnum) {
		case entertext:
			stepdescriptionText = "Enter text value " + value;
			break;

		case click:
			stepdescriptionText = "Click on " + value;
			break;

		case dropdown:
			stepdescriptionText = "Select from dropdown " + value.split(KeyConstants.MAVUNO_SELECT_DIVIDER)[0];
			break;

		case checkbox:
			final String data = value;
			if (data.equals("check")) {
				stepdescriptionText = "Check Checkbox ";
			} else if (data.equals("uncheck")) {
				stepdescriptionText = "Uncheck Checkbox  ";
			} else if (data.equals("toggle")) {
				stepdescriptionText = "Toggle Checkbox  ";
			}
			break;

		case entertextandtab:
			stepdescriptionText = "Enter text value " + value;
			break;


		default:
			stepdescriptionText = "";
			break;
		}
		return stepdescriptionText;
	}

	/**
	 * Sets the up keyword column.
	 *
	 * @param table
	 *            the table
	 * @param keywordColumn
	 *            the keyword column
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public void setUpKeywordColumn(final JTable table, final TableColumn keywordColumn) {
		final JComboBox comboBox = new JComboBox();
		final List<String> eventLIst = new ArrayList<String>(Arrays.asList(RecorderConstants.EVENTS_LIST));
		eventLIst.add("GoToChildWindow");
		eventLIst.add("BackToParent");
		for (final String event : eventLIst) {
			if (!event.equals("Select")) {
				comboBox.addItem(event.toLowerCase());
			}
		}
		keywordColumn.setCellEditor(new DefaultCellEditor(comboBox));
		final DefaultTableCellRenderer renderer = new DefaultTableCellRenderer();
		renderer.setToolTipText("Click for combo box");
		keywordColumn.setCellRenderer(renderer);
	}

	/**
	 * <p>
	 * <b>
	 * </p>
	 *
	 * @param value
	 *            the value
	 * @return true, if is blank value in json
	 */
	private boolean isBlankValueInJson(final String value) {
		if (value.trim().equals("' '")) {
			return true;
		}
		return false;
	}

	/**
	 * Send element.
	 *
	 * @return the JSON object
	 */
	public JSONObject sendElement() {

		return jsonSend;
	}
}
