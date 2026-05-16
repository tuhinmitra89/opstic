<!DOCTYPE html>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<html>
<head>
<meta charset="UTF-8">
<link rel="shortcut icon"
	href="resources/images/capgemini_trademark.png">
<title>OPTIK Automation Tool</title>
<%@ page session="true"%>
<meta name="description" content="" />
<meta name="keywords" content="Cross Browser Automation Tool" />
<!-- JQuery CSS -->
<link rel="stylesheet"
	href="resources/css/ui-lightness/jquery-ui-1.10.4.custom.css"
	type="text/css" />

<!-- jqGrid CSS -->

<link rel="stylesheet" type="text/css" media="screen"
	href="resources/css/ui.jqgrid.css" />

<script src="resources/js/jquery.js"></script>
<script src="resources/js/html5shiv.js"></script>

<script src="resources/js/i18n/grid.locale-en.js" type="text/javascript"></script>
<script src="resources/js/jquery.jqGrid.min.js" type="text/javascript"></script>
<link href="resources/css/bootstrap/css/bootstrap.css" rel="stylesheet">
<!-- Custom styles for this template -->
<link href="resources/css/style.css" rel="stylesheet">

<script src="resources/js/bootstrap/js/bootstrap.min.js"></script>
<script src="resources/js/main.js"></script>

