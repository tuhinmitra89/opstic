<!DOCTYPE html><%@ taglib prefix="form"
	uri="http://www.springframework.org/tags/form"%><%@taglib
	uri="http://java.sun.com/jsp/jstl/core" prefix="c"%><%@taglib
	uri="http://www.springframework.org/tags" prefix="spring"%>
	<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%><%@ page
	session="true"%>
<html>
<head>
<meta charset="UTF-8">
<meta http-equiv="X-UA-Compatible" content="IE=edge">
<meta name="viewport" content="width=device-width, initial-scale=1">
<meta name="description" content="">
<meta name="author" content="">
<link rel="shortcut icon"
	href="resources/images/capgemini_trademark.png">
<title>OPTIK Automation Tool</title>
<meta name="description" content="" />
<meta name="keywords" content="Cross Browser Automation Tool" />
<!-- JQuery CSS -->
<link rel="stylesheet"
	href="resources/css/ui-lightness/jquery-ui-1.10.4.custom.css"
	type="text/css" />
<!-- jqGrid CSS -->
<link rel="stylesheet" type="text/css" media="screen"
	href="resources/css/ui.jqgrid.css" />
<script src="resources/js/jquery.js"></script>
<script src="resources/js/html5shiv.js"></script>
<script src="resources/js/i18n/grid.locale-en.js" type="text/javascript"></script>
<script src="resources/js/jquery.jqGrid.min.js" type="text/javascript"></script>
<link href="resources/css/bootstrap/css/bootstrap.css" rel="stylesheet">
<!-- Custom styles for this template -->
<link href="resources/css/style.css" rel="stylesheet">
<script src="resources/js/bootstrap/js/bootstrap.min.js"></script>
<script src="resources/js/main.js"></script>

<script>
	function modifyExcelFunc() {
		document.getElementById("modifyExcelFormId").submit();
	}
	function macroExcelFunc() {
		document.getElementById("macroExcelFormId").submit();
	}
	function changeExcel() {
		document.getElementById("modifyExcelSheetFormId").submit();
	}
	function downloadExcelFunc() {
		var excelfileName = document.getElementById("excelSheetNameId").value;
		document.getElementById("downloadExcelFileId").value = excelfileName;
		document.getElementById("downloadModifiedExcelFormId").submit();
	}

	function focusOn(testName) {
		var divs = document.getElementsByClassName("testCaseDiv");
		for (var count = 0; count < divs.length; count++) {
			divs[count].style.display = "none";
		}
		document.getElementById(testName).style.display = "block";
	}

	function firstName() {
		var divs = document.getElementsByClassName("testCaseDiv");
		divs[0].style.display = "block";
	}
	function hideUploadDiv() {
		var uploadDiv = document.getElementById("uploadTestCaseDiv");
		if (uploadDiv.style.display == "none") {
			uploadDiv.style.display = "block";
		} else {
			uploadDiv.style.display = "none";
		}
	}
