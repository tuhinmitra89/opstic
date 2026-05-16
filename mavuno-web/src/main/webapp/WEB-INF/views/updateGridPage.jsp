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

 <body onload="checkPerfecto();">   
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
				<div class="panel-heading"><font color="#2a6496" face="verdana" size="5px">Update Grid</font></div>
				<div class="panel-body">
				<p><font color="red" face="verdana" size="1px">* All Fields are Required</font></p>
					<form:form method="POST" id="updateGridFormId" modelAttribute="grid" commandName="grid"	action="updateGrid" class="form-horizontal" role="form">
						
						<div class="form-group">
							<!-- <label class="col-sm-2 control-label" for="id">User Id :</label> -->
							<div class="col-sm-6">
								<form:input path="id" id="id" class="form-control" readonly="true" type="hidden" />
								<font color="red"><form:errors path="id"></form:errors></font>
							</div>
						</div>
						<div class="form-group">
						<input type="hidden" name="gridTypeName" id="gridTypeId" value="${grid.gridType}" >
							<label class="col-sm-2 control-label" for="gridType">Grid Type :</label>
							<div class="col-sm-6">
								<form:select path="gridType" id="gridType"  class="form-control" onchange="showPerfectoDiv(this.value);" required="true"/>
								<font color="red"> <form:errors path="gridType"></form:errors></font>
							</div>
						</div>
						<div class="form-group">
							<label class="col-sm-2 control-label"> Grid Url : </label>
							<div class="col-sm-6">
								<form:input type="text" path="gridUrl" id="gridUrl"  class="form-control" required="true"/>
								<font color="red"><span id="errorStatus1"></span></font>
								<font color="red"> <form:errors path="gridUrl"></form:errors>
								</font>
							</div>
						</div>		
						
						<div id="perfectoCred" style="display:none;">
						<div class="form-group">
							<label class="col-sm-2 control-label"> Username : </label>
							<div class="col-sm-6">
								<form:input type="text" path="userName" id="username"  class="form-control" required="true"/>
								<font color="red"><span id="errorStatusUsername"></span></font>
								<font color="red"> <form:errors path="userName"></form:errors>
								</font>
							</div>
						</div>
						
						<div class="form-group">
							<label class="col-sm-2 control-label"> Password : </label>
							<div class="col-sm-6">
								<form:input type="text" path="password" id="password"  class="form-control" required="true"/>
								<font color="red"><span id="errorStatusPassword"></span></font>
								<font color="red"> <form:errors path="password"></form:errors>
								</font>
							</div>
						</div>
						</div>

						<div class="form-group"> 
						    <div class="col-sm-offset-2 col-sm-3">
						    <table class="table">
						    <tr>
						      <td><input id="updateBtn" class="btn btn-lg btn-success btn-block" type="button" name="Update" value="Update" onclick="verifyGrid();"/></td>
						      <td><a href="listGrid" class="btn btn-lg btn-success btn-block">Cancel</a></td>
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
	
	function showPerfectoDiv(perfectoValue){
		var perfectoDiv = document.getElementById("perfectoCred");
		if(perfectoValue == "Perfecto"){
				perfectoDiv.style.display="block";
		}else{
			perfectoDiv.style.display="none";
		}
	}
	
	$(document).ready(function(){
		var ctx = "${pageContext.request.contextPath}";
		var isPerfecto = document.getElementById("gridTypeId").value;
		
		$.getJSON(ctx + "/resources/json/gridList.json", function( data ) {
			var gridList = data.grid;		
			if(gridList && gridList.length > 0){
				$("#gridType").append(new Option("Please Select", ""));
				for(var i = 0; i < gridList.length; i++){
					if(gridList[i]==isPerfecto){					
						$('#gridType').append($('<option>', {
						    value: gridList[i],
						    text: gridList[i],
						    selected: true
						}));
					}else{
						$('#gridType').append($('<option>', {
						    value: gridList[i],
						    text: gridList[i]
						}));
					}
				}
				
			}
		});
		var isPerfecto = document.getElementById("gridTypeId").value;
		setSelectedValue(isPerfecto);
		if(isPerfecto == "Perfecto"){
			showPerfectoDiv(isPerfecto);
		}
		
	});	
	
	function setSelectedValue(valueToSet) {
		var selectObj = document.getElementById("gridType");
	    for (var i = 0; i < selectObj.options.length; i++) {
	    	alert(selectObj.options[i].text);
	        if (selectObj.options[i].text == valueToSet) {
	            selectObj.options[i].selected = true;
	            return;
	        }
	    }
	}
	
	function verifyGrid(){
		var gridType = document.getElementById("gridType").value;
		var gridUrl = document.getElementById("gridUrl").value;
		
		var username = document.getElementById("username").value;
		var password = document.getElementById("password").value;
		
		
		if(($('#gridType :selected').text() !=='Please Select')&&(gridUrl.length>0)&&(gridType.length>0)){
			if(gridType == "Perfecto"){
				if(!(username.length>0&&password.length>0)){
					alert("Please enter proper username and password!");
				}
				else{
					document.getElementById("updateGridFormId").submit();
				}
			}else{
			document.getElementById("updateGridFormId").submit();
			}
		}else{
			alert("Please fill all the fields.");
		}
		
	}
	
	function checkPerfecto(){
		var gridType = document.getElementById("gridType").value;
		if(gridType == "Perfecto"){
			document.getElementById("perfectoCred").style.display = "block";
		}
	}
	</script>
	</div>
</body>
</html>