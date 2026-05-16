<!DOCTYPE html>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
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
<!-- Page styles -->
<!-- <link type='text/css' href='resources/css/demo.css' rel='stylesheet' media='screen' />
	Contact Form CSS files
	<link type='text/css' href='resources/css/basic.css' rel='stylesheet' media='screen' /> -->
<script src="resources/js/jquery.js"></script>
<script src="resources/js/html5shiv.js"></script>

<script src="resources/js/i18n/grid.locale-en.js" type="text/javascript"></script>
<script src="resources/js/jquery.jqGrid.min.js" type="text/javascript"></script>
<link href="resources/css/bootstrap/css/bootstrap.css" rel="stylesheet">
<!-- Custom styles for this template -->
<link href="resources/css/style.css" rel="stylesheet">

<script src="resources/js/bootstrap/js/bootstrap.min.js"></script>
<script src="resources/js/main.js"></script>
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
						<div class="col-md-1"></div>
						<div class="col-md-3"></div>
					</div>
				</div>
			</div>
			<div class="sub-header-navbar">
				<div class="container">
					<ul class="navbar-menu">
						<li><a href="home"><spring:message code="label.home" /></a></li>
						<li><a href="excelUtilHome">Utilities</a></li>
						<c:if test="${sessionScope.authenticated_user_role == 'ADMIN'}">
							<li><a href="listUser">User</a></li>
							<li class="active"><a href="#"><spring:message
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
							<li class="active"><a href="#"><spring:message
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

		<div class="container content">
			<div class="infoGraphicContainer">
				<p class="title">OPTIK EXECUTION STATISTICS</p>
				<div class="row">
					<div class="col-md-3">
						<div class="infoGraphicItem yellow">
							<div class="infoGraphicHeader">
								<font size="2">BATCHES IN PROGRESS</font>
							</div>
							<div id="batchesRunningDivId"
								style="height: 100%; padding-top: 35%;"></div>
						</div>
					</div>
					<div class="col-md-3">
						<div class="infoGraphicItem blue">
							<div class="infoGraphicHeader">
								<font size="2">TEST CASE EXECUTION IN PROGRESS</font>
							</div>
							<div id="testCasesRunningDivId"
								style="height: 75%; padding-top: 35%;"></div>
						</div>
					</div>
					<div class="col-md-3">
						<div class="infoGraphicItem orange">
							<div class="infoGraphicHeader">
								<font size="2">TEST CASES EXECUTED</font>
							</div>
							<div id="completionRateDivId"
								style="height: 75%; padding-top: 35%;"></div>

						</div>
					</div>
					<div class="col-md-3">
						<div class="infoGraphicItem green">
							<div class="infoGraphicHeader">
								<font size="2">PASS PERCENTAGE</font>
							</div>
							<div id="successRateDivId" style="height: 75%; padding-top: 35%;">

							</div>

						</div>
					</div>
				</div>
				<br>
				<ul class="nav nav-tabs">
					<li id="DashBoardHomeLiId"><a href="" data-toggle="tab"
						id="dashBoardHomeTab" onclick="goBackToMainPage()">DashBoard
							Home</a></li>
					<li style="align: right;" id="consolidatedBatch"><a
						href="viewConsolidatedBatch" data-toggle="tab"
						onclick="submitConsolidatedBatchForm();">Consolidated Batches</a></li>
				</ul>

				<form action="results" method="get" name="dashBoardHomeForm"
					id="dashBoardHomeFormId"></form>
				<form action="viewConsolidatedBatch" method="get"
					name="viewConsolidated" id="submitConsolidatedBatchFormId"></form>
					
					<form action="downloadConsolidatedBatch" method="post"
					name="downloadConsolidatedBatchForm" id="downloadConsolidatedBatchFormId">
					<input type="hidden" name="batchName" id="batchNameId">
					</form>

				<div class="tab-content" align="center">
					<div class="tab-pane active" id="consolidatedBatchTabPane">
						<div class="consolidatedBatchTabContainer"
							style="margin-left: 0px">
							<table class="consolidatedBatchTable"
								id="consolidatedBatchResultGrid"></table>
							<form action="downloadConsolidatedBatch" method="post"
								name="downloadConsolidatedBatch"
								id="downloadConsolidatedBatchFormId">
								<div id="mainContainer">

									<div id="middle-wrapper">
										<div class="panel panel-default">
											<div class="panel-heading">
												<font color="#2a6496" face="verdana" size="5px">CONSOLIDATED
													BATCH DETAILS</font>
											</div>
											<div class="panel-body">
												<table class="table table-bordered">
													<c:forEach items="${batchNameList}" var="batch">
														<tr>
															<td align="center"><p align="center"><font size="4" color="black"><b>${batch}</b></font></td>
															<td>
																<div class="form-group">
																	<div class="col-sm-offset--1 col-sm-4">
																		<a id="${batch}" onclick="downloadBatch(this.id);"
																			class="btn btn-lg btn-success btn-block">Download</a>
																	</div>
																</div>
															</td>
														</tr>
													</c:forEach>
												</table>
											</div>
										</div>
									</div>
								</div>
							</form>
						</div>
					</div>
				</div>
			</div>
		</div>

		<div class="footer">
			<div class="footer-title">
				<p class="text-center">&copy; 2016 Capgemini Company
					Confidential</p>
			</div>
		</div>
	</div>
	<script>
		function submitConsolidatedBatchForm() {
			document.getElementById("submitConsolidatedBatchFormId").submit();
		}

		function goBackToMainPage() {
			document.getElementById("dashBoardHomeFormId").submit();
		}
		
		function downloadBatch(batchName){
			document.getElementById("batchNameId").value = batchName;
			document.getElementById("downloadConsolidatedBatchFormId").submit();
		}

		function findCheckBoxStatus() {
			var batchNames = [];
			var grid = jQuery("#completedResultGrid");
			var ids = grid.jqGrid('getGridParam', 'selarrrow');
			if (ids.length > 0) {
				for (var count = 0; count < ids.length; count++) {
					var columns = [];
					var row = document.getElementById(ids[count]);
					columns = row.getElementsByTagName('td');
					var batchName = columns[2].getAttribute("title");
					batchNames.push(batchName);
				}
			}
			updateDelBatches(batchNames.toString());
		}

		function findCheckBoxStatus2() {
			var batchNames = [];
			var grid = jQuery("#inProgressResultGrid");
			var ids = grid.jqGrid('getGridParam', 'selarrrow');
			var table = document.getElementById("inProgressResultGrid");
			if (ids.length > 0) {
				for (var i = 0; i < ids.length; i++) {
					var columns = [];
					var count = ids[i];
					var row = table.rows[count];
					columns = row.getElementsByTagName('td');
					var batchName = columns[2].getAttribute("title");
					batchNames.push(batchName);
				}
			}
			updateDelBatches2(batchNames.toString());
		}

		function updateDelBatches(delBatchNames) {
			var ctx = "${pageContext.request.contextPath}";
			$
					.ajax({
						type : 'GET',
						url : ctx + '/getPostDelExecutedBatches/'
								+ delBatchNames,
						dataType : "text",
						contentType : "application/json; charset=utf-8",
						error : function() {
							alert("error");
							$("#completedResultGrid").trigger("reloadGrid");
							document.getElementById("messageDiv").innerHTML = "Row(s) could not be deleted.";
						},
						success : function(data) {
							$("#completedResultGrid").trigger("reloadGrid");
							document.getElementById("messageDiv").innerHTML = "Row(s) successfully deleted.";
						},
					});

			alert("Successfully Deleted");
			document.getElementById("delmodcompletedResultGrid").style.display = "none";
			window.location.reload();
		}

		function updateDelBatches2(delBatchNames) {

			var ctx = "${pageContext.request.contextPath}";
			$
					.ajax({
						type : 'GET',
						url : ctx + '/getPostDelExecutedBatches/'
								+ delBatchNames,
						dataType : "text",
						contentType : "application/json; charset=utf-8",
						error : function() {
							$("#inProgressResultGrid").trigger("reloadGrid");
							document.getElementById("messageDiv").innerHTML = "Row(s) could not be deleted.";
						},
						success : function(data) {
							$("#inProgressResultGrid").trigger("reloadGrid");
							document.getElementById("messageDiv").innerHTML = "Row(s) successfully deleted.";
						},
					});
			alert("Successfully Deleted");
			window.location.reload();
			document.getElementById("delmodinProgressResultGrid").style.display = "none";
		}

		$(window).on(
				"resize",
				function() {
					var newWidth = $("#completedTabPane").closest(".ui-jqgrid")
							.parent().width();
					$("#completedResultGrid").jqGrid("setGridWidth", newWidth,
							true);

					var newWidth = $("#inProgressTabPane")
							.closest(".ui-jqgrid").parent().width();
					$("#inProgressResultGrid").jqGrid("setGridWidth", newWidth,
							true);
				});
		function toggleResultDiv(obj) {
			if (obj && obj.id == 'completedTab') {
				$("#completedTabPane").show();
				$("#inProgressTabPane").hide();
				$("#completedTabLi").addClass("active");
				$("#inProgressTabLi").removeClass("active");
			} else {
				$("#completedTabPane").hide();
				$("#inProgressTabPane").show();
				$("#completedTabLi").removeClass("active");
				$("#inProgressTabLi").addClass("active");
			}
		}

		function extend(destination, source) {
			for ( var property in source)
				destination[property] = source[property];
			return destination;
		}

		var eventMatchers = {
			'HTMLEvents' : /^(?:load|unload|abort|error|select|change|submit|reset|focus|blur|resize|scroll)$/,
			'MouseEvents' : /^(?:click|dblclick|mouse(?:down|up|over|move|out))$/
		}
		var defaultOptions = {
			pointerX : 0,
			pointerY : 0,
			button : 0,
			ctrlKey : false,
			altKey : false,
			shiftKey : false,
			metaKey : false,
			bubbles : true,
			cancelable : true
		}

		function timedRefresh(timeoutPeriod) {
			setTimeout("location.reload(true);", timeoutPeriod * 1000);
		}
		function imageLinkFormatter(cellval, options, rowObject, icon,
				link_class) {
			var img = '<span class="ui-icon ' + icon + ' icon"><span/>';
			var ctx = "${pageContext.request.contextPath}";
			var batchName = rowObject.batchName;
			var batchType = rowObject.batchType;
			var link = '<a href="' + ctx + '/downloadResults?batchName='
					+ batchName + '"class="' + link_class + '" rel="'
					+ rowObject.id + '">' + img + '</a>';
			return link;
		}
		function imageLinkFormatterExcel(cellval, options, rowObject, icon,
				link_class) {
			var img = '<span class="ui-icon ' + icon + ' icon"><span/>';
			var ctx = "${pageContext.request.contextPath}";
			var batchName = rowObject.batchName;
			var executionType = rowObject.batchType;
			var link = '<a href="' + ctx + '/downloadExcelReport?batchName='
					+ batchName + '"class="' + link_class + '" rel="'
					+ rowObject.id + '">' + img + '</a>';
			if (executionType != "UI") {
				return link;
			} else {
				return '      N/A';
			}

		}
		function reRunFormatter(cellval, options, rowObject, icon, link_class) {
			var img = '<span class="ui-icon ' + icon + ' icon"><span/>';
			var ctx = "${pageContext.request.contextPath}";
			var batchId = rowObject.batchId;
			var batchName = rowObject.batchName;

			var link = '<a href="' + ctx + '/reRunBatch?batchId=' + batchId
					+ '"class="' + link_class + '" rel="' + rowObject.id + '">'
					+ img + '</a>';

			if (batchName.indexOf("_CBNCH") > 0) {
				return "N/A";
			} else {
				return link;
			}
		}

		//Create batch kill button.
		function killBatchButtonFormatter(cellval, options, rowObject, icon,
				link_class) {
			var img = '<span class="ui-icon ' + icon + ' icon"><span/>';
			var batchId = rowObject.batchId;
			var batchStatus = rowObject.batchStatus;

			var link = '<a onclick="killBatchById(' + batchId + ')" class="'
					+ link_class + '" rel="' + rowObject.id + '">' + img
					+ '</a>';
			if ((batchStatus == "NOT STARTED") || (batchStatus == "STARTED")
					|| (batchStatus == "RUNNING")) {
				return link;
			} else {
				return "N/A";
			}
		}

		//Confirmation and killing of batch by ajax call.
		function killBatchById(batchId) {
			var toDelete = confirm("Are you sure you want to kill?");
			if (toDelete) {
				var ctx = "${pageContext.request.contextPath}";
				$.ajax({
					type : 'GET',
					url : ctx + '/killBatch/' + batchId,
					dataType : "text",
					contentType : "application/json",
					success : function(data) {
						showKillFuncStatus(batchId, "COMPLETED");
						jQuery('#inProgressResultGrid').trigger('reloadGrid');
					},
				});
				showKillFuncStatus(batchId, "PROCESSING");
				jQuery('#inProgressResultGrid').trigger('reloadGrid');
			}
		}

		//Create button for test case kill.
		function killTestCaseButtonFormatter(cellval, options, rowObject, icon,
				link_class) {

			var batchId = rowObject.batchId;
			var testScriptName = rowObject.testScriptName;
			var consolidatedStatus = rowObject.consolidatedStatus;

			var img = '<span class="ui-icon ' + icon + ' icon"><span/>';
			var link = '<a onclick="killTestCaseName(' + batchId + ',\''
					+ testScriptName + '\')" class="' + link_class + '" rel="'
					+ rowObject.id + '">' + img + '</a>';
			if ((consolidatedStatus == "NOT STARTED")
					|| (consolidatedStatus == "RUNNING")
					|| (consolidatedStatus == "INITIALIZED")) {
				return link;
			} else {
				return "N/A";
			}
		}

		//Confirmation and killing of test case by name.
		function killTestCaseName(batchId, testScriptName) {
			var testCaseName_batchId = testScriptName + "_" + batchId;
			var toDelete = confirm("Are you sure you want to kill the selected test case?");
			if (toDelete) {
				var ctx = "${pageContext.request.contextPath}";
				$.ajax({
					type : 'GET',
					url : ctx + '/killTestCase/' + testCaseName_batchId,
					dataType : "text",
					contentType : "application/json",
					success : function(data) {
						showKillFuncStatus(batchId, "COMPLETED");
						jQuery('#inProgressResultGrid').trigger('reloadGrid');
					},
				});
				showKillFuncStatus(batchId, "PROCESSING");
				jQuery('#inProgressResultGrid').trigger('reloadGrid');
			}
		}

		//Create target browser kill button.
		function killTargetBrowserFormatter(cellval, options, rowObject, icon,
				link_class) {
			var img = '<span class="ui-icon ' + icon + ' icon"><span/>';
			var executionId = rowObject.executionId;
			var executionStatus = rowObject.exeStatus;
			var link = '<a onclick="killTargetBrowserByExecutionId('
					+ executionId + ')" class="' + link_class + '" rel="'
					+ rowObject.id + '">' + img + '</a>';
			if ((executionStatus == "NOT STARTED")
					|| (executionStatus == "STARTED")
					|| (executionStatus == "RUNNING")
					|| (executionStatus == "INITIALIZED")
					|| (executionStatus == "QUEUED")) {
				return link;
			} else {
				return "N/A";
			}
		}

		//Confirmation for killing target browser and killing target browser ajax call.
		function killTargetBrowserByExecutionId(executionId) {
			var toDelete = confirm("Are you sure you want to kill the selected target browser?");
			if (toDelete) {
				var ctx = "${pageContext.request.contextPath}";
				$.ajax({
					type : 'GET',
					url : ctx + '/killTargetBrowser/' + executionId,
					dataType : "text",
					contentType : "application/json",
					success : function(data) {
						showKillFuncStatus(executionId, "COMPLETED");
						jQuery('#inProgressResultGrid').trigger('reloadGrid');
					},
				});
				showKillFuncStatus(executionId, "PROCESSING");
				jQuery('#inProgressResultGrid').trigger('reloadGrid');
			}
		}

		function showKillFuncStatus(idNumber, status) {
			var parentNotifDiv = document.createElement("div");
			var parentNotifDivClass = document.createAttribute("class");
			parentNotifDivClass.value = "notification-parent";
			parentNotifDiv.setAttributeNode(parentNotifDivClass);
			var parentNotifDivId = document.createAttribute("id");
			parentNotifDivId.value = "notifId_" + idNumber + status;
			parentNotifDiv.setAttributeNode(parentNotifDivId);
			var childNotifDiv = document.createElement("div");
			var childNotifDivClass = document.createAttribute("class");
			childNotifDivClass.value = "notification-child";
			var childNotifDivStyle = document.createAttribute("style");
			childNotifDivStyle.value = "position: relative; height: 85px; width: 100%; background-color: #26B34B;";
			childNotifDiv.setAttributeNode(childNotifDivClass);
			var childNotifTextDiv = document.createElement("div");
			var childNotifTextDivClass = document.createAttribute("class");
			childNotifTextDivClass.value = "notification-text";
			childNotifTextDiv.setAttributeNode(childNotifTextDivClass);
			childNotifTextDiv.innerHTML = "<p>Status for kill request of execution id :"
					+ idNumber + " is : " + status + "</p>";
			childNotifDiv.appendChild(childNotifTextDiv);
			parentNotifDiv.appendChild(childNotifDiv);
			var notifContainer = document.getElementById("dashBoardNotifId");
			notifContainer.appendChild(parentNotifDiv);
			var idNo = "notifId_" + idNumber + status;
			setTimeout(function() {
				document.getElementById(idNo).style.display = "none";
			}, 3000);
		}

		function viewDetailsFormatter(cellval, options, rowObject, icon,
				link_class) {
			var img = '<span class="ui-icon ' + icon + ' icon"><span/>';
			var ctx = "${pageContext.request.contextPath}";
			var batchId = rowObject.batchId;
			var executionType = rowObject.batchType;
			if (executionType != "UI") {
				var link = '<a href="' + ctx + '/getFolderContents?batchId='
						+ batchId + '" class="' + link_class + '" rel="'
						+ rowObject.id + '">' + img + '</a>';
				return link;
			} else {
				return 'N/A';
			}
		}

		function start() {
			var t = "${pageContext.session.maxInactiveInterval}";
			timedRefresh(t);
		}

		$(document)
				.ready(

						function() {
							var ctx = "${pageContext.request.contextPath}";
							$("#completedResultGrid")
									.jqGrid(
											{
												url : ctx
														+ '/getExecutedBatches/COMPLETED',
												datatype : "json",
												mtype : "GET",
												colNames : [ 'Batch Name',
														'Type',
														'Start Date/Time',
														'End Date/Time',
														'Status',
														'Download Batch',
														'Download Report',
														'Batch Id', 'Re Run',
														'View' ],
												colModel : [
														{
															name : 'batchName',
															index : 'batchName',
															width : '245',
															resizable : false,
															sortable : false
														},
														{
															name : 'batchType',
															index : 'batchType',
															width : '45',
															resizable : false
														},
														{
															name : 'startDtm',
															index : 'startDtm',
															width : '135',
															resizable : false
														},
														{
															name : 'endDtm',
															index : 'endDtm',
															width : '135',
															resizable : false
														},
														{
															name : 'batchStatus',
															index : 'batchStatus',
															width : '165',
															resizable : false
														},
														{
															name : 'download',
															index : 'download_id',
															width : '60',
															resizable : false,
															formatter : function(
																	cellvalue,
																	options,
																	rowObject) {
																return imageLinkFormatter(
																		cellvalue,
																		options,
																		rowObject,
																		'ui-icon-circle-arrow-s',
																		'edit-link-class');
															}
														},
														{
															name : 'download_report',
															index : 'download_report_id',
															width : '60',
															resizable : false,
															formatter : function(
																	cellvalue,
																	options,
																	rowObject) {
																return imageLinkFormatterExcel(
																		cellvalue,
																		options,
																		rowObject,
																		'ui-icon-circle-arrow-s',
																		'edit-link-class');
															}
														},
														{
															name : 'batchId',
															index : 'batchId',
															hidden : true
														},
														{
															name : 'rerun',
															index : 'rerun_id',
															width : '30',
															resizable : false,
															formatter : function(
																	cellvalue,
																	options,
																	rowObject) {
																return reRunFormatter(
																		cellvalue,
																		options,
																		rowObject,
																		'ui-icon-circle-triangle-e',
																		'edit-link-class');
															}
														},
														{
															name : 'viewDetails',
															index : 'viewDetails',
															width : '30',
															resizable : false,
															formatter : function(
																	cellvalue,
																	options,
																	rowObject) {
																return viewDetailsFormatter(
																		cellvalue,
																		options,
																		rowObject,
																		'ui-icon-search',
																		'edit-link-class');
															}
														} ],
												pager : '#completedPager',
												rowNum : 20,
												height : '100%',
												multiselect : true,
												shrinkToFit : false,
												viewrecords : true,
												loadonce : false,
												gridview : true,
												cellsubmit : 'clientArray',
												afterSubmit : function() {
													return true;
												},
												jsonReader : {
													repeatitems : false,
													id : "0"
												},

												subGrid : true,
												subGridRowExpanded : function(
														subgrid_id, row_id) {

													var rowData = $(this)
															.getRowData(row_id);
													var batch_id = rowData['batchId'];

													var subgrid_table_id, pager_id;
													subgrid_table_id = subgrid_id
															+ "_t";
													pager_id = "p_"
															+ subgrid_table_id;
													$("#" + subgrid_id)
															.html(
																	"<table id='"+subgrid_table_id+"' class='scroll1'></table><div id='"+pager_id+"' class='scroll1'></div>");
													jQuery(
															"#"
																	+ subgrid_table_id)
															.jqGrid(
																	{
																		url : ctx
																				+ '/getBatchDetails/'
																				+ batch_id,
																		datatype : "json",
																		colNames : [
																				'Script Name',
																				'Reference OS',
																				'Reference Browser',
																				'Reference Form Factor',
																				'Consolidated Status',
																				'Test Script Name',
																				'Batch Id' ],
																		colModel : [
																				{
																					name : 'testScriptName',
																					index : 'testScriptName',
																					width : '150',
																					editable : false,
																					resizable : false,
																					sortable : false
																				},
																				{
																					name : 'os',
																					index : 'os',
																					width : '230',
																					editable : false,
																					resizable : false
																				},
																				{
																					name : 'browser',
																					index : 'browser',
																					width : '130',
																					editable : false,
																					resizable : false
																				},
																				{
																					name : 'formFactor',
																					index : 'formFactor',
																					width : '150',
																					editable : false,
																					resizable : false
																				},
																				{
																					name : 'consolidatedStatus',
																					index : 'consolidatedStatus',
																					width : '170',
																					editable : false,
																					resizable : false
																				},
																				{
																					name : 'testScriptName',
																					index : 'testScriptName',
																					hidden : true,
																					resizable : false
																				},
																				{
																					name : 'batchId',
																					index : 'batchId',
																					hidden : true
																				} ],
																		rowNum : 20,
																		pager : pager_id,
																		height : '100%',
																		subGrid : true,
																		subGridRowExpanded : function(
																				subgrid_id1,
																				row_id) {
																			var rowData = $(
																					this)
																					.getRowData(
																							row_id);
																			var test_script_name = rowData['testScriptName'];
																			var subgrid_table_id1, pager_id1;
																			subgrid_table_id1 = subgrid_id1
																					+ "_t";
																			pager_id1 = "p_"
																					+ subgrid_table_id1;
																			$(
																					"#"
																							+ subgrid_id1)
																					.html(
																							"<table id='"+subgrid_table_id1+"' class='scroll1'></table><div id='"+pager_id1+"' class='scroll1'></div>");
																			jQuery(
																					"#"
																							+ subgrid_table_id1)
																					.jqGrid(
																							{
																								url : ctx
																										+ '/getTestScriptExeDetails/'
																										+ batch_id
																										+ '/'
																										+ test_script_name,
																								datatype : "json",
																								colNames : [
																										'Target OS',
																										'Target Browser',
																										'Start Date/time',
																										'End Date/time',
																										'Status' ],
																								colModel : [
																										{
																											name : 'os',
																											index : 'os',
																											width : '250',
																											resizable : false,
																											sortable : false
																										},
																										{
																											name : 'browser',
																											index : 'browser',
																											width : '90',
																											editable : false,
																											resizable : false
																										},
																										{
																											name : 'startDtm',
																											index : 'startDtm',
																											width : '135',
																											editable : false,
																											resizable : false
																										},
																										{
																											name : 'endDtm',
																											index : 'endDtm',
																											width : '135',
																											editable : false,
																											resizable : false
																										},
																										{
																											name : 'exeStatus',
																											index : 'exeStatus',
																											width : '220',
																											editable : false,
																											resizable : false
																										} ],
																								rowNum : 20,
																								pager : pager_id1,
																								height : '100%'
																							});
																			jQuery(
																					"#"
																							+ subgrid_table_id1)
																					.jqGrid(
																							'navGrid',
																							"#"
																									+ pager_id1,
																							{
																								edit : false,
																								add : false,
																								del : false,
																								search : false
																							})
																			jQuery(
																					"#gbox_"
																							+ subgrid_table_id1)
																					.css(
																							"width",
																							"607px");
																		},
																		subGridRowColapsed : function(
																				subgrid_id1,
																				row_id) {

																		}
																	});
													jQuery(
															"#"
																	+ subgrid_table_id)
															.jqGrid(
																	'navGrid',
																	"#"
																			+ pager_id,
																	{
																		edit : false,
																		add : false,
																		del : false,
																		search : false
																	})
													jQuery(
															"#gbox_"
																	+ subgrid_table_id)
															.css("width",
																	"767px");
												},
												subGridRowColapsed : function(
														subgrid_id, row_id) {

												}
											});

							jQuery("#completedResultGrid").jqGrid('navGrid',
									'#completedPager', {
										edit : false,
										add : false,
										del : true,
										search : false,
										refresh : true
									}, {}, {}, {
										closeOnEscape : true,
										closeAfterDel : true,
										onclickSubmit : function() {
											findCheckBoxStatus();
										}
									}, {
										multipleSearch : true,
										multipleGroup : true
									}, {});

							$("#inProgressResultGrid")
									.jqGrid(
											{
												url : ctx
														+ '/getExecutedBatches/STARTED',
												datatype : 'json',
												mtype : 'GET',
												colNames : [ 'Batch Name',
														'Execution Type',
														'Start Date/Time',
														'End Date/Time',
														'Status', 'Kill',
														'Batch Id', 'View' ],
												colModel : [
														{
															name : 'batchName',
															index : 'batchName',
															width : '250',
															resizable : false,
															sortable : false
														},
														{
															name : 'batchType',
															index : 'batchType',
															editable : false,
															width : '70',
															resizable : false
														},
														{
															name : 'startDtm',
															index : 'startDtm',
															editable : false,
															width : '140',
															resizable : false
														},
														{
															name : 'endDtm',
															index : 'endDtm',
															editable : false,
															width : '140',
															resizable : false
														},
														{
															name : 'batchStatus',
															index : 'batchStatus',
															editable : false,
															width : '200',
															resizable : false
														},
														{
															name : 'killFullbatch',
															index : 'killFullbatch_id',
															width : '40',
															resizable : false,
															formatter : function(
																	cellvalue,
																	options,
																	rowObject) {
																return killBatchButtonFormatter(
																		cellvalue,
																		options,
																		rowObject,
																		'ui-icon-circle-close',
																		'edit-link-class');
															}
														},
														{
															name : 'batchId',
															index : 'batchId',
															editable : false,
															hidden : true,
															resizable : false
														},
														{
															name : 'viewDetails',
															index : 'viewDetails',
															width : '60',
															resizable : false,
															formatter : function(
																	cellvalue,
																	options,
																	rowObject) {
																return viewDetailsFormatter(
																		cellvalue,
																		options,
																		rowObject,
																		'ui-icon-search',
																		'edit-link-class');
															}
														} ],
												pager : '#inProgressPager',
												rowNum : 20,
												height : '100%',
												multiselect : true,
												viewrecords : true,
												loadonce : false,
												gridview : true,
												cellsubmit : 'clientArray',
												jsonReader : {
													repeatitems : false,
													id : "0"
												},
												subGrid : true,
												subGridRowExpanded : function(
														subgrid_id, row_id) {

													var rowData = $(this)
															.getRowData(row_id);
													var batch_id = rowData['batchId'];
													var subgrid_table_id, pager_id;
													subgrid_table_id = subgrid_id
															+ "_t";
													pager_id = "p_"
															+ subgrid_table_id;
													$("#" + subgrid_id)
															.html(
																	"<table id='"+subgrid_table_id+"' class='scroll1'></table><div id='"+pager_id+"' class='scroll1'></div>");
													jQuery(
															"#"
																	+ subgrid_table_id)
															.jqGrid(
																	{
																		url : ctx
																				+ '/getBatchDetails/'
																				+ batch_id,
																		datatype : "json",
																		colNames : [
																				'Script Name',
																				'Reference OS',
																				'Reference Browser',
																				'Reference Form Factor',
																				'Consolidated Status',
																				'Test Script Name',
																				'Batch Id',
																				'Kill' ],
																		colModel : [
																				{
																					name : 'testScriptName',
																					index : 'testScriptName',
																					width : '180',
																					editable : false,
																					resizable : false,
																					sortable : false
																				},
																				{
																					name : 'os',
																					index : 'os',
																					width : '120',
																					editable : false,
																					resizable : false,
																					sortable : false
																				},
																				{
																					name : 'browser',
																					index : 'browser',
																					width : '120',
																					editable : false,
																					resizable : false
																				},
																				{
																					name : 'formFactor',
																					index : 'formFactor',
																					width : '120',
																					editable : false,
																					resizable : false
																				},
																				{
																					name : 'consolidatedStatus',
																					index : 'consolidatedStatus',
																					width : '170',
																					editable : false,
																					resizable : false
																				},
																				{
																					name : 'testScriptName',
																					index : 'testScriptName',
																					hidden : true,
																					resizable : false
																				},
																				{
																					name : 'batchId',
																					index : 'batchId',
																					hidden : true,
																					resizable : false
																				},
																				{
																					name : 'killTestCase',
																					index : 'killTestCase_id',
																					width : '40',
																					resizable : false,
																					formatter : function(
																							cellvalue,
																							options,
																							rowObject) {
																						return killTestCaseButtonFormatter(
																								cellvalue,
																								options,
																								rowObject,
																								'ui-icon-circle-close',
																								'edit-link-class');
																					}
																				}, ],
																		rowNum : 20,
																		pager : pager_id,
																		height : '100%',
																		subGrid : true,
																		subGridRowExpanded : function(
																				subgrid_id1,
																				row_id) {
																			var rowData = $(
																					this)
																					.getRowData(
																							row_id);
																			var test_script_name = rowData['testScriptName'];
																			var subgrid_table_id1, pager_id1;
																			subgrid_table_id1 = subgrid_id1
																					+ "_t";
																			pager_id1 = "p_"
																					+ subgrid_table_id1;
																			$(
																					"#"
																							+ subgrid_id1)
																					.html(
																							"<table id='"+subgrid_table_id1+"' class='scroll1'></table><div id='"+pager_id1+"' class='scroll1'></div>");
																			jQuery(
																					"#"
																							+ subgrid_table_id1)
																					.jqGrid(
																							{
																								url : ctx
																										+ '/getTestScriptExeDetails/'
																										+ batch_id
																										+ '/'
																										+ test_script_name,
																								datatype : "json",
																								colNames : [
																										'Target OS',
																										'Target Browser',
																										'Start Date/time',
																										'End Date/time',
																										'Status',
																										'Batch Id',
																										'Execution Id',
																										'Kill' ],
																								colModel : [
																										{
																											name : 'os',
																											index : 'os',
																											width : '150',
																											resizable : false,
																											sortable : false
																										},
																										{
																											name : 'browser',
																											index : 'browser',
																											width : '90',
																											editable : false,
																											resizable : false,
																											sortable : false
																										},
																										{
																											name : 'startDtm',
																											index : 'startDtm',
																											width : '130',
																											editable : false,
																											resizable : false
																										},
																										{
																											name : 'endDtm',
																											index : 'endDtm',
																											width : '130',
																											editable : false,
																											resizable : false
																										},
																										{
																											name : 'exeStatus',
																											index : 'exeStatus',
																											width : '220',
																											editable : false,
																											resizable : false
																										},
																										{
																											name : 'batchIdNo',
																											index : 'batchIdNo',
																											editable : false,
																											hidden : true,
																											resizable : false
																										},
																										{
																											name : 'executionId',
																											index : 'executionId',
																											editable : false,
																											hidden : true,
																											resizable : false
																										},
																										{
																											name : 'killbatch',
																											index : 'killbatch_id',
																											width : '35',
																											resizable : false,
																											formatter : function(
																													cellvalue,
																													options,
																													rowObject) {
																												return killTargetBrowserFormatter(
																														cellvalue,
																														options,
																														rowObject,
																														'ui-icon-circle-close',
																														'edit-link-class');
																											}
																										}, ],
																								rowNum : 20,
																								pager : pager_id1,
																								height : '100%'
																							});
																			jQuery(
																					"#"
																							+ subgrid_table_id1)
																					.jqGrid(
																							'navGrid',
																							"#"
																									+ pager_id1,
																							{
																								edit : false,
																								add : false,
																								del : false,
																								search : false
																							})
																			jQuery(
																					"#gbox_"
																							+ subgrid_table_id1)
																					.css(
																							"width",
																							"607px");
																		},
																		subGridRowColapsed : function(
																				subgrid_id1,
																				row_id) {

																		}
																	});
													jQuery(
															"#"
																	+ subgrid_table_id)
															.jqGrid(
																	'navGrid',
																	"#"
																			+ pager_id,
																	{
																		edit : false,
																		add : false,
																		del : false,
																		search : false
																	})
													jQuery(
															"#gbox_"
																	+ subgrid_table_id)
															.css("width",
																	"777px");
												},
												subGridRowColapsed : function(
														subgrid_id, row_id) {
												}
											});

							jQuery("#inProgressResultGrid").jqGrid('navGrid',
									'#inProgressPager', {
										edit : false,
										add : false,
										del : true,
										search : false,
										refresh : true
									}, {}, {}, {
										closeOnEscape : true,
										onclickSubmit : function() {
											findCheckBoxStatus2();
										}
									}, {
										multipleSearch : true,
										multipleGroup : true
									}, {});

							jQuery("#gbox_inProgressResultGrid").css("width",
									"957px");
							jQuery("#gbox_completedResultGrid").css("width",
									"957px");
							$("#inProgressTabPane").hide();
							if ("${isFromExecution}" == "Y") {
								toggleResultDiv();
							}
							if ("${error}" == "Y") {
								alert("Batch File Doesn't Exist on Server. Please try another one.");
							}
						});

		function refreshResultsPage() {
			var details = getDetails();
			var ctx = "${pageContext.request.contextPath}";

			$
					.ajax({
						type : 'GET',
						url : ctx + '/getResultSummaryVO',
						dataType : "text",
						contentType : "application/json",
						success : function(data) {
							var resultSummaryVOObj = JSON.parse(data);

							var batchesRunningDivStr = '<p style="font-size:100px" align="center"><b>'
									+ resultSummaryVOObj.totalBatchesRunning
									+ '</b></p>';
							document.getElementById("batchesRunningDivId").innerHTML = batchesRunningDivStr;

							var testCasesRunningDivStr = '<p style="font-size:100px" align="center"><b>'
									+ resultSummaryVOObj.testCasesRunning
									+ '</b></p>';
							document.getElementById("testCasesRunningDivId").innerHTML = testCasesRunningDivStr;

							var testCasesRunningDivStr = '<p style="font-size:100px" align="center"><b>'
									+ resultSummaryVOObj.overallcompletionPercentage
									+ '</b></p>';
							document.getElementById("completionRateDivId").innerHTML = testCasesRunningDivStr;

							var successRatePercentageStr = '<p style="font-size:100px" align="center"><b>'
									+ resultSummaryVOObj.successRate
									+ '%</b></p>';
							document.getElementById("successRateDivId").innerHTML = successRatePercentageStr;
						},
					});

			setTimeout(loadImages, 5000);
		}

		function getDetails() {
			var ele = document.getElementsByName('executionDetails');
			var size = ele.length;
			if (size > 0) {
				var ele2 = ele[size - 1];
				return ele2.getAttribute("id");
			} else {
				return 0;
			}
		}

		function loadImages() {
			var details = getDetails();
			var ctx = "${pageContext.request.contextPath}";

			$
					.ajax({
						type : 'GET',
						url : ctx + '/getResultSummaryVO',
						dataType : "text",
						contentType : "application/json",
						success : function(data) {
							var resultSummaryVOObj = JSON.parse(data);

							var batchesRunningDivStr = '<p style="font-size:100px" align="center"><b>'
									+ resultSummaryVOObj.totalBatchesRunning
									+ '</b></p>';
							document.getElementById("batchesRunningDivId").innerHTML = batchesRunningDivStr;

							var testCasesRunningDivStr = '<p style="font-size:100px" align="center"><b>'
									+ resultSummaryVOObj.testCasesRunning
									+ '</b></p>';
							document.getElementById("testCasesRunningDivId").innerHTML = testCasesRunningDivStr;

							var testCasesRunningDivStr = '<p style="font-size:100px" align="center"><b>'
									+ resultSummaryVOObj.overallcompletionPercentage
									+ '</b></p>';
							document.getElementById("completionRateDivId").innerHTML = testCasesRunningDivStr;

							var successRatePercentageStr = '<p style="font-size:100px" align="center"><b>'
									+ resultSummaryVOObj.successRate
									+ '%</b></p>';
							document.getElementById("successRateDivId").innerHTML = successRatePercentageStr;
						},
					});
			refreshResultsPage();
		}
	</script>
	<div id="dashBoardNotifId"
		style="position: fixed; width: 25%; right: 10px; bottom: 10px; padding: 1.5%;">
	</div>
</body>
</html>