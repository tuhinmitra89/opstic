<!DOCTYPE html><%@ taglib prefix="form"
	uri="http://www.springframework.org/tags/form"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<%@ page session="true"%>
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
	function selectAllCheckBox2() {
		var rowCheckBoxes = document
				.getElementsByClassName("rowSelectCheckBoxClass");
		var rowCheckBoxesNo = rowCheckBoxes.length;

		if (document.getElementById("selectAllRowCheckBoxId").checked == true) {
			for (var counter = 0; counter < rowCheckBoxesNo; counter++) {
				var id = "rowSelectCheckBoxClass_" + counter;
				document.getElementById(id).checked = true;
			}
		} else {
			for (var counter = 0; counter < rowCheckBoxesNo; counter++) {
				var id = "rowSelectCheckBoxClass_" + counter;
				document.getElementById(id).checked = false;
			}
		}
	}

	function checkSelectAllStatus(elementId) {
		var isChecked = document.getElementById(elementId).checked;
		var isSelectAllChecked = document
				.getElementById("selectAllRowCheckBoxId").checked;
		if ((!isChecked) && (isSelectAllChecked)) {
			document.getElementById("selectAllRowCheckBoxId").checked = false;
		} else if ((isChecked) && (!isSelectAllChecked)) {
			var indicator = true;
			var rowCheckBoxes = document
					.getElementsByClassName("rowSelectCheckBoxClass");
			var rowCheckBoxesNo = rowCheckBoxes.length;

			for (var counter = 0; counter < rowCheckBoxesNo; counter++) {
				var id = "rowSelectCheckBoxClass_" + counter;
				var isCheckedTwo = document.getElementById(id).checked;
				if (!isCheckedTwo) {
					indicator = false;
					break;
				}
			}
			if (indicator) {
				document.getElementById("selectAllRowCheckBoxId").checked = true;
			}
		}
	}

	function activateInputField(id) {
		var idStr = "columnSelectionValueInput_" + id;
		var isTicked = document.getElementById(id).checked;
		if (isTicked) {
			document.getElementById(idStr).readOnly = false;
		} else {
			document.getElementById(idStr).value = "";
			document.getElementById(idStr).readOnly = true;
		}
	}

	function activateTakeScreenshotCheckboxField(id) {
		var idStr = "columnSelectionValueInput_" + id;
		var isTicked = document.getElementById(id).checked;
		if (isTicked) {
			document.getElementById(idStr).disabled = false;
		} else {
			if (document.getElementById("7").checked
					&& document.getElementById("columnSelectionValueInput_7").value == "Y") {
				document.getElementById(id).checked = true;
				alert("Value should be in sync with compare ui");
			} else {
				document.getElementById(idStr).value = "";
				document.getElementById(idStr).disabled = true;
			}
		}
	}

	function activateCompareUIField(id) {
		var idStr = "columnSelectionValueInput_" + id;
		var isTicked = document.getElementById(id).checked;
		if (isTicked) {
			document.getElementById(idStr).disabled = false;
		} else {
			if (document.getElementById("8").checked
					&& document.getElementById("columnSelectionValueInput_8").value == "N") {
				document.getElementById(id).checked = true;
				document.getElementById(idStr).value = "N";
				alert("Value should be in sync with take screenshot");
			} else {
				document.getElementById(idStr).value = "";
				document.getElementById(idStr).disabled = true;
			}
		}
	}

	function activateCheckboxField(id) {
		var idStr = "columnSelectionValueInput_" + id;
		var isTicked = document.getElementById(id).checked;
		if (isTicked) {
			document.getElementById(idStr).disabled = false;
		} else {
			document.getElementById(idStr).value = "";
			document.getElementById(idStr).disabled = true;
		}
	}

	function checkIfSelectedFieldsHaveValue() {
		var columnElements = document
				.getElementsByClassName("columnSelectionCheckBoxClass");
		var noOfColumns = columnElements.length;

		for (var counter = 0; counter < noOfColumns; counter++) {
			var getId = columnElements[counter].id;
			if (document.getElementById(getId).checked) {
				var inputId = "columnSelectionValueInput_" + getId;
				if (document.getElementById(inputId).value.length == 0) {
					return false;
				}
			}
		}
		return true;
	}

	function checkForm() {

		var rowCheckBoxes = document
				.getElementsByClassName("rowSelectCheckBoxClass");
		var rowCheckBoxesNo = rowCheckBoxes.length;
		var isOneRwoCheckBoxSelected = false;

		for (var counter = 0; counter < rowCheckBoxesNo; counter++) {
			var id = "rowSelectCheckBoxClass_" + counter;
			if (document.getElementById(id).checked) {
				isOneRwoCheckBoxSelected = true;
				break;
			}
		}

		var colCheckBoxes = document
				.getElementsByClassName("columnSelectionCheckBoxClass");
		var colCheckBoxesNo = colCheckBoxes.length;
		var isOneColumnCheckBoxSelected = false;

		for (var counterTwo = 0; counterTwo < colCheckBoxesNo; counterTwo++) {
			if (document.getElementById(counterTwo).checked) {
				isOneColumnCheckBoxSelected = true;
				break;
			}
		}

		if ((!isOneColumnCheckBoxSelected) || (!isOneRwoCheckBoxSelected)) {
			alert("Select at least one column and one excel row to proceed!");
		} else {
			if (checkIfSelectedFieldsHaveValue()) {

				var compareUICheckBoxId = "7";
				var compareUIEleCheckBox = document
						.getElementById(compareUICheckBoxId);

				var compareUIInputId = "columnSelectionValueInput_7";
				var compareUIEleInput = document
						.getElementById(compareUIInputId);

				var takeScrnShotCheckBoxId = "8";
				var takeScrnShotIdCheckBox = document
						.getElementById(takeScrnShotCheckBoxId);

				var takeScrnShotId = "columnSelectionValueInput_8";
				var takeScrnShotEle = document.getElementById(takeScrnShotId).value;

				if (compareUICheckBoxId.checked
						&& compareUIEleInput.value == "Y") {
					takeScrnShotIdCheckBox.checked = true;
					takeScrnShotEle.disabled = true;
					takeScrnShotEle.value = "Y";
				}

				if (takeScrnShotIdCheckBox.checked
						&& takeScrnShotEle.value == "N") {
					compareUICheckBoxId.checked = true;
					compareUIEleInput.compareUIEleInput.value = "N";
				}

				var xpathElement = document.getElementById(3);
				if (xpathElement.checked) {
					var objectKeyElement = document.getElementById(10);
					if (objectKeyElement.checked) {
						var waittimecheckbox = document.getElementById("5");
						if (waittimecheckbox.checked) {
							var waittimefieldvalue = document
									.getElementById("columnSelectionValueInput_5").value;
							if ((/^\d+$/.test(waittimefieldvalue)) == false) {
								alert("Only numbers are allowed in wait time field!");
							} else {
								document.getElementById(
										"updateExcelSheetFormId").submit();
							}
						} else {
							document.getElementById("updateExcelSheetFormId")
									.submit();
						}

					} else {
						alert("You need to change object key alongwith xpath!");
					}
				} else {
					var waittimecheckbox = document.getElementById("5");
					if (waittimecheckbox.checked) {
						var waittimefieldvalue = document
								.getElementById("columnSelectionValueInput_5").value;
						if ((/^\d+$/.test(waittimefieldvalue)) == false) {
							alert("Only numbers are allowed in wait time field!");
						} else {
							document.getElementById("updateExcelSheetFormId")
									.submit();
						}
					} else {
						document.getElementById("updateExcelSheetFormId")
								.submit();
					}
				}
			} else {
				alert("Enter all Selected values!");
			}
		}
	}

	function checkKeyword() {
		var keyword = document.getElementById("searchKeywordId").value;
		if (keyword.trim().length > 0) {
			document.getElementById("searchKeywordFormId").submit();
		} else {
			alert("Enter a keyword to proceed!");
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

	function changeTakescreenshot() {

		var compareUICheckBoxId = "7";
		var takeScreenshotCheckboxId = "8";

		var takeScreenshotInputId = "columnSelectionValueInput_8";
		var compareUIInputId = "columnSelectionValueInput_7";

		var comapreUIInputEle = document.getElementById(compareUIInputId);
		var takeScreenshotInputEle = document
				.getElementById(takeScreenshotInputId);

		if (comapreUIInputEle.value == "") {
			alert("Please select a proper value for compare ui!");
		} else {
			if (comapreUIInputEle.value == "Y") {
				document.getElementById(takeScreenshotCheckboxId).checked = true;
				takeScreenshotInputEle.disabled = false;
				takeScreenshotInputEle.value = "Y";
			}
		}
	}

	function changeCompareUI() {

		var compareUICheckBoxId = "7";
		var takeScreenshotCheckboxId = "8";

		var takeScreenshotInputId = "columnSelectionValueInput_8";
		var compareUIInputId = "columnSelectionValueInput_7";

		var takeScreenshotInputEle = document
				.getElementById(takeScreenshotInputId);
		var compareUIInputEle = document.getElementById(compareUIInputId);

		if (takeScreenshotInputEle.value == "") {
			alert("Please select a proper value for take screenshot!");
		} else if (takeScreenshotInputEle.value == "N") {
			//if(document.getElementById(compareUICheckBoxId).checked == false){
			document.getElementById("7").checked = true;
			compareUIInputEle.disabled = false;
			compareUIInputEle.value = "N";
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

			<c:if test='${excelSheetObj.excelSheetOpStatus == "UPDATESUCCESS"}'>
				<div class="panel panel-default">
					<div class="panel-body">
						<div class="form-group">
							<table>
								<tr>
									<td><img src="resources/images/Success.png" width="100"
										height="100" alt="Excel File"></td>
									<td style="padding: 7px;"><p>
											<font size="4" color="#04B404"><b>Test Suite
													${excelSheetObj.excelSheetName} is updated!</b>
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

			<form action="excelAction" method="post" name="excelActionForm"
				id="excelActionFormId">
				<input type="hidden" id="excelActionTypeId" name="excelActionType">
				<input type="hidden" id="excelPathId" name="excelPath"
					value="${excelSheetObj.excelSheetPath}"> <input
					type="hidden" id="isInBenchmarkFlowId" name="isInBenchmarkFlow"
					value="${excelUtilHomeFormBean.isInBenchmarkFlow}"> <input
					type="hidden" id="parentReferencebatcNameIdNew"
					name="parentReferencebatcName"
					value="${excelUtilHomeFormBean.parentReferencebatcName}"> <input
					type="hidden" id="benchBatchNameIdNew" name="benchBatchName"
					value="${excelUtilHomeFormBean.benchBatchName}">
					<input type="hidden" id="testDataPath" name="testDataPath"
						value="">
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
											<font size="4" color="#428bca"> <b>Test Suite Name : ${fn:substringBefore(excelSheetObj.excelSheetName, '.xls')}
													&nbsp;</b>
											</font>
										</p>
										<table>
											<tr>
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
											</tr>
										</table></td>
								</tr>
							</table>
						</div>
					</div>
				</div>
			</form>

			<form name="searchKeywordForm" action="searchKeywordInTabs"
				id="searchKeywordFormId" method="post">
				<input type="hidden" name="excelPath" id="excelPathId"
					value="${excelSheetObj.excelSheetPath}">
				<div class="panel panel-default">
					<div class="panel-heading">
						<font color="#2a6496" face="verdana" size="5px"> SEARCH
							KEYWORD</font>
					</div>
					<div class="panel-body">
						<div class="form-group">
							<table>
								<tr>
									<td><img src="resources/images/searchExcelIcon.png"
										width="100" height="100" alt="Excel File"></td>

									<td><div style="padding: 10px;">
											<input type="text" name="searchKeyword" id="searchKeywordId"
												class="form-control" size="180"
												placeholder="Enter the keyword you want to search.">
											<br> <input type="button" name="Search" value="Search"
												class="btn btn-lg btn-success btn-block"
												onclick="checkKeyword();">
										</div></td>
								</tr>
								<tr>
									<td></td>
									<td><div>
											<font color="red" size="2"><b>${excelSheetObj.errorStatus}</b></font>
										</div></td>
								</tr>
							</table>
						</div>
					</div>

				</div>
			</form>

			<c:if test="${excelSheetObj.noOfSearchResults != 0 }">
				<form:form method="post" action="updateExcelSheet"
					modelAttribute="excelSheetObj" commandName="excelSheetObj"
					id="updateExcelSheetFormId">
					<form:hidden path="excelSheetName" id="excelSheetNameId" />
					<form:hidden path="excelSheetPath" id="excelSheetPathId" />
					<form:hidden path="excelModified" id="excelModifiedId" />
					<div class="panel panel-default">
						<div class="panel-heading"
							style="background-color: #E5E5E5 !important;">
							<font color="#2a6496" face="verdana" size="5px">SEARCH
								RESULTS</font>
						</div>
						<div class="panel-body" style="">
							<div style="padding: 5px;">
								<font size="4" color="#428bca"><b>* SELECT THE
										COLUMN(S) TO EDIT:</b></font> <br> <br>
								<table>
									<c:forEach items="${excelSheetObj.excelUpdateCellObjList}"
										var="excelUpdateCellObj" varStatus="excelUpdateCellObjCounter">
										<tr>
											<form:hidden name="cellCounter"
												path="excelUpdateCellObjList[${excelUpdateCellObjCounter.index}].cellCounter" />
											<td style="padding: 2px;"><c:choose>
													<c:when
														test="${excelUpdateCellObjCounter.index gt 6 && excelUpdateCellObjCounter.index lt 10}">
														<c:if test="${excelUpdateCellObjCounter.index eq 7}">
															<form:checkbox style="width: 20px;height: 20px;"
																class="columnSelectionCheckBoxClass"
																path="excelUpdateCellObjList[${excelUpdateCellObjCounter.index}].isSelected"
																id="${excelUpdateCellObjCounter.index}" value="YES"
																onclick="activateCompareUIField(this.id);"></form:checkbox>
														</c:if>
														<c:if test="${excelUpdateCellObjCounter.index eq 8}">
															<form:checkbox style="width: 20px;height: 20px;"
																class="columnSelectionCheckBoxClass"
																path="excelUpdateCellObjList[${excelUpdateCellObjCounter.index}].isSelected"
																id="${excelUpdateCellObjCounter.index}" value="YES"
																onclick="activateTakeScreenshotCheckboxField(this.id);"></form:checkbox>
														</c:if>
														<c:if test="${excelUpdateCellObjCounter.index eq 9}">
															<form:checkbox style="width: 20px;height: 20px;"
																class="columnSelectionCheckBoxClass"
																path="excelUpdateCellObjList[${excelUpdateCellObjCounter.index}].isSelected"
																id="${excelUpdateCellObjCounter.index}" value="YES"
																onclick="activateCheckboxField(this.id);"></form:checkbox>
														</c:if>
													</c:when>
													<c:otherwise>
														<c:choose>
															<c:when test="${excelUpdateCellObjCounter.index eq 0}">
																<form:checkbox style="width: 20px;height: 20px;"
																	class="columnSelectionCheckBoxClass"
																	path="excelUpdateCellObjList[${excelUpdateCellObjCounter.index}].isSelected"
																	id="${excelUpdateCellObjCounter.index}" value="YES"
																	onclick="activateCheckboxField(this.id);"></form:checkbox>
															</c:when>
															<c:otherwise>
																<form:checkbox style="width: 20px;height: 20px;"
																	class="columnSelectionCheckBoxClass"
																	path="excelUpdateCellObjList[${excelUpdateCellObjCounter.index}].isSelected"
																	id="${excelUpdateCellObjCounter.index}" value="YES"
																	onclick="activateInputField(this.id);"></form:checkbox>
															</c:otherwise>
														</c:choose>
													</c:otherwise>
												</c:choose></td>
											<td>&nbsp;</td>
											<td width="20%"><font size="2" color="#428bca">${excelUpdateCellObj.cellName}</font></td>
											<td>&nbsp;</td>
											<td width="80%"><c:choose>
													<c:when test="${excelUpdateCellObjCounter.index eq 0}">
														<form:select class="form-control"
															id="columnSelectionValueInput_${excelUpdateCellObjCounter.index}"
															path="excelUpdateCellObjList[${excelUpdateCellObjCounter.index}].cellValue"
															disabled="true">
															<form:option value="" label="Select" />
															<c:forEach items="${excelSheetObj.keywordList}"
																var="keywordObj" varStatus="keywordObjCounter">
																<form:option value="${keywordObj}" label="${keywordObj}" />
															</c:forEach>
														</form:select>
													</c:when>
													<c:otherwise>
														<c:choose>
															<c:when
																test="${excelUpdateCellObjCounter.index gt 6 && excelUpdateCellObjCounter.index lt 10}">

																<c:if test="${excelUpdateCellObjCounter.index eq 7}">
																	<form:select class="form-control"
																		id="columnSelectionValueInput_${excelUpdateCellObjCounter.index}"
																		path="excelUpdateCellObjList[${excelUpdateCellObjCounter.index}].cellValue"
																		disabled="true" onchange="changeTakescreenshot();">
																		<form:option value="" label="Select" />
																		<form:option value="Y" label="Yes" />
																		<form:option value="N" label="No" />
																	</form:select>
																</c:if>

																<c:if test="${excelUpdateCellObjCounter.index eq 8}">
																	<form:select class="form-control"
																		id="columnSelectionValueInput_${excelUpdateCellObjCounter.index}"
																		path="excelUpdateCellObjList[${excelUpdateCellObjCounter.index}].cellValue"
																		disabled="true" onchange="changeCompareUI();">
																		<form:option value="" label="Select" />
																		<form:option value="Y" label="Yes" />
																		<form:option value="N" label="No" />
																	</form:select>
																</c:if>

																<c:if test="${excelUpdateCellObjCounter.index eq 9}">
																	<form:select class="form-control"
																		id="columnSelectionValueInput_${excelUpdateCellObjCounter.index}"
																		path="excelUpdateCellObjList[${excelUpdateCellObjCounter.index}].cellValue"
																		disabled="true">
																		<form:option value="" label="Select" />
																		<form:option value="Y" label="Yes" />
																		<form:option value="N" label="No" />
																	</form:select>
																</c:if>

															</c:when>
															<c:otherwise>
																<form:input class="form-control"
																	id="columnSelectionValueInput_${excelUpdateCellObjCounter.index}"
																	path="excelUpdateCellObjList[${excelUpdateCellObjCounter.index}].cellValue"
																	readonly="true"></form:input>
															</c:otherwise>
														</c:choose>
													</c:otherwise>
												</c:choose></td>
										</tr>
									</c:forEach>
								</table>
							</div>
							<br>
							<div style="width: 100%; padding-left: 1%;">
								<font size="2" color="#428bca"><b> NUMBER OF RESULT
										ROW(S) : ${excelSheetObj.noOfSearchResults}</b></font>
								<hr>
								<font color="red" face="verdana" size="1px"><b>*Tick
										the row(s) to edit in test case.</b></font>
								<div style="width: 100%; overflow-x: scroll; overflow-y: auto;">
									<table border="1"
										style="border-collapse: collapse; border-color: #428bca;">
										<tbody>
										<thead style="background-color: #E6E6FA;">
											<tr>
												<th style="padding: 2px;"><input type="checkbox"
													name="selectAllCheckBox" id="selectAllRowCheckBoxId"
													onclick="selectAllCheckBox2();"
													style="width: 15px; height: 15px;"></th>
												<th style="padding: 2px;"><font size="2">Test
														Case</font></th>
												<th style="padding: 2px;"><font size="2">Row No.</font></th>
												<th style="padding: 2px;"><font size="2">Keyword</font></th>
												<th style="padding: 2px;"><font size="2">Id of
														Element</font></th>
												<th style="padding: 2px;"><font size="2">Name</font></th>
												<th style="padding: 2px;" width="50px"><p
														align="center">
														<font size="2">XPath</font>
													</p></th>
												<th style="padding: 2px;"><p align="center">
														<font size="2">Data</font>
													</p></th>
												<th style="padding: 2px;"><font size="2">Wait
														Time</font></th>
												<th style="padding: 2px;"><p align="center">
														<font size="2">Descr.</font>
													</p></th>
												<th style="padding: 2px;"><font size="2">Compare
														UI</font></th>
												<th style="padding: 2px;"><font size="2">Take
														Screenshot</font></th>
												<th style="padding: 2px;"><font size="2">Failure</font></th>
												<th style="padding: 2px;"><p align="center">
														<font size="2">Object Key</font>
													</p></th>
												<th style="padding: 2px;"><font size="2">Comments</font></th>
										</thead>
										<c:forEach items="${excelSheetObj.excelTabRowList}"
											var="excelTabRowObj" varStatus="excelTabRowObjCount">
											<form:hidden
												path="excelTabRowList[${excelTabRowObjCount.index}].tabName" />
											<form:hidden
												path="excelTabRowList[${excelTabRowObjCount.index}].rowCount" />
											<form:hidden
												path="excelTabRowList[${excelTabRowObjCount.index}].totalColumns" />
											<tr>
												<td style="padding: 5px;"><form:checkbox
														style="width: 15px;height: 15px;"
														path="excelTabRowList[${excelTabRowObjCount.index}].isChanged"
														class="rowSelectCheckBoxClass"
														id="rowSelectCheckBoxClass_${excelTabRowObjCount.index}"
														value="YES" onclick="checkSelectAllStatus(this.id);" /></td>
												<td style="padding: 5px;">${excelTabRowObj.tabName}</td>
												<td style="padding: 5px;">${excelTabRowObj.rowCount}</td>
												<c:forEach items="${excelTabRowObj.cellValues}"
													var="excelCellObj" varStatus="excelCellObjCount">
													<c:choose>
														<c:when
															test="${excelCellObjCount.index eq 3 || excelCellObjCount.index eq 10}">
															<td style="padding: 5px;">
																<div
																	style="width: 550px; word-break: break-all; word-wrap: break-word;">${excelCellObj.cellValue}</div>
															</td>
														</c:when>
														<c:otherwise>
															<td style="padding: 5px;">${excelCellObj.cellValue}</td>
														</c:otherwise>
													</c:choose>

												</c:forEach>
											</tr>
										</c:forEach>
										</tbody>
									</table>
									<br> <br> <br>
								</div>
							</div>
						</div>
						<br> <input type="button"
							class="btn btn-lg btn-success btn-block"
							id="saveExcelChangesButtonId" name="SAVE CHANGES"
							value="SAVE CHANGES" onclick="checkForm();">
					</div>
				</form:form>
			</c:if>
		</div>
	</div>
	<div class="footer">
		<div class="footer-title">
			<p class="text-center">&copy; 2016 Capgemini Company Confidential</p>
		</div>
	</div>
</body>
</html>