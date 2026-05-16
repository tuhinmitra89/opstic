<!DOCTYPE html>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<html>
<head>
<meta charset="UTF-8">
<meta http-equiv="X-UA-Compatible" content="IE=edge">
<meta name="viewport" content="width=device-width, initial-scale=1">
<meta name="description" content="">
<meta name="author" content="">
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
<!-- Page styles -->
<!-- <link type='text/css' href='resources/css/demo.css' rel='stylesheet' media='screen' />
	Contact Form CSS files
	<link type='text/css' href='resources/css/basic.css' rel='stylesheet' media='screen' /> -->
<script src="resources/js/jquery.js"></script>
<script src="resources/js/html5shiv.js"></script>

<script src="resources/js/i18n/grid.locale-en.js" type="text/javascript"></script>
<script src="resources/js/jquery.jqGrid.min.js" type="text/javascript"></script>
<link href="resources/css/bootstrap/css/bootstrap.css" rel="stylesheet">
<!-- Custom styles for this template -->
<link href="resources/css/style.css" rel="stylesheet">

<script src="resources/js/bootstrap/js/bootstrap.min.js"></script>
<script src="resources/js/main.js"></script>

<script type="text/javascript">
	function hideUploadDiv(id) {
		id = id + "Container";
		var uploadDiv = document.getElementById(id);
		if (uploadDiv.style.display == "none") {
			uploadDiv.style.display = "block";
		} else {
			uploadDiv.style.display = "none";
		}
	}
