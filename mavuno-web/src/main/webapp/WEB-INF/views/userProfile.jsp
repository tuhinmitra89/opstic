<!DOCTYPE html>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<html>
<head>
<meta charset="UTF-8">
<link rel="shortcut icon"
	href="resources/images/capgemini_trademark.png">
<title>OPTIK Automation Tool</title>
<%@ page session="true"%>
<meta name="description" content="" />
<meta name="keywords" content="Cross Browser Automation Tool" />

<link type='text/css' href='resources/css/basic.css' rel='stylesheet'
	media='screen' />
<link href="resources/css/bootstrap/css/bootstrap.css" rel="stylesheet">
<script src="resources/js/html5shiv.js"></script>
<script src="resources/js/execution.js"></script>
<link href="resources/css/style.css" rel="stylesheet" type="text/css" />
<script type='text/javascript' src='resources/js/jquery.js'></script>
<script type='text/javascript' src='resources/js/jquery.simplemodal.js'></script>
<script type='text/javascript' src='resources/js/basic.js'></script>
<script src="resources/js/jquery.multiple.select.js"></script>
<script type='text/javascript' src='resources/js/functionalExecution.js'></script>
<script src="resources/js/bootstrap/js/bootstrap.min.js"></script>
<link rel="stylesheet"
	href="http://code.jquery.com/ui/1.10.2/themes/smoothness/jquery-ui.css" />
<script src="http://code.jquery.com/jquery-1.9.1.js"></script>
<script src="http://code.jquery.com/ui/1.10.2/jquery-ui.js"></script>
<script>
	function hideUploadDiv(id) {
		id = id + "Container";
		var uploadDiv = document.getElementById(id);
		if (uploadDiv.style.display == "none") {
			uploadDiv.style.display = "block";
		} else {
			uploadDiv.style.display = "none";
		}
	}

	function initializeDatePicker() {
		var dateToday = new Date();
		var startDate = new Date("January 01, 2014 00:00:00");

		$(function() {
			$("#toDateValueId").datepicker({
				maxDate : dateToday,
				minDate : startDate
			});
		});
		$(function() {
			$("#fromDateValueId").datepicker({
				maxDate : dateToday,
				minDate : startDate
			});
		});

	}
	
	function checkForm(){
		if(document.getElementById("searchByFieldCheckboxId").checked==true){
			if((document.getElementById("fieldValueId").value =="None")||(document.getElementById("fieldTypeId").value =="None")||(document.getElementById("keywordLocationId").value =="None"))
			return false;
		}
		if(document.getElementById("searchByDateCheckboxId").checked==true){
			if((document.getElementById("fromDateValueId").value =="None")||(document.getElementById("toDateValueId").value =="None")){
			return false;
			}
			
		}if(document.getElementById("searchByStatusCheckboxId").checked==true){
			if(document.getElementById("searchByStatusCheckboxId").value=="None"){
			return false;
			}
		}
		return true;
	}
	
	function submitSearchForm(){
		if(checkForm()){
			document.getElementById("searchFormId").submit();
		}else{
			alert("Please fill all input fields of selected checkboxes!");
		}
	}
