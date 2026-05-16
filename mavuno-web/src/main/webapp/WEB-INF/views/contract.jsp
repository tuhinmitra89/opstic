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
<link rel="shortcut icon" href="resources/images/capgemini_trademark.png">
<title>OPTIK Automation Tool</title>
<!-- Bootstrap core CSS -->
<link href="resources/css/bootstrap/css/bootstrap.css" rel="stylesheet">
<!-- Custom styles for this template -->
<link href="resources/css/style.css" rel="stylesheet">

<script src="resources/js/jquery.js"></script>
<script src="resources/js/bootstrap/js/bootstrap.min.js"></script>
<script src="resources/js/main.js"></script>


<!-- Page styles -->
<link type='text/css' href='resources/css/demo.css' rel='stylesheet' media='screen' />
<!-- Contact Form CSS files -->
<link type='text/css' href='resources/css/basic.css' rel='stylesheet' media='screen' />
<!-- <link href="resources/css/bootstrap/css/bootstrap.css" rel="stylesheet"> -->
<link href="resources/css/style.css" rel="stylesheet" type="text/css" />
<!-- <script src="resources/js/jquery.js"></script> -->
<script src="resources/js/html5shiv.js"></script>


</head>

<body>
	<div class="main-container" id="contract-page">
		<div class="header">
			<div class="sub-header-top">
				<div class="container">
					<!-- 	<button id="loginBtn" name="login">Login</button>	 -->
					<span>Next Generation Digital Testing Solution | Hello
						${sessionScope.authenticated_user}</span> 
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
						<li ><a href="home">Home</a></li>
						
						<c:if
							test="${sessionScope.authenticated_user_role == 'GLOBAL_ADMIN'}">
							<li><a href="listOrganizations">Organization</a></li>
							<li><a href="listSubOrganizations">Sub Organization</a></li>
							<li class="active"><a href="listContract">Contract</a></li>
							<li><a href="listUser">User</a></li>
							<li><a href="settings">Settings</a></li>
						</c:if>
						<c:if test="${sessionScope.authenticated_user_role == 'ADMIN'}">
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
									<li><a href="executionFunctionalUI">Functional UI
											Execution</a></li>
								</ul></li>
							<li><a href="results">Dashboard</a></li>
							<li><a href="settings">Settings</a></li>
						</c:if>
						<li><a href="help">Help</a></li>
						<li><img src="resources/images/logo.png"></li>
					</ul>
					<div style="clear: both"></div>
				</div>
			</div>
		</div>
		
		<div id="middle-wrapper" class="container content">
			<div class="panel panel-default">
				<div class="panel-heading"><font color="#2a6496" face="verdana" size="5px">Create Contract</font></div>
				<div class="panel-body">
				<p><font color="red" face="verdana" size="1px">* All Fields are Required</font></p>
					<form:form method="POST" modelAttribute="contractForm"	commandName="contractForm" action="createContract"	class="form-horizontal" role="form">
						<c:if test='${not empty "${errorView}"}'>
							<font color="red"> ${errorView}</font>
						</c:if>							
						
						<div class="form-group">
							<label for="organization" class="col-sm-2 control-label">Organization Name :</label>
						    <div class="col-sm-6">
						      <form:select path="organization" id="organization" class="form-control" onblur="validateOrganization()" required="true"/>
						      <font color="red"><span id="errorStatus"></span></font>
						      <font color="red"> <form:errors path="organization"></form:errors></font>
						    </div>
						</div>

						<div class="form-group">
							<label class="col-sm-2 control-label"> Sub-Organization Name : </label>
							<div class="col-sm-6">
								<form:select path="subOrganization" id="subOrganization" class="form-control" required="true"/>
								<font color="red"> <form:errors path="subOrganization"></form:errors></font>
							</div>
						</div>

						<div class="form-group">
							<label class="col-sm-2 control-label">Maximum User Capacity : </label>
							<div class="col-sm-6">
								<form:input type="number" path="userCapacity" id="userCapacity" class="form-control" onblur="validateUserCapacity()" required="true"/>
								<font color="red"><span id="userErrorStatus"></span></font>
								<font color="red"> <form:errors path="userCapacity"></form:errors></font>
							</div>
						</div>						
						<div class="form-group"> 
						    <div class="col-sm-offset-2 col-sm-3">
						    <table class="table">
						    <tr>
						      <td><button class="btn btn-lg btn-success btn-block" type="submit">&nbsp;Add&nbsp;</button></td>
						      <td><a href="listContract" class="btn btn-lg btn-success btn-block">Cancel</a></td>
						    </tr>
						    </table>
						    </div> 
						 </div> 					
					</form:form>
				</div>
				</div>
				<div class="clearBoth"></div>
			</div>
				
			
		<div class="footer">
			  <div class="footer-title">	   
					<p class="text-center">&copy; 2016 Capgemini Company Confidential </p>		
			  </div>
		</div>	
		
		<script type='text/javascript' src='resources/js/jquery.js'></script>
		<script src="resources/js/jquery.multiple.select.js"></script>
		<script>
		
		function validateOrganization() {
			
			var organization=document.getElementById("organization").value;
			if (organization == -100) {
				document.getElementById("errorStatus").innerHTML = "Please Select Organization First";
				return false;
			}else {
				document.getElementById("errorStatus").innerHTML = "";
				return true;
			}
		}
		function validateUserCapacity() {
			
			var userCapacity=document.getElementById("userCapacity").value;
			if (userCapacity <= 0) {
				document.getElementById("userErrorStatus").innerHTML = "User Capacity must be greater than 0.";
				return false;
			}else {
				document.getElementById("userErrorStatus").innerHTML = "";
				return true;
			}
		}
      
	     $(document).ready(function() {  
				var contextPath= "<%=request.getContextPath()%>";
				 var subOrganization=null;
					 $.ajax({url:contextPath + "/getAllOrganizations",
						 async: false,
						 success:function(result){
						 //alert(result);
						 var obj = JSON.parse(result);
						 var organizationList  =  document.getElementById("organization");
						 organizationList.options.length =1;
						 organizationList.options[0] = new Option("Select Organization", -100);
						 $.each( obj, function( index, value ) {  
							 organizationList.options[organizationList.options.length] = new Option(value.name, value.id);						 
						 }); 
						
						 
						 
						 $( "#organization" ).change(function() { 
							 var orgId=$(this).val();
							 $.ajax({url:contextPath + "/getSubOrganizationByOrgId/" + orgId,  success:function(subOrganizations){
								 //alert(result);
								 subOrganization = JSON.parse(subOrganizations);
								 var subOrganizationList  =  document.getElementById("subOrganization");
								 subOrganizationList.options.length =0;
								 $.each( subOrganization, function( index, value ) {  
								 	subOrganizationList.options[subOrganizationList.options.length] = new Option(value.name, value.id);
									 
								 }); 
						  }});	
						 });
						 
						 $( "#subOrganization" ).change(function() { 
							 	var subOrgId = $(this).val();
							 	$.each( subOrganization, function( index, value ) {  
									 if(value.id == subOrgId){
										 document.getElementById("userCapacity").value = value.maxUserCount;
										 document.getElementById("defaultSeleniumLink").value =  value.defaultSeleniumLink;
									 }
								 });
							});
						 
						 
				  }});	
				  }); 
		
    </script>

	</div>	
</body>
</html>