</script>
<style>
.ui-jqgrid .ui-jqgrid-htable th div, .ui-jqgrid-sortable {
	height: auto;
	overflow: hidden;
	white-space: normal !important;
}
</style>
</head>
<body onload="firstName();">
	<div class="main-container" id="result-page">
		<div class="header">
			<div class="sub-header-top">
				<div class="container">
					<span><spring:message code="label.welcome" />
						${sessionScope.authenticated_user}</span> <b><span class="logoutSpan"><a
							href="viewResetPassword" style="color: #45BF4F;"><spring:message
									code="label.changePassword" /></a> &nbsp;&nbsp;&nbsp;&nbsp;<a
							href="processLogOut" style="color: #45BF4F;"><spring:message
									code="label.logout" /></a></span></b>
					<p id="demo"></p>
				</div>
			</div>
			<div class="sub-header-logo">
				<div class="container">
					<div class="row">
						<div class="col-md-8">
							<img class="app-logo" src="resources/images/optik.png">
						</div>
					</div>
				</div>
			</div>
			<div class="sub-header-navbar">
				<div class="container">
					<ul class="navbar-menu">
						<li><a href="home"><spring:message code="label.home" /></a></li>
						<li class="active"><a href="excelUtilHome">Utilities</a></li>
						<c:if test="${sessionScope.authenticated_user_role == 'ADMIN'}">
							<li><a href="listUser">User</a></li>
							<a href="results"><spring:message code="label.dashBoard" /></a>
							<li><a href="settings"><spring:message
										code="label.settings" /></a></li>
						</c:if>
						<c:if test="${sessionScope.authenticated_user_role == 'USER' }">
							<li><a href="newRecording"><spring:message
										code="label.recording" /></a></li>
							<li><a href="#">Execution</a>
							<ul class="navbar-submenu">
								<li><a href="execution">Functional Execution</a></li>
								<li><a href="executionUI">UI Execution</a></li>
								<li><a href="executionFunctionalUI">Functional UI Execution</a></li>
								<li><a href="benchmarkExecution">Benchmark Execution</a></li>
							</ul>						
						</li>
							<li><a href="results"><spring:message
										code="label.dashBoard" /></a></li>
							<li><a href="settings"><spring:message
										code="label.settings" /></a></li>
						</c:if>
						<li><a href="help"><spring:message code="label.help" /></a></li>
						<li><img src="resources/images/logo.png"></li>
					</ul>
					<div style="clear: both"></div>
				</div>
			</div>
		</div>
		<div id="middle-wrapper" class="container content">
		<div class="panel panel-default">
					<div class="panel-heading">
						<table style="width: 100%;">
							<tr>
								<td><font color="#2a6496" face="verdana" size="5px">UPLOAD
										NEW FILE</font></td>
								<td><div align="right">
										<img style="cursor: pointer;"
											onclick="javascript:hideUploadDiv();"
											src="resources/images/Hide.png" width="15px" height="15px"
											alt="Hide Section">
									</div></td>
							</tr>
						</table>
					</div>
					<div class="panel-body" id="uploadTestCaseDiv"
						style="display: none;">
						<div class="form-group">
							<form:form name="excelUtilHomeForm"
								commandName="excelUtilHomeFormBean" id="excelUtilHomeFormId"
								action="getExcelFromPath" method="POST"
								enctype="multipart/form-data">
								<table style="width: 100%;">
										<tr>
											<td><input type="file" name="excelFile"
												class="form-control" />
											<td>&nbsp;</td>
										</tr>
										<tr>
											<td><font size="2" color="red"><b><i>*(Please
															select Test Suite to proceed)</i></b></font></td>
										</tr>
										<tr>
											<td style="padding-top:5px;"><font size="2"><b><i>Upload
													Test Data Suite (For managing test data)</i></b></font></td>
										</tr>
										<tr>
											<td><input type="file" name="testDataFile"
												class="form-control" />
											<td>&nbsp;</td>
											<td><input type="submit"
												class="btn btn-lg btn-success btn-block" id="Upload Excel"
												name="Upload" value="Upload" /></td>
										</tr>
									</table>
							</form:form>
						</div>
					</div>
				</div>
			<div class="panel panel-default">
				<div class="panel-body" id="panel">
					<div class="form-group">
						<c:if test='${excelUtilHomeFormBean.isInBenchmarkFlow == "N"}'>
							<form:form name="modifyExcelForm" commandName="modifyExcelForm"
								id="modifyExcelFormId" action="getExcelFromPath" method="POST"
								enctype="multipart/form-data">
								<table id="modifyExcelTable" style="width: 100%;">
									<tr>
										<td><c:choose>
												<c:when test="${empty excelSheetObj.excelSheetPath}">
													<input type="file" name="modifyFile"
														placeholder="Source File Path" class="form-control" />
												</c:when>
												<c:otherwise>
													<input type="file" name="modifyFile" class="form-control"
														value="${excelSheetObj.excelSheetPath}" />
												</c:otherwise>
											</c:choose></td>
										<td>&nbsp;</td>
										<td><input type="submit"
											class="btn btn-lg btn-success btn-block" id="Modify Excel"
											name="Modify Excel" value="Modify Excel" /></td>
									</tr>
									<tr>
										<td><font color="red">(Max size of Excel should
												not exceed 200Kb)</font></td>
									</tr>
								</table>
							</form:form>
						</c:if>
					</div>
				</div>
				<div class="panel-body" id="panel">
					<div class="form-group">
						<form:form name="macroExcelForm" id="macroExcelFormId"
							action="macroExcelShow" method="POST"
							enctype="multipart/form-data">
							<table id="macroExcelTable" style="width: 100%;">
								<tr>
									<td><input type="file" name="macroFile"
										placeholder="Source File Path" class="form-control" /></td>
									<td>&nbsp;</td>
									<td><input type="submit"
										class="btn btn-lg btn-success btn-block" id="Macro Excel"
										name="Macro Excel" value="Macro Excel" /></td>
								<tr>
									<td><font color="red">(Max size of Excel should not
											exceed 200Kb)</font></td>
								</tr>
								</tr>
							</table>
						</form:form>
					</div>
				</div>

			</div>

			<div>
				<form name="downloadModifiedExcelForm"
					id="downloadModifiedExcelFormId" method="POST"
					action="downloadModifiedExcel">
					<input type="hidden" name="downloadExcelFileName"
						id="downloadExcelFileId">
				</form>
				<form:form method="post" action="saveExcelFile"
					modelAttribute="excelSheetObj" commandName="excelSheetObj"
					id="modifyExcelSheetFormId">
					<form:hidden path="excelSheetName" id="excelSheetNameId" />
					<form:hidden path="excelSheetPath" id="excelSheetPathId" />
					<font style="color: #C00000;"><b>${message}</b></font>
					<c:if test="${!empty excelSheetObj.excelSheetName}">
						<div id="middle-wrappers"
							style="width: 952px; margin: 20px auto 20px auto;">
							<div class="panel panel-default">
								<div class="panel-heading"
									style="background-color: #E5E5E5 !important;"
									id="${excelSheetObj.excelSheetName}">
									<c:if test="${!empty excelSheetObj.excelSheetName}">
										<p align="center">
											<font style="color: #428bca;"><b>EXCEL
													MANIPULATION TABLE OF ${excelSheetObj.excelSheetName}</b></font>
										</p>
									</c:if>
									<font face="verdana" size="5px" color="rgb(82, 80, 80)"></font>
								</div>
								<br> <br>
								<div class="panel-body" style="">
									<table width="98%">
										<tr>
											<td>
												<div style="width: 98%; height: 20px;">
													<c:forEach items="${excelSheetObj.excelTabObjList}"
														var="excelTabObj" varStatus="excelTabObjCount">
														<div style="position: relative; float: left;">
															<img src="resources/images/Page.png" height="40px"
																width="40px" onclick="focusOn('${excelTabObj.tabName}')"
																style="cursor: pointer;">
															<div>&nbsp;${excelTabObj.tabName}</div>
														</div>
													</c:forEach>
												</div>
											</td>
										</tr>
									</table>
								</div>
								<br>

								<c:forEach items="${excelSheetObj.excelTabObjList}"
									var="excelTabObj" varStatus="excelTabObjCount">
									<div style="width: 100%; padding-left: 1%; display: none;"
										id="${excelTabObj.tabName}" class="testCaseDiv">
										<form:hidden
											path="excelTabObjList[${excelTabObjCount.index}].tabName" />
										<p align="center">
											<font style="color: red;"><b>Tab Name :
													${excelTabObj.tabName}</b></font>
										</p>
										<div
											style="width: 99%; height: 350px; overflow-x: scroll; overflow-y: auto; border-style: solid; border-width: medium;">
											<table border="1" width="100%">
												<tbody>
													<c:forEach items="${excelTabObj.rowObjList}"
														var="excelTabRowObj" varStatus="excelTabRowObjCount">
														<tr>
															<c:forEach items="${excelTabRowObj.cellValues}"
																var="excelCellObj" varStatus="excelCellObjCount">
																<td><c:if test="${excelCellObj.editable == true}">
																		<form:input
																			path="excelTabObjList[${excelTabObjCount.index}].rowObjList[${excelTabRowObjCount.index}].cellValues[${excelCellObjCount.index}].cellValue"
																			value="${excelCellObj.cellValue}" />
																	</c:if> <c:if test="${excelCellObj.editable == false}">
																		<form:hidden
																			path="excelTabObjList[${excelTabObjCount.index}].rowObjList[${excelTabRowObjCount.index}].cellValues[${excelCellObjCount.index}].cellValue"
																			value="${excelCellObj.cellValue}" />
																		<form:hidden
																			path="excelTabObjList[${excelTabObjCount.index}].rowObjList[${excelTabRowObjCount.index}].cellValues[${excelCellObjCount.index}].cellValueType"
																			value="${excelCellObj.cellValueType}" />
															${excelCellObj.cellValue}
															</c:if></td>
															</c:forEach>
														</tr>
													</c:forEach>
												</tbody>
											</table>
										</div>
										<br> <br> <br>
									</div>
								</c:forEach>
							</div>
						</div>
					</c:if>
					<c:if test="${(excelSheetObj.excelModified == false)}">
						<c:if test="${(!empty excelSheetObj.excelSheetName)}">
							<input type="button" class="btn btn-lg btn-success btn-block"
								onclick="changeExcel();" id="Modify and Download Excel"
								name="Save Excel" value="Save Excel">
						</c:if>
					</c:if>

					<c:if test="${(excelSheetObj.excelModified == true)}">
						<input type="button" class="btn btn-lg btn-success btn-block"
							onclick="changeExcel();" id="Modify and Download Excel"
							name="Save Excel" value="Save Excel">
						<input type="button" class="btn btn-lg btn-success btn-block"
							onclick="downloadExcelFunc();" id="Download Excel"
							name="Download Excel" value="Download Excel">
					</c:if>
				</form:form>
			</div>
		</div>
	</div>
	<div class="footer">
		<div class="footer-title">
			<p class="text-center">&copy; 2016 Capgemini Company Confidential</p>
		</div>
	</div>
	</div>
</body>
</html>