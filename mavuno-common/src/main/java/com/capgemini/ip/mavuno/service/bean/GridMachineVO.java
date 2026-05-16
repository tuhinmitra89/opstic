package com.capgemini.ip.mavuno.service.bean;

import java.util.List;

public class GridMachineVO {

	String ipAddr;
	String os;

	List<GridBrowserVO> gridBrowserVOList;

	public String getIpAddr() {
		return ipAddr;
	}

	public void setIpAddr(final String ipAddr) {
		this.ipAddr = ipAddr;
	}

	public String getOs() {
		return os;
	}

	public void setOs(final String os) {
		this.os = os;
	}

	public List<GridBrowserVO> getGridBrowserVOList() {
		return gridBrowserVOList;
	}

	public void setGridBrowserVOList(final List<GridBrowserVO> gridBrowserVOList) {
		this.gridBrowserVOList = gridBrowserVOList;
	}

	@Override
	public String toString() {
		return "GridMachineVO [ipAddr=" + ipAddr + ", os=" + os + ", gridBrowserVOList=" + gridBrowserVOList + "]";
	}

}
