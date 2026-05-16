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

<link href="resources/css/multiple-select.css" rel="stylesheet" />
<!-- Page styles -->
<link type='text/css' href='resources/css/demo.css' rel='stylesheet'
	media='screen' />
<!-- Contact Form CSS files -->
<link type='text/css' href='resources/css/basic.css' rel='stylesheet'
	media='screen' />
<link href="resources/css/bootstrap/css/bootstrap.css" rel="stylesheet">
<script src="resources/js/jquery.js"></script>
<script src="resources/js/html5shiv.js"></script>
<script src="resources/js/execution.js"></script>

<link href="resources/css/style.css" rel="stylesheet" type="text/css" />
<!-- <script src="resources/media/js/jquery.dataTables.js"></script> -->
<script src="resources/js/bootstrap/js/bootstrap.min.js"></script>
<script type="text/javascript" src="resources/js/functionalExecution.js"></script>
<link rel="stylesheet" href="http://code.jquery.com/ui/1.10.2/themes/smoothness/jquery-ui.css" />
</head>
<body>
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
						<li class="active"><a href="#">Execution</a>
							<ul class="navbar-submenu">
								<li><a href="execution">Functional Execution</a></li>
								<li><a href="executionUI">UI Execution</a></li>
								<li><a href="executionFunctionalUI">Functional UI
										Execution</a></li>
							</ul></li>
						<li><a href="results">Dashboard</a></li>
						<li><a href="settings">Settings</a></li>
						<li><a href="help">Help</a></li>
						<li><img src="resources/images/logo.png"></li>
					</ul>
					<div style="clear: both"></div>
				</div>
			</div>
		</div>

		<div id="middle-wrapper" class="container content">
			<div class="panel-heading"
					style="background-color: #5cb85c !important;">
					<font color="#2a6496" face="verdana" size="5px">Re-Run FUNCTIONAL
						EXECUTION</font>
			</div>
			<div class="panel panel-default">
				<div class="panel-body" id="panel">
					<form:form id="tableForm" action="startFunctionalExecution"
						method="POST" modelAttribute="executionBean"
						commandName="executionBean" class="form-horizontal" role="form">
						<font color="red"><span id="fileError"></span></font>
						<div class="form-group">
							<label class="col-sm-2 control-label" for="uploadfile">Upload
								Excel File</label>
							<div class="col-sm-7">
								<table id="inputExcelTable" style="width: 100%;">
									<tbody>
										<c:forEach items="${executionBean.testCaseHolderList}"
											var="testCaseHolderObject"
											varStatus="testCaseHolderListCount">
											<tr id='${testCaseHolderListCount}'>
												<td><input name="dummyExcelName" id="dummyExcelName"
													type="text" class="form-control"
													placeholder="${testCaseHolderObject.excelSheet}" disabled /></td>
											</tr>
										</c:forEach>
									</tbody>
								</table>
							</div>
							<div class="col-sm-3">
								<button type="button" class="btn btn-default btn-block" disabled>Submit</button>
								<font color="red"></font>
							</div>
						</div>



						<div class="form-group" id="batchNameSection"
							style="display: block;">
							<label class="col-sm-2 control-label" for="referenceOS">Batch
								Name</label>
							<div class="col-sm-10">
								<label id="lblBatchName" path="lblBatchName"
									style="font-weight: normal;" class="form-control">${executionBean.batchName}</label>
							</div>
						</div>

						<div class="form-group">
							<label class="col-sm-2 control-label" for="sauceLabUrl">Enter
								Grid Lab URL</label>
							<div class="col-sm-10">
									<font size="4px"><b>${executionBean.host}</b></font>
									<form:hidden path="host" id="sauceLabUrl"
									placeholder="Enter Grid Lab URL" class="form-control"
									required="true" />
								<font color="red"><form:errors path="host"></form:errors></font>
								<font color="red"><span id="sauceLabUrlError"></span></font>
							</div>
						</div>
						<div class="form-group">
							<label class="col-sm-2 control-label" for="referenceExeRequired">Reference
								Execution Required</label>
							<div class="col-sm-1">
								<form:checkbox style="width: 20px;height: 20px;display: block;"
									path="referenceExeRequired" id="referenceExeRequired" value="Y"
									class="form-control" />
								<label for="referenceExeRequired"></label> <font color="red"><span
									id="referenceExeRequiredError"></span></font>
							</div>

							<label class="col-sm-4 control-label"
								for="strAutoExecuteFailedTestcases">Auto Execute Failed
								Test Cases</label>
							<div class="col-sm-1">
								<form:checkbox style="width: 20px;height: 20px;display: block;"
									path="strAutoExecuteFailedTestcases"
									id="strAutoExecuteFailedTestcases" value="Y"
									class="form-control" onchange="rerun();" />
								<font color="red"><span
									id="strAutoExecuteFailedTestcasesError"></span></font>
							</div>
							<label class="col-sm-2 control-label"> Auto Execute Count
							</label>
							<div class="col-sm-2">
								<form:select path="autoExecuteLimitCount"
									id="autoExecuteLimitCount" class="form-control" required="true">
									<form:option value="0" label="--- Select ---" />
									<form:option value="1" label="1" />
									<form:option value="2" label="2" />
									<form:option value="3" label="3" />
									<form:option value="4" label="4" />
								</form:select>
								<font color="red"><span id="autoExecuteLimitCountError"></span></font>
							</div>
							</div>
							<div class="form-group">	
							<label class="col-sm-2 control-label"
								for="strScheduledForLater">Scheduled for later</label>
							<div class="col-sm-1">
								<form:checkbox style="width: 20px;height: 20px;display: block;"	path="strScheduledForLater"
									id="strScheduledForLater" value="Y"	class="form-control" onchange="schedule();" />
								<font color="red"><span	id="strScheduledForLaterError"></span></font>
							</div>
							<label class="col-sm-1 control-label" for="scheduledDate"> Date	</label>
							<div class="col-sm-2">
							<form:input type="text" path="scheduledDate" id="scheduledDate" class="form-control" />								
								<font color="red"><span id="scheduledDateError"></span></font>
							</div>
							<label class="col-sm-1 control-label" for="scheduledHour"> Hours</label>
							<div class="col-sm-2">
							<form:select type="number" path="scheduledHour" id="scheduledHour" class="form-control">							
									<form:option value="00" label="00" />
									<form:option value="01" label="01" />
									<form:option value="02" label="02" />
									<form:option value="03" label="03" />
									<form:option value="04" label="04" />
									<form:option value="05" label="05" />
									<form:option value="06" label="06" />
									<form:option value="07" label="07" />
									<form:option value="08" label="08" />
									<form:option value="09" label="09" />
									<form:option value="10" label="10" />
									<form:option value="11" label="11" />
									<form:option value="12" label="12" />
									<form:option value="13" label="13" />
									<form:option value="14" label="14" />
									<form:option value="15" label="15" />
									<form:option value="16" label="16" />
									<form:option value="17" label="17" />
									<form:option value="18" label="18" />
									<form:option value="19" label="19" />
									<form:option value="20" label="20" />
									<form:option value="21" label="21" />
									<form:option value="22" label="22" />
									<form:option value="23" label="23" />
								</form:select>								
								<font color="red"><span id="scheduledHourError"></span></font>
							</div>
							<label class="col-sm-1 control-label" for="scheduledMin"> Minutes</label>
							<div class="col-sm-2">
							<form:select type="number" path="scheduledMin" id="scheduledMin" class="form-control">
									<form:option value="00" label="00" />
									<form:option value="05" label="05" />
									<form:option value="10" label="10" />
									<form:option value="15" label="15" />
									<form:option value="20" label="20" />
									<form:option value="25" label="25" />
									<form:option value="30" label="30" />
									<form:option value="35" label="35" />
									<form:option value="40" label="40" />
									<form:option value="45" label="45" />
									<form:option value="50" label="50" />
									<form:option value="55" label="55" />									
								</form:select>									
								<font color="red"><span id="scheduledMinError"></span></font>
							</div>							
						</div>
							<div class="form-group">
							<label class="col-sm-2 control-label" for="masterReferenceBrowserVersionCombo">Select Reference Browser</label>
							<div class="col-sm-5">
								<form:select path="masterReferenceBrowserVersionCombo" id="masterReferenceBrowserVersionCombo"  class="form-control"   onchange="masterRefereceBrowser();">
									<form:option value="0" label="------- Select -------" />
									<form:option value="Firefox_40" label="Firefox_40" />
									<form:option value="Firefox_39" label="Firefox_39" />
									<form:option value="Firefox_38" label="Firefox_38" />
									<form:option value="Firefox_37" label="Firefox_37" />
									<form:option value="Firefox_36" label="Firefox_36" />
									<form:option value="Firefox_35" label="Firefox_35" />
									<form:option value="Firefox_34" label="Firefox_34" />
									<form:option value="Firefox_33" label="Firefox_33" />
									<form:option value="Firefox_32" label="Firefox_32" />
									<form:option value="Firefox_31" label="Firefox_31" />
									<form:option value="Firefox_30" label="Firefox_30" />
									<form:option value="Firefox_29" label="Firefox_29" />
									<form:option value="Firefox_28" label="Firefox_28" />
									<form:option value="Firefox_27" label="Firefox_27" />
									<form:option value="Chrome_46" label="Chrome_46" />
									<form:option value="Chrome_45" label="Chrome_45" />
									<form:option value="Chrome_44" label="Chrome_44" />
									<form:option value="Chrome_43" label="Chrome_43" />
									<form:option value="Chrome_42" label="Chrome_42" />
									<form:option value="Chrome_41" label="Chrome_41" />
									<form:option value="Chrome_40" label="Chrome_40" />
									<form:option value="Chrome_39" label="Chrome_39" />
									<form:option value="Chrome_38" label="Chrome_38" />
									<form:option value="Chrome_37" label="Chrome_37" />
									<form:option value="Chrome_36" label="Chrome_36" />
									<form:option value="Chrome_35" label="Chrome_35" />
									<form:option value="Chrome_34" label="Chrome_34" />
									<form:option value="IE_11" label="IE_11" />
									<form:option value="IE_10" label="IE_10" />
								</form:select>
							</div>
							<label class="col-sm-3 control-label"
								for="strExecuteParallelTestcases">Execute Test Cases Parallely</label>
							<div class="col-sm-1">
								<form:checkbox style="width: 20px;height: 20px;display: block;"
									path="strExecuteParallelTestcases"
									id="strExecuteParallelTestcases" value="Y"
									class="form-control" />								
							</div>
						</div>		
						
						<c:if test="${executionBean.showAlm == true}">
						<div class="form-group">
							<label class="col-sm-2 control-label" for="almTestSetId">Sync
								ALM</label>
							<div class="col-sm-2">
								<form:checkbox style="width: 20px;height: 20px;display: block;" path="isAlmSynced" id="isAlmSyncdid" value="Y"
									class="form-control" onclick="toggleAlmFields();"/>
							</div>
							
							<label class="col-sm-2 control-label" for="almTestSetId">ALM
								Test Set Id</label>
							<div class="col-sm-2">
								<form:input maxlength="5" path="almTestSetId"
									id="almTestSetIdId" class="form-control" />
							</div>

							<label class="col-sm-2 control-label" for="almTestSetId">Test
								Case Folder</label>
							<div class="col-sm-2">
								<form:input maxlength="50" path="testCaseFolderName"
									id="testCaseFolderNameId" class="form-control" />
							</div>
						</div>
						</c:if>
										
						<!-- <div class="form-group"> -->
						<div id="testCaseMatrix">
							<input type="hidden" title="${executionBean.testCaseList}"
								id="tastecaselistId">
							<div class="form-group">
								<label class="col-sm-2 control-label">Recorded Test Suite</label>
								<div class="col-sm-10">
									<c:forEach items="${executionBean.testCaseHolderList}"
										var="testCaseHolderObject" varStatus="testCaseHolderListCount">

										<label class="col-sm-2 control-label"><p align="left">${testCaseHolderObject.excelSheet}</p></label>
										<table class="table table-bordered" id="recordTable">
											<thead>
												<tr>
													<th width="20%">Test Case Name</th>
													<th width="18%">Reference OS</th>
													<th width="20%">Reference Browser</th>
													<th width="18%">Form Factor</th>
													<th width="10%"><input id="selectAll"
														onclick="selectAllCases(this);"
														data-tableId="recordTable_${testCaseHolderListCount.index}"
														type="checkbox" class="css-checkbox" /> Select</th>
													<th width="14%">Priority</th>
												</tr>
											</thead>

											<tbody>
												<c:forEach items="${testCaseHolderObject.testCaseSuitList}"
													var="testSuitsList" varStatus="theCount">
													<tr>
														<td>${testSuitsList.testCaseName}</td>
														<td>${testSuitsList.referenceOS}</td>
														<td><select id="RBVC_${testCaseHolderObject.excelSheet}---ENS---${testSuitsList.testCaseName}" >
														    <option value="Select" label="Select">Select</option>
															<option value="Firefox_40" label="Firefox_40">Firefox_40</option>
															<option value="Firefox_39" label="Firefox_39">Firefox_39</option>
															<option value="Firefox_38" label="Firefox_38">Firefox_38</option>							
															<option value="Firefox_37" label="Firefox_37">Firefox_37</option>
															<option value="Firefox_36" label="Firefox_36">Firefox_36</option>
															<option value="Firefox_35" label="Firefox_35">Firefox_35</option>
															<option value="Firefox_34" label="Firefox_34">Firefox_34</option>
															<option value="Firefox_33" label="Firefox_33">Firefox_33</option>
															<option value="Firefox_32" label="Firefox_32">Firefox_32</option>
															<option value="Firefox_31" label="Firefox_31">Firefox_31</option>
															<option value="Firefox_30" label="Firefox_30">Firefox_30</option>
															<option value="Firefox_29" label="Firefox_29">Firefox_29</option>
															<option value="Firefox_28" label="Firefox_28">Firefox_28</option>
															<option value="Firefox_27" label="Firefox_27">Firefox_27</option>
															<option value="Chrome_46" label="Chrome_46">Chrome_46</option>
															<option value="Chrome_45" label="Chrome_45">Chrome_45</option>
															<option value="Chrome_44" label="Chrome_44">Chrome_44</option>
															<option value="Chrome_43" label="Chrome_43">Chrome_43</option>
															<option value="Chrome_42" label="Chrome_42">Chrome_42</option>
															<option value="Chrome_41" label="Chrome_41">Chrome_41</option>
															<option value="Chrome_40" label="Chrome_40">Chrome_40</option>
															<option value="Chrome_39" label="Chrome_39">Chrome_39</option>
															<option value="Chrome_38" label="Chrome_38">Chrome_38</option>
															<option value="Chrome_37" label="Chrome_37">Chrome_37</option>
															<option value="Chrome_36" label="Chrome_36">Chrome_36</option>
															<option value="Chrome_35" label="Chrome_35">Chrome_35</option>
															<option value="Chrome_34" label="Chrome_34">Chrome_34</option>
															<option value="IE_11" label="IE_11">IE_11</option>
															<option value="IE_10" label="IE_10">IE_10</option></select></td>
														<td>${testSuitsList.formFactor}</td>
														<td><input type="checkbox" name="mavuno_testcasename"
															id="${testCaseHolderObject.excelSheet}---ENS---${testSuitsList.testCaseName}"
															onclick="selectTestURL(this)" 
															class="css-checkbox" 
															data-tableId="recordTable_${testCaseHolderListCount.index}"/>
															<label
															for="${testCaseHolderObject.excelSheet}---ENS---${testSuitsList.testCaseName}"
															class="css-label">&nbsp;</label></td>
														<!-- Dont Change the ID -->
														<td><select name="priorityDropdown"
															id="Drop_${testCaseHolderObject.excelSheet}---ENS---${testSuitsList.testCaseName}">
																<option selected="selected" value="Normal">Normal</option>
																<option value="High">High</option>
																<option value="Critical">Critical</option>
														</select></td>
													</tr>
												</c:forEach>
											</tbody>
										</table>
										<input type="hidden" id="hiddenBrowserMatrixData"
											value="${executionBean.htmlChunk}" />
										<input type="hidden" id="hiddenBatchName"
											value="${executionBean.batchName}" />
										<input type="hidden" id="hiddenOSBrowserBeanList"
											value="${executionBean.oSBrowserBeanList}" />
										<%-- <input  type="hidden" name="file2" id="file2" 
									value="${executionBean.excelFileName}" disabled /> --%>
										<form:hidden path="excelFileName" id="file2" />
	&nbsp;&nbsp;&nbsp;
	   </c:forEach>
									<div>
										<font color="red"> <label id="testNumbers"
											value="blank" style="color: green; font-size: 15px;"></label>
										</font>
										<%-- <c:if test="${executionBean.checkUserAlmEnabled == true}">
				<br>
				<input type="checkbox" name="enableQCCheckbox"
					id="enableQCCheckboxId" onclick="showAlmDetailsDiv();">&nbsp;&nbsp;<label
					id="testNumbers" value="blank"
					style="color: green; font-size: 15px;">Enable QC For this
					batch.&nbsp;&nbsp;</label>
			</c:if> --%>
									</div>
								</div>
							</div>
						</div>

                        <c:if test="${executionBean.gridType==':Selenium'}">
						<div class="form-group">
							<div id="deviceSelectionDiv"></div>
							<label class='col-sm-2 control-label' for='testcase'>Select Target Platform</label>
							<div class='col-sm-10'>
								<table class='table table-bordered' id='deviceSelectionDiv'
									style="margin-bottom: 7.5px !important;">
									<tr>
										<td><div class="form-group">
												<label class="col-sm-8 control-label">Desktop
													</label>
												<div class="col-sm-1">
													<input type="checkbox"
														style="width: 20px; height: 20px; display: block;"
														value="Desktop" class="form-control"
														onclick="toggleDeviceSelectionDiv('desktopDeviceSelectionId');">
												</div>
											</div></td>
										<td><div class="form-group">
												<label class="col-sm-8 control-label">Mobile
													</label>
												<div class="col-sm-1">
													<input type="checkbox"
														style="width: 20px; height: 20px; display: block;"
														value="Mobile" class="form-control"
														onclick="toggleDeviceSelectionDiv('mobileSelectionDivId');">
												</div>
											</div></td>
										<td style="display: none;"><div class="form-group">
												<label class="col-sm-8 control-label">Tablet
													Execution</label>
												<div class="col-sm-1">
													<input type="checkbox" style="width: 20px; height: 20px;"
														value="Tablet" class="form-control"
														onclick="toggleDeviceSelectionDiv('tabletSelectionDivId');">
												</div>
											</div></td>
									</tr>
								</table>
							</div>
						</div>
						
						<div class="panel panel-default" id="desktopDeviceSelectionId"
							style="display: none;">
							<div class="panel-heading"
								style="background-color: #E5E5E5 !important;">
								<font face="verdana" size="5px" color="rgb(82, 80, 80)">Desktop
									Execution</font>
							</div>
							<div class="panel-body" style=""
								id="PanelBod_${testCase.referenceObject.testScriptName}">
								<div class="form-group">
									<!-- Browser matrix table -->
									<div id="browserOSMatrix"></div>
									<div class="form-group">
										<div id="browserOSMatrix"></div>
										<div>
											<label class='col-sm-2 control-label' for='testcase'>OS
												Selection</label>
											<div class='col-sm-10'>
												<table class='table table-bordered'
													id='operatingSytsemRecordTable'
													style="margin-bottom: 7.5px !important;">
													<tr>
														<c:forEach items="${executionBean.oSBrowserBeanList}"
															var="oSBrowserBeanObj" varStatus="theCount">
															<td id="operatingSystemTd-${oSBrowserBeanObj.osName}'"
																style="cursor: pointer; border: 1px solid #aeaeae;"
																onfocus="this.className='btnHoverClass'">
																<div style="font-size:9px;" id='operatingSystemDiv-${oSBrowserBeanObj.osName}'
																	name='${oSBrowserBeanObj.osName}'
																	onclick='javascript:showBrowserOption(this.id);'>
																	<img src='${oSBrowserBeanObj.imgName}' height="16px"
																		width="16px" alt="" /> ${oSBrowserBeanObj.osName}
																</div>
															</td>
														</c:forEach>
													</tr>
												</table>
											</div>
										</div>
										<div>
											<label class='col-sm-2 control-label' for='testcase'
												id="browserOptionLabelId" style="display: none;">Browser
												Selection</label>
											<div class='col-sm-10' id="browserOptionsDiv">
												<table class='table table-borderedmodified'
													id='broswerOptionTableId'
													style="margin-bottom: 8px !important;">
													<tr>
														<c:forEach items="${executionBean.oSBrowserBeanList}"
															var="oSBrowserBeanObj" varStatus="theCountOuter">
															<table>
																<tr id='browserNameRow-${oSBrowserBeanObj.osName}'
																	style="display: none;" class="checkRow">
																	<c:forEach items="${oSBrowserBeanObj.browBeanList}"
																		var="browBeanObj" varStatus="theCount">
																		<td
																			id='browserNameTd-${oSBrowserBeanObj.osName}-${browBeanObj.browserName}'>
																			<div
																				style="height: 32px; width: 140px; padding-top: 3px; cursor: pointer; border: 1px solid #aeaeae;"
																				id='browserNameDiv-${oSBrowserBeanObj.osName}-${browBeanObj.browserName}'
																				name='${browBeanObj.browserName}'
																				onclick='javascript:showBrowserVersionOption(this.id);'>
																				<p align="center">
																					<img src='${browBeanObj.browserImg}' height="20px"
																						width="20px" alt="" />&nbsp;&nbsp;${browBeanObj.browserName}
																				</p>
																			</div>
																		</td>
																	</c:forEach>
																</tr>
															</table>
														</c:forEach>
													</tr>
												</table>
											</div>
										</div>
										<div>
											<label class='col-sm-2 control-label' for='testcase'
												id="browVersLabelId"
												style="display: none; padding-top: 20px;">Browser
												Version</label>
											<div class='col-sm-10' id="browserVerDivId">
												<table class='table table-borderedmodified'
													id='broswerRecordTable'>
													<tr>
														<c:forEach items="${executionBean.oSBrowserBeanList}"
															var="oSBrowserBeanObj" varStatus="theCountOuter">
															<!-- 	<div id="browserVerDivId"> -->
															<c:forEach items="${oSBrowserBeanObj.browBeanList}"
																var="browBeanObj" varStatus="theCount">
																<table>
																	<tr
																		id='browserVersionRow-${oSBrowserBeanObj.osName}-${browBeanObj.browserName}'
																		class="checkRowInner" style="display: none;">
																		<c:forEach items="${browBeanObj.browserVersion}"
																			var="browBeanObjVersion" varStatus="theCountInner">
																			<td
																				id='browserVersionTd-${oSBrowserBeanObj.osName}-${browBeanObj.browserName}-${browBeanObjVersion}'>
																				<div
																					style="height: 26px; width: 35px; cursor: pointer; border: 1px solid #aeaeae;"
																					id='browserVersionDiv-${oSBrowserBeanObj.osName}-${browBeanObj.browserName}-${browBeanObjVersion}'
																					name='${browBeanObjVersion}'
																					onclick='javascript:selectedBrowserVersion(this.id);'>
																					<p align="center">${browBeanObjVersion}</p>
																				</div>
																		</c:forEach>
																	</tr>

																</table>
															</c:forEach>
														</c:forEach>
													</tr>
												</table>
											</div>
											
											<div style="padding-left: 170px;">
												<div id="addBrowserButton" style="display: none;">
													<input onclick="addingOption();" type="button"
														style="margin-top: 15px; border-radius: 6px; font-size: 12px; line-height: 1.43; padding: 7px 12px; color: #fff; background-color: #5CB85C; border-color: #5CB85C;"
														name="Add Browser" value="Add Browser" />
												</div>
											</div>
										</div>
										<br>
									</div>
								</div>
							</div>
						</div>

						<div class="panel panel-default" id="mobileSelectionDivId"
							style="display: none;">
							<div class="panel-heading"
								style="background-color: #E5E5E5 !important;" id="">
								<font face="verdana" size="5px" color="rgb(82, 80, 80)">Mobile
									Execution Options</font>
							</div>
							<div class="panel-body" style=""
								id="PanelBod_${testCase.referenceObject.testScriptName}">
								<div class="form-group">
									<div id="browserOSMatrix"></div>
									<label class='col-sm-2 control-label' for='testcase'>Mobile
										Device </label>
									<div class='col-sm-10'>
										<table class='table table-bordered' id='mobileDeviceTable'
											style="margin-bottom: 7.5px !important;">
											<tr>
												<div class="col-sm-3">
													<select id="mobileOSDropdown" class="form-control"
														onchange="configureDropDownLists(this,document.getElementById('mobileDropdown'),document.getElementById('mobileBrowserDropdown'))">
														<option value="Android">Android</option>
														<option value="iOS">iOS</option>
													</select>
												</div>
												<div class="col-sm-3">
													<select id="mobileDropdown" class="form-control">
													</select>
												</div>
											</tr>
											<tr>
												<div class="col-sm-3">
													<select id="mobileBrowserDropdown" class="form-control">
													</select>
												</div>
												<div id="addBrowserButton">
													<input onclick="addingMobile();" type="button"
														style="border-radius: 6px; font-size: 12px; line-height: 1.43; padding: 7px 12px; color: #fff; background-color: #5CB85C; border-color: #5CB85C;"
														name="Add Device" value="Add Device" />
												</div>
											</tr>
										</table>
									</div>
								</div>
								<div style="padding-left: 170px;"></div>
							</div>
						</div>
						<div class="panel panel-default" id="tabletSelectionDivId"
							style="display: none;">
							<div class="panel-heading"
								style="background-color: #E5E5E5 !important;" id="">
								<font face="verdana" size="5px" color="rgb(82, 80, 80)">Tablet
									Execution</font>
							</div>
							<div class="panel-body" style=""
								id="PanelBod_${testCase.referenceObject.testScriptName}">
								<div class="form-group">
									<div id="browserOSMatrix"></div>
									<label class='col-sm-2 control-label' for='testcase'>Tablet
										Device</label>
									<div class='col-sm-10'>
										<table class='table table-bordered'
											id='operatingSytsemRecordTable'
											style="margin-bottom: 7.5px !important;">
											<tr>
												<div class="col-sm-3">
													<select id="tabletOSDropdown" class="form-control">
														<option value="Android">Android</option>
														<option value="iOS">iOS</option>
													</select>
												</div>
												<div class="col-sm-3">
													<select id="tabletDropdown" class="form-control">
														<option value="Apple iPad 1">Apple iPad 1</option>
														<option value="Samsung Tab">Samsung Tab</option>
														<option value="Amazon Kindle">Amazon Kindle</option>
														<option value="LG Optimus Tab">LG Optimus Tab</option>
													</select>
												</div>
											</tr>
											<tr>
												<div class="col-sm-3">
													<select id="tabletBrowserDropdown" class="form-control">
														<option value="Chrome">Chrome</option>
													</select>
												</div>
											</tr>
											<div id="addBrowserButton">
												<input onclick="addingTablet();" type="button"
													style="border-radius: 6px; font-size: 12px; line-height: 1.43; padding: 7px 12px; color: #fff; background-color: #5CB85C; border-color: #5CB85C;"
													name="Add Device" value="Add Device" />
											</div>
											</tr>
										</table>
									</div>
								</div>
							</div>
						</div>
						</c:if>
						
						<c:if test="${executionBean.gridType==':Perfecto'}">
