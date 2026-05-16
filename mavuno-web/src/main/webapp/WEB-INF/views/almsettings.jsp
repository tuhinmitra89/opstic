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
</head>

<body onload="toggleAlmFieldsStatus();">

	<input type="hidden" name="loggedinUser" id="loggedinUser"
		value='${sessionScope.authenticated_user_role}'>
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
							<li class="active"><a href="listUser">User</a></li>
							<li><a href="settings">Settings</a></li>
						</c:if>
						<c:if test="${sessionScope.authenticated_user_role == 'ADMIN'}">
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
				<div class="panel-heading">
					<font color="#2a6496" face="verdana" size="5px">ALM PROFILE</font>
				</div>
				<div class="panel-body">
					<p>
						<font color="red" face="verdana" size="1px">* All Fields
							are Required</font>
					</p>
					<form:form method="POST" id="almSettingFormId"
						modelAttribute="almSettingForm" commandName="almSettingForm"
						action="addAlmSetting" class="form-horizontal" role="form">

						<c:if test="${almSettingForm.hasAlmCredentials == false}">
							<div class="form-group">
								<label class="col-sm-2 control-label">Create ALM
									Profile? : </label>
								<div class="col-sm-6">
									<table>
										<tr>
											<td><input type="checkbox" id="createAlmCheckBoxId"
												name="createAlmCheckBox" class="css-checkbox" value="YES" onclick="toggleAlmFieldsStatusExplicitly();"/>
											</td>
										</tr>
									</table>
								</div>
							</div>
						</c:if>

						<div class="form-group">
							<label class="col-sm-2 control-label">QC Login Name : </label>
							<div class="col-sm-6">
								<table>
									<tr>
										<td><form:input path="qcLoginName" id="qcLoginNameId"
												class="form-control" required="true" disabled="true"
												placeholder="Login Name" maxlength="100" /> <font
											color="red"><span id="qcLoginNameId"></span></font> <font
											color="red"> </font></td>
									</tr>
								</table>
							</div>
						</div>

						<div class="form-group">
							<label class="col-sm-2 control-label">QC Password : </label>
							<div class="col-sm-6">
								<table>
									<tr>
										<td><form:input path="qcPassword" id="qcPasswordId"
												class="form-control" required="true" placeholder="Password"
												disabled="true" maxlength="100" /> <font color="red"><span
												id="qcPasswordId"></span></font></td>
									</tr>
								</table>
							</div>
						</div>

						<div class="form-group">
							<label class="col-sm-2 control-label">QC Domain : </label>
							<div class="col-sm-6">
								<table>
									<tr>
										<td><form:input path="qcDomainName" id="qcDomainNameId"
												disabled="true" class="form-control" required="true"
												placeholder="Domain Name" maxlength="100" /> <font
											color="red"><span id=qcDomainNameId></span></font> <font
											color="red"> </font></td>
									</tr>
								</table>
							</div>
						</div>

						<div class="form-group">
							<label class="col-sm-2 control-label">QC Project : </label>
							<div class="col-sm-6">
								<table>
									<tr>
										<td><form:input path="qcProjectName" id="qcProjectNameId"
												disabled="true" class="form-control" required="true"
												placeholder="Project Name" maxlength="100" /> <font
											color="red"><span id="qcProjectNameId"></span></font> <font
											color="red"> </font></td>
									</tr>
								</table>
							</div>
						</div>

						<div class="form-group">
							<label class="col-sm-2 control-label">QC URL : </label>
							<div class="col-sm-6">
								<table>
									<tr>
										<td><form:input path="qcUrl" id="qcUrliD" disabled="true"
												class="form-control" required="true"
												placeholder="URL" maxlength="100" /> <font
											color="red"><span id="qcUrliD"></span></font> <font
											color="red"> </font></td>
									</tr>
								</table>
							</div>
						</div>
						<div class="form-group">
							<label class="col-sm-3 control-label">&nbsp; </label>
							<div class="col-sm-6">
								<form:checkbox path="qcActive" name="qcActive" id="qcActiveId"
									disabled="true" value="Y" />
								<font color="#428bca"><b>Update ALM for your
										execution(s)?</b></font><br> <font color="red"></font>
							</div>
						</div>
						<div class="form-group">
							<div class="col-sm-offset-2 col-sm-6">
								<table class="table">
									<tr>
										<td><input id="addKeywordId"
											class="btn btn-lg btn-success btn-block" type="button"
											onclick="submitAlmForm();" value="Save" name="Save" /></td>
										<td><a href=home class="btn btn-lg btn-success btn-block">Cancel</a></td>
										<c:if test="${almSettingForm.hasAlmCredentials}">
											<td><div id="deleteButtonOfAlm" style="display: block;">
													<a
														href="deleteAlmSetting?id=${almSettingForm.qcAlmSettingIdForOptik}"
														class="btn btn-lg btn-success btn-block">Delete</a>
												</div></td>
										</c:if>
									</tr>
								</table>
							</div>
						</div>
						
						<div class="form-group">
							<div class="col-sm-offset-2 col-sm-3">
								<table class="table">
									<tr>
										<td><font color="red">${almSettingForm.message}</font></td>
									</tr>
								</table>
							</div>
						</div>

						<input type="hidden" id="checkAlmId"
							name="checkAlmSettingAvailability"
							value="${almSettingForm.hasAlmCredentials}">
					</form:form>
				</div>
			</div>
		</div>
		<div class="footer">
			<div class="footer-title">
				<p class="text-center">&copy; 2016 Capgemini Company
					Confidential</p>
			</div>
		</div>
		<script type='text/javascript' src='resources/js/jquery.js'></script>
		<script src="resources/js/jquery.multiple.select.js"></script>

		<script type="text/javascript">
			function toggleAlmFieldsStatus() {
				var checkAlm = document.getElementById("checkAlmId").value;
				if (checkAlm != "false" || !checkAlm) {
					document.getElementById("qcLoginNameId").disabled = false;
					document.getElementById("qcPasswordId").disabled = false;
					document.getElementById("qcDomainNameId").disabled = false;
					document.getElementById("qcProjectNameId").disabled = false;
					document.getElementById("qcUrliD").disabled = false;
					document.getElementById("qcActiveId").disabled = false;
				}
			}

			function toggleAlmFieldsStatusExplicitly() {
				var checkAlm = document.getElementById("createAlmCheckBoxId").checked;
				if (checkAlm == true) {
					document.getElementById("qcLoginNameId").disabled = false;
					document.getElementById("qcPasswordId").disabled = false;
					document.getElementById("qcDomainNameId").disabled = false;
					document.getElementById("qcProjectNameId").disabled = false;
					document.getElementById("qcUrliD").disabled = false;
					document.getElementById("qcActiveId").disabled = false;
				}else{
					document.getElementById("qcLoginNameId").disabled = true;
					document.getElementById("qcPasswordId").disabled = true;
					document.getElementById("qcDomainNameId").disabled = true;
					document.getElementById("qcProjectNameId").disabled = true;
					document.getElementById("qcUrliD").disabled = true;
					document.getElementById("qcActiveId").disabled = true;
				}
			}
			
			function submitAlmForm(){
				var one = document.getElementById("qcLoginNameId").value;
				var two = document.getElementById("qcPasswordId").value;
				var three = document.getElementById("qcDomainNameId").value;
				var four = document.getElementById("qcProjectNameId").value;
				var five = document.getElementById("qcUrliD").value;
				
				if(one.length == 0 || two.length == 0 || three.length == 0 || four.length == 0 || five.length == 0){
					alert("Enter all values properly!");
				}else{
					document.getElementById("almSettingFormId").submit();
				}
			}
		</script>
	</div>
</body>
</html>