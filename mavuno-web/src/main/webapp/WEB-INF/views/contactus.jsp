<!DOCTYPE html>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<html lang="en">
<head>
<meta charset="utf-8">
<meta http-equiv="X-UA-Compatible" content="IE=edge">
<meta name="viewport" content="width=device-width, initial-scale=1">
<meta name="description" content="">
<meta name="author" content="">
<link rel="shortcut icon"
	href="resources/images/capgemini_trademark.png">
<title>OPTIK Automation Tool</title>
<!-- Bootstrap core CSS -->
<link href="resources/css/bootstrap/css/bootstrap.css" rel="stylesheet">
<!-- Custom styles for this template -->
<link href="resources/css/style.css" rel="stylesheet">
<script src="resources/js/jquery.js"></script>
<script src="resources/js/bootstrap/js/bootstrap.min.js"></script>
<script src="resources/js/main.js"></script>

</head>

<body>
	<div class="main-container">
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
							<li><a href="listOrganizations">Organization</a></li>
							<li><a href="listSubOrganizations">Sub Organization</a></li>
							<li><a href="listContract">Contract</a></li>
							<li><a href="listUser">User</a></li>
							<li><a href="settings">Settings</a></li>
						</c:if>
						<c:if test="${sessionScope.authenticated_user_role == 'ADMIN'}">
							<li><a href="listUser">User</a></li>
							<li><a href="#">Dashboard</a></li>
							<li><a href="settings">Settings</a></li>
						</c:if>
						<c:if test="${sessionScope.authenticated_user_role == 'USER' }">
							<li><a href="newRecording">Recording</a></li>
							<li><a href="execution">Execution</a>
								<ul class="navbar-submenu">
									<li><a href="execution">Functional Execution</a></li>
									<li><a href="executionUI">UI Execution</a></li>
									<li><a href="executionFunctionalUI">Functional UI
											Execution</a></li>
									<li><a href="benchmarkExecution">Benchmark Execution</a></li>
								</ul></li>
							<li><a style="color: #428bca !important;" href="results">Dashboard</a></li>
							<li><a href="settings">Settings</a></li>
						</c:if>
						<li class="active"><a class="help-menu" href="help">Help</a></li>
						<li><img src="resources/images/logo.png"></li>
					</ul>
					<div style="clear: both"></div>
				</div>
			</div>
		</div>

		<div class="intro-header">
			<div class="container" style="padding-top: 30px;">
				<div class="panel panel-default">
					<div class="panel-heading">
						<font color="#519e53" size="5px">Contact Us</font>
					</div>
					<div class="panel-body">
						<p>
							<font color="red" face="verdana" size="1px">* All Fields
								are Required</font>
						</p>
						<form:form class="form-horizontal">
							<div class="form-group">
								<label class="col-sm-3 control-label">Name : </label>
								<div class="col-sm-6">
									<input id="name" class="form-control" /> <font color="red"><span
										id="error_name"></span></font>
								</div>
							</div>

							<div class="form-group">
								<label class="col-sm-3 control-label">E-mail : </label>
								<div class="col-sm-6">
									<input id="email" class="form-control" /> <font color="red"><span
										id="error_email"></span></font>
								</div>
							</div>

							<div class="form-group">
								<label class="col-sm-3 control-label">Subject Line : </label>
								<div class="col-sm-6">
									<select id="subject" class="form-control">
										<option disabled="disabled" selected>--Select a
											subject--</option>
										<option>Account activation and usage</option>
										<option>Help in tests execution</option>
										<option>Request a demo</option>
										<option>Installation guidelines</option>
										<option>Customization request</option>
										<option>Technical issues</option>
										<option>Environmental issues</option>
										<option>Plans and tracking</option>
										<option>Billing</option>
										<option>Sales</option>
										<option>Feedback</option>
										<option>Other</option>
									</select> <font color="red"><span id="error_subject"></span></font>
								</div>
							</div>

							<div class="form-group">
								<label class="col-sm-3 control-label">Message : </label>
								<div class="col-sm-6">
									<textarea id="message" class="form-control"
										style="padding: 10px; height: 200px; display: block; font-family: Sans-serif; font-size: 1.2em;"></textarea>
									<font color="red"><span id="error_message"></span></font>
								</div>
							</div>
							<div class="form-group">
								<label class="col-sm-3 control-label"></label>
								<div class="col-sm-6">
									<table class="table">
										<tr>
											<td><a class="btn btn-lg btn-success btn-block"
												id="button">&nbsp;Send&nbsp;</a></td>
											<td><a href="help"
												class="btn btn-lg btn-success btn-block">Cancel</a></td>
										</tr>
									</table>
								</div>
							</div>

						</form:form>
					</div>
				</div>
			</div>
		</div>
		<div class="footer"
			style="position: relative; bottom: 0; width: 100%; height: 60px;">
			<div class="footer-title">
				<p class="text-center">&copy; 2016 Capgemini Company
					Confidential</p>
			</div>
		</div>
	</div>


	<script type='text/javascript' src='resources/js/jquery.js'></script>
	<script src="resources/js/jquery.multiple.select.js"></script>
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

		$(function() {
			$('#button')
					.click(
							function(event) {
								var email = "testingtcoe_usabilitytesting_cbt.fssbu@capgemini.com";
								var cc = "vinil.peter@capgemini.com";
								var name = document.getElementById("name").value;
								var email2 = document.getElementById("email").value;
								var subject = document
										.getElementById("subject").value;
								var body = document.getElementById("message").value;
								var disclaimer = "* This message is intended only for OPTIK Team. If you are not the intended recipient you are notified that disclosing, copying, distributing or taking any action in reliance on the contents of this information is strictly prohibited.";
								var emailBody = escape("Hello OPTIK Team,"
										+ String.fromCharCode(13)
										+ String.fromCharCode(13) + body
										+ String.fromCharCode(13)
										+ String.fromCharCode(13) + "Thanks,"
										+ String.fromCharCode(13) + name
										+ String.fromCharCode(13)
										+ "Email Id : " + email2
										+ String.fromCharCode(13)
										+ String.fromCharCode(13) + disclaimer);
								if (name.length == 0 || email2.length == 0
										|| body.length == 0) {
									alert("Please fill up all mandatory fields");
								} else if (subject == "--Select a subject--") {
									alert("Please select any one of the subjects");
								} else {
									window.location = 'mailto:' + email
											+ '&cc=' + cc + '?subject='
											+ subject + '&body=' + emailBody;
								}
							});
		});
	</script>


</body>
</html>