</script>
</head>
<body onload="initializeDatePicker();">
	<div class="main-container execution-page">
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
						<li><a href="settings">Settings</a></li>
						<li><a href="help">Help</a></li>
						<c:if test="${sessionScope.authenticated_user_role == 'USER' }">
						<li class="active"><a href="myProfile"><img src="resources/images/MyAccount.png" height="25px" width="25px" alt="My Profile" name="My Profile"></a></li>
						</c:if>
						<li><img src="resources/images/logo.png"></li>
					</ul>
					<div style="clear: both"></div>
				</div>
			</div>
		</div>

		<div id="middle-wrapper">
			<div class="panel panel-default">
				<div class="panel-heading">
					<font color="#2a6496" face="verdana" size="5px">MY ACCOUNT
						DETAILS</font>
				</div>
				<div class="panel-body">
					<table style="width: 100%;" border="1">
						<tr>
							<td
								style="padding: 2px; padding-left: 7px; background-color: #E6E6FA"><b><font
									size="2" color="black"><c:out value="My Username" /></font></b></td>
							<td style="padding: 2px; padding-left: 7px;"><b><font
									size="2" color="black"><c:out
											value="${userProfileVO.userName}" /></font></b></td>
						</tr>
						<tr>
							<td
								style="padding: 2px; padding-left: 7px; background-color: #E6E6FA"><b><font
									size="2" color="black"><c:out value="Firstname" /></font></b></td>
							<td style="padding: 2px; padding-left: 7px;"><b><font
									size="2" color="black"><c:out
											value="${userProfileVO.firstName}" /></font></b></td>
						</tr>
						<tr>
							<td
								style="padding: 2px; padding-left: 7px; background-color: #E6E6FA"><b><font
									size="2" color="black"><c:out value="Lastname" /></font></td>
							<td style="padding: 2px; padding-left: 7px;"><b><font
									size="2" color="black"><c:out
											value="${userProfileVO.lastName}" /></b></font></td>
						</tr>
						<tr>
							<td
								style="padding: 2px; padding-left: 7px; background-color: #E6E6FA"><b><font
									size="2" color="black"><c:out value="Email-Id" /></font></td>
							<td style="padding: 2px; padding-left: 7px;"><b><font
									size="2" color="black"><c:out
											value="${userProfileVO.emailId}" /></font></b></td>
						</tr>
						<tr>
							<td
								style="padding: 2px; padding-left: 7px; background-color: #E6E6FA"><b><font
									size="2" color="black"><c:out value="Last Login" /></font></td>
							<td style="padding: 2px; padding-left: 7px;"><b><font
									size="2" color="black"><c:out
											value="${userProfileVO.lastLoginTimestamp}" /></font></b></td>
						</tr>
						<tr>
							<td
								style="padding: 2px; padding-left: 7px; background-color: #E6E6FA"><b><font
									size="2" color="black"><c:out value="Created On" /></font></b></td>
							<td style="padding: 2px; padding-left: 7px;"><b><font
									size="2" color="black"><c:out
											value="${userProfileVO.creationTimestamp}" /></font></b></td>
						</tr>
						<tr>
							<td
								style="padding: 2px; padding-left: 7px; background-color: #E6E6FA"><b><font
									size="2" color="black"><c:out value="Admin Name" /></font></b></td>
							<td style="padding: 2px; padding-left: 7px;"><b><font
									size="2" color="black"><c:out
											value="${userProfileVO.adminName}" /></font></b></td>
						</tr>
						<tr>
							<td
								style="padding: 2px; padding-left: 7px; background-color: #E6E6FA"><b><font
									size="2" color="black"><c:out value="Suborganisation" /></font></b></td>
							<td style="padding: 2px; padding-left: 7px;"><b><font
									size="2" color="black"><c:out
											value="${userProfileVO.subOrganisation}" /></font></b></td>
						</tr>
					</table>
				</div>
			</div>
			<div class="panel panel-default">
				<div class="panel-heading">
					<table style="width: 100%;">
						<tr>
							<td><font color="#2a6496" face="verdana" size="5px">My
									Execution Statistics</font></td>
							<td><div align="right">
									<img style="cursor: pointer;"
										onclick="javascript:hideUploadDiv(this.id);"
										src="resources/images/details.png" width="25px" height="25px"
										id="myExecutionStatisticsPanel" alt="Hide Section">
								</div></td>
						</tr>
					</table>
				</div>
				<div id="myExecutionStatisticsPanelContainer" style="display: none;">
					<div class="panel-body"
						id="myExecutionStatisticsPanelContainerBody">
						<div class="form-group">
							<div class="outer-reference-div"
								style="border-color: #ddd; float: left; padding-bottom: 10px;">
								<div class="summaryresult-outerdiv-new"
									style="width: 100%; height: 150px; padding: 10px;">
									<div class="summaryresult-innerdiv"
										style="height: 130px; width: 142px; border: 1.5px solid black;"
										id='totalBatchesDivId' name="totalBatchesDivName">
										<div
											style="color: #FFF; left: 0px; top: 0px; width: 140px; height: 21px; padding: 1px; margin-left: 0; margin-top: 0; visibility: visible; opacity: 1; background-color: rgb(00, 00, 00); text-overflow: ellipsis;">
											<p align="center">TOTAL BATCHES</p>
										</div>
										<div
											style="width: 130px; height: 60px; padding-top: 28%; padding-left: 5%;">
											<p style="font-size: 40px" align="center">
												<b>${userProfileVO.totalBatchesExecuted}</b>
											</p>
										</div>
									</div>
								</div>
							</div>

							<div class="outer-reference-div"
								style="border-color: #ddd; float: left; padding-bottom: 10px;">
								<div class="summaryresult-outerdiv-new"
									style="width: 100%; height: 150px; padding: 10px;">
									<div class="summaryresult-innerdiv"
										style="height: 130px; width: 142px; border: 1.5px solid black;"
										id='totalBatchesDivId' name="totalBatchesDivName">
										<div
											style="color: #FFF; left: 0px; top: 0px; width: 140px; height: 21px; padding: 1px; margin-left: 0; margin-top: 0; visibility: visible; opacity: 1; background-color: rgb(00, 00, 00); text-overflow: ellipsis;">
											<p align="center">SUCCESS BATCHES</p>
										</div>
										<div
											style="width: 130px; height: 60px; padding-top: 28%; padding-left: 5%;">
											<p style="font-size: 40px" align="center">
												<b>${userProfileVO.totalBatchesSuccessful}</b>
											</p>
										</div>
									</div>
								</div>
							</div>

							<div class="outer-reference-div"
								style="border-color: #ddd; float: left; padding-bottom: 10px;">
								<div class="summaryresult-outerdiv-new"
									style="width: 100%; height: 150px; padding: 10px;">
									<div class="summaryresult-innerdiv"
										style="height: 130px; width: 142px; border: 1.5px solid black;"
										id='totalBatchesDivId' name="totalBatchesDivName">
										<div
											style="color: #FFF; left: 0px; top: 0px; width: 140px; height: 21px; padding: 1px; margin-left: 0; margin-top: 0; visibility: visible; opacity: 1; background-color: rgb(00, 00, 00); text-overflow: ellipsis;">
											<p align="center">FAILED BATCHES</p>
										</div>
										<div
											style="width: 130px; height: 60px; padding-top: 28%; padding-left: 5%;">
											<p style="font-size: 40px" align="center">
												<b>${userProfileVO.totalBatchesFailed}</b>
											</p>
										</div>
									</div>
								</div>
							</div>

							<div class="outer-reference-div"
								style="border-color: #ddd; float: left; padding-bottom: 10px;">
								<div class="summaryresult-outerdiv-new"
									style="width: 25%; height: 150px; padding: 10px;">
									<div class="summaryresult-innerdiv"
										style="height: 130px; width: 142px; border: 1.5px solid black;"
										id='totalBatchesDivId' name="totalBatchesDivName">
										<div
											style="color: #FFF; left: 0px; top: 0px; width: 140px; height: 21px; padding: 1px; margin-left: 0; margin-top: 0; visibility: visible; opacity: 1; background-color: rgb(00, 00, 00); text-overflow: ellipsis;">
											<p align="center">ONGOING BATCHES</p>
										</div>
										<div
											style="width: 130px; height: 60px; padding-top: 28%; padding-left: 5%;">
											<p style="font-size: 40px" align="center">
												<b>${userProfileVO.totalBatchesExecuting}</b>
											</p>
										</div>
									</div>
								</div>
							</div>

							<div class="outer-reference-div"
								style="border-color: #ddd; float: left; padding-bottom: 10px;">
								<div class="summaryresult-outerdiv-new"
									style="width: 220px; height: 150px; padding: 10px;">
									<div class="summaryresult-innerdiv"
										style="height: 130px; width: 220px; border: 1.5px solid black;"
										id='totalBatchesDivId' name="totalBatchesDivName">
										<div
											style="color: #FFF; left: 0px; top: 0px; width: 220px; height: 21px; padding: 1px; margin-left: 0; margin-top: 0; visibility: visible; opacity: 1; background-color: rgb(00, 00, 00); text-overflow: ellipsis;">
											<p align="center">SUCCESS RATE</p>
										</div>
										<div
											style="width: 220px; height: 60px; padding-top: 18%; padding-left: 5%;">
											<p style="font-size: 40px" align="center">
												<b>${userProfileVO.successRate}%</b>
											</p>
										</div>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</div>

			<div class="panel panel-default">
				<div class="panel-heading">
					<table style="width: 100%;">
						<tr>
							<td><font color="#2a6496" face="verdana" size="5px">My
									Favourites</font></td>
							<td><div align="right">
									<img style="cursor: pointer;"
										onclick="javascript:hideUploadDiv(this.id);"
										src="resources/images/details.png" width="25px" height="25px"
										id="myFavouritePanel" alt="Hide Section">
								</div></td>
						</tr>
					</table>
				</div>
				<div id="myFavouritePanelContainer" style="display: none;">
					<div class="panel-body" id="myFavouritesContainerBody">
						<div class="form-group">
							<p align="left">
								<font size="2"><b>Most Frequently Executed Test Cases</b></font>
							</p>
							<hr style="border-color: black; background-color: black;">
							<div class="panel-body">
								<table style="width: 100%;" border="1">
									<tr>
										<td align="center"
											style="padding: 2px; padding-left: 7px; background-color: #E6E6FA; align: center;"
											width="70%"><b><font size="3" color="black">Test
													Case Name</font></b></td>
										<td align="center"
											style="padding: 2px; padding-left: 7px; background-color: #E6E6FA; align: center;"
											width="30%"><b><font size="3" color="black">Number
													Of Executions</font></b></td>
									</tr>
									<c:forEach items="${userProfileVO.testCaseList}"
										var="testCaseDTO">
										<tr>
											<td align="center" style="padding: 2px; padding-left: 7px;"><b><font
													size="2" color="black">${testCaseDTO.testCaseName}</font></b></td>
											<td align="center" style="padding: 2px; padding-left: 7px;"><b><font
													size="2" color="black">${testCaseDTO.testCaseCount}
												</font></b></td>
										</tr>
									</c:forEach>
								</table>
							</div>
						</div>
					</div>
				</div>
			</div>

			<div class="panel panel-default">
				<div class="panel-heading">
					<table style="width: 100%;">
						<tr>
							<td><font color="#2a6496" face="verdana" size="5px">Search</font></td>
							<td><div align="right">
									<img style="cursor: pointer;"
										onclick="javascript:hideUploadDiv(this.id);"
										src="resources/images/details.png" width="25px" height="25px"
										id="searchPanelPanel" alt="Hide Section">
								</div></td>
						</tr>
					</table>
				</div>
				<div id="searchPanelPanelContainer" style="display: none;">
					<div class="panel-body" id="myFavouritesContainerBody">
						<div class="form-group">
							<form:form method="POST" modelAttribute="userProfileVO"
								commandName="userProfileVO" action="searchBatch"
								class="form-horizontal" role="form" id="searchFormId">
								<table>
									<tr>
										<td>
											<div class="form-group">
												<div class="col-sm-2">
													<form:checkbox path="searchByFieldCheckbox"
														style="width: 20px; height: 20px; display: block;"
														id="searchByFieldCheckboxId" name="searchByFieldCheckBox"
														value="field" class="form-control" />
												</div>
											</div>
										</td>
										
										<td>
											<div class="form-group">
												<label class="col-sm-2 control-label">Field </label>
												<div class="col-sm-6">
													<form:select path="fieldName" id="fieldTypeId"
														class="form-control">
														<form:option value="None" label="Select" />
														<form:option value="batchName" label="Batch Name" />
														<form:option value="testCaseName" label="Test Case Name" />
													</form:select>
												</div>
											</div>
										</td>
										<td>
											<div class="form-group">
												<label class="col-sm-3 control-label">Keyword</label>
												<div class="col-sm-6">
													<form:select path="keywordLocation" id="keywordLocationId"
														class="form-control">
														class="form-control">
														<form:option value="None" label="Select" />
														<form:option value="contains" label="Contains" />
														<form:option value="startsWith" label="Starts With" />
														<form:option value="endsWith" label="Ends With" />
													</form:select>
												</div>
											</div>
										</td>
										<td>
											<div class="form-group">
												<label class="col-sm-2 control-label">Value </label>
												<div class="col-sm-6">
													<form:input type="text" path="fieldValue" id="fieldValueId"
														class="form-control" />
												</div>
											</div>
										</td>
									</tr>
									<tr>
										<td>&nbsp;</td>
										<td>&nbsp;</td>
									</tr>
									<tr>
										<td>
											<div class="form-group">
												<div class="col-sm-2">
													<form:checkbox path="searchByDateCheckbox"
														style="width: 20px; height: 20px; display: block;"
														id="searchByDateCheckboxId" name="searchByDateCheckBox"
														value="date" />
												</div>
											</div>
										</td>
										<td>
											<div class="form-group">
												<label class="col-sm-2 control-label">Between</label>
												<div class="col-sm-6">
													<form:input type="text" path="fromDate"
														id="fromDateValueId" class="form-control" />
												</div>
											</div>
										</td>
										<td>
											<div class="form-group">
												<label class="col-sm-3 control-label">And</label>
												<div class="col-sm-6">
													<form:input type="text" path="toDate" id="toDateValueId"
														class="form-control" />
												</div>
											</div>
										</td>
									</tr>
									<tr>
										<td>&nbsp;</td>
										<td>&nbsp;</td>
									</tr>
									<tr>
										<td>
											<div class="form-group">
												<div class="col-sm-2">
													<form:checkbox path="searchByStatusCheckbox"
														style="width: 20px; height: 20px; display: block;"
														id="searchByStatusCheckboxId" name="searchByStatusCheckBox"
														value="status" />
												</div>
											</div>
										</td>
										<td>
											<div class="form-group">
												<label class="col-sm-2 control-label">Status</label>
												<div class="col-sm-6">
													<form:select path="status" id="statusId"
														class="form-control">
														<form:option value="None" label="Select" />
														<form:option value="COMPLETED" label="COMPLETED" />
														<form:option value="EXCEPTION" label="EXCEPTION" />
														<form:option value="COMPLETED WITH EXCEPTION"
															label="COMPLETED WITH EXCEPTION" />
														<form:option value="KILLED" label="KILLED" />
													</form:select>
												</div>
											</div>
										</td>
									</tr>
									<tr>
										<td><label class="col-sm-4 control-label">&nbsp;&nbsp;
										</label>
											<div class="form-group">
												<div class="col-sm-6" style="padding-top: 0px !important;">
													<input type="button"
														style="margin-top: 10px; border-radius: 6px; font-size: 12px; line-height: 1.43; padding: 7px 12px; color: #fff; background-color: #5CB85C; border-color: #5CB85C;"
														name="searchBatchFormButton" value="Search My Batches" onclick="submitSearchForm();"/>
												</div>
											</div></td>
									</tr>
								</table>
							</form:form>
						</div>
					</div>
				</div>
			</div>

		</div>
	</div>
	<div class="footer">
		<div class="footer-title">
			<p class="text-center">&copy; 2016 Capgemini Company Confidential</p>
		</div>
	</div>
</body>
</html>