package com.capgemini.ip.mavuno.service.bean.node;

import java.util.Map;

public class Element implements Comparable<Element> {

	private Position position;
	private Dimension dimension;
	private String path;
	private String id;
	private String name;
	private String tagName;
	private int x1 = 0;
	private int x2 = 0;
	private int y1 = 0;
	private int y2 = 0;
	private Element parentEle;
	private ParentRelativeLayout parentLayout;
	private Map<String, String> attributes;
	private String text;
	private int textsize;

	public int getTextsize() {
		return this.textsize;
	}

	public void setTextsize(final int textsize) {
		this.textsize = textsize;
	}

	/**
	 * @return the position
	 */
	public Position getPosition() {
		return this.position;
	}

	/**
	 * @param position
	 *            the position to set
	 */
	public void setPosition(final Position position) {
		this.position = position;
	}

	/**
	 * @return the dimension
	 */
	public Dimension getDimension() {
		return this.dimension;
	}

	/**
	 * @param dimension
	 *            the dimension to set
	 */
	public void setDimension(final Dimension dimension) {
		this.dimension = dimension;
	}

	/**
	 * @return the path
	 */
	public String getPath() {
		return this.path;
	}

	/**
	 * @param path
	 *            the path to set
	 */
	public void setPath(final String path) {
		this.path = path;
	}

	/**
	 * @return the id
	 */
	public String getId() {
		return this.id;
	}

	/**
	 * @param id
	 *            the id to set
	 */
	public void setId(final String id) {
		this.id = id;
	}

	/**
	 * @return the name
	 */
	public String getName() {
		return this.name;
	}

	/**
	 * @param name
	 *            the name to set
	 */
	public void setName(final String name) {
		this.name = name;
	}

	/**
	 * @return the tagName
	 */
	public String getTagName() {
		return this.tagName;
	}

	/**
	 * @param tagName
	 *            the tagName to set
	 */
	public void setTagName(final String tagName) {
		this.tagName = tagName;
	}

	/**
	 * @return the x1
	 */
	public int getX1() {
		return this.x1;
	}

	/**
	 * @param x1
	 *            the x1 to set
	 */
	public void setX1(final int x1) {
		this.x1 = x1;
	}

	/**
	 * @return the x2
	 */
	public int getX2() {
		return this.x2;
	}

	/**
	 * @param x2
	 *            the x2 to set
	 */
	public void setX2(final int x2) {
		this.x2 = x2;
	}

	/**
	 * @return the y1
	 */
	public int getY1() {
		return this.y1;
	}

	/**
	 * @param y1
	 *            the y1 to set
	 */
	public void setY1(final int y1) {
		this.y1 = y1;
	}

	/**
	 * @return the y2
	 */
	public int getY2() {
		return this.y2;
	}

	/**
	 * @param y2
	 *            the y2 to set
	 */
	public void setY2(final int y2) {
		this.y2 = y2;
	}

	/**
	 * @return the parentEle
	 */
	public Element getParentEle() {
		return this.parentEle;
	}

	/**
	 * @param parentEle
	 *            the parentEle to set
	 */
	public void setParentEle(final Element parentEle) {
		this.parentEle = parentEle;
	}

	/**
	 * @return the parentLayout
	 */
	public ParentRelativeLayout getParentLayout() {
		return this.parentLayout;
	}

	/**
	 * @param parentLayout
	 *            the parentLayout to set
	 */
	public void setParentLayout(final ParentRelativeLayout parentLayout) {
		this.parentLayout = parentLayout;
	}

	/**
	 * @return the attributes
	 */
	public Map<String, String> getAttributes() {
		return this.attributes;
	}

	/**
	 * @param attributes
	 *            the attributes to set
	 */
	public void setAttributes(final Map<String, String> attributes) {
		this.attributes = attributes;
	}

	/**
	 * @return the text
	 */
	public String getText() {
		return this.text;
	}

	/**
	 * @param text
	 *            the text to set
	 */
	public void setText(final String text) {
		this.text = text;
	}

	@Override
	public int compareTo(final Element ele) {
		int val = 0;

		if (ele != null) {
			if (ele.x1 <= this.x1 && ele.y1 <= this.y1 && ele.x2 >= this.x2 && ele.y2 >= this.y2) {
				val = 1;
			} else if (this.x1 == ele.x1 && this.y1 == ele.y1 && this.x2 == ele.x2 && this.y2 == ele.y2 && this.path != null
				&& ele.path != null && this.path.contains(ele.path) && this.path.length() > ele.path.length()) {
				val = 1;
			} /*else if (ele.x1 > this.x1 && ele.y1 > this.y1 && ele.x2 < this.x2 && ele.y2 < this.y2) {
				val = -1;
			}*/
		}

		return val;
	}

	@Override
	public boolean equals(final Object obj) {

		boolean valCheck = false;

		if (obj instanceof Element) {
			final Element ele = (Element) obj;
			if ((this.id == null && ele.id == null || this.id != null && this.id.equals(ele.id))
				&& (this.name == null && ele.name == null || this.name != null && this.name.equals(ele.name))
				&& (this.path == null && ele.path == null || this.path != null && this.path.equals(ele.path))
				&& (this.tagName == null && ele.tagName == null || this.tagName != null && this.tagName.equals(ele.tagName))
				&& (this.text == null && ele.text == null || this.text != null && this.text.equals(ele.text)) && this.x1 == ele.x1
				&& this.x2 == ele.x2 && this.y1 == ele.y1 && this.y2 == ele.y2) {
				valCheck = true;
			}
		}

		return valCheck;
	}
}
