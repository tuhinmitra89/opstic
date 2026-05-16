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
 <div class="main-container" id="sub-organisation-page">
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
						<%-- <form class="search-form" role="form">	
							<input type="text" class="form-control" placeholder="Enter keyword to Search">
						</form>  --%>
					  </div>
					</div>	
				</div>
			</div> 
			<div class="sub-header-navbar">	
				<div class="container">
					<ul class="navbar-menu">
						<li><a href="home">Home</a></li>
						<c:if
							test="${sessionScope.authenticated_user_role == 'GLOBAL_ADMIN'}">
							<li><a href="listOrganizations">Organization</a></li>
							<li  class="active"><a href="listSubOrganizations">Sub Organization</a></li>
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
				<div class="panel-heading"><font color="#2a6496" face="verdana" size="5px">Add Sub-Organization</font></div>
				<div class="panel-body">
				<p><font color="red" face="verdana" size="1px">* All Fields are Required</font></p>
					<form:form method="POST" modelAttribute="subOrganizationForm"	commandName="subOrganizationForm" action="addSubOrganization" class="form-horizontal" role="form">
						<c:if test='${not empty "${errorView}"}'>
								<font color="red"> ${errorView}</font>
						</c:if>	
												
						<div class="form-group">
							<label for="organizationId" class="col-sm-3 control-label">Organization Name : </label>
							<div class="col-sm-6">
								<form:select path="organizationId" id="organizationId" onblur="validateOrganization()" class="form-control" required="true"/>
								<font color="red"><span id="errorStatus"></span></font>
							</div>
						</div>
						
						<div class="form-group">
							<label for="name" class="col-sm-3 control-label">Sub-Organization Name : </label>
							<div class="col-sm-6">
								<form:input path="name" id="name"  placeholder="Sub-Organization Name" class="form-control" required="true"/>
								<font color="red"> <form:errors path="name"></form:errors>
								</font>
							</div>
						</div>										
						
						<div class="form-group"> 
						    <div class="col-sm-offset-3 col-sm-3">
						    <table class="table">
						    <tr>
						      <td><button class="btn btn-lg btn-success btn-block" type="submit">&nbsp;Add&nbsp;</button></td>
						      <td><a href="listSubOrganizations" class="btn btn-lg btn-success btn-block">Cancel</a></td>
						    </tr>
						    </table>
						    </div> 
						 </div> 
						
					</form:form> 
				</div>
			</div>
			<div style="width: 100%" id="orgList"></div>
		</div>
		
		<div class="footer">
		  <div class="footer-title">	   
				<p class="text-center">&copy; 2016 Capgemini Company Confidential </p>		
		  </div>
		</div>	
		<script> 
		
			function validateOrganization() {
			
			var organization=document.getElementById("organizationId").value;
			if (organization == '') {
				document.getElementById("errorStatus").innerHTML = "Please Select Organization First";
				return false;
			}
			if (organization != '') {
				document.getElementById("errorStatus").innerHTML = "";
				return true;
			}else {
				document.getElementById("errorStatus").innerHTML = "";
				return true;
			}
		}
		     $(document).ready(function() {  
					var contextPath= "<%=request.getContextPath()%>";
					$.ajax({url : contextPath + "/getAllOrganizations",	success:function(result) {
						var obj = JSON.parse(result);
						var organizationList = document.getElementById("organizationId");
						organizationList.options.lenght = 1;
						organizationList.options[0] = new Option("Select Organization", "");
						$.each(	obj,function(index,	value) {
								organizationList.options[organizationList.options.length] = new Option(value.name,value.id); 
								});
							},
						error : function() {alert("This is inside error");}
					});
				});
		</script>
	</div>
</body>
</html>