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
	function showExcel() {
		var dropEle = document.getElementById("tabNamesId");
		var selectedTestCase = dropEle.options[dropEle.selectedIndex].value;
		focusOn(selectedTestCase);
	}

	function changeAction(excelAction) {
		document.getElementById("excelActionTypeId").value = excelAction;
		document.getElementById("excelActionFormId").submit();
	}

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

	function hideUploadDiv() {
		var uploadDiv = document.getElementById("uploadTestCaseDiv");
		if (uploadDiv.style.display == "none") {
			uploadDiv.style.display = "block";
		} else {
			uploadDiv.style.display = "none";
		}
	}
</script>
</head>
<body>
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
									<li><a href="executionFunctionalUI">Functional UI
											Execution</a></li>
									<li><a href="benchmarkExecution">Benchmark Execution</a></li>
								</ul></li>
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
			<c:choose>
				<c:when test="${excelUtilHomeFormBean.showExcelDetails=='Y'}">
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
				</c:when>
				<c:otherwise>
					<div class="panel panel-default">
						<div class="panel-heading">
							<font color="#2a6496" face="verdana" size="5px">TEST SUITE
								PATH</font>
						</div>
						<div class="panel-body" id="panel">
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
				</c:otherwise>
			</c:choose>


			<c:if test="${ not empty excelUtilHomeFormBean.errorIndicator}">
				<div class="panel panel-default">
					<div class="panel-body">
						<div class="form-group">
							<table>
								<tr>
									<td><img src="resources/images/ErrorRobot.png" width="80"
										height="80" alt="Error"></td>
									<td><div style="padding: 10px;">
											<font size="4" color="red"><b>${excelUtilHomeFormBean.errorIndicator}</b></font>
										</div></td>
								</tr>
							</table>
						</div>
					</div>
				</div>
			</c:if>

			<c:if
				test="${excelUtilHomeFormBean.excelSheetObj.excelSheetOpStatus != null}">
				<div class="panel panel-default">
					<div class="panel-body">
						<div class="form-group">
							<table>
								<tr>
									<td><img src="resources/images/test.jpg" width="100"
										height="100" alt="Excel File"></td>
									<td style="padding-left: 5px;"><p>
											<font size="4" color="#428bca"><b>${excelUtilHomeFormBean.excelSheetObj.excelSheetOpStatus}.&nbsp;</b></font>
										</p> <c:if
											test='${excelUtilHomeFormBean.excelSheetObj.excelSheetOpStatus == "Y"}'>
											<p>
												<font size="4" color="blue"><b><a
														href="downloadModifiedExcelFromUrl?excelName=${excelSheetObj.excelSheetPath}"><u>Click
																here to download Test Suite!</u></a></b></font>
											</p>
										</c:if></td>
								</tr>
							</table>
						</div>
					</div>
				</div>
			</c:if>

			<c:if test="${excelUtilHomeFormBean.showExcelDetails == 'Y'}">
				<form action="excelAction" method="post" name="excelActionForm"
					id="excelActionFormId">
					<input type="hidden" id="excelActionTypeId" name="excelActionType">
					<input type="hidden" id="excelPathId" name="excelPath"
						value="${excelUtilHomeFormBean.excelSheetObj.excelSheetPath}">
					<input type="hidden" id="isInBenchmarkFlowId"
						name="isInBenchmarkFlow"
						value="${excelUtilHomeFormBean.isInBenchmarkFlow}"> <input
						type="hidden" id="parentReferencebatcNameIdNew"
						name="parentReferencebatcName"
						value="${excelUtilHomeFormBean.parentReferencebatcName}">
					<input type="hidden" id="benchBatchNameIdNew" name="benchBatchName"
						value="${excelUtilHomeFormBean.benchBatchName}"> <input
						type="hidden" id="testDataPath" name="testDataPath"
						value="${excelUtilHomeFormBean.dataSheetObj.excelSheetPath}">
					<div class="panel panel-default">
						<div class="panel-heading">
							<font color="#2a6496" face="verdana" size="5px">TEST SUITE
								NAME</font>
						</div>
						<div class="panel-body">
							<div class="form-group">
								<table>
									<tr>
										<td><img src="resources/images/test.jpg" width="100"
											height="100" alt="Excel File"></td>
										<td style="padding-left: 10px;"><p>
												<font size="4" color="#428bca"><b>Test Suite Name
														:
														${fn:substringBefore(excelUtilHomeFormBean.excelSheetObj.excelSheetName, '.xls')}
														&nbsp;</b></font>
											</p> <c:if test='${excelUtilHomeFormBean.isMacroInd == "Y"}'>
												<p>
													<font size="4" color="#428bca"><b>Data Suite
															Name :
															${fn:substringBefore(excelUtilHomeFormBean.dataSheetObj.excelSheetName, '.xls')}
															&nbsp;</b></font>
												</p>

											</c:if>
											<table>
												<tr>

													<c:if test='${excelUtilHomeFormBean.isMacroInd == "Y"}'>
														<td><div style="padding: 1.5px;">
																<input type="submit"
																	class="btn btn-lg btn-success btn-block"
																	id="Macro Excel" name="Macro Test Case"
																	value="Populate Test Data Matrix"
																	onclick="changeAction('MACROEXCEL')" />
															</div></td>

													</c:if>

													<c:if test='${excelUtilHomeFormBean.isMacroInd != "Y"}'>
														<td><div style="padding: 1.5px;">
																<input type="submit"
																	class="btn btn-lg btn-success btn-block"
																	id="Modify Excel" name="Modify Test Case"
																	value="Modify Test Case"
																	onclick="changeAction('MODIFYEXCEL')" />
															</div></td>

														<td><div style="padding: 1.5px;">
																<input type="button"
																	class="btn btn-lg btn-success btn-block"
																	id="Replace Excel" name="Batch Update"
																	value="Batch Update "
																	onclick="changeAction('REPLACEEXCEL')" />
															</div></td>
													</c:if>
												</tr>
											</table></td>
									</tr>
								</table>
							</div>
						</div>
					</div>
				</form>
			</c:if>
		</div>
		<div class="footer">
			<div class="footer-title">
				<p class="text-center">&copy; 2016 Capgemini Company
					Confidential</p>
			</div>
		</div>
	</div>
</body>
</html>