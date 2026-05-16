package com.capgemini.ip.mavuno.service.bean.executor;

import java.util.List;

public class BenchMarkStepUIComaprisonBean {

	String parentImage;
	String currentImage;
	String xrayComparisonImage;
	String domImages;
	List<String> transitionCompImages;

	BenchMarkExecutionDetailBean benchMarkExecutionDetailBean;

	public String getParentImage() {
		return parentImage;
	}

	public void setParentImage(final String parentImage) {
		this.parentImage = parentImage;
	}

	public String getCurrentImage() {
		return currentImage;
	}

	public void setCurrentImage(final String currentImage) {
		this.currentImage = currentImage;
	}

	public String getXrayComparisonImage() {
		return xrayComparisonImage;
	}

	public void setXrayComparisonImage(final String xrayComparisonImage) {
		this.xrayComparisonImage = xrayComparisonImage;
	}

	public List<String> getTransitionCompImages() {
		return transitionCompImages;
	}

	public void setTransitionCompImages(final List<String> transitionCompImages) {
		this.transitionCompImages = transitionCompImages;
	}

	public BenchMarkExecutionDetailBean getBenchMarkExecutionDetailBean() {
		return benchMarkExecutionDetailBean;
	}

	public void setBenchMarkExecutionDetailBean(final BenchMarkExecutionDetailBean benchMarkExecutionDetailBean) {
		this.benchMarkExecutionDetailBean = benchMarkExecutionDetailBean;
	}

	public String getDomImages() {
		return domImages;
	}

	public void setDomImages(final String domImages) {
		this.domImages = domImages;
	}

}
