<!DOCTYPE html>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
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

<link href="resources/css/multiple-select.css" rel="stylesheet" />
<!-- Page styles -->
<link type='text/css' href='resources/css/demo.css' rel='stylesheet'
	media='screen' />
<!-- Contact Form CSS files -->
<link type='text/css' href='resources/css/basic.css' rel='stylesheet'
	media='screen' />
<link href="resources/css/bootstrap/css/bootstrap.css" rel="stylesheet">
<script src="resources/js/jquery.js"></script>
<script src="resources/js/html5shiv.js"></script>
<script src="resources/js/execution.js"></script>

<link href="resources/css/style.css" rel="stylesheet" type="text/css" />
<!-- <script src="resources/media/js/jquery.dataTables.js"></script> -->
<script src="resources/js/bootstrap/js/bootstrap.min.js"></script>
<script type="text/javascript" src="resources/js/functionalExecution.js"></script>

<script type="text/javascript">
	function changeImage(divToDisplayId) {
		var transitionDivEles = document
				.getElementsByClassName("transitionDiv");
		for (var counter = 0; counter < transitionDivEles.length; counter++) {
			var div = transitionDivEles[counter];
			var divId = div.getAttribute("id");
			if (divId != divToDisplayId) {
				div.style.display = "none";
			} else {
				div.style.display = "block";
			}
		}
	}

	function setDefaultTransitionImage() {
		document.getElementById("1").checked = true;
		document.getElementById("transitionDiv_0").style.display = "block";
	}
</script>

