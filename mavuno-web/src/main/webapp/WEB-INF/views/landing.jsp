<!DOCTYPE html>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>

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
	<div class="main-container landing-page">
		<div class="header">
			<div class="sub-header-top">
				<div class="container">
					<button id="loginBtn" name="login">Login</button>
					<div class="divider"/>
					<button id="registerBtn" name="registerBtn">Register</button>
					<span>Next Generation Digital Testing Solution |</span>
					<div id="loginForm" class="login-form-container" style="">
						<form:form method="POST" modelAttribute="user" commandName="user"
							action="processLogin" class="login-form" id="loginFormId">

							<div class="form-group">
								<font color="red"> <form:errors path="error"
										element="div"></form:errors></font>
							</div>

							<div class="form-group">
							    <input type="text" name="usernameDummy" id="usernameDummyId" class="form-control" placeholder="Username">
								<form:hidden path="username" id="username" class="form-control"
									placeholder="Username" required="true" />
								<font color="red"> <form:errors path="username"
										element="div"></form:errors>
								</font>
							</div>
							<div class="form-group">
							<input type="password" name="passwordDummy" id="passwordDummyId" class="form-control" placeholder="Password">
								<form:hidden path="password"  class="form-control"
									id="password" placeholder="Password" required="true" />
								<font color="red"> <form:errors path="password"
										element="div"></form:errors>
								</font>
							</div>
							<div class="form-group">
								<a href="viewForgotPassword" style="color: #ffffff;">Forgot
									Password</a>
							</div>
							<button id="signInBtn" onclick="loginFormSubmit();">Sign in</button>
						</form:form>
					</div>
					<div id="registerForm" class="register-form-container" style="">
						<form:form id="form1" method="POST" modelAttribute="user"
							commandName="user" action="registerPage" class="register-form">

							<div class="form-group">
								<font color="red"> <form:errors path="error"
										element="div"></form:errors></font>
							</div>
							<div class="form-group">
								<form:input path="firstname" id="firstname" class="form-control"
									placeholder="FirstName" />
								<font color="red"><span id="firstnameStatus"></span></font>
							</div>
							<div class="form-group">
								<form:input path="lastname" id="lastname" class="form-control"
									placeholder="LastName" />
								<font color="red"><span id="lastnameStatus"></span></font>
							</div>
							<div class="form-group">
								<form:input path="emailId" class="form-control" id="emailId"
									placeholder="EmailId" />
								<font color="red"><span id="emailStatus"></span></font>
							</div>
							<div class="form-group">
								<span id="msg" style="color: red;"></span> <input type="button"
									class="btn btn-lg btn-success btn-block" id="registerBtn1"
									onclick="validationAll();" name="registerBtn1"
									value="Send Details">
							</div>
						</form:form>

					</div>

				</div>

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
					<li class="active"><a href="#">Home</a></li>
					<li><a href="help">Help</a></li>
					<li><img src="resources/images/logo.png"></li>
				</ul>
				<div style="clear: both"></div>
			</div>
		</div>
	</div>


	<div id="myCarousel" class="carousel slide" data-ride="carousel">
		
		<div class="carousel-inner">
			<div class="item active">
				<img src="resources/images/banner_image.png" alt="First slide">
				<div class="container">
					<div class="carousel-title">
						<h1>Digital Testing - Redefined</h1>
					</div>
					<div class="carousel-description">
						<p>Is testing your websites taking too long? Are you
							struggling to provide sufficient testing coverage across large
							number of browser, platform combinations? Are you spending too
							much time on automation? Are you want to test your application on
							tablet and mobile also? Is manually user interface comparison of
							your application taking huge time? OPTIK is a powerful solution
							that enables your Engineering/QA teams resolve above mentioned
							challenges</p>
					</div>
					<div class="carousel-button-container">
						<p>
							<button onclick="requestDemo();">Request a Demo</button>
						</p>
					</div>
				</div>
			</div>
			<!-- <div class="item">
				<img src="resources/images/banner_image.png" alt="Second slide">
				<div class="container">
					<div class="carousel-title">
						<h1>Digital Testing - Redefined</h1>
					</div>
					<div class="carousel-description">
						<p>Is testing your websites taking too long? Are you
							struggling to provide sufficient testing coverage across large
							number of browser, platform combinations? Are you spending too
							much on automation? OPTIK is a powerful solution that enables
							your Engineering/QA teams resolve above mentioned challenges</p>
					</div>
					<div class="carousel-button-container">
						<p>
							<button>Request a Demo</button>
						</p>
					</div>
				</div>
			</div>
			<div class="item">
				<img src="resources/images/banner_image.png" alt="Third slide">
				<div class="container">
					<div class="carousel-title">
						<h1>Digital Testing - Redefined</h1>
					</div>
					<div class="carousel-description">
						<p>Is testing your websites taking too long? Are you
							struggling to provide sufficient testing coverage across large
							number of browser, platform combinations? Are you spending too
							much on automation? OPTIK is a powerful solution that enables
							your Engineering/QA teams resolve above mentioned challenges</p>
					</div>
					<div class="carousel-button-container">
						<p>
							<button>Request a Demo</button>
						</p>
					</div>
				</div>
			</div> -->
		</div>
		<a class="left carousel-control" href="#myCarousel" data-slide="prev"></a>
		<a class="right carousel-control" href="#myCarousel" data-slide="next"></a>
	</div>


	<div class="container-fluid container-explore marketing ">
		<h1>Explore OPTIK</h1>
		<div class="container">
			<div class="row">
				<div class="col-md-1"></div>
				<div class="col-md-5">
					<ul class="v-list">
						<li>
							<div class="row">
								<div class="col-md-2">
									<img class="img-explore" src="resources/images/support.png" />
								</div>
								<div class="col-md-10">Supports major OS and browsers</div>
							</div>
						</li>
						<li>
							<div class="row">
								<div class="col-md-2">
									<img class="img-explore" src="resources/images/scriptless.png" />
								</div>
								<div class="col-md-10">Script-less record and play without
									automation or programming skills</div>
							</div>
						</li>
						<li>
							<div class="row">
								<div class="col-md-2">
									<img class="img-explore" src="resources/images/automation.png" />
								</div>
								<div class="col-md-10">Automated functional testing
									without use of licensed automation tools</div>
							</div>
						</li>
						<li>
							<div class="row">
								<div class="col-md-2">
									<img class="img-explore"
										src="resources/images/screencapture.png" />
								</div>
								<div class="col-md-10">Configurable screen capture for
									every step in the process</div>
							</div>
						</li>
					</ul>
					<!-- <video preload="none" controls
						poster="resources/images/video-dummy.jpg">
						<source src="resources/videos/OPTIK.mp4" type="video/mp4">
						<source src="resources/videos/OPTIK.ogg" type="video/ogg">
						Your browser does not support the video tag.
					</video> -->
				</div>
				<div class="col-md-5">
					<ul class="v-list">
						<li>
							<div class="row">
								<div class="col-md-2">
									<img class="img-explore"
										src="resources/images/uicomparison.png" />
								</div>
								<div class="col-md-10">User interface comparison across
									browsers</div>
							</div>
						</li>
						<li>
							<div class="row">
								<div class="col-md-2">
									<img class="img-explore" src="resources/images/multipleUi.png" />
								</div>
								<div class="col-md-10">Supports multiple devices and
									platforms</div>
							</div>
						</li>
						<li>
							<div class="row">
								<div class="col-md-2">
									<img class="img-explore"
										src="resources/images/mobileTablet.png" />
								</div>
								<div class="col-md-10">Supports Android and iOS devices
									(Mobile & Tablet)</div>
							</div>
						</li>
						<li>
							<div class="row">
								<div class="col-md-2">
									<img class="img-explore" src="resources/images/vdi.jpg" />
								</div>
								<div class="col-md-10">Virtual Desktop Infrastructure
									(VDI) compatibility</div>
							</div>
						</li>
					</ul>
				</div>
			</div>
		</div>
	</div>

	<div class="container-fluid marketing"
		style="background-color: #f2f2f2">
		<h1 style="color: #519e53;">Introducing OPTIK</h1>
		<div class="container">
			<div class="row">
				<div class="col-lg-4">
					<img class="img-marketing" src="resources/images/icon1.png"
						alt="Generic placeholder image">
					<h2>Codeless Automation</h2>
					<p class="marketing-description">
						OPTIK's unique IDE allows manual testers to generate automation
						test scripts without having to write any code. </br> The IDE works on
						any browser & OS combination of choice.
					</p>

				</div>
				<div class="col-lg-4">
					<img class="img-marketing" src="resources/images/icon2.png"
						alt="Generic placeholder image">
					<h2>Cloud Ready</h2>
					<p class="marketing-description">OPTIK can easily be configured
						to run either against an external cloud based Selenium Grid or an
						internal captive Grid. This provides complete flexibility to
						choose any underlying infrastructure.</p>

				</div>
				<div class="col-lg-4">
					<img class="img-marketing" src="resources/images/icon3.png"
						alt="Generic placeholder image">
					<h2>Automate Everything</h2>
					<p class="marketing-description">OPTIK has the capability to
						automate all aspects of front end testing. Through codeless
						automation, it enables functional as well as layout
						testing.Powerful algorithms enable OPTIK to automatically detach
						any layout issues that crop up between various browser, OS
						combinations</p>

				</div>
			</div>
		</div>
	</div>
	<div class="container-fluid marketing">
		<h1>Why OPTIK?</h1>
		<div class="container">
			<div class="row">
				<div class="col-md-1"></div>
				<div class="col-md-5">
					<p class="lead">Below are some of the vexing questions in front
						of project teams.How do you perform rigorous front end testing
						across a multitude of platforms, devices and browsers with
						velocity that is able to keep pace with the agile delivery model?
						By rigorous testing, we mean functional testing as well as user
						interface testing.</p>
				</div>
				<div class="col-md-5">
					<p class="lead">OPTIK can help reduce your digital testing cost
						by upto 40% & reduce your test case execution time up to 80%. The
						secret sauce powering OPTIK are our algorithms that really push
						the frontiers of "what can be automated".</p>
				</div>
			</div>
		</div>
	</div>

	<div class="footer">
		<div class="footer-title">
			<p class="text-center">&copy; 2016 Capgemini Company Confidential
			</p>
		</div>
	</div>



	<script>
		$(document).ready(function() {
			$('#loginForm').hide();
			$('#registerForm').hide();
			var data = eval('(' + '${user.userLoginFlag}' + ')');
			if (!data) {
				$('#loginForm').show();
			}
			$('#loginBtn').click(function() {
				if (!$('#loginForm').is(':visible')) {
					$('#loginForm').show();
					$('#registerForm').hide();
				} else {
					$('#loginForm').hide();
					$('#registerForm').hide();
				}
			});
			$('#registerBtn').click(function() {
				if (!$('#registerForm').is(':visible')) {
					$('#registerForm').show();
					$('#loginForm').hide();
				} else {
					$('#registerForm').hide();
					$('#loginForm').hide();
				}
			});
		});

		function validateFirstname() {
			var firstname = document.getElementById("firstname");
			if (firstname.value != '') {
				document.getElementById("firstnameStatus").innerHTML = "";
				return true;
			} else
				(firstname.value == "")
			{
				document.getElementById("firstnameStatus").innerHTML = "Please provide firstname";
				return false;
			}

		}
		function validateLastname() {
			var lastname = document.getElementById("lastname");
			if (lastname.value != '') {
				document.getElementById("lastnameStatus").innerHTML = "";
				return true;
			} else
				(lastname.value == "")
			{
				document.getElementById("lastnameStatus").innerHTML = "Please provide lastname";
				return false;
			}

		}
		function validateEmail() {
			var regexEmail = /\w+([-+.']\w+)*@\w+([-.]\w+)*\.\w+([-.]\w+)*/;
			var email = document.getElementById("emailId");
			if (regexEmail.test(email.value)) {
				document.getElementById("emailStatus").innerHTML = "";
				return true;
			} else {
				document.getElementById("emailStatus").innerHTML = "Please provide a valid email";
				return false;

			}
		}
		function validationAll() {
			var resultEmail = validateEmail();
			var resultLastName = validateLastname();
			var resultFirstName = validateFirstname();
			if (resultEmail && resultLastName && resultFirstName) {
				registerUser();
			}
		}

		function loginFormSubmit(){
			var loginForm = document.getElementById("loginFormId");
			var userName = document.getElementById("usernameDummyId").value;
			var password = document.getElementById("passwordDummyId").value;
			document.getElementById("username").value = btoa(userName);
			document.getElementById("password").value = btoa(password);
			loginForm.submit();
		}

		function registerUser() {
			var email = "testingtcoe_usabilitytesting_cbt.fssbu@capgemini.com";
			var cc = "vinil.peter@capgemini.com";
			var name = document.getElementById("firstname").value + " "
					+ document.getElementById("lastname").value;
			var emailId = document.getElementById("emailId").value;
			var subject = "Request for registration of new user";
			var body = "I am very much interested in this application. So, please provide a temporary login credential for accessing the application.";
			var disclaimer = "* This message is intended only for OPTIK Team. If you are not the intended recipient you are notified that disclosing, copying, distributing or taking any action in reliance on the contents of this information is strictly prohibited.";
			var emailBody = escape("Hello OPTIK Team,"
					+ String.fromCharCode(13) + String.fromCharCode(13) + body
					+ String.fromCharCode(13) + String.fromCharCode(13)
					+ "Thanks," + String.fromCharCode(13) + name
					+ String.fromCharCode(13) + "Email Id : " + emailId
					+ String.fromCharCode(13) + String.fromCharCode(13)
					+ disclaimer);
			window.location = 'mailto:' + email + '&cc=' + cc + '?subject='
					+ subject + '&body=' + emailBody;
		}

		function requestDemo() {
			var email = "testingtcoe_usabilitytesting_cbt.fssbu@capgemini.com";
			var cc = "vinil.peter@capgemini.com";
			var emailId = document.getElementById("emailId").value;
			var subject = "Request for demo";
			var body = "I am very much interested in this application. So, please provide me a demo of the application.";
			var disclaimer = "* This message is intended only for OPTIK Team. If you are not the intended recipient you are notified that disclosing, copying, distributing or taking any action in reliance on the contents of this information is strictly prohibited.";
			var emailBody = escape("Hello OPTIK Team,"
					+ String.fromCharCode(13) + String.fromCharCode(13) + body
					+ String.fromCharCode(13) + String.fromCharCode(13)
					+ "Thanks," + String.fromCharCode(13) + "Name : "
					+ String.fromCharCode(13) + "Email Id : "
					+ String.fromCharCode(13) + String.fromCharCode(13)
					+ disclaimer);
			window.location = 'mailto:' + email + '&cc=' + cc + '?subject='
					+ subject + '&body=' + emailBody;
		}
	</script>
</body>
</html>