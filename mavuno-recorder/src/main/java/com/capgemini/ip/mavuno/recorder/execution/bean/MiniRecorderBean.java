package com.capgemini.ip.mavuno.recorder.execution.bean;

import java.util.ArrayList;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import org.json.JSONObject;
import org.openqa.selenium.WebDriver;


/**
 * The Class MiniRecorderBean.
 *
 * @author tumitra
 */
public class MiniRecorderBean {

	/** The rec frame. */
	private JFrame recFrame;

	/** The mini recorder button. */
	private JButton miniRecorderButton;

	/** The ui check box. */
	private JCheckBox uiCheckBox;

	/** The screen shot check box. */
	private JCheckBox screenShotCheckBox;

	/** The failure check box. */
	private JCheckBox failureCheckBox;

	/** The driver. */
	private WebDriver driver;

	/** The id txt. */
	private JTextField idTxt;

	/** The name txt. */
	private JTextField nameTxt;

	/** The xpath txt. */
	private JTextArea xpathTxt;

	/** The value clicked text. */
	private JTextArea valueClickedText;

	/** The tag txt. */
	private JTextField tagTxt;

	/** The child count. */
	private int childCount;

	/** The select tagcombo. */
	@SuppressWarnings("rawtypes")
	private JComboBox selectTagcombo;

	/** The path txt. */
	private JTextField pathTxt;

	/** The wait combo box. */
	@SuppressWarnings("rawtypes")
	private JComboBox waitComboBox;

	/** The js check box. */
	private JCheckBox jsCheckBox;

	/** The js text area. */
	private JTextArea jsTextArea;

	/** The stepdescription text. */
	private JTextArea stepdescriptionText;

	/** The process txt. */
	private JTextField processTxt;

	/** The comments input text. */
	private JTextField commentsInputText;

	/** The element list. */
	private List<JSONObject> elementList = new ArrayList<JSONObject>();

	/** The previous window. */
	private List<String> previousWindow = new ArrayList<String>();

	/** The tester txt. */
	private JTextField testerTxt;

	/** The des txt. */
	private JTextField desTxt;

	/** The dimensions. */
	private String dimensions;

	/** The selected browser. */
	private String selectedBrowser;

	/** The selected os. */
	private String selectedOS;

	/** The url. */
	private String url;

	/** The wait time. */
	private String waitTime;

	/** The navigation button. */
	private JButton navigationButton;

	/** The parent browser. */
	private JButton parentBrowser;

	/** The start spy. */
	private JButton startSpy;

	/** The stop spy. */
	private JButton stopSpy;

	/** The close browser ri. */
	private JButton closeBrowserRI;

	/** The recording details close browser button. */
	private JButton recordingDetailsCloseBrowserButton;

	/** The child browser. */
	private JButton childBrowser;

	/** The add ele. */
	private JButton addEle;

	/** The device name. */
	private String deviceName;

	/** The model. */
	private DefaultTableModel model;

	/** The recording table. */
	private JTable recordingTable;

	/** The object key text. */
	private JTextField objectKeyText;


	/**
	 * Gets the recording details close browser button.
	 *
	 * @return the recording details close browser button
	 */
	public JButton getRecordingDetailsCloseBrowserButton() {
		return recordingDetailsCloseBrowserButton;
	}

	/**
	 * Sets the recording details close browser button.
	 *
	 * @param recordingDetailsCloseBrowserButton
	 *            the new recording details close browser button
	 */
	public void setRecordingDetailsCloseBrowserButton(final JButton recordingDetailsCloseBrowserButton) {
		this.recordingDetailsCloseBrowserButton = recordingDetailsCloseBrowserButton;
	}

	/**
	 * Gets the model.
	 *
	 * @return the model
	 */
	public DefaultTableModel getModel() {
		return model;
	}

	/**
	 * Sets the model.
	 *
	 * @param model
	 *            the new model
	 */
	public void setModel(final DefaultTableModel model) {
		this.model = model;
	}

	/**
	 * Gets the recording table.
	 *
	 * @return the recording table
	 */
	public JTable getRecordingTable() {
		return recordingTable;
	}

	/**
	 * Sets the recording table.
	 *
	 * @param recordingTable
	 *            the new recording table
	 */
	public void setRecordingTable(final JTable recordingTable) {
		this.recordingTable = recordingTable;
	}

	/**
	 * Gets the device name.
	 *
	 * @return the device name
	 */
	public String getDeviceName() {
		return deviceName;
	}

	/**
	 * Sets the device name.
	 *
	 * @param deviceName
	 *            the new device name
	 */
	public void setDeviceName(final String deviceName) {
		this.deviceName = deviceName;
	}

	/**
	 * Gets the navigation button.
	 *
	 * @return the navigation button
	 */
	public JButton getNavigationButton() {
		return navigationButton;
	}