</head>
<body onload="setDefaultTransitionImage();">
	<div class="main-container execution-page">
		<div class="header">
			<div class="sub-header-top">
				<div class="container">
					<span>Next Generation Digital Testing Solution | Hello
						${sessionScope.authenticated_user}</span> <b><span class="logoutSpan"><a
							href="viewResetPassword" style="color: #45BF4F;">Change
								Password</a>&nbsp;&nbsp;&nbsp;&nbsp;<a href="processLogOut"
							style="color: #45BF4F;">Logout</a></span></b>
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
						<li><a href="help">Help</a></li>
						<li><img src="resources/images/logo.png"></li>
					</ul>
					<div style="clear: both"></div>
				</div>
			</div>
		</div>
		<div id="middle-wrapper" class="container content">
			<div class="panel panel-default">
				<div class="panel-heading"
					style="background-color: #5cb85c !important;">
					<font color="#2a6496" face="verdana" size="5px">BENCHMARK
						EXECUTION UI COMPARISON</font>
				</div>

				<div class="panel-body">
					<div style="width: 100%; padding-left: 1%; padding-top: 1%;"
						class="comparisonDiv">
						<div style="width: 99%;">
							<table border="1" style="width: 100%;">
								<tbody>
									<tr>
										<td
											style="padding: 2px; padding-left: 7px; background-color: #E6E6FA">
											<font style="size: 2px;"><b>Step Details</b></font>
										</td>
										<td style="padding: 2px; padding-left: 7px;"><font
											style="size: 2px;"><b>${benchMarkStepUIComaprisonBean.benchMarkExecutionDetailBean.stepDescription}</b></font></td>
									</tr>
									<tr>
										<td
											style="padding: 2px; padding-left: 7px; background-color: #E6E6FA">
											<font style="size: 2px;"><b>Status</b></font>
										</td>
										<td style="padding: 2px; padding-left: 7px;"><font
											style="size: 2px;"><b>${benchMarkStepUIComaprisonBean.benchMarkExecutionDetailBean.stepStatus}</b></font></td>
									</tr>
									<tr>
										<td
											style="padding: 2px; padding-left: 7px; background-color: #E6E6FA">
											<font style="size: 2px;"><b>Step Message</b></font>
										</td>
										<td style="padding: 2px; padding-left: 7px;"><font
											style="size: 2px;"><b>${benchMarkStepUIComaprisonBean.benchMarkExecutionDetailBean.stepMessage}</b></font></td>
									</tr>
									<tr>
										<td
											style="padding: 2px; padding-left: 7px; background-color: #E6E6FA">
											<font style="size: 2px;"><b>Transition Difference
													Perc.</b></font>
										</td>
										<td style="padding: 2px; padding-left: 7px;"><font
											style="size: 2px;"><b>${benchMarkStepUIComaprisonBean.benchMarkExecutionDetailBean.transitionDifferencePercentage}</b></font></td>
									</tr>
									<tr>
										<td
											style="padding: 2px; padding-left: 7px; background-color: #E6E6FA">
											<font style="size: 2px;"><b>X-RAY Difference Perc.</b></font>
										</td>
										<td style="padding: 2px; padding-left: 7px;"><font
											style="size: 2px;"><b>${benchMarkStepUIComaprisonBean.benchMarkExecutionDetailBean.xrayDifferencePercentage}</b></font></td>
									</tr>
									<tr>
										<td
											style="padding: 2px; padding-left: 7px; background-color: #E6E6FA">
											<font style="size: 2px;"><b>DOM Difference</b></font>
										</td>
										<td style="padding: 2px; padding-left: 7px;"><font
											style="size: 2px;"><b>${benchMarkStepUIComaprisonBean.benchMarkExecutionDetailBean.domDifferences}</b></font></td>
									</tr>
								</tbody>
							</table>
						</div>
					</div>
				</div>
			</div>

			<div class="panel panel-default">
				<div class="panel-heading"
					style="background-color: #5cb85c !important;">
					<table style="width: 100%;">
						<tr>
							<td><font color="#2a6496" face="verdana" size="5px">IMAGES</font></td>
						</tr>
					</table>
				</div>

				<div class="panel-body">
					<div class="form-group">
						<table style="width: 100%;" border="1">
							<thead>
								<tr>
									<th style="background-color: #E6E6FA"><p align="center">
											<font style="size: 2px;"><b>REFERENCE IMAGE</b></font>
										</p></th>
									<th style="background-color: #E6E6FA"><p align="center">
											<font style="size: 2px;"><b>TARGET IMAGE</b></font>
										</p></th>
								</tr>
							</thead>
							<tr>
								<td style="padding: 2px;"><font style="size: 2px;"><b><img
											src='data:image/png;base64,${benchMarkStepUIComaprisonBean.parentImage}'
											height="500px" width="455px"></b></font></td>
								<td style="padding: 2px;"><font style="size: 2px;"><b><img
											src='data:image/png;base64,${benchMarkStepUIComaprisonBean.currentImage}'
											height="500px" width="455px"></b></font></td>
							</tr>
						</table>
					</div>
				</div>
			</div>

			<c:if test="${benchMarkStepUIComaprisonBean.domImages != null}">
				<div class="panel panel-default">
					<div class="panel-heading"
						style="background-color: #5cb85c !important;">
						<table style="width: 100%;">
							<tr>
								<td><font color="#2a6496" face="verdana" size="5px">DOM
										COMPARISON RESULT</font></td>
							</tr>
						</table>
					</div>
					<div class="panel-body">
						<div class="form-group">
							<table style="width: 100%;" border="1">
								<tr>
									<td style="padding: 2px;"><font style="size: 2px;"><b><img
												src='data:image/png;base64,${benchMarkStepUIComaprisonBean.domImages}'
												height="750" width="915px"></b></font></td>
								</tr>
								<tr align="center">
									<td style="padding-left: 5pxl;"><div id="possibleReasons"
											class="f5">
											<p class="b2">Layout issues are identified on various
												parameters by OPTIK. They have occurred due to:</p>
											<table border="1">
												<tr>
													<th width="15	0px">Color</th>
													<th width="600px">Reason</th>
												</tr>
												<tr>
													<!--   <td><input style="display:inline-block;" type="radio" id="0" name="radio" onclick="initialImage();"></input></td> -->
													<td>All</td>
													<td align="middle">Consolidated dom differences.</td>
												</tr>
												<tr>
													<!-- <td><input style="display:inline-block;" type="radio" id="1" name="radio" onclick="toggleDomImages('_PAR_EDG_MAT');"></input></td> -->
													<td><hr align="middle" width="100px" size="0"
															style="display: block; border: 0; border-top: 5px solid red;"></td>
													<td align="middle">Edges of parent element are not
														matching in target browser compared to reference browser</td>
												</tr>
												<tr>
													<!-- <td><input style="display:inline-block;" type="radio" id="1" name="radio" onclick="toggleDomImages('_PAR_EDG_MIS');"></input></td> -->
													<td><hr align="middle" width="100px" size="0"
															style="display: block; border: 0; border-top: 5px solid blue;"></td>
													<td align="middle">Relative edges of parent element
														are missing in target browser compared to reference
														browser</td>
												</tr>
												<tr>
													<!-- <td><input style="display:inline-block;" type="radio" id="1" name="radio" onclick="toggleDomImages('_PAR_EDG_ADD');"></input></td> -->
													<td><hr align="middle" width="100px" size="0"
															style="display: block; border: 0; border-top: 5px solid green;"></td>
													<td align="middle">Relative edges of parent element
														are added in target browser compared to reference browser</td>
												</tr>
												<tr>
													<!-- <td><input style="display:inline-block;" type="radio" id="1" name="radio" onclick="toggleDomImages('_SIB_MISS');"></input></td> -->
													<td><hr align="middle" width="100px" size="0"
															style="display: block; border: 0; border-top: 5px solid yellow;"></td>
													<td align="middle">Relative layout of sibling element
														are not matching in target browser compared to reference
														browser</td>
												</tr>
												<tr>
													<!-- <td><input style="display:inline-block;" type="radio" id="1" name="radio" onclick="toggleDomImages('_TEXT_MIS');"></input></td> -->
													<td><hr align="middle" width="100px" size="0"
															style="display: block; border: 0; border-top: 5px solid orange;"></td>
													<td align="middle">Text mismatch in target browser
														compared to reference browser</td>
												</tr>
												<tr>
													<!--  <td><input style="display:inline-block;" type="radio" id="1" name="radio" onclick="toggleDomImages('_TEXT_SIZ');"></input></td> -->
													<td><hr align="middle" width="100px" size="0"
															style="display: block; border: 0; border-top: 5px solid pink;"></td>
													<td align="middle">Text size mismatch in target
														browser compared to reference browser</td>
												</tr>
												<tr>
													<!-- <td><input style="display:inline-block;" type="radio" id="1" name="radio" onclick="toggleDomImages('_DIM_MIS');"></input></td> -->
													<td><hr align="middle" width="100px" size="0"
															style="display: block; border: 0; border-top: 5px solid cyan;"></td>
													<td align="middle">Height or width mismatch in target
														browser compared to reference browser</td>
												</tr>
											</table>
										</div></td>
								</tr>
							</table>
						</div>
					</div>
				</div>
			</c:if>
			<c:if
				test="${benchMarkStepUIComaprisonBean.xrayComparisonImage != null}">
				<div class="panel panel-default">
					<div class="panel-heading"
						style="background-color: #5cb85c !important;">
						<table style="width: 100%;">
							<tr>
								<td><font color="#2a6496" face="verdana" size="5px">XRAY
										IMAGES</font></td>
							</tr>
						</table>
					</div>

					<div class="panel-body">
						<div class="form-group">
							<table style="width: 100%;" border="1">
								<tr>
									<td style="padding: 2px;"><p align="center">
											<font style="size: 2px;"><b><img
													src='data:image/png;base64,${benchMarkStepUIComaprisonBean.xrayComparisonImage}'
													height="600px" width="550px"></b></font>
										</p></td>
								</tr>
							</table>
						</div>
					</div>
				</div>
			</c:if>

			<c:if
				test="${benchMarkStepUIComaprisonBean.xrayComparisonImage != null}">
				<div class="panel panel-default">
					<div class="panel-heading"
						style="background-color: #5cb85c !important;">
						<table style="width: 100%;">
							<tr>
								<td><font color="#2a6496" face="verdana" size="5px">TRANSITION
										IMAGES</font></td>
							</tr>
						</table>
					</div>

					<div class="panel-body">
						<div class="form-group">
							<table>
								<tr align="center">
									<td style="padding: 2px;" align="center">
										<div style="display: none;" id="transitionDiv_0"
											class="transitionDiv">
											<img
												src="data:image/png;base64,${benchMarkStepUIComaprisonBean.transitionCompImages[0]}"
												id="transitionImageId" name="transitionImage" height="750px"
												width="915px" />
										</div>
										<div style="display: none;" id="transitionDiv_1"
											class="transitionDiv">
											<img
												src="data:image/png;base64,${benchMarkStepUIComaprisonBean.transitionCompImages[1]}"
												id="transitionImageId" name="transitionImage" height="750px"
												width="915px" />
										</div>
										<div style="display: none;" id="transitionDiv_2"
											class="transitionDiv">
											<img
												src="data:image/png;base64,${benchMarkStepUIComaprisonBean.transitionCompImages[2]}"
												id="transitionImageId" name="transitionImage" height="750px"
												width="915px" />
										</div>
										<div style="display: none;" id="transitionDiv_3"
											class="transitionDiv">
											<img
												src="data:image/png;base64,${benchMarkStepUIComaprisonBean.transitionCompImages[3]}"
												id="transitionImageId" name="transitionImage" height="750px"
												width="915px" />
										</div>
										<div style="display: none;" id="transitionDiv_4"
											class="transitionDiv">
											<img
												src="data:image/png;base64,${benchMarkStepUIComaprisonBean.transitionCompImages[4]}"
												id="transitionImageId" name="transitionImage" height="750px"
												width="915px" />
										</div>
									</td>
								</tr>
								<tr align="center">
									<td><input style="display: inline-block;" type="radio"
										id="1" name="radio" onclick="changeImage('transitionDiv_0');"></input>
										<input style="display: inline-block;" type="radio" id="2"
										name="radio" onclick="changeImage('transitionDiv_1');"></input>
										<input style="display: inline-block;" type="radio" id="3"
										name="radio" onclick="changeImage('transitionDiv_2');"></input>
										<input style="display: inline-block;" type="radio" id="4"
										name="radio" onclick="changeImage('transitionDiv_3');"></input>
										<input style="display: inline-block;" type="radio" id="5"
										name="radio" onclick="changeImage('transitionDiv_4');"></input></td>
								</tr>
							</table>
						</div>
					</div>
				</div>
			</c:if>
		</div>
	</div>
	<div class="footer">
		<div class="footer-title">
			<p class="text-center">&copy; 2016 Capgemini Company Confidential</p>
		</div>
	</div>
</body>
</html>