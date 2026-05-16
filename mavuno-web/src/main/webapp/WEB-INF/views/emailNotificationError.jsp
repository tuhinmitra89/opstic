<!DOCTYPE html>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>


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
<style>
p.p1 {
    padding: 2cm;
}

h4.h2 {
    padding: 0.5cm 2cm;
}
h5.h3 {
    padding: 0.5cm 2cm;
}

</style>
</head>

<body>
<div class="main-container landing-page">
		<div class="header">
			<div class="sub-header-top">
				<div class="container">
				<c:choose>
					<c:when test="${sessionScope.authenticated_user_role == null}">
				<button id="loginBtn" name="login">Login</button>
					<div class="divider"/>
					<button id="registerBtn" name="registerBtn">Register</button>
					<span>Next Generation Digital Testing Solution |</span>
					<div id="loginForm" class="login-form-container" style="">
						<form:form method="POST" modelAttribute="user" commandName="user"
							action="processLogin" class="login-form">

							<div class="form-group">
								<font color="red"> <form:errors path="error"
										element="div"></form:errors></font>
							</div>

							<div class="form-group">
								<form:input path="username" id="username" class="form-control"
									placeholder="Username" required="true" />
								<font color="red"> <form:errors path="username"
										element="div"></form:errors>
								</font>
							</div>
							<div class="form-group">
								<form:input path="password" type="password" class="form-control"
									id="password" placeholder="Password" required="true" />
								<font color="red"> <form:errors path="password"
										element="div"></form:errors>
								</font>
							</div>

<!-- 							<div class="form-group"> -->
<!-- 								<a href="viewResetPassword" style="color: #ffffff;">Reset -->
<!-- 									Password</a> -->
<!-- 							</div> -->
<!-- 							<div class="form-group"> -->
<!-- 								<a href="viewUnlockUser" style="color: #ffffff;">Unlock User</a> -->
<!-- 							</div> -->
                                <div class="form-group">							
									  <a href="viewForgotPassword" style="color:#ffffff;">Forgot Password</a>
								  </div>
							<button id="signInBtn" type="submit">Sign in</button>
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
									placeholder="FirstName"/>
									<font color="red"><span id="firstnameStatus"></span></font>
							</div>
							<div class="form-group">
								<form:input path="lastname" id="lastname" class="form-control"
									placeholder="LastName" />
									<font color="red"><span id="lastnameStatus"></span></font>
							</div>
							<div class="form-group">
								<form:input path="emailId" class="form-control"
									id="emailId" placeholder="EmailId"/>
									<font color="red"><span id="emailStatus"></span></font>
							</div>
							<div class="form-group">
								<form:textarea path="comments"
										type="comments" placeholder="COMMENTS...." cols="30" rows="2"
										name="comments" id="comments" class="form-control" />	
							<span id="msg" style="color:red;"></span>
							<input type="button" class="btn btn-lg btn-success btn-block" id="registerBtn1" onclick="validationAll();resetForm();"name="registerBtn1" value="Send Details"> 
							</div>
						</form:form>

					</div>
					</c:when>
					<c:otherwise>
					<span>Next Generation Digital Testing Solution  | Hello ${sessionScope.authenticated_user}</span>
					<b><span class="logoutSpan"><a style="color: #45BF4F;" href="processLogOut">Logout</a></span></b>
					</c:otherwise>
				</c:choose>		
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
		
		<div class="sub-header-navbar">
			<div class="container">
				<ul class="navbar-menu">
				<c:choose>
				<c:when test="${sessionScope.authenticated_user_role == null}">
				<li><a href="home">Home</a></li>
					<li><a href="help">Help</a></li>
					<li><img src="resources/images/logo.png"></li>
				</ul>
				<div style="clear: both"></div>
			</div>
			</c:when>
			<c:otherwise>
			         <li><a href="home">Home</a></li>
					<li><a href="help">Help</a></li>
					<li><img src="resources/images/logo.png"></li>
				</ul>
				<div style="clear: both"></div>
			</div>
			</c:otherwise>
				</c:choose>		
		</div>
	</div>
	</div>
	<font face="calibri" >
		<h4 class="h2"><font color ="red">Email functionality is disabled!</h4>
		<h5 class="h3"><font color ="black">Any email related functionality won't work because email notification is disabled.</h5>
		<p class="p1"><i><font color ="grey" size="3"><b>* Dear OPTIK User,</b> 
		Email functionality won't work until it is enabled by the Administrator of OPTIK.
		In case of any queries related to email functionality like register user,forgot/reset password for user, please contact Administrator of OPTIK directly.</font></i></p>
		</font>
		<div class="footer settingsfooter-email">
			<div class="footer-title">
				<p class="text-center">&copy; 2016 Capgemini Company
					Confidential</p>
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
		function checkAjaxCall(){
			 var firstname  =  document.getElementById("firstname").value;
			 var lastname  =  document.getElementById("lastname").value;
			 var emailId  =  document.getElementById("emailId").value;
			 var comments  =  document.getElementById("comments").value;
			 var requestParam = firstname+'~~~'+lastname+'~~~'+emailId+'~~~'+comments;
			 var ctx = "${pageContext.request.contextPath}";
				$
						.ajax({
				  type: 'GET',
				   dataType : "text",
				   contentType: "application/json; charset=utf-8",				   
				   url:ctx+"/registerPage/"+requestParam,
				 success:function(data){
                     $("#msg").html(data);
		  }});
		}
		function validateFirstname(){
			var firstname=document.getElementById("firstname");
			if (firstname.value != '') {
				document.getElementById("firstnameStatus").innerHTML = "";
				return true;
			}
			else(firstname.value =="")
			 {
			  document.getElementById("firstnameStatus").innerHTML = "Please provide firstname";
			 return false;
			 }
			
		}
		function validateLastname(){
			 var lastname  =  document.getElementById("lastname");
			 if (lastname.value != '') {
					document.getElementById("lastnameStatus").innerHTML = "";
					return true;
				}
			 else(lastname.value =="")
			 {
 			  document.getElementById("lastnameStatus").innerHTML = "Please provide lastname";
			 return false;
			 }
			 
		}
		function validateEmail() 
		{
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
		function validationAll(){
		var resultEmail = validateEmail();
		var resultLastName = validateLastname();
		var resultFirstName = validateFirstname();
		if(resultEmail && resultLastName && resultFirstName){
			checkAjaxCall();
			
		}
		}
		function resetForm(){
			document.getElementById("form1").reset();
		}

	</script>
	</body>
 
</html>