<!DOCTYPE html>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<html>
<head>
<meta charset="UTF-8">
<title>Welcome To Cross Browser Automation Tool</title>
<meta name="description" content="" />
<meta name="keywords" content="Cross Browser Automation Tool" />
<link href="resources/css/style.css" rel="stylesheet" type="text/css" />
<script src="resources/js/html5shiv.js"></script>
</head>
<body>
	<div id="wrapper">
		<header class="loginHeader">
			<div id="headerWrapper">
				<div id="logo">
					<a href="#"><img src="resources/images/logo.png"
						alt="Capgemini" title="Capgemini" /></a>
				</div>
				<h3>Next Generation Digital Testing Solution</h3>
			</div>
			<div class="clearBoth"></div>

		</header>
		<div class="clearBoth"></div>
		<div id="login-wrapper">
			<div class="login-content">
				<img src="resources/images/nav-topcurve-login.png" alt="Top Curve"
					title="Top Curve" class="topcurve-login" />
				<div class="clearBoth"></div>
				<div class="loginBox">
					<form:form method="POST" modelAttribute="user" commandName="user"
						action="processLogin" class="form-signin">
						<div class="username-panel">
							<label for="username"></label>
							<form:input path="username" id="username"
								cssClass="input-block-level" />
							<font color="red">
								<form:errors path="username"></form:errors>
							</font>
						</div>
						<div class="password-panel">
							<label for="password"></label>
							<form:input path="password" id="password" type="password" 
								cssClass="input-block-level" />
							<font color="red">
								<form:errors path="password"></form:errors>
							</font>
						</div>
						<button class="btn btn-large btn-primary" type="submit"
							value="login">Login</button>
						<a href="viewResetPassword" class="forgot-link">Forgot Password?</a>
						<a href="" class="forgot-link">Back</a>
					</form:form>
				</div>
			</div>
			<div class="clearBoth"></div>
		</div>
		<div class="clearBoth"></div>
		<footer>
			<div class="footerInner">
				<div class="footerLinks">
					<ul>
						<li><a href="#">Help</a></li>
						<li><a href="#">Support</a></li>
					</ul>
				</div>
				<div class="copyright-text">&copy; Capgemini India Pvt Ltd</div>
			</div>
		</footer>
	</div>
</body>
</html>