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
 <input type="hidden" name="loggedinUser" id="loggedinUser" value='${sessionScope.authenticated_user_role}'>   
 <div class="main-container" id="createUser-page">
	<div class="header">			
			<div class="sub-header-top">
				<div class="container">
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
							<li><a href="settings">Settings</a></li>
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

	<div id="middle-wrapper"  class="container content">
			<div class="panel panel-default">
				<div class="panel-heading"><font color="#2a6496" face="verdana" size="5px">Add Error Message</font></div>
				<div class="panel-body">	
					<p><font color="red" face="verdana" size="1px">* All Fields are Required</font></p>
					<form:form method="POST" id="errorKeywordsForm" modelAttribute="errorKeywords" commandName="errorKeywords" action="addErrorKeywords" class="form-horizontal" role="form">							
						<div class="form-group">
							<label class="col-sm-2 control-label">Error Message : </label>
							<div class="col-sm-6">
							<table>
							<tr>
							<td><form:input path="keyword" id="keyword"  class="form-control" required="true" placeholder="Error Details" maxlength="100"/>
								<font color="red"><span id="errorStatusType"></span></font>
								<font color="red"> <form:errors path="keyword"></form:errors>
								</font>
							</td>
							<td>&nbsp; : &nbsp; </td>
							<td>
							<form:input path="errorKeywordAbbr" id="errorKeywordAbbr"  class="form-control" required="true" placeholder="Error Abbreviation" maxlength="15"/>
								<font color="red"><span id="errorStatusType"></span></font>
								<font color="red"> <form:errors path="errorKeywordAbbr"></form:errors>
								</font>
							</td>
							</tr>
							</table>
							</div>
						</div>
						
						<div class="form-group"> 
						    <div class="col-sm-offset-2 col-sm-3">
						    <table class="table">
						    <tr>
						      <td><input id="addKeywordId" class="btn btn-lg btn-success btn-block" type="button" onclick="errorKeyword();" value="Add" name="Add"/></td>
						      <td><a href=listErrorKeyword class="btn btn-lg btn-success btn-block">Cancel</a></td>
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
	
	function errorKeyword(){
		if(document.getElementById("keyword").value.length > 0 && document.getElementById("errorKeywordAbbr").value.length > 0){
			document.getElementById("errorKeywordsForm").submit();
		}else{
			alert("Enter a proper keyword and code to proceed!");
		}
	}
	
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
		$("#addDeviceid").prop('disabled', true);
		$.getJSON(ctx + "/resources/json/gridList.json", function( data ) {
			var gridList = data.grid;
			var items = [];			
			if(gridList && gridList.length > 0){
				items.push( "<option>" + "Please Select" + "</option>" );
				for(var i = 0; i < gridList.length; i++){
					items.push( "<option>" + gridList[i] + "</option>" );
				}
				 $("#gridType").html(items.toString());
			}
		});
	});	
		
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
					document.getElementById("addGridForm").submit();
				}
			}else{
			document.getElementById("addGridForm").submit();
			}
		}else{
			alert("Please fill all the fields.");
		}
		
	}
	
		function validateURL() {
		
		var defaultGridLink=document.getElementById("gridUrl").value;
		var pattern = /(ftp|http|https):\/\/(\w+:{0,1}\w*@)?(\S+)(:[0-9]+)?(\/|\/([\w#!:.?+=&%@!\-\/]))?/;
		if(!pattern.test(defaultGridLink)) {
			document.getElementById("errorStatusUrl").innerHTML = "Default Link should start with 'http://'";
			document.getElementById("gridUrl").value = "";
			return false;
		} else {
			document.getElementById("errorStatusUrl").innerHTML = "";
			return true;
		}
	}
	</script>
</div>
</body>
</html>