</script>
<style>
.ui-jqgrid .ui-jqgrid-htable th div, .ui-jqgrid-sortable {
	height: auto;
	overflow: hidden;
	white-space: normal !important;
}
</style>
</head>
<body>
	<div class="main-container" id="result-page">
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
						<li><a href="results">Dashboard</a></li>
						<li><a href="settings">Settings</a></li>
						<li><a href="help">Help</a></li>
						<c:if test="${sessionScope.authenticated_user_role == 'USER' }">
						<li class="active"><a href="myProfile"><img src="resources/images/MyAccount.png" height="25px" width="25px" alt="My Profile" name="My Profile"></a></li>
						</c:if>
						<li><img src="resources/images/logo.png"></li>
					</ul>
					<div style="clear: both"></div>
				</div>
			</div>
		</div>

		<div class="container content">
			<div class="infoGraphicContainer">
				<p align="left">
					<font size="4" color="black"><b>BATCH RESULT(S)</b></font>
				</p>
				<hr size="30px"
					style="border-color: black; background-color: black;">
				<div style="width: 100%; height: 450px; overflow-y: scroll;">
					<c:forEach items="${batchResultVOList}" var="batchResultVO">
						<div class="panel panel-default" style="width: 95%;">
							<div class="panel-heading">
								<table style="width: 100%;">
									<tr>
										<td>
											<div style="align: left; position: relative; float: left;">
												<font color="#2a6496" face="verdana" size="2">${batchResultVO.batchName}</font>
											</div>
											<div style="align: right; position: relative; float: right;">
												<img style="cursor: pointer;"
													onclick="javascript:hideUploadDiv(this.id);"
													src="resources/images/details.png" width="25px"
													height="25px" id="${batchResultVO.batchName}"
													alt="Hide Section">
											</div>
											<div
												style="align: right; position: relative; float: right; padding-right: 15px;">
												<a
													href="downloadResults?batchName=${batchResultVO.batchName}"><img
													style="cursor: pointer;"
													src="resources/images/DownloadBatch.png" width="25px"
													height="25px" id="${batchResultVO.batchName}"
													alt="Download"></a>
											</div>
										</td>
									</tr>
								</table>
							</div>
							<div id="${batchResultVO.batchName}Container"
								style="display: none;">
								<div class="panel-body">
									<div class="form-group">
										<font color="#2a6496" face="verdana" size="2"><B>BATCH
												DETAIL</B></font>
										<hr size="15px"
											style="border-color: black; background-color: black;">
										<table>
											<tr>
												<td style="width: 40%"><font color="#2a6496"
													face="verdana" size="2"><b>Batch Name:</b></font></td>
												<td style="width: 60%"><font color="#2a6496"
													face="verdana" size="2">${batchResultVO.batchName}</font></td>
											</tr>
											<tr>
												<td style="width: 40%"><font color="#2a6496"
													face="verdana" size="2"><b>User Name:</b></font></td>
												<td style="width: 60%"><font color="#2a6496"
													face="verdana" size="2">${batchResultVO.userName}</font></td>
											</tr>
											<tr>
												<td style="width: 40%"><font color="#2a6496"
													face="verdana" size="2"><b>Execution Time:</b></font></td>
												<td style="width: 60%"><font color="#2a6496"
													face="verdana" size="2">${batchResultVO.executeionDate}</font></td>
											</tr>
											<tr>
												<td style="width: 40%"><font color="#2a6496"
													face="verdana" size="2"><b>Batch Status:</b></font></td>
												<td style="width: 60%"><font color="#2a6496"
													face="verdana" size="2">${batchResultVO.status}</font></td>
											</tr>
										</table>
										<br> <font color="#2a6496" face="verdana" size="2"><B>TEST
												CASES EXECUTED&nbsp;
												(${fn:length(batchResultVO.testCaseList)})</B></font>
										<hr size="15px"
											style="border-color: black; background-color: black;">
										<table width="100%">
											<tr align="center">
												<td align="left"
													style="align: center; width: 50%; border-bottom: 1px solid #cdd0d4;"><font
													color="#2a6496" face="verdana" size="2"><b>Test
															Case Name</b></font></td>
												<td align="left"
													style="align: center; width: 30%; border-bottom: 1px solid #cdd0d4;"><font
													color="#2a6496" face="verdana" size="2"><b>Excel
															Sheet Name</b></font></td>
												<td align="left"
													style="align: center; width: 20%; border-bottom: 1px solid #cdd0d4;"><font
													color="#2a6496" face="verdana" size="2"><b>Status</b></font></td>
											</tr>
										</table>
										&nbsp;
										<div style="width: 100%; height: 50px; overflow-y: scroll;">
											<table width="100%">
												<c:forEach items="${batchResultVO.testCaseList}"
													var="testCase">
													<tr align="center">
														<td align="left" style="align: center; width: 50%;"><font
															color="#2a6496" face="verdana" size="2">${testCase.testCaseName}</font></td>
														<td align="left" style="align: center; width: 30%;"><font
															color="#2a6496" face="verdana" size="2">${testCase.excel}</font></td>
														<td align="left" style="align: center; width: 20%;"><font
															color="#2a6496" face="verdana" size="2">${testCase.status}</font></td>
													</tr>
												</c:forEach>
											</table>
										</div>

										<br> <font color="#2a6496" face="verdana" size="2"><B>OS-BROWSER
												COMBINATION &nbsp;
												(${fn:length(batchResultVO.executionList)})</B></font>
										<hr size="15px"
											style="border-color: black; background-color: black;">
										<table width="100%">
											<tr align="center">

												<td align="left"
													style="align: center; width: 50%; border-bottom: 1px solid #cdd0d4;"><font
													color="#2a6496" face="verdana" size="2"><b>Browser
															Name</b></font></td>
												<td align="left"
													style="align: center; width: 30%; border-bottom: 1px solid #cdd0d4;"><font
													color="#2a6496" face="verdana" size="2"><b>Test
															Case</b></font></td>
												<td align="left"
													style="align: center; width: 20%; border-bottom: 1px solid #cdd0d4;"><font
													color="#2a6496" face="verdana" size="2"><b>Operating
															System</b></font></td>

											</tr>
										</table>
										&nbsp;
										<div style="width: 100%; height: 50px; overflow-y: scroll;">
											<table width="100%">
												<c:forEach items="${batchResultVO.executionList}"
													var="executionObj">
													<tr align="center">
														<td align="left" style="align: center; width: 50%;"><font
															color="#2a6496" face="verdana" size="2">${executionObj.browserName}</font></td>
														<td align="left" style="align: center; width: 30%;"><font
															color="#2a6496" face="verdana" size="2">${executionObj.testCaseName}</font></td>
														<td align="left" style="align: center; width: 20%;"><font
															color="#2a6496" face="verdana" size="2">${executionObj.osName}</font></td>
													</tr>
												</c:forEach>
											</table>
										</div>
									</div>
								</div>
							</div>
						</div>
					</c:forEach>
				</div>
			</div>
		</div>
		</div>
		<div class="footer">
			<div class="footer-title">
				<p class="text-center">&copy; 2016 Capgemini Company
					Confidential</p>
			</div>
		</div>
</body>
</html>