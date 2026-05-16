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
					   <button id="loginBtn" name="login">Login</button>	
					   <span>Next Generation Digital Testing Solution  |</span> 
						<div id="loginForm" class="login-form-container" style="">					 
								<form:form method="POST" modelAttribute="user" commandName="user" action="processLogin" class="login-form">
								
								<div class="form-group">															
									<font color="red"> <form:errors path="error" element="div"></form:errors></font>
								  </div>
								<div class="form-group">							
									<form:input path="username" id="username" class="form-control" placeholder="Username"/>
									<font color="red">
										<form:errors path="username" element="div"></form:errors>
									</font>
								  </div>
								  <div class="form-group">							
									<form:input path="password" type="password" class="form-control" id="password" placeholder="Password"/>
									<font color="red">
										<form:errors path="password" element="div"></form:errors>
									</font>
								  </div>								 							  
								  <div class="form-group">							
									  <a href="viewResetPassword" style="color:#ffffff;">Reset Password</a>
								  </div>
								   <div class="form-group">							
									  <a href="viewUnlockUser" style="color:#ffffff;">Unlock User</a>
								  </div>
								  <button id="signInBtn" type="submit">Sign in</button>
								</form:form>			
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
					  <div class="col-md-3">						
					  </div>
					</div>	
				</div>
			</div> 
			<div class="sub-header-navbar">	
				<div class="container">
					<ul class="navbar-menu">
						<li  class="active"><a href="landing">Home</a></li>
						<li><a href="help">Help</a></li> 						
						<li><img src="resources/images/logo.png" ></li>
					</ul>      
					<div style="clear:both"></div>
				</div>
			</div>  			
		</div> 
	<div id="middle-wrapper"  class="container content">
			<div class="panel panel-default">
				<div class="panel-heading"><font color="#2a6496" face="verdana" size="5px">Unlock User</font></div>
				<div class="panel-body">	
					<p><font color="red" face="verdana" size="1px">* All Fields are Required</font></p>
					<form:form method="POST" modelAttribute="user"	commandName="user" action="unlockUser" class="form-horizontal" role="form">							
						<div class="form-group">															
									<font color="red"> <form:errors path="*"></form:errors></font>
								  </div>
						<div class="form-group">
							<label class="col-sm-2 control-label"> Username : </label>
							<div class="col-sm-6">
								<form:input path="username" id="username"  class="form-control" required="true"/>
								<font color="red"> <form:errors path="username"></form:errors></font>
								<font color="red"><span id="username_message"></span></font>
							</div>
						</div>
						<div class="form-group">
							<label class="col-sm-2 control-label"> First Name : </label>
							<div class="col-sm-6">
								<form:input type="text" path="firstname" id="firstname"  class="form-control" required="true"/>
								<font color="red"> <form:errors path="firstname"></form:errors>
								</font>
							</div>
						</div>						
						<div class="form-group">
							<label class="col-sm-2 control-label"> Last Name : </label>
							<div class="col-sm-6">
								<form:input type="text" path="lastname" id="lastname"  class="form-control" required="true"/>
							</div>				
						</div>			
						<div class="form-group">
							<label class="col-sm-2 control-label"> Password : </label>
							<div class="col-sm-6">
								<form:input type="password" path="password" id="password" class="form-control" onblur="validatePassword()" required="true"/>
								<font color="red"><span id="errorStatus"></span></font>
								<font color="red"> <form:errors path="password"></form:errors></font>
							</div>
						</div>					
						<div class="form-group">
							<label class="col-sm-2 control-label"> emailId : </label>
							<div class="col-sm-6">
								<form:input type="email" path="emailId" id="emailId"  class="form-control" required="true"/>
								<font color="red"> <form:errors path="emailId"></form:errors></font>
							</div>
						</div>						
						<div class="form-group"> 
						    <div class="col-sm-offset-2 col-sm-4">
						    <table class="table">
						    <tr>
						      <td><button class="btn btn-lg btn-success btn-block" type="submit">Unlock User</button></td>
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
	$(document).ready(function(){
		  $('#loginForm').hide(); 
		  $('#loginBtn').click(function(){
			if(!$('#loginForm').is(':visible')){
			$('#loginForm').show(); 
			}else{
			$('#loginForm').hide();
			}
		}); 
});	 
	</script>


</div>
</body>
</html>