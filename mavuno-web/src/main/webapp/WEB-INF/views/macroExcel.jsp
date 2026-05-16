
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
<%@ page session="true"%>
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
	function changeAction(excelAction) {
		document.getElementById("excelActionTypeId").value = excelAction;
		document.getElementById("excelActionFormId").submit();
	}
	function downloadExcelFunc() {
		var excelfileName = document.getElementById("excelSheetNameId").value;
		document.getElementById("downloadExcelFileId").value = excelfileName;
		document.getElementById("downloadMacroExcelFormId").submit();
	}

	function runMacro(id) {
		var ctx = "${pageContext.request.contextPath}";
		$.ajax({
			type : 'GET',
			url : ctx + '/runMacro/' + id,
			dataType : "text",
			contentType : "application/json; charset=utf-8",
			error : function() {
				alert("error");
				alert("Sorry! Could not run macro!")
			},
			success : function(data) {
				alert(data);
			},
		});
	}

	function modifyExcelFunc() {
		document.getElementById("modifyExcelFormId").submit();
	}
	function macroExcelFunc() {
		document.getElementById("modifyExcelFormId").submit();
	}
	function runMacroExcel() {
		document.getElementById("excelSheetMacroFormId").submit();
	}
	function focusOn(testName) {
		var divs = document.getElementsByClassName("testCaseDiv");
		for (var count = 0; count < divs.length; count++) {
			divs[count].style.display = "none";
		}
		document.getElementById(testName).style.display = "block";
	}
	function hideUploadDiv() {
		var uploadDiv = document.getElementById("uploadTestCaseDiv");
		if (uploadDiv.style.display == "none") {
			uploadDiv.style.display = "block";
		} else {
			uploadDiv.style.display = "none";
		}
	}
	function selectAllRow() {
		var value = document.getElementById("selectAll").checked;
		var count = document.getElementById("matrixTable").rows.length;
		if (value) {
			for (i = 1; i < count; i++) {
				document.getElementsByName("excelTabObj.rowObjList[" + i
						+ "].runMacroInd")[0].checked = true;
			}
		} else {
			for (i = 1; i < count; i++) {
				document.getElementsByName("excelTabObj.rowObjList[" + i
						+ "].runMacroInd")[0].checked = false;
			}
		}
	}
	function selectRow() {
		var count = document.getElementById("matrixTable").rows.length;
		var checkcount = 0;
		for (i = 1; i < count; i++) {
			if (document.getElementsByName("excelTabObj.rowObjList[" + i
					+ "].runMacroInd")[0].checked) {
				checkcount++;
			}
		}
		if (checkcount == count - 1) {
			document.getElementById("selectAll").checked = true;
		} else {
			document.getElementById("selectAll").checked = false;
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
							<li><a href="results"><spring:message
										code="label.dashBoard" /></a></li>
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
									<td style="padding-top: 5px;"><font size="2"><b><i>Upload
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
			<c:if test="${ not empty excelUtilHomeFormBean.errorIndicator}">
				<div class="panel panel-default">
					<div class="panel-body">
						<div class="form-group">
							<table>
								<tr>
									<td><img src="resources/images/ErrorRobot.png" width="80"
										height="80" alt="Error"></td>
									<td><div style="padding: 10px;">
											<font size="4" color="red"><b>There was an error
													in the process. Please try again later!</b></font>
										</div></td>
								</tr>
							</table>
						</div>
					</div>
				</div>
			</c:if>

			<form action="excelAction" method="post" name="excelActionForm"
				id="excelActionFormId">
				<input type="hidden" id="excelActionTypeId" name="excelActionType">
				<input type="hidden" id="excelPathId" name="excelPath"
					value="${excelUtilHomeFormBean.excelSheetObj.excelSheetPath}">
				<input type="hidden" id="testDataPath" name="testDataPath" value="">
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
									<td style="padding-left: 5px;"><p>
											<font size="4" color="#428bca"><b>Test Suite Name
													:
													${fn:substringBefore(excelUtilHomeFormBean.excelSheetObj.excelSheetName, '.xls')}
													&nbsp;</b></font>
										</p>
										<p>
											<font size="4" color="#428bca"><b>Data Suite Name
													:
													${fn:substringBefore(excelUtilHomeFormBean.dataSheetObj.excelSheetName, '.xls')}
													&nbsp;</b></font>
										</p></td>
								</tr>
							</table>
						</div>
					</div>
				</div>
			</form>

			<div>
				<form name="downloadMacroExcelForm" id="downloadMacroExcelFormId"
					method="POST" action="downloadMacroExcel">
					<input type="hidden" name="downloadExcelFileName"
						id="downloadExcelFileId">
				</form>
				<form:form method="post" action="macroExcelValues"
					modelAttribute="excelUtilHomeFormBean"
					commandName="excelUtilHomeFormBean" id="excelSheetMacroFormId">
					<form:hidden path="excelTabObj.parentExcelSheetBytes"
						id="parentExcelSheetBytesId" />
					<form:hidden path="excelTabObj.parentExcelSheetPath"
						id="parentExcelSheetPathId" />
					<form:hidden path="excelTabObj.excelSheetName"
						id="excelSheetNameId" />
					<form:hidden path="excelTabObj.testCaseExcelSheetName"
						id="testCaseExcelSheetNameId" />
					<form:hidden path="dataSheetObj.excelSheetName"
						id="dataSheetNameId" />
					<font style="color: #C00000;"><b>${message}</b></font>
					<c:if
						test="${(excelUtilHomeFormBean.excelTabObj.macroInd == false)}">
						<div id="middle-wrappers"
							style="width: 952px; margin: 20px auto 20px auto;">
							<div class="panel panel-default">
								<div class="panel-heading"
									style="background-color: #E5E5E5 !important;" id="Matrix Table">
									<font style="color: #428bca;"><b>TEST SUITE
											MANIPULATION TABLE</b></font> <font face="verdana" size="5px"
										color="rgb(82, 80, 80)"></font>
								</div>
								<br>
								<div style="width: 100%; padding-left: 1%;">
									<div
										style="width: 99%; overflow-x: scroll; overflow-y: auto; border-style: solid; border-width: medium;">
										<table border="1"
											style="border-collapse: collapse; border-color: #428bca;"
											id="matrixTable">
											<tbody>
												<c:forEach
													items="${excelUtilHomeFormBean.excelTabObj.rowObjList}"
													var="excelTabRowObj" varStatus="excelTabRowObjCount">
													<tr>
														<c:forEach items="${excelTabRowObj.cellValues}"
															var="excelCellObj" varStatus="excelCellObjCount">
															<c:if test="${excelCellObjCount.index==0}">
																<c:if test="${excelTabRowObjCount.index!=0}">
																	<td style="padding: 3px;"><form:checkbox
																			path="excelTabObj.rowObjList[${excelTabRowObjCount.index}].runMacroInd"
																			value="Y" style="width: 15px;height: 15px;"
																			onchange="selectRow();" /></td>
																	<td style="padding: 2px;"><form:hidden
																			path="excelTabObj.rowObjList[${excelTabRowObjCount.index}].cellValues[${excelCellObjCount.index}].cellValue" />${excelCellObj.cellValue}</td>
																</c:if>
																<c:if test="${excelTabRowObjCount.index==0}">
																	<td style="padding: 2px; background-color: #E6E6FA;"><input
																		type="checkbox" value="Y"
																		style="width: 15px; height: 15px;" id="selectAll"
																		onchange="selectAllRow();" />Sl. No</td>
																	<td style="padding: 2px; background-color: #E6E6FA;"><form:hidden
																			path="excelTabObj.rowObjList[${excelTabRowObjCount.index}].cellValues[${excelCellObjCount.index}].cellValue" />${excelCellObj.cellValue}</td>
																</c:if>
															</c:if>
															<c:if test="${excelCellObjCount.index!=0}">
																<c:if test="${excelTabRowObjCount.index==0}">
																	<c:choose>
																		<c:when
																			test="${excelCellObj.cellValue ne 'Test Data ID'}">
																			<td style="padding: 2px; background-color: #E6E6FA;"><form:hidden
																					path="excelTabObj.rowObjList[${excelTabRowObjCount.index}].cellValues[${excelCellObjCount.index}].cellValue" />
																				<form:checkbox
																					path="excelTabObj.rowObjList[${excelTabRowObjCount.index}].cellValues[${excelCellObjCount.index}].runMacroIndCol"
																					value="Y" style="width: 15px;height: 15px;"
																					checked="checked" />${excelCellObj.cellValue}</td>
																		</c:when>
																		<c:otherwise>
																			<td style="padding: 2px; background-color: #E6E6FA;"><form:hidden
																					path="excelTabObj.rowObjList[${excelTabRowObjCount.index}].cellValues[${excelCellObjCount.index}].cellValue" />${excelCellObj.cellValue}
																			</td>
																		</c:otherwise>
																	</c:choose>
																</c:if>
																<c:if test="${excelTabRowObjCount.index!=0}">
																	<td style="padding: 2px;"><form:hidden
																			path="excelTabObj.rowObjList[${excelTabRowObjCount.index}].cellValues[${excelCellObjCount.index}].cellValue" />${excelCellObj.cellValue}
																	</td>
																</c:if>
															</c:if>
														</c:forEach>
													</tr>
												</c:forEach>
											</tbody>
										</table>
									</div>
									<br> <br> <br>
								</div>
							</div>
						</div>
					</c:if>
					<c:if
						test="${(excelUtilHomeFormBean.excelTabObj.macroInd == true)}">
						<div class="panel-body">
							<div style="width: 100%; padding-left: 1%; padding-top: 1%;">
								<div
									style="width: 99%; height: 35px; border: solid 1px; background-color: #E6E6FA; align: center;">
									<p align="center">
										<font style="size: 4px;"><b> Test data management
												process successful.</b></font>
									</p>
								</div>
							</div>
						</div>
					</c:if>
				</form:form>

				<c:if
					test="${(excelUtilHomeFormBean.excelTabObj.macroInd == false)}">
					<input type="button" class="btn btn-lg btn-success btn-block"
						onclick="runMacroExcel();" id="Manage Test Data"
						name="Manage Test Data" value="Manage Test Data">
				</c:if>

				<c:if test="${(excelUtilHomeFormBean.excelTabObj.macroInd == true)}">
					<input type="button" class="btn btn-lg btn-success btn-block"
						onclick="downloadExcelFunc();" id="Download Test Suite"
						name="Download Test Suite" value="Download Test Suite">
				</c:if>
			</div>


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