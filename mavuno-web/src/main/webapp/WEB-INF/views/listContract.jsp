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
	<script> 
            function confirmGo(m,u) { 
                if ( confirm(m) ) { 
                    window.location = u; 
                } 
            } 
        </script>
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
							<li><a href="listSubOrganizations">Sub Organization</a></li>
							<li  class="active"><a href="listContract">Contract</a></li>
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
	
		<div id="middle-wrapper">
			<div class="panel panel-default">
				<div class="panel-heading"><font color="#2a6496" face="verdana" size="5px">Contract List</font></div>
				<div class="panel-body">
					<c:if test='${not empty successView}'>
						<font color="green"> ${successView}</font>
					</c:if>
					<form>
						<c:choose>
							<c:when test='${not empty "${contractList}"}'>
								<table class="table table-bordered">								
									<tr>
										<th>Sub Organization Name</th>
										<th>Maximum User Capacity</th>
										<th>Current User Count</th>
										<th>Creation Time</th>
										<th>Modified Time</th>
										<th colspan="2">Action</th>
									</tr>
									<c:forEach var="contract" items="${contractList}">
										<tr>
											<td><c:out value="${contract.name}" /></td>
											<td><c:out value="${contract.maxUserCount}" /></td>
											<td><c:out value="${contract.currentUserCount}" /></td>
											<td><c:out value="${contract.creationTimestamp}" /></td>
											<td><c:out value="${contract.lastModifiedTimestamp}" /></td>
											<td><a
												href="updateContractPage.htm?id=<c:out value="${contract.id}"/>">Update</a></td>
											<td><a
												href="javascript:confirmGo('Sure to delete this record?','deleteContract.htm?id=<c:out value="${contract.id}"/>')">Delete</a></td>
										</tr>
									</c:forEach>
								</table>
							</c:when>
	
							<c:otherwise>
								<p>No Organization to display ... !!</p>
							</c:otherwise>
						</c:choose>
					</form>
					<!-- <a href="contract" class="btn btn-primary btn-xs"><span class="glyphicon glyphicon-arrow-left"></span>Back</a> -->
					<div class="form-group">
						    <div class="col-sm-offset--1 col-sm-3">
						       <a href="contract" class="btn btn-lg btn-success btn-block">Create Contract</a>
						    </div>
						  </div>
				</div>
				
				<div style="width: 100%" id="orgList"></div>
			</div>
			</div>
		
			<div class="footer">
			  <div class="footer-title">	   
					<p class="text-center">&copy; 2016 Capgemini Company Confidential </p>		
			  </div>
			</div>	
	</div>
</body>
</html>