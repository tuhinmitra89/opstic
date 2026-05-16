package com.capgemini.ip.mavuno.mock;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.internal.Coordinates;
import org.openqa.selenium.internal.Locatable;

public class MockWebElement implements WebElement, Locatable {

	private String text;

	private String tagName;

	private boolean selected;

	private boolean enabled;

	private boolean displayed;

	private Point point;

	private Dimension size;

	private Coordinates coordinates;

	private Map<String, String> attributeMap;

	private Map<String, String> cssValueMap;

	private WebElement webElement;

	private List<WebElement> webElementList;

	@Override
	/**
	 * web element clicked
	 */
	public void click() {}

	@Override
	/**
	 * web element submitted
	 */
	public void submit() {}

	@Override
	/**
	 * Keys typed
	 */
	public void sendKeys(final CharSequence... keysToSend) {
		for (final CharSequence key : keysToSend) {
		}
	}

	@Override
	/**
	 * Clear web element
	 */
	public void clear() {}

	@Override
	/**
	 * get web element's tag name
	 */
	public String getTagName() {
		return this.tagName;
	}

	@Override
	/**
	 * get attribute
	 */
	public String getAttribute(final String name) {
		return this.attributeMap.get(name);
	}

	@Override
	/**
	 * is selected
	 */
	public boolean isSelected() {
		return this.selected;
	}

	@Override
	/**
	 * is enabled
	 */
	public boolean isEnabled() {
		return this.enabled;
	}

	@Override
	/**
	 * get text
	 */
	public String getText() {
		return this.text;
	}

	@Override
	/**
	 * get list of child web elements
	 * By is not taken into account
	 */
	public List<WebElement> findElements(final By by) {
		return this.webElementList;
	}

	@Override
	/**
	 * get child web element
	 * By is not taken into account
	 */
	public WebElement findElement(final By by) {
		return this.webElement;
	}

	@Override
	/**
	 * is displayed
	 */
	public boolean isDisplayed() {
		return this.displayed;
	}

	@Override
	/**
	 * get location
	 */
	public Point getLocation() {
		return this.point;
	}

	@Override
	/**
	 * get size
	 */
	public Dimension getSize() {
		return this.size;
	}

	@Override
	/**
	 * get css value for a property
	 */
	public String getCssValue(final String propertyName) {
		return this.cssValueMap.get(propertyName);
	}

	/**
	 * Sets the text for a web element;
	 *
	 * @param text
	 */
	public void setText(final String text) {
		this.text = text;
	}

	/**
	 * Sets the tag name for a web element;
	 *
	 * @param text
	 */
	public void setTagName(final String tagName) {
		this.tagName = tagName;
	}


	/**
	 * @param selected
	 *            the selected to set
	 */
	public void setSelected(final boolean selected) {
		this.selected = selected;
	}

	/**
	 * @param enabled
	 *            the enabled to set
	 */
	public void setEnabled(final boolean enabled) {
		this.enabled = enabled;
	}

	/**
	 * @param displayed
	 *            the displayed to set
	 */
	public void setDisplayed(final boolean displayed) {
		this.displayed = displayed;
	}

	/**
	 * @param point
	 *            the point to set
	 */
	public void createNewPoint(final int x, final int y) {
		this.point = new Point(x, y);
	}


	/**
	 * @param attributeMap
	 *            the attributeMap to set
	 */
	public void createNewAttributeMap() {
		this.attributeMap = new HashMap<String, String>();
	}

	/**
	 * Adds an attribute to a web element
	 *
	 * @param key
	 * @param value
	 */
	public void addAttribute(final String key, final String value) {
		this.attributeMap.put(key, value);
	}


	/**
	 * set size
	 *
	 * @param width
	 * @param height
	 */
	public void setSize(final int width, final int height) {
		this.size = new Dimension(width, height);
	}

	/**
	 * @param cssValueMap
	 *            the cssValueMap to set
	 */
	public void createNewCssValueMap() {
		this.cssValueMap = new HashMap<String, String>();
	}

	/**
	 * Adds an css value to a property
	 *
	 * @param key
	 * @param value
	 */
	public void addCssValue(final String key, final String value) {
		this.cssValueMap.put(key, value);
	}


	/**
	 * @param webElement
	 *            the webElement to set
	 */
	public void setWebElement(final WebElement webElement) {
		this.webElement = webElement;
	}

	/**
	 * @param webElement
	 *            the webElement to set
	 */
	public void createWebElement() {
		this.webElement = new MockWebElement();
	}

	/**
	 * @param webElementList
	 *            the webElementList to set
	 */
	public void setWebElementList(final List<WebElement> webElementList) {
		this.webElementList = webElementList;
	}

	/**
	 * @param webElement
	 *            the webElement to set
	 */
	public void createWebElementList() {
		this.webElementList = new ArrayList<WebElement>();
	}

	/**
	 * Add web element
	 *
	 * @param webElement
	 */
	public void addWebElement(final WebElement webElement) {
		this.webElementList.add(webElement);
	}

	@Override
	public Coordinates getCoordinates() {
		// TODO Auto-generated method stub
		return null;
	}

	/**
	 * @param coordinates
	 *            the coordinates to set
	 */
	public void setCoordinates(final Coordinates coordinates) {
		this.coordinates = coordinates;
	}

	@Override
	public <X> X getScreenshotAs(final OutputType<X> target) throws WebDriverException {
		// TODO Auto-generated method stub
		return null;
	}


}
