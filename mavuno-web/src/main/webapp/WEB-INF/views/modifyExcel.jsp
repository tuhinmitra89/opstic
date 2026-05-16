<!DOCTYPE html>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<%@ pagesession="true"%>
<html>
<head>
<link rel="shortcut icon"
	href="resources/images/capgemini_trademark.png">
<title>OPTIK Automation Tool</title>

<meta charset="UTF-8">
<meta http-equiv="X-UA-Compatible" content="IE=edge">
<meta name="viewport" content="width=device-width, initial-scale=1">
<meta name="description" content="">
<meta name="author" content="">
<meta name="description" content="" />
<meta name="keywords" content="Cross Browser Automation Tool" />

<link rel="stylesheet"
	href="resources/css/ui-lightness/jquery-ui-1.10.4.custom.css"
	type="text/css" />
<link rel="stylesheet" type="text/css" media="screen"
	href="resources/css/ui.jqgrid.css" />

<script src="resources/js/jquery.js"></script>
<script src="resources/js/html5shiv.js"></script>
<script src="resources/js/i18n/grid.locale-en.js" type="text/javascript"></script>
<script src="resources/js/jquery.jqGrid.min.js" type="text/javascript"></script>
<link href="resources/css/bootstrap/css/bootstrap.css" rel="stylesheet">
<link href="resources/css/style.css" rel="stylesheet">
<script src="resources/js/bootstrap/js/bootstrap.min.js"></script>
<script src="resources/js/main.js"></script>

