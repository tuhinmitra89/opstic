<!DOCTYPE html>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<meta name="description" content="" />
<meta name="keywords" content="Cross Browser Automation Tool" />
<link rel="shortcut icon"
	href="resources/images/capgemini_trademark.png">
<title>OPTIK Automation Tool</title>
<%@ page session="true"%>
<link href="resources/css/bootstrap/css/bootstrap.css" rel="stylesheet">
<link href="resources/css/style.css" rel="stylesheet" type="text/css" />
<script src="resources/js/jquery.js"></script>
<script src="resources/js/bootstrap/js/bootstrap.min.js"></script>
<link href="resources/css/bootstrap/css/bootstrap.min.css"
	rel="stylesheet">
<link href="resources/css/tutorial_css.css" rel="stylesheet">
<link href="resources/css/font-awesome/css/font-awesome.min.css"
	rel="stylesheet">
<link
	href="http://fonts.googleapis.com/css?family=Lato:300,400,700,300italic,400italic,700italic"
	rel="stylesheet" type="text/css">
</head>
<body>
	<div class="main-container execution-page">
		<div class="header">
			<div class="sub-header-top">
				<div class="container">
					<c:choose>
						<c:when test="${sessionScope.authenticated_user_role == null}">
							<button id="loginBtn" name="login">Login</button>
							<span>Next Generation Digital Testing Solution | </span>
							<div id="loginForm" class="login-form-container" style="">
								<form:form method="POST" modelAttribute="user"
									commandName="user" action="processLogin" class="login-form">

									<div class="form-group">
										<font color="red"> <form:errors path="error"
												element="div"></form:errors></font>
									</div>
									<div class="form-group">
										<form:input path="username" id="username" class="form-control"
											placeholder="Username" />
										<font color="red"> <form:errors path="username"
												element="div"></form:errors>
										</font>
									</div>
									<div class="form-group">
										<form:input path="password" type="password"
											class="form-control" id="password" placeholder="Password" />
										<font color="red"> <form:errors path="password"
												element="div"></form:errors>
										</font>
									</div>
									<div class="form-group">
										<a href="viewResetPassword" style="color: #ffffff;">Reset
											Password</a>
									</div>
									<div class="form-group">
										<a href="viewUnlockUser" style="color: #ffffff;">Unlock
											User</a>
									</div>
									<button id="signInBtn" type="submit">Sign in</button>
								</form:form>
							</div>
						</c:when>
						<c:otherwise>
							<span>Next Generation Digital Testing Solution | Hello
								${sessionScope.authenticated_user}</span>
							<b><span class="logoutSpan"><a
									href="viewResetPassword" style="color: #45BF4F;">Change
										Password</a>&nbsp;&nbsp;&nbsp;&nbsp;<a href="processLogOut"
									style="color: #45BF4F;">Logout</a></span></b>
						</c:otherwise>
					</c:choose>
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
						<c:choose>
							<c:when test="${sessionScope.authenticated_user_role == null}">
								<li><a class="help-menu" href="landing">Home</a></li>

							</c:when>
							<c:otherwise>
								<li><a class="help-menu" href="home">Home</a></li>
								<li><a href="excelUtilHome">Utilities</a></li>
							</c:otherwise>
						</c:choose>
						<c:if
							test="${sessionScope.authenticated_user_role == 'GLOBAL_ADMIN'}">
							<li><a class="help-menu" href="listOrganizations">Organization</a></li>
							<li><a class="help-menu" href="listSubOrganizations">Sub
									Organization</a></li>
							<li><a class="help-menu" href="listContract">Contract</a></li>
							<li><a class="help-menu" href="listUser">User</a></li>
							<li><a href="settings">Settings</a></li>
						</c:if>
						<c:if test="${sessionScope.authenticated_user_role == 'ADMIN'}">
							<li><a class="help-menu" href="listUser">User</a></li>
							<li><a class="help-menu" href="results">Dashboard</a></li>
							<li><a href="settings">Settings</a></li>
						</c:if>
						<c:if test="${sessionScope.authenticated_user_role == 'USER' }">
							<li><a class="help-menu" href="newRecording">Recording</a></li>
							<li><a class="help-menu" href="results">Execution</a>
								<ul class="navbar-submenu">
									<li><a class="help-menu" href="execution">Functional
											Execution</a></li>
									<li><a class="help-menu" href="executionUI">UI
											Execution</a></li>
									<li><a class="help-menu" href="executionFunctionalUI">Functional
											UI Execution</a></li>
									<li><a href="benchmarkExecution">Benchmark Execution</a></li>
								</ul></li>
							<li><a class="help-menu" href="results">Dashboard</a></li>
							<li><a href="settings">Settings</a></li>
						</c:if>
						<li class="active"><a class="help-menu" href="help">Help</a></li>
						<li><img src="resources/images/logo.png"></li>
					</ul>
					<div style="clear: both"></div>
				</div>
			</div>
		</div>
		<div style="padding-top: 20px;" class="intro-header">
			<div class="container">
				<div class="markdown-content">
					<h2 style="font-weight: normal; font-size: 30px;">Types of
						Execution in OPTIK</h2>

					<ul style="padding-top: 20px;">
						<li class="customTopLi"
							onclick="openAnswer('OPTIKexecution','OPTIKexecution1');"><p
								class="">
								<strong style="font-size: 15px;">1. Functional
									Execution</strong><i name="OPTIKexecution1"
									class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<ul name="OPTIKexecution" style="display: none;">
								<li name="OPTIKexecution">It provides cross-browser and
									multi-platform Functional testing of web application.
									Functional testing helps in testing the functional flow of
									recorded scenario of application under test in different
									Os/Browser combination. It basically test application's
									behavior on different browsers.</li>
							</ul></li>

						<li class="customTopLi"
							onclick="openAnswer('OPTIKfuiexecution','OPTIKfuiexecution1');"><p
								class="">
								<strong style="font-size: 15px;">2. Functional UI
									Execution</strong><i name="OPTIKfuiexecution1"
									class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<ul name="OPTIKfuiexecution" style="display: none;">
								<li name="OPTIKfuiexecution">It provides cross-browser and
									multi-platform Functional and User Interface testing of web
									application.FUI testing is combination of both functional and
									UI testing which includes functional testing and User interface
									testing of application under test. It will test application
									behavior and UI elements for size, position, height/width,
									layout and highlight differences in different colors with its
									related reasons.</li>
							</ul></li>

						<li class="customTopLi"
							onclick="openAnswer('OPTIKbenchmarkexecution','OPTIKbenchmarkexecution1');"><p
								class="">
								<strong style="font-size: 15px;">3. Benchmark Execution</strong><i
									name="OPTIKbenchmarkexecution1"
									class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<ul name="OPTIKbenchmarkexecution" style="display: none;">
								<li name="OPTIKbenchmarkexecution">Benchmark testing helps
									in comparing your previously run/stored result to your current
									result with same set of Os/Browser combination. It will help in
									identifying any changes in functional flow and User interface.</li>
							</ul></li>

						<li class="customTopLi"
							onclick="openAnswer('OPTIKuiexecution','OPTIKuiexecution1');"><p
								class="">
								<strong style="font-size: 15px;">4. UI Execution</strong><i
									name="OPTIKuiexecution1"
									class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<ul name="OPTIKuiexecution" style="display: none;">
								<li name="OPTIKuiexecution">It provides cross-browser and
									multi-platform User Interface testing of web application. UI
									testing helps in identifying UI inconsistencies across
									different Os/Browser combinations. It checks available UI
									elements for size, position, height/width, layout and highlight
									differences in different colors with its related reasons.</li>
							</ul></li>
					</ul>

					<p
						style="font-weight: normal; font-size: 15px; padding-top: 10px; text-decoration: underline;">
						If you want to check our OPTIK Recorder Help Page <a
							href="keyWords"> Click Here</a>
					</p>
				</div>
			</div>
			<div class="footer"
				style="position: fixed; bottom: 0; width: 100%; height: 60px;">
				<div class="footer-title">
					<p class="text-center">&copy; 2016 Capgemini Company
						Confidential</p>
				</div>
			</div>

			<script>
				$(document).ready(function() {
					$('#loginForm').hide();
					var data = eval('(' + '${user.userLoginFlag}' + ')');
					if (!data) {
						$('#loginForm').show();
					}
					$('#loginBtn').click(function() {
						if (!$('#loginForm').is(':visible')) {
							$('#loginForm').show();
						} else {
							$('#loginForm').hide();
						}
					});
				});
				function openAnswer(a, b) {
					var myElements = document.getElementsByName(a);
					var ele = document.getElementsByName(b)[0];
					for (var i = 0; i < myElements.length; i++) {
						if (myElements[i].style.display == 'block') {
							myElements[i].style.display = 'none';
							ele.className = 'customArrow fa fa-chevron-down fa-2x';
						} else {
							myElements[i].style.display = 'block';
							ele.className = 'customArrow fa fa-chevron-up fa-2x';
						}

					}

				}
			</script>
		</div>
</body>
</html>