	/**
	 * Sets the navigation button.
	 *
	 * @param navigationButton
	 *            the new navigation button
	 */
	public void setNavigationButton(final JButton navigationButton) {
		this.navigationButton = navigationButton;
	}

	/**
	 * Gets the parent browser.
	 *
	 * @return the parent browser
	 */
	public JButton getParentBrowser() {
		return parentBrowser;
	}

	/**
	 * Sets the parent browser.
	 *
	 * @param parentBrowser
	 *            the new parent browser
	 */
	public void setParentBrowser(final JButton parentBrowser) {
		this.parentBrowser = parentBrowser;
	}

	/**
	 * Gets the start spy.
	 *
	 * @return the start spy
	 */
	public JButton getStartSpy() {
		return startSpy;
	}

	/**
	 * Sets the start spy.
	 *
	 * @param startSpy
	 *            the new start spy
	 */
	public void setStartSpy(final JButton startSpy) {
		this.startSpy = startSpy;
	}

	/**
	 * Gets the stop spy.
	 *
	 * @return the stop spy
	 */
	public JButton getStopSpy() {
		return stopSpy;
	}

	/**
	 * Sets the stop spy.
	 *
	 * @param stopSpy
	 *            the new stop spy
	 */
	public void setStopSpy(final JButton stopSpy) {
		this.stopSpy = stopSpy;
	}

	/**
	 * Gets the close browser ri.
	 *
	 * @return the close browser ri
	 */
	public JButton getCloseBrowserRI() {
		return closeBrowserRI;
	}

	/**
	 * Sets the close browser ri.
	 *
	 * @param closeBrowserRI
	 *            the new close browser ri
	 */
	public void setCloseBrowserRI(final JButton closeBrowserRI) {
		this.closeBrowserRI = closeBrowserRI;
	}

	/**
	 * Gets the child browser.
	 *
	 * @return the child browser
	 */
	public JButton getChildBrowser() {
		return childBrowser;
	}

	/**
	 * Sets the child browser.
	 *
	 * @param childBrowser
	 *            the new child browser
	 */
	public void setChildBrowser(final JButton childBrowser) {
		this.childBrowser = childBrowser;
	}

	/**
	 * Gets the adds the ele.
	 *
	 * @return the adds the ele
	 */
	public JButton getAddEle() {
		return addEle;
	}

	/**
	 * Sets the adds the ele.
	 *
	 * @param addEle
	 *            the new adds the ele
	 */
	public void setAddEle(final JButton addEle) {
		this.addEle = addEle;
	}

	/**
	 * Gets the wait time.
	 *
	 * @return the wait time
	 */
	public String getWaitTime() {
		return waitTime;
	}

	/**
	 * Sets the wait time.
	 *
	 * @param waitTime
	 *            the new wait time
	 */
	public void setWaitTime(final String waitTime) {
		this.waitTime = waitTime;
	}

	/**
	 * Gets the tester txt.
	 *
	 * @return the tester txt
	 */
	public JTextField getTesterTxt() {
		return testerTxt;
	}

	/**
	 * Sets the tester txt.
	 *
	 * @param testerTxt
	 *            the new tester txt
	 */
	public void setTesterTxt(final JTextField testerTxt) {
		this.testerTxt = testerTxt;
	}

	/**
	 * Gets the des txt.
	 *
	 * @return the des txt
	 */
	public JTextField getDesTxt() {
		return desTxt;
	}

	/**
	 * Sets the des txt.
	 *
	 * @param desTxt
	 *            the new des txt
	 */
	public void setDesTxt(final JTextField desTxt) {
		this.desTxt = desTxt;
	}

	/**
	 * Gets the dimensions.
	 *
	 * @return the dimensions
	 */
	public String getDimensions() {
		return dimensions;
	}

	/**
	 * Sets the dimensions.
	 *
	 * @param dimensions
	 *            the new dimensions
	 */
	public void setDimensions(final String dimensions) {
		this.dimensions = dimensions;
	}

	/**
	 * Gets the selected browser.
	 *
	 * @return the selected browser
	 */
	public String getSelectedBrowser() {
		return selectedBrowser;
	}

	/**
	 * Sets the selected browser.
	 *
	 * @param selectedBrowser
	 *            the new selected browser
	 */
	public void setSelectedBrowser(final String selectedBrowser) {
		this.selectedBrowser = selectedBrowser;
	}

	/**
	 * Gets the selected os.
	 *
	 * @return the selected os
	 */
	public String getSelectedOS() {
		return selectedOS;
	}

	/**
	 * Sets the selected os.
	 *
	 * @param selectedOS
	 *            the new selected os
	 */
	public void setSelectedOS(final String selectedOS) {
		this.selectedOS = selectedOS;
	}