<div class="panel panel-default" id="perfectoSelectionDivId">
	<div class="panel-heading"
		style="background-color: #E5E5E5 !important;" id="">
		<font face="verdana" size="5px" color="rgb(82, 80, 80)">Perfecto Execution Options</font>
	</div>
	<div class="panel-body" style="">
		<%-- id="PanelBod_${testCase.referenceObject.testScriptName}"> --%>
		<div class="form-group">
            <!-- <div id="browserOSMatrix"></div> -->
			<label class='col-sm-2 control-label'>Mobile Devices </label>
			<div class='col-sm-10'>
				<table class='table table-bordered' style="margin-bottom: 7.5px !important;">
					<tr>
						<div class="col-sm-3">
							<c:if test="${fn:length(executionBean.perfectoDeviceList) gt 0}">
							<select id="perfectoMobileDropdown" onchange="populateUdidDropdown(this.value);" class="form-control">
							<option value='Select'>Select</option>
							<c:forEach items="${executionBean.perfectoDeviceList}" var="perfectoDevice" varStatus="perfectoDeviceCount">
								<option value='${perfectoDevice.deviceName}'>${perfectoDevice.deviceName}</option>
							</c:forEach>
							</select>
							</c:if>
						</div>
						
						<div class="col-sm-3" id="udidDiv" style="display:none;">
							<select id="perfectoMobileUdidDropdown" name="perfectoMobileUdidDropdown" class="form-control">
							</select>
						</div>
					</tr>
					
					<tr>
						<div id="addBrowserButton">
							<input onclick="addingPerfectoMobile();" type="button"
								style="border-radius: 6px; font-size: 12px; line-height: 1.43; padding: 7px 12px; color: #fff; background-color: #5CB85C; border-color: #5CB85C;"
								name="Add Device" value="Add Device" />
						</div>
					</tr>
				</table>
			</div>
		</div>
		<div style="padding-left: 170px;"></div>
	</div>
