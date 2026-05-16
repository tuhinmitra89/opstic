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
						<li><a href="home">Home</a></li>
						<c:if
							test="${sessionScope.authenticated_user_role == 'GLOBAL_ADMIN'}">
							<li><a href="listOrganizations">Organization</a></li>
							<li><a href="listSubOrganizations">Sub Organization</a></li>
							<li><a href="listContract">Contract</a></li>
							<li  class="active"><a href="listUser">User</a></li>
						</c:if>
						<c:if
							test="${sessionScope.authenticated_user_role == 'ADMIN'}">
							<li><a href="listUser">User</a></li>
							<li><a href="results">Dashboard</a></li>
							<li class="active"><a href="settings">Settings</a></li>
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
		
		<div id="middle-wrapper">
			<div class="panel panel-default">
				<div class="panel-heading"><font color="#2a6496" face="verdana" size="5px">Update Device</font></div>
				<div class="panel-body">
				<p><font color="red" face="verdana" size="1px">* All Fields are Required</font></p>
					<form:form method="POST" modelAttribute="device" commandName="device"	action="updateDevice" class="form-horizontal" role="form">
						
						<div class="form-group">
							<!-- <label class="col-sm-2 control-label" for="id">User Id :</label> -->
							<div class="col-sm-6">
								<form:input path="id" id="id" class="form-control" readonly="true" type="hidden" />
								<font color="red"><form:errors path="id"></form:errors></font>
							</div>
						</div>
						<div class="form-group">
							<label class="col-sm-2 control-label" for="firstname">Device Name :</label>
							<div class="col-sm-6">
								<form:select path="deviceName" id="deviceName"  class="form-control" onblur="verifyDevice();" required="true" data-source="${device.deviceName}"/>
								<form:input path="deviceName" id="myHiddenField" class="form-control" readonly="true" type="hidden" value="${device.deviceName}"/>
								<font color="red"> <form:errors path="deviceName"></form:errors></font>
							</div>
						</div>
						<div class="form-group">
							<label class="col-sm-2 control-label"> Device UDID : </label>
							<div class="col-sm-6">
								<form:input type="text" path="udid" id="udid"  class="form-control" required="true"/>
								<font color="red"><span id="errorStatus1"></span></font>
								<font color="red"> <form:errors path="udid"></form:errors>
								</font>
							</div>
						</div>		
						<div class="form-group">
							<label class="col-sm-2 control-label">Grid Type : </label>
							<div class="col-sm-6">
								<form:select path="gridType" id="gridType" class="form-control"
									required="true">
									<form:option value="Selenium" label="Selenium" />
									<form:option value="SauceLabs" label="SauceLabs" />
									<form:option value="Perfecto" label="Perfecto" />
								</form:select>
							</div>
						</div>
						
						<div class="form-group">
							<label class="col-sm-2 control-label">Device OS : </label>
							<div class="col-sm-6">
								<form:select path="deviceOs" id="deviceOs" class="form-control"
									required="true">
									<form:option value="Android" label="Android" />
									<form:option value="Windows" label="Windows" />
									<form:option value="iOS" label="iOS" />
								</form:select>
							</div>
						</div>

						<div class="form-group"> 
						    <div class="col-sm-offset-2 col-sm-3">
						    <table class="table">
						    <tr>
						      <td><button class="btn btn-lg btn-success btn-block" type="submit">Update</button></td>
						      <td><a href="listDevices" class="btn btn-lg btn-success btn-block">Cancel</a></td>
						    </tr>
						    </table>
						    </div> 
						 </div> 
					</form:form>	
					
			
				</div>
			
				<div style="width: 100%" id="userList">
					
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
		var ctx = "${pageContext.request.contextPath}";
		
		$.getJSON(ctx + "/resources/json/deviceList.json", function( data ) {
			var deviceList = data.devices;		
			if(deviceList && deviceList.length > 0){
				$("#deviceName").append(new Option("Please Select", ""));
				for(var i = 0; i < deviceList.length; i++){
					if(deviceList[i]==$("#deviceName").attr("data-source")){					
						$('#deviceName').append($('<option>', {
						    value: deviceList[i],
						    text: deviceList[i],
						    selected: true
						}));
					}else{
						$('#deviceName').append($('<option>', {
						    value: deviceList[i],
						    text: deviceList[i]
						}));
					}
									
				}
				
			}
		});
		
		$("#deviceName").prop('disabled', true);
	});	

	
		function verifyDevice(){
		if($('#deviceName :selected').text() !=='Please Select'){
			$("#addDeviceid").prop('disabled', false);
		}else{
			$("#addDeviceid").prop('disabled', true);
		}
		
	}
	</script>
	</div>
</body>
</html>