<script>
	function autoRefreshPage() {

		//This array holds the id of all the target browsers.
		var targetExeId = [];

		if (checkBatchStatusToContinue()) {
			var executionIdCSVStr = "";
			var targetScreenshotDivEles = document
					.getElementsByName("ScreenshotHolderDiv");
			var totalTargets = targetScreenshotDivEles.length;

			for (var count = 0; count < totalTargets; count++) {
				var targetElement = targetScreenshotDivEles[count];
				var targetElementExecutionId = targetElement.getAttribute('id');

				//Initially the id of the target execution div is of the form ScreenHoldr_.
				var splitTargetExecutionId = targetElementExecutionId
						.split("_");
				var executionId = splitTargetExecutionId[1];

				//This pushes all the execution ids in the array as and when splitted.
				targetExeId.push(executionId);

				//This code pushes the id of the execution into CSV format for sending it in AJAX request.
				if (count == 0) {
					executionIdCSVStr = executionId;
				} else {
					executionIdCSVStr = executionIdCSVStr + "," + executionId;
				}
			}

			var ctx = "${pageContext.request.contextPath}";
			$
					.ajax({
						type : 'GET',
						url : ctx + '/getLatestExecutionDetailsObjList/'
								+ executionIdCSVStr,
						dataType : "text",
						contentType : "application/json",
						success : function(data) {
							var fetchedLatestExecutionDetails = JSON
									.parse(data);
							for (var count = 0; count < fetchedLatestExecutionDetails.length; count++) {
								var executionDetailStr = fetchedLatestExecutionDetails[count];
								var splitExecutionDetail = executionDetailStr
										.split("---");
								var executionId = splitExecutionDetail[0];
								var executionStatus = splitExecutionDetail[1];
								var executionStepStatus = splitExecutionDetail[2];
								var executionStep = splitExecutionDetail[3];
								var executionScrnShot = splitExecutionDetail[4];

								//Update execution-status (this is checked for keeping a track in autoRefresh method).
								var screenShotDivId = "ScreenshotHoldr_"
										+ executionId;
								var screenShotDivEle = document
										.getElementById(screenShotDivId);

								if (screenShotDivEle != null) {
									screenShotDivEle.setAttribute(
											"data-status", executionStatus);
								}

								//Update execution-status to be displayed.
								var executionStatusId = "ExecutionStatusToDisplay_"
										+ executionId;
								var executionSt = document
										.getElementById(executionStatusId);
								if (executionSt != null) {
									executionSt.innerHTML = executionStatus;
								}

								if (executionStepStatus != "N/A") {
									var spinnerStDivId = "exeStatus_"
											+ executionId + "_status";
									var spinnerShotDivEle = document
											.getElementById(spinnerStDivId);
									if (spinnerShotDivEle != null) {
										spinnerShotDivEle.innerHTML = executionStepStatus;
									}
								}

								//Update the step details for RUNNING targets.
								if (executionStep != "N/A") {
									var exeStepElement = document
											.getElementById("exeStatus_"
													+ executionId
													+ "_spinnerdivSt");
									if (exeStepElement != null) {
										exeStepElement.innerHTML = executionStep;
									}
								}

								//Display spinner.
								var spinnerId = "exeStatus_" + executionId
										+ "_spinnerdivImg";

								var spinnerEle = document
										.getElementById(spinnerId);
								if (spinnerEle != null) {
									if (executionStatus == "RUNNING") {
										spinnerEle.style.display = "block";
									} else {
										spinnerEle.style.display = "none";
									}
								}

								//Update the screenshot for the target execution.
								if (executionStatus == "RUNNING") {
									var imageId = "Screen_" + executionId;
									var screenShotEle = document
											.getElementById(imageId);
									if (screenShotEle != null) {
										var checkScreenShot = "false";
										if ((executionScrnShot != "N/A")
												&& (executionScrnShot != "NF")) {
											document.getElementById(imageId).src = "data:image/png;base64,"
													+ executionScrnShot;
											checkScreenShot = "true";
										} else if (executionScrnShot != "N/A") {
											var imageId = "Screen_"
													+ executionId;
											document.getElementById(imageId).src = "resources/images/Broken-icon.png";
											checkScreenShot = "true";
										}

										//Set href dynamically,if screenshot available.
										if (executionStepStatus != "N/A") {
											if (executionStatus != "KILLED") {
												var hrefClickId = "hrefClick_"
														+ executionId;
												var hrefClickIdEle = document
														.getElementById(hrefClickId);
												var hrefStr = "getExecutionDetails?executionId="
														+ executionId;
												if (hrefClickIdEle != null) {
													var hrefEle = document
															.createAttribute("href");
													hrefEle.value = hrefStr;
													hrefClickIdEle
															.setAttributeNode(hrefEle);

													var styleEle = document
															.createAttribute("style");
													styleEle.value = 'cursor: pointer;';
													hrefClickIdEle
															.setAttributeNode(styleEle);
												}
											}
										}
									}
								}

								if (executionStatus == "COMPLETED"
										|| executionStatus == "EXCEPTION"
										|| executionStatus == "KILLED"
										|| executionStatus == "COMPLETED WITH EXCEPTION") {
									var spinnerDivImg = document
											.getElementById("exeStatus_"
													+ executionId
													+ "_spinnerdivImg");
									if (spinnerDivImg != null) {
										spinnerDivImg.style.display = "none";
										var executionStatusId = "exeStatus_"
												+ executionId + "_status";
										var executionSt = document
												.getElementById(executionStatusId);
										executionSt.innerHTML = "";

										var exeStepElement = document
												.getElementById("exeStatus_"
														+ executionId
														+ "_spinnerdivSt");
										exeStepElement.innerHTML = "";
									}
								}
							}
						},
					});
		}
		if (checkBatchStatusToContinue()) {
			refreshPage();
		}
	}

	function checkBatchStatusToContinue() {
		var screenshotImageDivs = document
				.getElementsByName("ScreenshotHolderDiv");
		var totalTargets = screenshotImageDivs.length;
		var completedTargetCount = 0;

		for (var count = 0; count < totalTargets; count++) {
			var targetStatus = screenshotImageDivs[count]
					.getAttribute("data-status");
			if ((targetStatus === "COMPLETED")
					|| (targetStatus === "EXCEPTION")
					|| (targetStatus === "KILLED")
					|| (targetStatus === "COMPLETED WITH EXCEPTION")) {
				completedTargetCount++;
			}
		}
		if (completedTargetCount != totalTargets) {
			return true;
		} else {
			return false;
		}
	}

	function refreshPage() {
		setTimeout(autoRefreshPage, 3000);
	}

	function retutnDashBoard() {
		var form = document.getElementById("dashBoardForm");
		form.submit();
	}

	function focusOn(testName) {
		var divId = "#testCaseDiv_" + testName;
		var panelId = "PanelBod_" + testName;
		var panelBodEle = document.getElementById(panelId);
		panelBodEle.style.border = "thick solid #669999";
		$(window).scrollTop($(divId).offset().top);
		setTimeout(function() {
			panelBodEle.style.border = "";
		}, 1000);
	}

	function showDetailsDiv(detailsId) {
		var divId = "viewDetails_" + detailsId;
		var divEle = document.getElementById(divId);
		divEle.style.display = "block";
	}

	function removeDetailsDiv(detailsId) {
		var divId = "viewDetails_" + detailsId;
		var divEle = document.getElementById(divId);
		divEle.style.display = "none";
	}