	/**
	 * Gets the url.
	 *
	 * @return the url
	 */
	public String getUrl() {
		return url;
	}

	/**
	 * Sets the url.
	 *
	 * @param url
	 *            the new url
	 */
	public void setUrl(final String url) {
		this.url = url;
	}

	/**
	 * Sets the previous window.
	 *
	 * @param previousWindow
	 *            the new previous window
	 */
	public void setPreviousWindow(final List<String> previousWindow) {
		this.previousWindow = previousWindow;
	}

	/**
	 * Gets the previous window.
	 *
	 * @return the previous window
	 */
	public List<String> getPreviousWindow() {
		return previousWindow;
	}

	/**
	 * Gets the element list.
	 *
	 * @return the element list
	 */
	public List<JSONObject> getElementList() {
		return elementList;
	}

	/**
	 * Sets the element list.
	 *
	 * @param elementList
	 *            the new element list
	 */
	public void setElementList(final List<JSONObject> elementList) {
		this.elementList = elementList;
	}

	/**
	 * Gets the comments input text.
	 *
	 * @return the comments input text
	 */
	public JTextField getCommentsInputText() {
		return commentsInputText;
	}

	/**
	 * Sets the comments input text.
	 *
	 * @param commentsInputText
	 *            the new comments input text
	 */
	public void setCommentsInputText(final JTextField commentsInputText) {
		this.commentsInputText = commentsInputText;
	}

	/**
	 * Gets the process txt.
	 *
	 * @return the process txt
	 */
	public JTextField getProcessTxt() {
		return processTxt;
	}

	/**
	 * Sets the process txt.
	 *
	 * @param processTxt
	 *            the new process txt
	 */
	public void setProcessTxt(final JTextField processTxt) {
		this.processTxt = processTxt;
	}

	/**
	 * Gets the wait combo box.
	 *
	 * @return the wait combo box
	 */
	@SuppressWarnings("rawtypes")
	public JComboBox getWaitComboBox() {
		return waitComboBox;
	}

	/**
	 * Sets the wait combo box.
	 *
	 * @param waitComboBox
	 *            the new wait combo box
	 */
	@SuppressWarnings("rawtypes")
	public void setWaitComboBox(final JComboBox waitComboBox) {
		this.waitComboBox = waitComboBox;
	}

	/**
	 * Gets the js check box.
	 *
	 * @return the js check box
	 */
	public JCheckBox getJsCheckBox() {
		return jsCheckBox;
	}

	/**
	 * Sets the js check box.
	 *
	 * @param jsCheckBox
	 *            the new js check box
	 */
	public void setJsCheckBox(final JCheckBox jsCheckBox) {
		this.jsCheckBox = jsCheckBox;
	}

	/**
	 * Gets the js text area.
	 *
	 * @return the js text area
	 */
	public JTextArea getJsTextArea() {
		return jsTextArea;
	}

	/**
	 * Sets the js text area.
	 *
	 * @param jsTextArea
	 *            the new js text area
	 */
	public void setJsTextArea(final JTextArea jsTextArea) {
		this.jsTextArea = jsTextArea;
	}

	/**
	 * Gets the stepdescription text.
	 *
	 * @return the stepdescription text
	 */
	public JTextArea getStepdescriptionText() {
		return stepdescriptionText;
	}

	/**
	 * Sets the stepdescription text.
	 *
	 * @param stepdescriptionText
	 *            the new stepdescription text
	 */
	public void setStepdescriptionText(final JTextArea stepdescriptionText) {
		this.stepdescriptionText = stepdescriptionText;
	}

	/**
	 * Gets the rec frame.
	 *
	 * @return the rec frame
	 */
	public JFrame getRecFrame() {
		return recFrame;
	}

	/**
	 * Sets the rec frame.
	 *
	 * @param recFrame
	 *            the new rec frame
	 */
	public void setRecFrame(final JFrame recFrame) {
		this.recFrame = recFrame;
	}

	/**
	 * Gets the mini recorder button.
	 *
	 * @return the mini recorder button
	 */
	public JButton getMiniRecorderButton() {
		return miniRecorderButton;
	}

	/**
	 * Sets the mini recorder button.
	 *
	 * @param miniRecorderButton
	 *            the new mini recorder button
	 */
	public void setMiniRecorderButton(final JButton miniRecorderButton) {
		this.miniRecorderButton = miniRecorderButton;
	}

	/**
	 * Gets the ui check box.
	 *
	 * @return the ui check box
	 */
	public JCheckBox getUiCheckBox() {
		return uiCheckBox;
	}