<script>
	var keywordList = [ "click", "dropdown", "entertextandtab",
			"verifyelementtextpresent", "checkbox", "executejs",
			"verifyelementpresent", "verifyelementtextcontain", "hover",
			"back", "tollcheck", "copy", "paste", "browse", "alert",
			"navigatetourl", "closenavigatedurl", "linkscript", "startloop",
			"endloop", "presstabkey", "pressenterkey", "focusout",
			"authcredentials", "submit", "entertext", "verifytitle",
			"gotochildwindow", "backtoparent" ];

	var booleanKeywordList = [ "Y", "N" ];

	function changingXpath(id) {
		var rowId = id.split("_")[0];
		var cellId = rowId + "_10";
		document.getElementById(cellId).focus();
		alert("Please update the object key!");
	}

	function changeTakeScreenshot(id) {
		var rowId = id.split("_")[0];
		var cellId = id.split("_")[1];
		var newCellId = Number(cellId) + 1;
		newCellId = rowId + "_" + newCellId;

		if (document.getElementById(id).value == "Y") {
			document.getElementById(newCellId).value = "Y";
		}
	}

	function changeCompareUI(id) {
		var rowId = id.split("_")[0];
		var cellId = id.split("_")[1];
		var newCellId = Number(cellId) - 1;
		newCellId = rowId + "_" + newCellId;

		if (document.getElementById(id).value == "N") {
			document.getElementById(newCellId).value = "N";
		}
	}

	function delRowInTable(delRowId) {
		var actualDelRowId = delRowId.split("_")[1];
		document.getElementById("modifyTestCaseTable")
				.deleteRow(actualDelRowId);
		adjustAfterDeleteFromIndex(actualDelRowId);
	}

	function adjustAfterDeleteFromIndex(deleteIndex) {
		deleteIndex = Number(deleteIndex) + 1;
		var tableElement = document.getElementById("modifyTestCaseTable");
		var rowCount = tableElement.rows.length;
		var cellCount = tableElement.rows[0].cells.length;

		for (var rowCounter = deleteIndex; rowCounter <= rowCount; rowCounter++) {
			for (var cellCounter = 0; cellCounter < cellCount - 1; cellCounter++) {
				var assignRowCounter = Number(rowCounter) - 1;
				var cellObjId = rowCounter + "_" + cellCounter;
				var cellObjElement = document.getElementById(cellObjId);
				cellObjElement.name = "excelSheetObj.excelTabObjList[0].rowObjList["
						+ assignRowCounter
						+ "].cellValues["
						+ cellCounter
						+ "].cellValue";

				var assignedId = assignRowCounter + "_" + cellCounter;
				cellObjElement.id = assignedId;
			}

			var deleteButton = document.getElementById("deleteButton_"
					+ rowCounter);
			var assignRowCounter = Number(rowCounter) - 1;
			var newDeleteButtonId = "deleteButton_" + assignRowCounter;
			deleteButton.setAttribute("id", newDeleteButtonId);
			deleteButton.onclick = function() {
				delRowInTable(this.id);
			};

			var addButton = document.getElementById("addButton_" + rowCounter);
			var newAddButtonId = "addButton_" + assignRowCounter;
			addButton.setAttribute("id", newAddButtonId);
			addButton.onclick = function() {
				insertRowInTable(this.id);
			};
		}
	}

	function insertRowInTable(addButtonId) {
		var rowNumber = addButtonId.split("_")[1];
		rowNumber = Number(rowNumber) + 1;

		var tableElement = document.getElementById("modifyTestCaseTable");
		var cellCount = tableElement.rows[0].cells.length;
		var rwoCount = tableElement.rows.length;

		var row = tableElement.insertRow(rowNumber);
		row.id = rowNumber;

		adjustButtonIds(rowNumber);
		var cellObjElementOne = document.createElement("input");
		cellObjElementOne.type = "button";
		cellObjElementOne.name = "Delete";
		cellObjElementOne.value = "Delete";
		cellObjElementOne.className = "deleteButtonClass";
		var assignDelButtonId = "deleteButton_" + (rowNumber);

		cellObjElementOne.setAttribute("id", assignDelButtonId);
		cellObjElementOne.onclick = function() {
			delRowInTable(this.id);
		};

		var cellObjAdd = row.insertCell(0);
		var cellObjElementTwo = document.createElement("input");
		cellObjElementTwo.type = "button";
		cellObjElementTwo.name = "Add";
		cellObjElementTwo.value = "Add";
		cellObjElementTwo.className = "addButtonClass";
		var assignAddButtonId = "addButton_" + (rowNumber);
		cellObjElementTwo.setAttribute("id", assignAddButtonId);
		cellObjElementTwo.onclick = function() {
			insertRowInTable(this.id);
		};
		cellObjAdd.appendChild(cellObjElementTwo);
		cellObjAdd.appendChild(cellObjElementOne);

		for (var cellCounter = cellCount - 2; cellCounter >= 0; cellCounter--) {

			if (cellCounter == 0) {
				var cellObj = row.insertCell(0);

				var cellObjElement = document.createElement("select");
				cellObjElement.name = "excelSheetObj.excelTabObjList[0].rowObjList["
						+ rowNumber
						+ "].cellValues["
						+ cellCounter
						+ "].cellValue";
				cellObjElement.id = rowNumber + "_" + cellCounter;
				cellObjElement.className = "cellInputClass";

				var option;
				for (var optionCounter = 0; optionCounter < keywordList.length; optionCounter++) {
					option = document.createElement("option");
					option.setAttribute("value", keywordList[optionCounter]);
					option.innerHTML = keywordList[optionCounter];
					cellObjElement.appendChild(option);
				}
				cellObj.appendChild(cellObjElement);

			} else if ((cellCounter >= 7) && (cellCounter <= 9)) {

				if (cellCounter == 7) {
					var cellObj = row.insertCell(0);

					var cellObjElement = document.createElement("select");
					cellObjElement.name = "excelSheetObj.excelTabObjList[0].rowObjList["
							+ rowNumber
							+ "].cellValues["
							+ cellCounter
							+ "].cellValue";
					cellObjElement.id = rowNumber + "_" + cellCounter;
					cellObjElement.className = "cellInputClass";
					cellObjElement.onclick = function() {
						changeTakeScreenshot(this.id);
					};

					var option;
					for (var optionCounter = 0; optionCounter < booleanKeywordList.length; optionCounter++) {
						option = document.createElement("option");
						option.setAttribute("value",
								booleanKeywordList[optionCounter]);
						option.innerHTML = booleanKeywordList[optionCounter];
						cellObjElement.appendChild(option);
					}
					cellObj.appendChild(cellObjElement);

				} else if (cellCounter == 8) {
					var cellObj = row.insertCell(0);

					var cellObjElement = document.createElement("select");
					cellObjElement.name = "excelSheetObj.excelTabObjList[0].rowObjList["
							+ rowNumber
							+ "].cellValues["
							+ cellCounter
							+ "].cellValue";
					cellObjElement.id = rowNumber + "_" + cellCounter;
					cellObjElement.className = "cellInputClass";
					cellObjElement.onclick = function() {
						changeCompareUI(this.id);
					};

					var option;
					for (var optionCounter = 0; optionCounter < booleanKeywordList.length; optionCounter++) {
						option = document.createElement("option");
						option.setAttribute("value",
								booleanKeywordList[optionCounter]);
						option.innerHTML = booleanKeywordList[optionCounter];
						cellObjElement.appendChild(option);
					}
					cellObj.appendChild(cellObjElement);
				} else {
					var cellObj = row.insertCell(0);

					var cellObjElement = document.createElement("select");
					cellObjElement.name = "excelSheetObj.excelTabObjList[0].rowObjList["
							+ rowNumber
							+ "].cellValues["
							+ cellCounter
							+ "].cellValue";
					cellObjElement.id = rowNumber + "_" + cellCounter;
					cellObjElement.className = "cellInputClass";

					var option;
					for (var optionCounter = 0; optionCounter < booleanKeywordList.length; optionCounter++) {
						option = document.createElement("option");
						option.setAttribute("value",
								booleanKeywordList[optionCounter]);
						option.innerHTML = booleanKeywordList[optionCounter];
						cellObjElement.appendChild(option);
					}
					cellObj.appendChild(cellObjElement);
				}

			} else if (cellCounter == 3) {
				var cellObj = row.insertCell(0);
				var cellObjElement = document.createElement("input");
				cellObjElement.type = "text";
				cellObjElement.name = "excelSheetObj.excelTabObjList[0].rowObjList["
						+ rowNumber
						+ "].cellValues["
						+ cellCounter
						+ "].cellValue";
				cellObjElement.id = rowNumber + "_" + cellCounter;
				cellObjElement.value = "";
				cellObjElement.className = "cellInputClass";
				cellObjElement.onblur = function() {
					changingXpath(this.id);
				};
				cellObj.appendChild(cellObjElement);
			} else {
				var cellObj = row.insertCell(0);
				var cellObjElement = document.createElement("input");
				cellObjElement.type = "text";
				cellObjElement.name = "excelSheetObj.excelTabObjList[0].rowObjList["
						+ rowNumber
						+ "].cellValues["
						+ cellCounter
						+ "].cellValue";
				cellObjElement.id = rowNumber + "_" + cellCounter;
				cellObjElement.value = "";
				cellObjElement.className = "cellInputClass";
				cellObj.appendChild(cellObjElement);
			}
		}
		adjustLowerIndexes(rowNumber);
	}

	function adjustLowerIndexes(rowNumber) {

		var cellInputValueEles = document
				.getElementsByClassName("cellInputClass");
		var totalCells = cellInputValueEles.length;
		totalCells = totalCells - 1;

		var cellEndIndex = ((rowNumber - 8) * 12);

		var tableElement = document.getElementById("modifyTestCaseTable");
		var rowCounter = tableElement.rows.length;
		rowCounter = rowCounter - 2;

		for (var cellCounter = totalCells; cellCounter >= cellEndIndex; cellCounter--) {
			var cellId = cellInputValueEles[cellCounter].id;
			var rowIdOfCell = Number(cellId.split("_")[0]);
			var cellNumber = Number(cellId.split("_")[1]);
			var newRowIdOfCell = Number(rowIdOfCell) + 1;

			var newCellId = Number(newRowIdOfCell) + "_" + Number(cellNumber);
			cellInputValueEles[cellCounter].setAttribute("id", newCellId);

			var newCellName = "excelSheetObj.excelTabObjList[0].rowObjList["
					+ newRowIdOfCell + "].cellValues[" + cellNumber
					+ "].cellValue";
			cellInputValueEles[cellCounter].setAttribute("name", newCellName);
		}

		return true;
	}

	function adjustButtonIds(rowNumber) {

		var tableElement = document.getElementById("modifyTestCaseTable");
		var rowCount = tableElement.rows.length;
		var cellCount = tableElement.rows[0].cells.length;
		rowCount = rowCount - 2;

		for (var rowCounter = rowCount; rowCounter >= rowNumber; rowCounter--) {
			var assignRowCounter = Number(rowCounter) + 1;
			var deleteButton = document.getElementById("deleteButton_"
					+ rowCounter);
			var newDeleteButtonId = "deleteButton_" + assignRowCounter;
			deleteButton.setAttribute("id", newDeleteButtonId);
			deleteButton.onclick = function() {
				delRowInTable(this.id);
			};

			var addButton = document.getElementById("addButton_" + rowCounter);
			var newAddButtonId = "addButton_" + assignRowCounter;
			addButton.setAttribute("id", newAddButtonId);
			addButton.onclick = function() {
				insertRowInTable(this.id);
			};
		}
	}

	function changeAction(excelAction) {
		document.getElementById("excelActionTypeId").value = excelAction;
		document.getElementById("excelActionFormId").submit();
	}

	function hideUploadDiv() {
		var uploadDiv = document.getElementById("uploadTestCaseDiv");
		if (uploadDiv.style.display == "none") {
			uploadDiv.style.display = "block";
		} else {
			uploadDiv.style.display = "none";
		}
	}

	function saveExcelChanges() {
		var formEle = document.getElementById("modifyExcelSheetFormId");
		var isWaittimeValid = true;
		var isScreenshotValid = true;

		var tableElement = document.getElementById("modifyTestCaseTable");
		var rowCount = tableElement.rows.length;
		for (var rowCounter = 9; rowCounter < rowCount; rowCounter++) {

			var idOfWaitTimeEle = rowCounter + "_5";
			var waittimeeleValue = document.getElementById(idOfWaitTimeEle).value;
			if (waittimeeleValue.length > 0) {
				if ((/^\d+$/.test(waittimeeleValue)) == false) {
					isWaittimeValid = false;
					alert("Only numbers are allowed in wait time field!");
					break;
				}
			} else {
				document.getElementById(idOfWaitTimeEle).value = 0;
			}
			var compareUIEleId = rowCounter + "_7";
			var screenshotEleId = rowCounter + "_8";

			var compareUIEle = document.getElementById(compareUIEleId);
			var screenshotEle = document.getElementById(screenshotEleId);

			if (compareUIEle.value == "Y") {
				screenshotEle.value = "Y";
			}
		}

		if (isWaittimeValid && isScreenshotValid) {
			formEle.submit();
		}
	}

	function execute(id) {
		var nameList = id.split("___");
		document.getElementById("batchNameId").value = nameList[0];
		document.getElementById("parentReferencebatcNameId").value = nameList[1];
		document.getElementById("startExecutionFormId").submit();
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
			<c:if test='${excelUtilHomeFormBean.isInBenchmarkFlow == "N"}'>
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
			</c:if>

			<c:if
				test='${excelUtilHomeFormBean.excelSheetObj.excelSheetOpStatus == "UPDATESUCCESS"}'>
				<div class="panel panel-default">
					<div class="panel-body">
						<div class="form-group">
							<table>
								<tr>
									<td><img src="resources/images/Success.png" width="100"
										height="100" alt="Excel File"></td>
									<td style="padding: 7px;"><p>
											<font size="4" color="#04B404"><b>Test Suite
													${excelUtilHomeFormBean.excelSheetObj.excelSheetName} is
													updated!</b>
										</p>
										<p>
											<b><a
												href="downloadModifiedExcelFromUrl?excelName=${excelUtilHomeFormBean.excelSheetObj.excelSheetPath}"><u>Click
														here to download!</u></a></b>
										</p></td>
								</tr>
							</table>
						</div>
					</div>
				</div>
			</c:if>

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
				<input type="hidden" id="isInBenchmarkFlowId"
					name="isInBenchmarkFlow"
					value="${excelUtilHomeFormBean.isInBenchmarkFlow}"> <input
					type="hidden" id="parentReferencebatcNameIdNew"
					name="parentReferencebatcName"
					value="${excelUtilHomeFormBean.parentReferencebatcName}"> <input
					type="hidden" id="benchBatchNameIdNew" name="benchBatchName"
					value="${excelUtilHomeFormBean.benchBatchName}"> <input
					type="hidden" id="testDataPath" name="testDataPath" value="">
				<div class="panel panel-default">

					<div class="panel-heading">
						<font color="#2a6496" face="verdana" size="5px"> TEST SUITE
							NAME </font>
					</div>
					<div class="panel-body">
						<div class="form-group">
							<table>
								<tr>
									<td><img src="resources/images/test.jpg" width="100"
										height="100" alt="Excel File"></td>
									<td style="padding-left: 10px;"><p>
											<font size="3" color="#428bca"> <b>${fn:substringBefore(excelUtilHomeFormBean.excelSheetObj.excelSheetName, '.xls')}</b>
												<%-- <b>${excelUtilHomeFormBean.excelSheetObj.excelSheetName} --%>
												&nbsp;</b>
											</font>
										</p>
										<table>
											<tr>
												<c:choose>
													<c:when
														test='${excelUtilHomeFormBean.isInBenchmarkFlow == "Y"}'>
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
																	id="${excelUtilHomeFormBean.benchBatchName}___${excelUtilHomeFormBean.parentReferencebatcName}"
																	name="Execute" value="Execute"
																	onclick="execute(this.id)" />
															</div></td>
													</c:when>
													<c:otherwise>
														<c:if test='${excelUtilHomeFormBean.isMacroInd == "Y"}'>
															<td><div style="padding: 1.5px;">
																	<input type="submit"
																		class="btn btn-lg btn-success btn-block"
																		id="Macro Excel" name="Macro Test Case"
																		value="Macro Test Case"
																		onclick="changeAction('MACROEXCEL')" />
																</div></td>
															<td><div style="padding: 1.5px;">
																	<input type="submit"
																		class="btn btn-lg btn-success btn-block"
																		id="Modify Excel" name="Modify Test Case"
																		value="Modify Test Case"
																		onclick="changeAction('MODIFYEXCEL')" />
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
																		value="Batch Update"
																		onclick="changeAction('REPLACEEXCEL')" />
																</div></td>
														</c:if>
													</c:otherwise>
												</c:choose>
											</tr>
										</table></td>
								</tr>
							</table>
						</div>
					</div>
				</div>
			</form>

			<div class="panel panel-default">
				<div class="panel-heading"
					style="background-color: #E5E5E5 !important;"
					id="${excelUtilHomeFormBean.excelSheetObj.excelSheetName}">
					<font color="#2a6496" size="4px"><b>TEST CASE</b></font>
				</div>

				<div class="panel-body">
					<div id="excelTabDivId">
						<c:forEach
							items="${excelUtilHomeFormBean.excelSheetObj.tabNameList}"
							var="excelTabName" varStatus="excelTabNamesCount">

							<div
								style="position: relative; float: left; padding: 4px; width: 48%; height: 44px;">
								<div
									style="position: relative; float: left; padding: 4px; width: 100%; height: 40px; border: 4px solid green;"
									onmouseover="this.style.background='LimeGreen';"
									onmouseout="this.style.background='white';">
									<a
										href="getTabData?tabName=${excelTabName}&excelPath=${excelUtilHomeFormBean.excelSheetObj.excelSheetPath}&excelSheetName=${excelUtilHomeFormBean.excelSheetObj.excelSheetName}&isInBenchmarkFlow=${excelUtilHomeFormBean.isInBenchmarkFlow}&benchBatchName=${excelUtilHomeFormBean.benchBatchName}&parentReferencebatcName=${excelUtilHomeFormBean.parentReferencebatcName}">
										<div style="position: relative; float: left; width: 12.5%;">
											<img src="resources/images/test1.PNG" height="25px"
												width="90%" style="cursor: pointer; top: 50%; left: 50%;">
										</div>
										<div
											style="padding: 2px; position: relative; float: left; padding-left: 2px; width: 75%;">
											<font color="black" size="3">&nbsp;${excelTabName}</font>
										</div>
									</a>
								</div>
							</div>
						</c:forEach>
					</div>
				</div>
			</div>

			<c:if
				test="${fn:length(excelUtilHomeFormBean.excelSheetObj.excelTabObjList) gt 0}">
				<form:form method="post" action="saveExcelFile"
					modelAttribute="excelUtilHomeFormBean"
					commandName="excelUtilHomeFormBean" id="modifyExcelSheetFormId">
					<form:hidden path="excelSheetObj.excelSheetName"
						id="excelSheetNameId" />
					<form:hidden path="isInBenchmarkFlow" id="isInBenchmarkFlowId" />
					<form:hidden path="benchBatchName" id="benchBatchNameId" />
					<form:hidden path="parentReferencebatcName"
						id="parentReferencebatcName" />
					<form:hidden path="excelSheetObj.excelSheetPath"
						id="excelSheetPathId" />
					<form:hidden path="excelSheetObj.excelModified"
						id="excelModifiedId" />
					<div class="panel panel-default">
						<div class="panel-heading"
							style="background-color: #E5E5E5 !important;">
							<font color="#2a6496" size="3px"> <b>TEST CASE</b>
							</font>
						</div>

						<div class="panel-body">
							<c:forEach
								items="${excelUtilHomeFormBean.excelSheetObj.excelTabObjList}"
								var="excelTabObj" varStatus="excelTabObjCount">
								<div
									style="width: 100%; padding-left: 1%; padding-top: 3%; overflow-x: scroll; overflow-y: scroll;"
									class="testCaseDiv">
									<form:hidden
										path="excelSheetObj.excelTabObjList[${excelTabObjCount.index}].tabName" />
									<div style="width: 99%; height: 175px;">
										<table border="1" style="width: 100%;">
											<c:forEach items="${excelTabObj.rowObjList}"
												var="excelTabRowObjFrist"
												varStatus="excelTabRowObjCountFirst">
												<c:if test="${excelTabRowObjCountFirst.index le 7}">
													<tr>
														<c:forEach items="${excelTabRowObjFrist.cellValues}"
															var="excelCellObjFirst"
															varStatus="excelCellObjCountFirst">
															<c:if test="${excelCellObjCountFirst.index le 1}">
																<c:if test="${excelCellObjCountFirst.index eq 0}">
																	<td
																		style="padding: 2px; padding-left: 7px; background-color: #E6E6FA">
																		<font style="size: 2px;"><b>${excelCellObjFirst.cellValue}</b></font>
																	</td>
																</c:if>
																<c:if test="${excelCellObjCountFirst.index eq 1}">
																	<td style="padding: 2px; padding-left: 7px;"><font
																		style="size: 2px;"><b>${excelCellObjFirst.cellValue}</b></font>
																	</td>
																</c:if>
															</c:if>
														</c:forEach>
													</tr>
												</c:if>
											</c:forEach>
										</table>
									</div>
								</div>
							</c:forEach>

							<c:forEach
								items="${excelUtilHomeFormBean.excelSheetObj.excelTabObjList}"
								var="excelTabObj" varStatus="excelTabObjCount">
								<div style="width: 100%; padding-left: 1%; padding-top: 3%;"
									class="testCaseDiv">
									<div
										style="width: 99%; overflow-x: scroll; overflow-y: auto; border-style: solid; border-width: medium;">
										<table border="1" style="border-collapse: collapse;"
											id="modifyTestCaseTable">
											<thead
												style="background-color: #E6E6FA; position: relative; top: 0px;">
												<tr>
													<c:forEach items="${excelTabObj.rowObjList}"
														var="excelTabRowObjHeader"
														varStatus="excelTabRowObjCountHeader">
														<c:if test="${excelTabRowObjCountHeader.index eq 8}">
															<c:forEach items="${excelTabRowObjHeader.cellValues}"
																var="excelCellObjHeader"
																varStatus="excelCellObjCountHeader">
																<th style="padding: 2px;"><font size="2">${excelCellObjHeader.cellValue}</font></th>
															</c:forEach>
															<th style="padding: 2px;"><font size="2">Operations</font></th>
														</c:if>
													</c:forEach>
												</tr>
											</thead>
											<tbody>
												<c:forEach items="${excelTabObj.rowObjList}"
													var="excelTabRowObj" varStatus="excelTabRowObjCount">
													<c:if test="${excelTabRowObjCount.index le 7}">
														<tr>
															<c:forEach items="${excelTabRowObj.cellValues}"
																var="excelCellObj" varStatus="excelCellObjCount">
																<form:hidden
																	id="${excelTabRowObjCount.index}${excelCellObjCount.index}"
																	path="excelSheetObj.excelTabObjList[${excelTabObjCount.index}].rowObjList[${excelTabRowObjCount.index}].cellValues[${excelCellObjCount.index}].cellValue"
																	value="${excelCellObj.cellValue}" class="form-control" />
															</c:forEach>
														</tr>
													</c:if>

													<c:if test="${excelTabRowObjCount.index eq 8}">
														<c:forEach items="${excelTabRowObj.cellValues}"
															var="excelCellObj" varStatus="excelCellObjCount">
															<form:hidden
																id="${excelTabRowObjCount.index}${excelCellObjCount.index}"
																path="excelSheetObj.excelTabObjList[${excelTabObjCount.index}].rowObjList[${excelTabRowObjCount.index}].cellValues[${excelCellObjCount.index}].cellValue"
																value="${excelCellObj.cellValue}" class="form-control" />
														</c:forEach>
													</c:if>
													<c:if test="${excelTabRowObjCount.index gt 8}">
														<tr>
															<c:forEach items="${excelTabRowObj.cellValues}"
																var="excelCellObj" varStatus="excelCellObjCount">
																<td style="padding: 2px;"><c:choose>
																		<c:when test="${excelCellObjCount.index eq 0}">
																			<form:select
																				id="${excelTabRowObjCount.index}_${excelCellObjCount.index}"
																				path="excelSheetObj.excelTabObjList[${excelTabObjCount.index}].rowObjList[${excelTabRowObjCount.index}].cellValues[${excelCellObjCount.index}].cellValue"
																				value="${excelCellObj.cellValue}"
																				class="cellInputClass">
																				<form:options
																					items="${excelUtilHomeFormBean.excelSheetObj.keywordList}" />
																			</form:select>
																		</c:when>

																		<c:otherwise>
																			<c:choose>
																				<c:when
																					test="${excelCellObjCount.index gt 6 && excelCellObjCount.index lt 10}">
																					<c:if test="${excelCellObjCount.index eq 7}">
																						<form:select
																							id="${excelTabRowObjCount.index}_${excelCellObjCount.index}"
																							path="excelSheetObj.excelTabObjList[${excelTabObjCount.index}].rowObjList[${excelTabRowObjCount.index}].cellValues[${excelCellObjCount.index}].cellValue"
																							value="${excelCellObj.cellValue}"
																							class="cellInputClass"
																							onchange="changeTakeScreenshot(this.id);">
																							<form:options
																								items="${excelUtilHomeFormBean.excelSheetObj.booleanKeywordList}" />
																						</form:select>
																					</c:if>
																					<c:if test="${excelCellObjCount.index eq 8}">
																						<form:select
																							id="${excelTabRowObjCount.index}_${excelCellObjCount.index}"
																							path="excelSheetObj.excelTabObjList[${excelTabObjCount.index}].rowObjList[${excelTabRowObjCount.index}].cellValues[${excelCellObjCount.index}].cellValue"
																							value="${excelCellObj.cellValue}"
																							class="cellInputClass"
																							onchange="changeCompareUI(this.id);">
																							<form:options
																								items="${excelUtilHomeFormBean.excelSheetObj.booleanKeywordList}" />
																						</form:select>
																					</c:if>
																					<c:if test="${excelCellObjCount.index eq 9}">
																						<form:select
																							id="${excelTabRowObjCount.index}_${excelCellObjCount.index}"
																							path="excelSheetObj.excelTabObjList[${excelTabObjCount.index}].rowObjList[${excelTabRowObjCount.index}].cellValues[${excelCellObjCount.index}].cellValue"
																							value="${excelCellObj.cellValue}"
																							class="cellInputClass">
																							<form:options
																								items="${excelUtilHomeFormBean.excelSheetObj.booleanKeywordList}" />
																						</form:select>
																					</c:if>
																				</c:when>
																				<c:otherwise>
																					<c:choose>
																						<c:when test="${excelCellObjCount.index eq 3}">
																							<form:input
																								id="${excelTabRowObjCount.index}_${excelCellObjCount.index}"
																								path="excelSheetObj.excelTabObjList[${excelTabObjCount.index}].rowObjList[${excelTabRowObjCount.index}].cellValues[${excelCellObjCount.index}].cellValue"
																								value="${excelCellObj.cellValue}"
																								class="cellInputClass"
																								onblur="changingXpath(this.id);" />
																						</c:when>
																						<c:otherwise>
																							<form:input
																								id="${excelTabRowObjCount.index}_${excelCellObjCount.index}"
																								path="excelSheetObj.excelTabObjList[${excelTabObjCount.index}].rowObjList[${excelTabRowObjCount.index}].cellValues[${excelCellObjCount.index}].cellValue"
																								value="${excelCellObj.cellValue}"
																								class="cellInputClass" />
																						</c:otherwise>
																					</c:choose>
																				</c:otherwise>
																			</c:choose>
																		</c:otherwise>
																	</c:choose>
															</c:forEach>
															<td style="padding: 2px;"><input type="button"
																name="Add" value="Add"
																id="addButton_${excelTabRowObjCount.index}"
																class="addButtonClass"
																onclick="insertRowInTable(this.id);" /> <input
																type="button" name="Delete" value="Delete"
																id="deleteButton_${excelTabRowObjCount.index}"
																onclick="delRowInTable(this.id);"
																class="deleteButtonClass" /></td>
														</tr>
													</c:if>
												</c:forEach>
											</tbody>
										</table>
									</div>
									<br> <br>
								</div>
							</c:forEach>
						</div>
						<br> <input type="button"
							class="btn btn-lg btn-success btn-block"
							id="saveExcelChangesButtonId" name="SAVE CHANGES"
							value="SAVE CHANGES" onclick="saveExcelChanges();">
					</div>
				</form:form>
			</c:if>
		</div>
	</div>
	<form name="startExecution" id="startExecutionFormId"
		action="reRunBenchBatch">
		<input type="hidden" name="benchBatchName" id="batchNameId"> <input
			type="hidden" name="parentReferencebatcName"
			id="parentReferencebatcNameId">

	</form>
	<div class="footer">
		<div class="footer-title">
			<p class="text-center">&copy; 2016 Capgemini Company Confidential</p>
		</div>
	</div>
</body>
</html>