</div>
</c:if>

						<div class="form-group">
							<div id="selectedBrowserParentId" class="form-group">
								<div class='col-sm-10' id="displayDiv">
									<c:forEach items="${executionBean.executionMatrixForEachTest}"
										var="selectedOsBrowser" varStatus="ucount">
										<div class="showresult-outerdiv"
											id="resultOuterDivId-${ucount.index}">
											<div class="showresult-innerdiv"
												id="resultInnerDivId-${ucount.index}"
												data-osName="${selectedOsBrowser.operatingSystem}"
												data-brName="${selectedOsBrowser.selectedBroswer}"
												data-brVrName="${selectedOsBrowser.broswerVersion}"
												data-udid="${selectedOsBrowser.udid}">
												<c:choose>
													<c:when
														test="${fn:contains(selectedOsBrowser.operatingSystem, '-MOBILEDEVICE-')}">
														<img src="resources/images/mobileDevice.png" width="160px"
															height="160px" alt="Chrome">
													</c:when>
													<c:otherwise>
														<c:choose>
															<c:when
																test="${selectedOsBrowser.selectedBroswer == 'Chrome'}">
																<img src="resources/images/Chrome.png" width="160px"
																	height="160px" alt="Chrome">
															</c:when>
															<c:when
																test="${selectedOsBrowser.selectedBroswer == 'FF'}">
																<img src="resources/images/FireFox.png" width="155px"
																	height="160px" alt="FireFox">
															</c:when>
															<c:when
																test="${selectedOsBrowser.selectedBroswer == 'IE'}">
																<img src="resources/images/InternetExplorer.png"
																	width="160px" height="160px" alt="InternetExplorer">
															</c:when>
															<c:when
																test="${selectedOsBrowser.selectedBroswer == 'Safari'}">
																<img src="resources/images/Safari.png" width="160px"
																	height="160px" alt="InternetExplorer">
															</c:when>
														</c:choose>
													</c:otherwise>
												</c:choose>
												<div class="thumbnail-footer">
													${selectedOsBrowser.selectedBroswer}
													<c:choose>
														<c:when
															test="${fn:contains(selectedOsBrowser.operatingSystem, '-MOBILEDEVICE-')}">
															<c:set var="string1"
																value="${selectedOsBrowser.operatingSystem}" />
														on ${fn:substringAfter(string1,'-MOBILEDEVICE-')} using ${fn:substringBefore(string1,'-MOBILEDEVICE-')}
													</c:when>
														<c:otherwise>
														${selectedOsBrowser.broswerVersion} on
													${selectedOsBrowser.operatingSystem}
													</c:otherwise>
													</c:choose>
													&nbsp;&nbsp;<img src="resources/images/deleteResult.png"
														width="20px" height="20px" alt="Delet"
														id="resultInnerDivId-${ucount.index}"
														onclick="javascript:deleteIcon(this.id);">
														<c:if test="${fn:length(selectedOsBrowser.udidListOfDevice) gt 0}">
														<select id="device_${ucount.index}" onchange='setUdid(this.id);'>
														<c:forEach items="${selectedOsBrowser.udidListOfDevice}"
										                var="deivceUdid" varStatus="udidCount">
										               <font color="black"> <option value='${deivceUdid}'>${deivceUdid}</option></font>
										                </c:forEach>
									                    </select>
									                    </c:if>
												</div>
											</div>
										</div>
									</c:forEach>
								</div>
							</div>
						</div>
						
						<c:if test="${executionBean.gridType=='Perfecto'}">
						<div class="panel panel-default" id="perfectoSelectionDivId">
	<div class="panel-heading"
		style="background-color: #E5E5E5 !important;" id="">
		<font face="verdana" size="5px" color="rgb(82, 80, 80)">Perfecto Execution Options</font>
	</div>
	<div class="panel-body" style="">
		<%-- id="PanelBod_${testCase.referenceObject.testScriptName}"> --%>
		<div class="form-group">
            <!-- <div id="browserOSMatrix"></div> -->
			<label class='col-sm-2 control-label'>Mobile Devices </label>
			<div class='col-sm-10'>
				<table class='table table-bordered' style="margin-bottom: 7.5px !important;">
					<tr>
						<div class="col-sm-3">
							<select id="perfectoMobileDropdown" class="form-control">
							<c:forEach items="${executionBean.perfectoDeviceList}" var="perfectoDevice" varStatus="perfectoDeviceCount">
								<option value='${perfectoDevice.udid}--OSNAME--${perfectoDevice.deviceOs}'>${perfectoDevice.deviceName}</option>
							</c:forEach>
							</select>
						</div>
					</tr>
					<tr>
						<div id="addBrowserButton">
							<input onclick="addingPerfectoMobile();" type="button"
								style="border-radius: 6px; font-size: 12px; line-height: 1.43; padding: 7px 12px; color: #fff; background-color: #5CB85C; border-color: #5CB85C;"
								name="Add Device" value="Add Device" />
						</div>
					</tr>
				</table>
			</div>
		</div>
		<div style="padding-left: 170px;"></div>
	</div>
