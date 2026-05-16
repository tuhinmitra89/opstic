package com.capgemini.ip.mavuno.service.bean;

public class GridBrowserVO {

	String browserName;

	String browserVersion;

	boolean isBusy;

	public String getBrowserName() {
		return browserName;
	}

	public void setBrowserName(final String browserName) {
		this.browserName = browserName;
	}

	public String getBrowserVersion() {
		return browserVersion;
	}

	public void setBrowserVersion(final String browserVersion) {
		this.browserVersion = browserVersion;
	}

	public boolean isBusy() {
		return isBusy;
	}

	public void setBusy(final boolean isBusy) {
		this.isBusy = isBusy;
	}

	@Override
	public String toString() {
		return "GridBrowserVO [browserName=" + browserName + ", browserVersion=" + browserVersion + ", isBusy=" + isBusy + "]";
	}

}
