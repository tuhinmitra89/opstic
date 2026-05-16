<!DOCTYPE html>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html lang="en">
  <head>
    <meta charset="utf-8">
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <meta name="description" content="">
    <meta name="author" content="">
    <link rel="shortcut icon" href="resources/images/capgemini_trademark.png">
    <title>Optik Automation Tool</title>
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
<!-- 					  	<button id="loginBtn" name="login">Login</button>	 -->
					   	<span>Next Generation Digital Testing Solution  | Hello ${sessionScope.authenticated_user}</span> 
						<b><span class="logoutSpan"><a href="viewResetPassword" style="color: #45BF4F;">Change Password</a>&nbsp;&nbsp;&nbsp;&nbsp;<a href="processLogOut" style="color: #45BF4F;">Logout</a></span></b>
				</div>					
		   </div>
			<div class="sub-header-logo">
				<div class="container">
					<div class="row">
					  <div class="col-md-8">
						<img class="app-logo" src="resources/images/optik.png">
					  </div>			
					  <div class="col-md-1"></div>
					  <div class="col-md-3">
						
					  </div>
					</div>	
				</div>
			</div> 
			<div class="sub-header-navbar">	
				<div class="container">
					<ul class="navbar-menu">
						<li class="active"><a href="home">Home</a></li>
						<c:if
							test="${sessionScope.authenticated_user_role == 'GLOBAL_ADMIN'}">
							<li><a href="listOrganizations">Organization</a></li>
							<li><a href="listSubOrganizations">Sub Organization</a></li>
							<li><a href="listContract">Contract</a></li>
							<li><a href="listUser">User</a></li>
							<li><a href="settings">Settings</a></li>
						</c:if>
						<c:if
							test="${sessionScope.authenticated_user_role == 'ADMIN'}">
							<li><a href="listUser">User</a></li>
							<li><a href="results">Dashboard</a></li>
							<li><a href="settings">Settings</a></li>
						</c:if>
						<c:if test="${sessionScope.authenticated_user_role == 'USER' }">
						<li><a href="newRecording">Recording</a></li>
						<li><a href="#">Execution</a>
							<ul class="navbar-submenu">
								<li><a href="execution">Functional Execution</a></li>
								<li><a href="executionUI">UI Execution</a></li>
								<li><a href="executionFunctionalUI">Functional UI Execution</a></li>
							</ul>						
						</li>
						<li><a href="results">Dashboard</a></li>
						<li><a href="settings">Settings</a></li>
						</c:if>
						<li><a href="help">Help</a></li>					
						<li><img src="resources/images/logo.png" ></li>
					</ul>      
					<div style="clear:both"></div>
				</div>
			</div>  			
		</div> 
		<div id="middle-wrapper" class="container content">			
			<div class="panel panel-default">
				<div class="panel-heading"><font color="#2a6496" face="verdana" size="5px">Reset Your Password</font></div>
				<div class="panel-body">
				<c:if test='${not empty successView}'>
					<font color="green"> ${successView}</font>
				</c:if>	
				<p><font color="red" face="verdana" size="1px">* All Fields are Required</font></p>
					<form:form method="POST" modelAttribute="${model.resetPasswordForm}"	commandName="resetPasswordForm" action="resetPassword" class="form-horizontal">											
						<div class="form-group">
							<label for="username" class="col-sm-2 control-label">User Name : </label>
							<div class="col-sm-6">
								<form:hidden path="formForgotPasswordPage" value="false"/>
								<form:input path="username" id="username" class="form-control" required="true"/>
								<font color="red"> <form:errors path="username"></form:errors>
								</font>
							</div>
						</div>	
										
						<div class="form-group">
							<label for="currentPassword" class="col-sm-2 control-label">Current Password : </label>
							<div class="col-sm-6">
								<form:input type="password" path="currentPassword" id="currentPassword"	class="form-control" required="true"/>
								<font color="red"> <form:errors path="currentPassword"></form:errors></font>
							</div>
						</div>
						<div class="form-group">
							<label for="newPassword" class="col-sm-2 control-label">New Password : </label>
							<div class="col-sm-6">
								<form:input type="password" path="newPassword" id="newPassword"	class="form-control" onblur="validatePassword()" required="true"/>
								<font color="red"> <form:errors path="newPassword"></form:errors></font>
								<font color="red"><span id="errorStatus"></span></font>
							</div>
						</div>
						<div class="form-group">
							<label for="confirmPassword" class="col-sm-2 control-label">Confirm New Password : </label>
							<div class="col-sm-6">
								<form:input type="password" path="confirmPassword" id="confirmPassword"	class="form-control" required="true"/>
								<font color="red"> <form:errors path="confirmPassword"></form:errors></font>
								<font color="red"><span id="confirmpassword_message"></span></font>
							</div>
						</div>
						<div class="form-group"> 
						    <div class="col-sm-offset-2 col-sm-6">
						    <table class="table">
						    <tr>
						      <td><button class="btn btn-lg btn-success btn-block" type="submit">Change Password</button></td>
						      <td><a href="landing" class="btn btn-lg btn-success btn-block">Back</a></td>
						    </tr>
						    </table>
						    </div> 
						 </div> 						
					</form:form> 					
				</div>
			</div>			
		</div>	
		<div class="footer">
		  <div class="footer-title">	   
				<p class="text-center">&copy; 2016 Capgemini Company Confidential </p>		
		  </div>
		</div>
		
		<script type='text/javascript' src='resources/js/jquery.js'></script>
	<script src="resources/js/jquery.multiple.select.js"></script>
	<script>
	function validatePassword() {
		
		var password=document.getElementById("newPassword").value;
		if (password == "") {
			document.getElementById("errorStatus").innerHTML = "Passowrd can not be blank";
			return false;
		}
		var paswdFirstLetter = password.charAt(0);
		if(paswdFirstLetter=='!'|| paswdFirstLetter=='@'|| paswdFirstLetter=='#'|| paswdFirstLetter=='$'|| paswdFirstLetter=='%'|| 
				paswdFirstLetter=='^'|| paswdFirstLetter=='&'|| paswdFirstLetter=='*'|| paswdFirstLetter=='~'|| paswdFirstLetter=='?'|| paswdFirstLetter=='_'){
			document.getElementById("newPassword").value="";
			document.getElementById("errorStatus").innerHTML = "The First Letter of Password should not be Special Character";
			return false;
		}
		if (password.length < 8) {
			document.getElementById("newPassword").value="";
			document.getElementById("errorStatus").innerHTML = "Password must be minimum 8 characters in length";
			return false;
		}
		var username = document.getElementById("username").value;
		if (password == username) {
			document.getElementById("newPassword").value="";
			document.getElementById("errorStatus").innerHTML = "Passowrd can not be same with Username";
			return false;
		}
		var currentPassword = document.getElementById("currentPassword").value;
		if (password == currentPassword) {
			document.getElementById("newPassword").value="";
			document.getElementById("errorStatus").innerHTML = "New Passowrd can not be same with your Old Password";
			return false;
		}
		var paswd = /^(?=.*\d)(?=.*[a-z])(?=.*[A-Z])(?=.*[^a-zA-Z0-9])(?!.*\s).{8,15}$/;
		if (password.match(paswd)) {
			document.getElementById("errorStatus").innerHTML = "";
			return true;
		} else {
			document.getElementById("newPassword").value="";
			document.getElementById("errorStatus").innerHTML = "Password must contain at least 1 number and both lower and uppercase letters and special characters";
			return false;
		}
	}
	
	$(document).ready(function() {  
		var contextPath= "<%=request.getContextPath()%>";	
		
		$('#loginForm').hide(); 
		  $('#loginBtn').click(function(){
			if(!$('#loginForm').is(':visible')){
			$('#loginForm').show(); 
			}else{
			$('#loginForm').hide();
			}
		}); 
		  
		$("#confirmPassword").change(function() {
			var confirmpassword=$(this).val();
			var password = document.getElementById("newPassword").value;
			if(confirmpassword!=password){
				$("#confirmpassword_message").text("Password Mismatch");
			}else{
				$("#confirmpassword_message").text("");
			}
        });
			
		$('#newPassword').keyup(function(e) {
		     var strongRegex = new RegExp("^(?=.{8,})(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9])(?=.*\\W).*$", "g");
		     var mediumRegex = new RegExp("^(?=.{7,})(((?=.*[A-Z])(?=.*[a-z]))|((?=.*[A-Z])(?=.*[0-9]))|((?=.*[a-z])(?=.*[0-9]))).*$", "g");
		     var enoughRegex = new RegExp("(?=.{8,}).*", "g");
		     var lessRegex = new RegExp("(?=.{16,}).*", "g");
		     if (false == enoughRegex.test($(this).val())) {
		             $('#errorStatus').html('More Characters').css({"color":"#F70505","font-weight":"bold"});
		     } else if (true == lessRegex.test($(this).val())) {
		             $('#errorStatus').html('Password must be maximum 15 characters in length').css({"color":"#F70505","font-weight":"bold"});
		     } else if (strongRegex.test($(this).val())) {
		             $('#errorStatus').className = 'ok';
		             $('#errorStatus').html('Strong!').css({"color":"#0A730E","font-weight":"bold"});
		     } else if (mediumRegex.test($(this).val())) {
		             $('#errorStatus').className = 'alert';
		             $('#errorStatus').html('Medium!').css({"color":"#BA870F","font-weight":"bold"});
		     } else {
		             $('#errorStatus').className = 'error';
		             $('#errorStatus').html('Weak!').css({"color":"#F70505","font-weight":"bold"});
		     }
		     return true;
		});	
		
		  });      
 
	
</script>
	</div>
</body>
</html>