</div>
						</c:if>
						
						<div class="panel panel-default" id="deleteOptionDivId"
							style="display: block;">
							 <input
								onclick="deleteOption();" type="button"
								class="btn btn-lg btn-success btn-block"
								name="Delete All Browser(s)" value="Delete All Browser(s)" />
						</div>
						
					    <div class="panel panel-default" id="startExecution">
								<input type="button" class="btn btn-lg btn-success btn-block"
									onclick="submitForm();" id="startExecution"
									name="Start Execution" value="Start Execution">
						</div>
						
						<div class="clearBoth"></div>
						<form:hidden path="gridType" name="gridTypetypeName" id="gridTypetypeId"/>
						<form:hidden path="selectedBroswer" id="selectedBrowsers" />
						<font color="red"><form:errors path="selectedBroswer"></form:errors></font>
						<form:hidden path="referenceBrowserVersionCombo" id="referenceBrowserVersionCombo" />
						<font color="red"><span id="selectedBroswerError"></span></font>
						<form:hidden path="testCaseNames" id="selectedTestCases" />
						<font color="red"><form:errors path="testCaseNames"></form:errors></font>
						<font color="red"><span id="testCaseNamesError"></span></font>
						<form:hidden path="batchName" id="batchName" />
						<font color="red"><form:errors path="batchName"></form:errors></font>
						<form:hidden path="excel_File_Name" id="excel_File_Name" />
						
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
		
		<input type="hidden" name="gridTypeHiddenFieldName" id="gridTypeHiddenFieldId" value="${executionBean.gridType}">
		
		<!-- modal content -->
		<!-- Load jQuery, SimpleModal and Basic JS files -->
		<script type='text/javascript' src='resources/js/jquery.js'></script>
		<script type='text/javascript'
			src='resources/js/jquery.simplemodal.js'></script>
		<script type='text/javascript' src='resources/js/basic.js'></script>
		<script src="resources/js/jquery.multiple.select.js"></script>
		
