package com.capgemini.ip.mavuno.utilities;

import java.util.List;

public class Result {
	private String rule;
	private List<String> elements;
	private String information_link;

	public String getRule() {
		return rule;
	}

	public void setRule(final String rule) {
		this.rule = rule;
	}

	public List<String> getElements() {
		return elements;
	}

	public void setElements(final List<String> elements) {
		this.elements = elements;
	}

	public String getUrl() {
		return information_link;
	}

	public void setUrl(final String url) {
		this.information_link = url;
	}

}