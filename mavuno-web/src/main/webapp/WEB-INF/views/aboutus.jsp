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
        <div class="container">
			<div class="col-xs-12 title" align="center">
				<h1>
					<b><font style="font-weight: normal;">OPTIK Team</font></b>
				</h1>
			</div>
			<div style="padding-top: 5px;" class="col-xs-offset-1 col-xs-10">
				<div class="col-sm-4 col-xs-10">
					<div class="action-panel" id="panel1"
						onmouseover="javascript:fun(this.id);"
						onmouseout="javascript:fun2(this.id);">
						<a class="help">
							<div class="panel-body">
								<h2 class="help" align="center" style="font-size: 200%;">TCOE
									Head</h2>
								<p class="help" align="center">
									<img class="img-explore" src="resources/images/sumit.jpg" />
								</p>
								<p class="help" align="center" style="font-size: 130%;">
									<b>Sumit Kumar</b>
								<p class="help" align="center" style="font-size: 90%;">
									<b>sumit.kumar@capgemini.com</b>
								</p>
							</div>
						</a>
					</div>
				</div>
				<div class="col-sm-4 col-xs-10">
					<div class="action-panel" id="panel2"
						onmouseover="javascript:fun(this.id);"
						onmouseout="javascript:fun2(this.id);">
						<a class="help">
							<div class="panel-body">
								<h2 class="help" align="center" style="font-size: 200%;">Product
									Owner</h2>
								<p class="help" align="center">
									<img class="img-explore" src="resources/images/vinil.jpg" />
								</p>
								<p class="help" align="center" style="font-size: 130%;">
									<b>Vinil Peter</b>
								<p class="help" align="center" style="font-size: 90%;">
									<b>vinil.peter@capgemini.com</b>
								</p>
							</div>
						</a>
					</div>
				</div>
				<div class="col-sm-4 col-xs-10">
					<div class="action-panel" id="panel3"
						onmouseover="javascript:fun(this.id);"
						onmouseout="javascript:fun2(this.id);">
						<a class="help">
							<div class="panel-body">
								<h2 class="help" align="center" style="font-size: 200%;">Tech
									Architect</h2>
								<p class="help" align="center">
									<img class="img-explore" src="resources/images/sam.jpg" />
								</p>
								<p class="help" align="center" style="font-size: 130%;">
									<b>Samsingh Abraham</b>
								<p class="help" align="center" style="font-size: 90%;">
									<b>samsingh.abraham@capgemini.com</b>
								</p>
							</div>
						</a>
					</div>
				</div>
			</div>

			<div style="padding-top: 5px;" class="col-xs-offset-1 col-xs-10">
				<div class="col-sm-4 col-xs-10">
					<div class="action-panel" id="panel4"
						onmouseover="javascript:fun(this.id);"
						onmouseout="javascript:fun2(this.id);">
						<a class="help">
							<div class="panel-body" align="center">
								<h2 class="help" align="center" style="font-size: 200%;">Developer</h2>
								<p class="help" align="center">
									<img class="img-explore" src="resources/images/soham.jpg" />
								</p>
								<p class="help" align="center" style="font-size: 130%;">
									<b>Soham Mukherjee</b>
								<p class="help" align="center" style="font-size: 90%;">
									<b>soham.mukherjee@capgemini.com</b>
								</p>
							</div>
						</a>
					</div>
				</div>
				<div class="col-sm-4 col-xs-10">
					<div class="action-panel" id="panel5"
						onmouseover="javascript:fun(this.id);"
						onmouseout="javascript:fun2(this.id);">
						<a class="help">
							<div class="panel-body">
								<h2 class="help" align="center" style="font-size: 200%;">Test
									Lead</h2>
								<p class="help" align="center">
									<img class="img-explore" src="resources/images/kiran.jpg" />
								</p>
								<p class="help" align="center" style="font-size: 130%;">
									<b>Kiran Brahma</b>
								<p class="help" align="center" style="font-size: 90%;">
									<b>kiran.brahma@capgemini.com</b>
								</p>
							</div>
						</a>
					</div>
				</div>
				<div class="col-sm-4 col-xs-10">
					<div class="action-panel" id="panel6"
						onmouseover="javascript:fun(this.id);"
						onmouseout="javascript:fun2(this.id);">
						<a class="help">
							<div class="panel-body">
								<h2 class="help" align="center" style="font-size: 200%;">Developer</h2>
								<p class="help" align="center">
									<img class="img-explore" src="resources/images/vikram.jpg" />
								</p>
								<p class="help" align="center" style="font-size: 130%;">
									<b>Vikram Mullick</b>
								<p class="help" align="center" style="font-size: 90%;">
									<b>vikram.mullick@capgemini.com</b>
								</p>
							</div>
						</a>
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

		function fun(id) {
			var prev = document.getElementById(id);
			prev.setAttribute("style", "background-color : #E5E5E5;");
		}

		function fun2(id) {
			var prev = document.getElementById(id);
			prev.setAttribute("style", "background-color : white;");

		}
	</script>


</body>
</html>