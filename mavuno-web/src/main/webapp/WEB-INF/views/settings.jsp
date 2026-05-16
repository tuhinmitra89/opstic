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
btn btn-lg btn-success btn-block1 {
	width: 30%;
}
</style>
</head>

<body>

	<input type="hidden" id="isEmailNotify" name="isEmailNotify"
		value="${sessionScope.isEmailNotify}">

	<div class="main-container" id="createUser-page">
		<div class="header">
			<div class="sub-header-top">
				<div class="container">
					<span>Next Generation Digital Testing Solution | Hello
						${sessionScope.authenticated_user}</span> <b><span class="logoutSpan"><a
							href="viewResetPassword" style="color: #45BF4F;">Change
								Password</a>&nbsp;&nbsp;&nbsp;&nbsp;<a href="processLogOut"
							style="color: #45BF4F;">Logout</a></span></b>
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
						<li><a href="home">Home</a></li>

						<c:if
							test="${sessionScope.authenticated_user_role == 'GLOBAL_ADMIN'}">
							<li><a href="listOrganizations">Organization</a></li>
							<li><a href="listSubOrganizations">Sub Organization</a></li>
							<li><a href="listContract">Contract</a></li>
							<li><a href="listUser">User</a></li>
							<li class="active"><a href="settings">Settings</a></li>
						</c:if>
						<c:if test="${sessionScope.authenticated_user_role == 'ADMIN'}">
							<li><a href="excelUtilHome">Utilities</a></li>
							<li><a href="listUser">User</a></li>
							<li><a href="results">Dashboard</a></li>
							<li class="active"><a href="settings">Settings</a></li>
						</c:if>
						<c:if test="${sessionScope.authenticated_user_role == 'USER' }">
							<li><a href="excelUtilHome">Utilities</a></li>
							<li><a href="newRecording">Recording</a></li>
							<li><a href="#">Execution</a>
								<ul class="navbar-submenu">
									<li><a href="execution">Functional Execution</a></li>
									<li><a href="executionUI">UI Execution</a></li>
									<li><a href="executionFunctionalUI">Functional UI
											Execution</a></li>
									<li><a href="benchmarkExecution">Benchmark Execution</a></li>
								</ul></li>
							<li><a href="results">Dashboard</a></li>
							<li class="active"><a href="#">Settings</a></li>
						</c:if>
						<li><a href="help">Help</a></li>
						<li><img src="resources/images/logo.png"></li>
					</ul>
					<div style="clear: both"></div>
				</div>
			</div>
		</div>
		<c:choose>

			<c:when
				test="${sessionScope.authenticated_user_role == 'GLOBAL_ADMIN'}">
				<div id="middle-wrapper" class="container content">
					<div class="panel panel-default">
						<div class="panel-heading">
							<font color="#2a6496" face="verdana" size="5px">Email
								Notification Settings</font>
						</div>
						<form:form id="waittimeConfigFormId" method="POST"
							modelAttribute="waittimeConfigForm"
							commandName="waittimeConfigForm" action="emailNotify"
							class="form-horizontal" role="form">
							<c:if
								test="${sessionScope.isEmailNotify == true  &&  sessionScope.authenticated_user_role == 'GLOBAL_ADMIN'}">
								<div class="form-group" align="left">
									<div class="col-sm-offset-3 col-sm-3">
										<table class="table">
											<br>
											<tr>
												<c:choose>
													<c:when test="${waittimeConfigForm.emailIndicator == true}">
														<input type="checkbox" name="emailIndicator"
															id="receiveEmailsTrue" style="width: 20px; height: 20px;" />&nbsp;&nbsp;<b>Request
															for email notifications.</b>
													</c:when>
													<c:otherwise>
														<input type="checkbox" name="emailIndicator"
															id="receiveEmailsFalse"
															style="width: 20px; height: 20px;" />&nbsp;&nbsp;<b>Request
															for email notifications.</b>
													</c:otherwise>
												</c:choose>
											</tr>
										</table>
									</div>
								</div>
							</c:if>
							<div class="form-group">
								<div class="col-sm-offset-3 col-sm-3">
									<table class="table">
										<tr>
											<td><button class="btn btn-lg btn-success btn-block1"
													type="button" onclick="submitWittimeForm();">Submit&nbsp;</button></td>
											<td><a href="home"
												class="btn btn-lg btn-success btn-block1">Cancel</a></td>
										</tr>
									</table>
								</div>
							</div>
						</form:form>
					</div>
				</div>
			</c:when>
			<c:otherwise>
				<div id="middle-wrapper" class="container content">
					<div class="panel panel-default">
						<div class="panel-heading">
							<font color="#2a6496" face="verdana" size="5px">Modify
								Settings</font>
						</div>
						<div class="panel-body">
							<p>
								<font color="red" face="verdana" size="1px"><b>* All
										fields are required.</b></font>
							</p>
							<p>
								<font color="red" face="verdana" size="1px"><b>* All
										units are in 'Seconds'</b></font>
							</p>
							<form:form id="waittimeConfigFormId" method="POST"
								modelAttribute="waittimeConfigForm"
								commandName="waittimeConfigForm" action="addWaittime"
								class="form-horizontal" role="form">
								
								<div class="form-group">
									<label class="col-sm-3 control-label"> Max Wait time to
										search element : </label>
									<div class="col-sm-4">
										<form:input type="number" min="0" max="120"
											title="OPTIK will wait this much of time for an element to appear"
											path="driverImplicitWaittime" id="driverImplicitWaittime"
											class="form-control" required="true" />
										<font color="red"> <form:errors
												path="driverImplicitWaittime"></form:errors></font> <font
											color="red"><span id="driverImplicitWaittime_message"></span></font>
									</div>
								</div>
								<div class="form-group">
									<label class="col-sm-3 control-label"> Default Wait
										time for each step : </label>
									<div class="col-sm-4">
										<form:input
											title="By Default OPTIK will wait this much of time after each step"
											type="number" min="0" max="100" path="elementRetryWaittime"
											id="elementRetryWaittime" class="form-control"
											required="true" />
										<font color="red"> <form:errors
												path="elementRetryWaittime"></form:errors></font> <font color="red"><span
											id="elementRetryWaittime_message"></span></font>
									</div>
								</div>
								<div class="form-group">
									<label class="col-sm-3 control-label"> Child Window
										Wait time : </label>
									<div class="col-sm-4">
										<form:input
											title="Default Wait time after opening a child window"
											type="number" min="0" max="100" path="childwindowWaittime"
											id="childwindowWaittime" class="form-control" required="true" />
										<font color="red"> <form:errors
												path="childwindowWaittime"></form:errors></font> <font color="red"><span
											id="childwindowWaittime_message"></span></font>
									</div>
								</div>

								<div class="form-group">
									<label class="col-sm-3 control-label"> Navigate To Url
										Wait time : </label>
									<div class="col-sm-4">
										<form:input
											title="Default Wait time after navigating to specified url"
											type="number" min="0" max="100" path="navigatetourlWaittime"
											id="navigatetourlWaittime" class="form-control"
											required="true" />
										<font color="red"><form:errors
												path="navigatetourlWaittime"></form:errors></font> <font
											color="red"><span id="navigatetourlWaittime_message"></span></font>
									</div>
								</div>

								<div class="form-group">
									<label class="col-sm-3 control-label">Baseurl Wait time
										: </label>
									<div class="col-sm-4">
										<form:input
											title="Default Wait time after opening the base url"
											type="number" min="0" max="100" path="baseurlWaittime"
											id="baseurlWaittime" class="form-control" required="true" />
										<font color="red"><form:errors path="baseurlWaittime"></form:errors></font>
										<font color="red"><span id="baseurlWaittime_message"></span></font>
									</div>
								</div>

								<c:choose>
									<c:when test='${waittimeConfigForm.parallelExecutionIndicator}'>
										<div class="form-group">
											<label class="col-sm-3 control-label">&nbsp; </label>
											<div class="col-sm-4" style="width: 300px;">
												<input type="checkbox" path="parallelExecutionIndicator"
													name="parallelExecutionIndicator"
													id="parallelExecutionIndicator" value="true" checked /> <font
													color="#428bca"><b>Enable parallel execution in
														all browsers </b></font><br> <font color="red"></font>
											</div>
										</div>
									</c:when>
									<c:otherwise>
										<div class="form-group">
											<label class="col-sm-3 control-label">&nbsp; </label>
											<div class="col-sm-4" style="width: 300px;">
												<input type="checkbox" path="parallelExecutionIndicator"
													name="parallelExecutionIndicator"
													id="parallelExecutionIndicator" value="true" /> <font
													color="#428bca"><b>Enable parallel execution in
														all browsers </b></font><br> <font color="red"></font>
											</div>
										</div>
									</c:otherwise>
								</c:choose>
								
								<div class="form-group">
									<div class="col-sm-offset-3 col-sm-4">
										<table class="table">
											<tr>
												<td><button class="btn btn-lg btn-success btn-block"
														type="submit">Submit&nbsp;&nbsp;</button></td>
												<td><a href="home"
													class="btn btn-lg btn-success btn-block">Cancel</a></td>

											</tr>
										</table>
									</div>
								</div>

								<c:if test="${sessionScope.authenticated_user_role == 'ADMIN'}">
									<div class="form-group">
										<label class="col-sm-3 control-label">Configuration
											Settings : </label>
										<div class="col-sm-6">
											<table class="table">
												<tr>
													<td><div>
															<a class="help-menu" href="listDevices"><img
																src="resources/images/mobiletab.jpg" width="60px"
																height="60px"></a>
														</div>
														<div>
															<font size="2" color="black"><b>Mobile-Tab.</b></font>
														</div></td>
													<td><div>
															<a class="help-menu" href="listGrid"><img
																src="resources/images/gridurl.png" width="60px"
																height="60px"></a>
														</div>
														<div>
															<font size="2" color="black"><b>Grid Url</b></font>
														</div></td>
													<td><div>
															<a class="help-menu" href="listErrorKeyword"><img
																src="resources/images/keyword.png" width="55px"
																height="55px"></a>
														</div>
														<div style="padding-top: 2px;">
															<font size="2" color="black"><b>Keyword</b></font>
														</div></td>
													<td><div>
															<a class="help-menu" href="listDefectFields"><img
																src="resources/images/keyword.png" width="55px"
																height="55px"></a>
														</div>
														<div style="padding-top: 2px;">
															<font size="2" color="black"><b>Defects</b></font>
														</div></td>
													<td><div>
															<a class="help-menu" href="getAlmSettingForThisUser"><img
																src="resources/images/keyword.png" width="55px"
																height="55px"></a>
														</div>
														<div style="padding-top: 2px;">
															<font size="2" color="black"><b>ALM Profile</b></font>
														</div></td>
												</tr>
											</table>
										</div>
									</div>
								</c:if>
							</form:form>
						</div>
					</div>
				</div>
			</c:otherwise>
		</c:choose>
	</div>

	<div class="footer">
		<div class="footer-title">
			<p class="text-center">© 2016 Capgemini Company Confidential</p>
		</div>
	</div>

	<script type='text/javascript' src='resources/js/jquery.js'></script>
	<script src="resources/js/jquery.multiple.select.js"></script>
	<script>
		
	</script>
	</div>

</body>
</html>