<script src="http://code.jquery.com/jquery-1.9.1.js"></script>
<script src="http://code.jquery.com/ui/1.10.2/jquery-ui.js"></script>
		<script>
		
			$(document).ready(function(){
				document.getElementById('autoExecuteLimitCount').disabled=true;
				document.getElementById('scheduledDate').disabled=true;
				document.getElementById('scheduledHour').disabled=true;
				document.getElementById('scheduledMin').disabled=true;
			var contextPath= "<%=request.getContextPath()%>";
								var inputElements = $("[name=mavuno_testcasename]");
								var testIndexes = $("#tastecaselistId").attr(
										"title").replace("[", "").replace("]",
										"");
								var temp = new Array();
								temp = testIndexes.split(",");
								for (var i = 0; i < inputElements.length; i++) {
									var idOfInput = inputElements[i]
											.getAttribute("id");
									for (j in temp) {
										if (idOfInput == temp[j].trim()) {
											inputElements[i].checked = true;
											selTestCases.push(idOfInput);
										}
									}

								}
								$("#selectedTestCases").val(selTestCases);
								document.getElementById("testNumbers").innerHTML = "Number of selected test cases : "
										+ selTestCases.length;
								if ($('input[name=mavuno_testcasename]')
										.filter(':not(:checked)').length === 0) {
									$('#selectAll').prop('checked', true);
								}
							});
			
			function setUdid(idOfDrop){
				var modIdOfDrop = idOfDrop.split("_")[1];
				var idOfDiv = "resultInnerDivId-"+ modIdOfDrop;
				var selectedUdid = document.getElementById(idOfDrop);
				var selectedUdidValue = selectedUdid.options[selectedUdid.selectedIndex].value;
				var correspondingDiv = document.getElementById(idOfDiv);
				correspondingDiv.setAttribute("data-udid",selectedUdidValue);
			}
			
		</script>
	</div>
</body>
</html>