	/**
	 * Sets the ui check box.
	 *
	 * @param uiCheckBox
	 *            the new ui check box
	 */
	public void setUiCheckBox(final JCheckBox uiCheckBox) {
		this.uiCheckBox = uiCheckBox;
	}

	/**
	 * Gets the screen shot check box.
	 *
	 * @return the screen shot check box
	 */
	public JCheckBox getScreenShotCheckBox() {
		return screenShotCheckBox;
	}

	/**
	 * Sets the screen shot check box.
	 *
	 * @param screenShotCheckBox
	 *            the new screen shot check box
	 */
	public void setScreenShotCheckBox(final JCheckBox screenShotCheckBox) {
		this.screenShotCheckBox = screenShotCheckBox;
	}

	/**
	 * Gets the failure check box.
	 *
	 * @return the failure check box
	 */
	public JCheckBox getFailureCheckBox() {
		return failureCheckBox;
	}

	/**
	 * Sets the failure check box.
	 *
	 * @param failureCheckBox
	 *            the new failure check box
	 */
	public void setFailureCheckBox(final JCheckBox failureCheckBox) {
		this.failureCheckBox = failureCheckBox;
	}

	/**
	 * Gets the driver.
	 *
	 * @return the driver
	 */
	public WebDriver getDriver() {
		return driver;
	}

	/**
	 * Sets the driver.
	 *
	 * @param driver
	 *            the new driver
	 */
	public void setDriver(final WebDriver driver) {
		this.driver = driver;
	}

	/**
	 * Gets the id txt.
	 *
	 * @return the id txt
	 */
	public JTextField getIdTxt() {
		return idTxt;
	}

	/**
	 * Sets the id txt.
	 *
	 * @param idTxt
	 *            the new id txt
	 */
	public void setIdTxt(final JTextField idTxt) {
		this.idTxt = idTxt;
	}

	/**
	 * Gets the name txt.
	 *
	 * @return the name txt
	 */
	public JTextField getNameTxt() {
		return nameTxt;
	}

	/**
	 * Sets the name txt.
	 *
	 * @param nameTxt
	 *            the new name txt
	 */
	public void setNameTxt(final JTextField nameTxt) {
		this.nameTxt = nameTxt;
	}

	/**
	 * Gets the xpath txt.
	 *
	 * @return the xpath txt
	 */
	public JTextArea getXpathTxt() {
		return xpathTxt;
	}

	/**
	 * Sets the xpath txt.
	 *
	 * @param xpathTxt
	 *            the new xpath txt
	 */
	public void setXpathTxt(final JTextArea xpathTxt) {
		this.xpathTxt = xpathTxt;
	}

	/**
	 * Gets the value clicked text.
	 *
	 * @return the value clicked text
	 */
	public JTextArea getValueClickedText() {
		return valueClickedText;
	}

	/**
	 * Sets the value clicked text.
	 *
	 * @param valueClickedText
	 *            the new value clicked text
	 */
	public void setValueClickedText(final JTextArea valueClickedText) {
		this.valueClickedText = valueClickedText;
	}

	/**
	 * Gets the tag txt.
	 *
	 * @return the tag txt
	 */
	public JTextField getTagTxt() {
		return tagTxt;
	}

	/**
	 * Sets the tag txt.
	 *
	 * @param tagTxt
	 *            the new tag txt
	 */
	public void setTagTxt(final JTextField tagTxt) {
		this.tagTxt = tagTxt;
	}

	/**
	 * Gets the child count.
	 *
	 * @return the child count
	 */
	public int getChildCount() {
		return childCount;
	}

	/**
	 * Sets the child count.
	 *
	 * @param childCount
	 *            the new child count
	 */
	public void setChildCount(final int childCount) {
		this.childCount = childCount;
	}

	/**
	 * Gets the select tagcombo.
	 *
	 * @return the select tagcombo
	 */
	@SuppressWarnings("rawtypes")
	public JComboBox getSelectTagcombo() {
		return selectTagcombo;
	}

	/**
	 * Sets the select tagcombo.
	 *
	 * @param selectTagcombo
	 *            the new select tagcombo
	 */
	@SuppressWarnings("rawtypes")
	public void setSelectTagcombo(final JComboBox selectTagcombo) {
		this.selectTagcombo = selectTagcombo;
	}

	/**
	 * Gets the path txt.
	 *
	 * @return the path txt
	 */
	public JTextField getPathTxt() {
		return pathTxt;
	}

	/**
	 * Sets the path txt.
	 *
	 * @param pathTxt
	 *            the new path txt
	 */
	public void setPathTxt(final JTextField pathTxt) {
		this.pathTxt = pathTxt;
	}

	public JTextField getObjectKeyText() {
		return objectKeyText;
	}

	public void setObjectKeyText(final JTextField objectKeyText) {
		this.objectKeyText = objectKeyText;
	}

}