</script>
</head>
<body onload="refreshPage();">
	<input type="hidden" name="isExecutionCompleted"
		id="isExecutionCompletedId" value='${isExecuting}'>
	<div class="main-container" id="result-page">
		<div class="header">
			<div class="sub-header-top">
				<div class="container">
					<span>Next Generation Digital Testing Solution | Hello
						${sessionScope.authenticated_user}</span> <b><span class="logoutSpan"><a
							href="viewResetPassword" style="color: #45BF4F;">Change
								Password</a>&nbsp;&nbsp;&nbsp;&nbsp;<a href="processLogOut"
							style="color: #45BF4F;">Logout</a></span></b>
					<p id="demo"></p>
				</div>
			</div>
			<div class="sub-header-logo">
				<div class="container">
					<div class="row">
						<div class="col-md-8">
							<img class="app-logo" src="resources/images/optik.png">
						</div>
						<div class="col-md-1"></div>
						<div class="col-md-3"></div>
					</div>
				</div>
			</div>
			<div class="sub-header-navbar">
				<div class="container">
					<ul class="navbar-menu">
						<li><a href="home">Home</a></li>
						<li><a href="excelUtilHome">Utilities</a></li>
						<c:if test="${sessionScope.authenticated_user_role == 'ADMIN'}">
							<li><a href="listUser">User</a></li>
							<li class="active"><a href="results">Dashboard</a></li>
							<li><a href="settings">Settings</a></li>
						</c:if>
						<c:if test="${sessionScope.authenticated_user_role == 'USER' }">
							<li><a href="newRecording">Recording</a></li>
							<li><a href="#">Execution</a>
								<ul class="navbar-submenu">
									<li><a href="execution">Functional Execution</a></li>
									<li><a href="executionUI">UI Execution</a></li>
									<li><a href="executionFunctionalUI">Functional UI
											Execution</a></li>
											<li><a href="benchmarkExecution">Benchmark Execution</a></li>
								</ul></li>
							<li class="active"><a href="results">Dashboard</a></li>
							<li><a href="settings">Settings</a></li>
						</c:if>
						<li><a href="help">Help</a></li>
						<li><img src="resources/images/logo.png"></li>
					</ul>
					<div style="clear: both"></div>
				</div>
			</div>
		</div>
		<div id="middle-wrappers"
			style="width: 980px; margin: 20px auto 20px auto;">
			<div class="panel panel-default">
				<div class="panel-heading"
					style="background-color: #E5E5E5 !important;">
					<div
						style="height: 45px; width: 45px; position: relative; float: right;">
						<a href="#"><img src="resources/images/SummaryRet.png"
							height="30px" width="30px" hspace="8px" alt="Dash Board"
							onclick="retutnDashBoard()"><font size="1px">Dashboard</font></a>
					</div>
					<font face="verdana" size="5px" color="rgb(82, 80, 80)">Batch
						Details</font>
				</div>
				<div class="panel-body" style="">
					<table>
						<col width="130">
						<col width="150">
						<tr>
							<td><font color="#2a6496" face="verdana" size="2px"><b>
										Batch Name </b> </font></td>
							<td>${batchObject.batchName}</td>
						</tr>
						<tr>
							<td><font color="#2a6496" face="verdana" size="2px"><b>
										Batch Type </b> </font></td>
							<c:choose>
								<c:when test="${batchObject.batchType eq  'FUN'}">
									<td>Functional Execution</td>
								</c:when>
								<c:otherwise>
									<c:if test="${batchObject.batchType eq  'FUI'}">
										<td>Functional UI Execution</td>
									</c:if>
									<c:if test="${batchObject.batchType eq  'BENCH'}">
										<td>Benchmark Execution</td>
									</c:if>
								</c:otherwise>
							</c:choose>
						</tr>
						<tr>
							<td><font color="#2a6496" face="verdana" size="2px"><b>
										Batch Status </b> </font></td>
							<td>${batchObject.batchStatus}</td>
						</tr>
						<tr>
							<td><font color="#2a6496" face="verdana" size="2px"><b>
										Batch Start </b> </font></td>
							<td>${batchObject.batchStart}</td>
						</tr>
						<tr>
							<td><font color="#2a6496" face="verdana" size="2px"><b>
										Batch End </b> </font></td>
							<td>${batchObject.batchEnd}</td>
						</tr>
						<%-- <tr>
							<td><font color="#2a6496" face="verdana" size="2px"><b>
										Test Cases </b></font></td>
							<td>
								<div style="width: 100%; height: 20px;">
									<c:forEach items="${batchObject.testCaseList}"
										var="testCaseThumb">
										<div style="position: relative; float: left;">
											<img src="resources/images/Page.png" height="40px"
												width="40px"
												onclick="focusOn('${testCaseThumb.referenceObject.testScriptName}')"
												style="cursor: pointer;">
											<div>&nbsp;${testCaseThumb.referenceObject.testScriptName}</div>
										</div>
									</c:forEach>
								</div>
							</td>
						</tr> --%>
						<c:if test="${batchObject.batchStatus ne 'STARTED' && batchObject.batchType eq 'FUI'}">
							<tr>
								<td><font color="#2a6496" face="verdana" size="2px"><b>
											Compare With Parent Batch </b> </font></td>
								<td><a
									href="compareBenchBatch?batchName=${batchObject.batchName}"><img
										src="resources/images/keyword.png" height="45px" width="45px"></a></td>
							</tr>
						</c:if>
						<c:if test="${batchObject.batchStatus ne 'STARTED' && batchObject.batchType eq 'BENCH' && batchObject.hasParentBenchBatch}">
							<tr>
								<td><font color="#2a6496" face="verdana" size="2px"><b>
											Compare With Parent Batch </b> </font></td>
								<td><a
									href="compareBenchBatch?batchName=${batchObject.batchName}"><img
										src="resources/images/keyword.png" height="45px" width="45px"></a></td>
							</tr>
						</c:if>
					</table>
				</div>
			</div>
		</div>
		<c:forEach items="${batchObject.testCaseList}" var="testCase">
			<div id="middle-wrappers"
				style="width: 980px; margin: 20px auto 20px auto;">
				<div class="panel panel-default">
					<div class="panel-heading"
						style="background-color: #E5E5E5 !important;"
						id="testCaseDiv_${testCase.referenceObject.testScriptName}">
						<font face="verdana" size="5px" color="rgb(82, 80, 80)">Details
							of Test Case : ${testCase.referenceObject.testScriptName}</font>
					</div>
					<div class="panel-body" style=""
						id="PanelBod_${testCase.referenceObject.testScriptName}">
						<c:if test="${batchObject.referenceRequired eq 'Yes' && batchObject.batchType ne  'BENCH'}">
							<div class="outer-reference-div"
								style="border-color: #ddd; float: left;">
								<div class="summaryresult-outerdiv-new"
									style="width: 150px; height: 185px; padding: 10px;">
									<div class="summaryresult-innerdiv"
										style="height: 233px; width: 132px; border: 1.5px solid black;"
										id='ScreenshotHoldr_${testCase.referenceObject.executionId}'
										name="ScreenshotHolderDiv"
										data-status="${testCase.referenceObject.exeStatus}">
										<div
											style="color: #FFF; left: 0px; top: 0px; width: 130px; height: 21px; padding: 1px; margin-left: 0; margin-top: 0; visibility: visible; opacity: 1; background-color: rgb(71, 163, 71); text-overflow: ellipsis;">
											<p align="center">REFERENCE</p>
										</div>
										<c:set var="theString"
											value='${testCase.referenceObject.browserName}' />
										<c:if test="${fn:contains(theString, 'Firefox')}">
											<img src="resources/images/FireFox.png" width="120px"
												height="120px" hspace="5px">
										</c:if>
										<c:if test="${fn:contains(theString, 'FF')}">
											<img src="resources/images/FireFox.png" width="120px"
												height="120px" hspace="5px">
										</c:if>
										<c:if test="${fn:contains(theString, 'Chrome')}">
											<img src="resources/images/Chrome.png" width="120px"
												height="120px" hspace="5px">
										</c:if>
										<c:if test="${fn:contains(theString, 'IE')}">
											<img src="resources/images/InternetExplorer.png"
												width="120px" height="120px" hspace="5px">
										</c:if>
										<c:if test="${fn:contains(theString, 'Safari')}">
											<img src="resources/images/Safari.png" width="120px"
												height="120px" hspace="5px">
										</c:if>
										<c:if test="${fn:contains(theString, 'Opera')}">
											<img src="resources/images/Opera.png" width="120px"
												height="120px" hspace="5px">
										</c:if>
										<div
											style="color: #FFF; left: 0px; bottom: 0px; width: 130px; height: 90px; padding: 5px; margin-left: 0; margin-top: 0; visibility: visible; opacity: 1; background-color: rgb(71, 163, 71); text-overflow: ellipsis;">
											${testCase.referenceObject.browserName} <br>
											${testCase.referenceObject.osName} <br>
											<div
												id='ExecutionStatusToDisplay_${testCase.referenceObject.executionId}'>${testCase.referenceObject.exeStatus}</div>
										</div>
									</div>
								</div>
							</div>
						</c:if>
						<c:forEach items="${testCase.targetList}" var="executionVOObject">
							<div class="outer-reference-div"
								style="border-color: #ddd; float: left;">
								<div class="summaryresult-outerdiv-new"
									style="width: 150px; height: 185px; padding: 10px;">
									<div class="summaryresult-innerdiv"
										style="height: 233px; width: 132px; border: 1.5px solid black;"
										id="${executionVOObject.executionId}">
										<div
											style="color: #FFF; left: 0px; top: 0px; width: 130px; height: 21px; padding: 1px; margin-left: 0; margin-top: 0; visibility: visible; opacity: 1; background-color: rgba(0, 0, 0, 0.65); text-overflow: ellipsis;">
											<p align="center">TARGET</p>
										</div>
										<div id='ScreenshotHoldr_${executionVOObject.executionId}'
											name="ScreenshotHolderDiv"
											data-status="${executionVOObject.exeStatus}"
											onmouseover="showDetailsDiv('${executionVOObject.executionId}');"
											onmouseout="removeDetailsDiv('${executionVOObject.executionId}');">
											<c:choose>
												<c:when
													test="${fn:length(executionVOObject.setStepNumDet) > 0 && executionVOObject.exeStatus ne 'KILLED'}">
													<a id='hrefClick_${executionVOObject.executionId}'
														href="${pageContext.request.contextPath}/getExecutionDetails?executionId=${executionVOObject.executionId}"
														style="cursor: pointer;">
												</c:when>
												<c:otherwise>
													<a id='hrefClick_${executionVOObject.executionId}'>
												</c:otherwise>
											</c:choose>
											<div id="viewDetails_${executionVOObject.executionId}"
												style="position: absolute; width: 130px; height: 120px; display: none; opacity: 5; background-color: rgba(0, 0, 0, 0.65); text-overflow: ellipsis; z-index: 1000;">
												<div
													style="padding-top: 50px; vertical-align: middle; horizontal-align: middle;">
													<p align="center">
														<font color="white"><b>View Details</b></font>
													</p>
												</div>
											</div>
											</a>
											<c:choose>
												<c:when test="${executionVOObject.screenshotStr eq 'N/A'}">
													<img id='Screen_${executionVOObject.executionId}'
														src='resources/images/Broken-icon.png' width="120px"
														height="120px" hspace="5px">
												</c:when>
												<c:when test="${executionVOObject.screenshotStr eq ''}">
													<c:set var="theString"
														value='${executionVOObject.browserName}' />
													<c:if test="${fn:contains(theString, 'Firefox')}">
														<img id='Screen_${executionVOObject.executionId}'
															src="resources/images/FireFox.png" width="120px"
															height="120px" hspace="5px">
													</c:if>
													<c:if test="${fn:contains(theString, 'FF')}">
														<img id='Screen_${executionVOObject.executionId}'
															src="resources/images/FireFox.png" width="120px"
															height="120px" hspace="5px">
													</c:if>
													<c:if test="${fn:contains(theString, 'Chrome')}">
														<img id='Screen_${executionVOObject.executionId}'
															src="resources/images/Chrome.png" width="120px"
															height="120px" hspace="5px">
													</c:if>
													<c:if test="${fn:contains(theString, 'IE')}">
														<img id='Screen_${executionVOObject.executionId}'
															src="resources/images/InternetExplorer.png" width="120px"
															height="120px" hspace="5px">
													</c:if>
													<c:if test="${fn:contains(theString, 'Safari')}">
														<img id='Screen_${executionVOObject.executionId}'
															src="resources/images/Safari.png" width="120px"
															height="120px" hspace="5px">
													</c:if>
													<c:if test="${fn:contains(theString, 'Opera')}">
														<img id='Screen_${executionVOObject.executionId}'
															src="resources/images/Opera.png" width="120px"
															height="120px" hspace="5px">
													</c:if>
												</c:when>
												<c:otherwise>
													<img id='Screen_${executionVOObject.executionId}'
														src='data:image/png;base64,${executionVOObject.screenshotStr}'
														width="130px" height="120px">
												</c:otherwise>
											</c:choose>
										</div>
										<div
											style="color: #FFF; left: 0px; bottom: 0px; width: 130px; height: 90px; padding: 5px; margin-left: 0; margin-top: 0; visibility: visible; opacity: 1; background-color: rgba(0, 0, 0, 0.65); text-overflow: ellipsis;">
											${executionVOObject.browserName} <br>
											${executionVOObject.osName} <br>
											<div>
												<div
													id='ExecutionStatusToDisplay_${executionVOObject.executionId}'>${executionVOObject.exeStatus}</div>
												<c:choose>
													<c:when test="${executionVOObject.exeStatus eq 'RUNNING'}">
														<div
															id='exeStatus_${executionVOObject.executionId}_spinnerdivImg'
															style="display: block;">
															<img src="resources/images/Spinner.gif" height="18px"
																width="18px">
															<div
																id="exeStatus_${executionVOObject.executionId}_spinnerdivSt"
																style="float: left;">${executionVOObject.setStepNumDet}</div>
															&nbsp;&nbsp;
														</div>
														<div
															id='exeStatus_${executionVOObject.executionId}_status'></div>
													</c:when>
													<c:otherwise>
														<div
															id='exeStatus_${executionVOObject.executionId}_spinnerdivImg'
															style="display: none;">
															<img src="resources/images/Spinner.gif" height="18px"
																width="18px">
															<div
																id="exeStatus_${executionVOObject.executionId}_spinnerdivSt"
																style="float: left;">${executionVOObject.setStepNumDet}</div>
															&nbsp;&nbsp;
														</div>
														<div
															id='exeStatus_${executionVOObject.executionId}_status'></div>
													</c:otherwise>
												</c:choose>
											</div>
										</div>
									</div>
								</div>
							</div>
						</c:forEach>
					</div>
				</div>
			</div>
		</c:forEach>
	</div>
	<form name="dashBoardForm" action="returnDashBoard" method="POST"
		id="dashBoardForm">
		<input type="hidden" name="batchName" id="batchNameId"
			value='${batchObject.batchName}'>
	</form>
	<div class="footer">
		<div class="footer-title">
			<p class="text-center">&copy; 2016 Capgemini Company Confidential</p>
		</div>
	</div>
</body>
</html>
