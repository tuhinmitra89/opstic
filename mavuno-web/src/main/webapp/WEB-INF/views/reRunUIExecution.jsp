<!DOCTYPE html>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<html>
<head>
<meta charset="UTF-8">
<link rel="shortcut icon" href="resources/images/capgemini_trademark.png">
<title>Mavuno Automation Tool</title>
<%@ page session="true"%>
<meta name="description" content="" />
<meta name="keywords" content="Cross Browser Automation Tool" />
<!-- <link href="resources/css/style.css" rel="stylesheet" type="text/css" /> -->
<!-- <link href="resources/css/multiple-select.css" rel="stylesheet" /> -->
<!-- Page styles -->
<link type='text/css' href='resources/css/demo.css' rel='stylesheet' media='screen' />
<!-- Contact Form CSS files -->
<link type='text/css' href='resources/css/basic.css' rel='stylesheet' media='screen' />
<link href="resources/css/bootstrap/css/bootstrap.css" rel="stylesheet">
<link href="resources/css/style.css" rel="stylesheet" type="text/css" />
<script src="resources/js/jquery.js"></script>
<script src="resources/js/html5shiv.js"></script>
<script src="resources/js/execution.js"></script>
<!-- <script src="resources/js/html5shiv.js"></script> -->
<!-- <script src="//ajax.googleapis.com/ajax/libs/jquery/1.9.1/jquery.min.js"></script> -->
<script src="resources/js/bootstrap/js/bootstrap.min.js"></script>
<script type="text/javascript" src="resources/js/uiExecution.js"></script>
</head>
<body>
	<div class="main-container" id="execution-page">
		 <div class="header">			
			<div class="sub-header-top">
				<div class="container">
					   <span>Next Generation Digital Testing Solution  | Hello ${sessionScope.authenticated_user}</span>
					   <b><span class="logoutSpan"><a href="viewResetPassword" style="color: #45BF4F;">Change Password</a>&nbsp;&nbsp;&nbsp;&nbsp;<a href="processLogOut" style="color: #45BF4F;">Logout</a></span></b>						
				</div>					
		   </div>

			<div class="sub-header-logo">
				<div class="container">
					<div class="row">
					  <div class="col-md-8">
						<img class="app-logo" src="resources/images/optik.png">
					  </div>			
					  <div class="col-md-1"></div>
					  <div class="col-md-3">
						<%-- <form class="search-form" role="form">	
							<input type="text" class="form-control" placeholder="Enter keyword to Search">
						</form>  --%>
					  </div>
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
								<li><a href="executionFunctionalUI">Functional UI Execution</a></li>
							</ul>						
						</li>
						<li><a href="results">Dashboard</a></li>
						<li><a href="settings">Settings</a></li>
						<li><a href="help">Help</a></li>
						<li><img src="resources/images/logo.png" ></li>
					</ul>    
					<div style="clear:both"></div>
				</div>
			</div>  			
		</div>
		

		<div id="middle-wrapper" class="container content">
			<div class="panel-heading"
					style="background-color: #5cb85c !important;">
					<font color="#2a6496" face="verdana" size="5px">Re-Run UI EXECUTION</font>
			</div>
			<div class="panel panel-default">
				<div class="panel-body">
					<form:form id="startUIFormId" action="startUIExecution" method="POST" 	modelAttribute="executionBean" commandName="executionBean" class="form-horizontal">
					<form:hidden path="gridType" name="gridTypetypeName" id="gridTypetypeId"/>						
						<div class="form-group">
						<input type="hidden" name="gridTypeHiddenFieldName" id="gridTypeHiddenFieldId" value="${executionBean.gridType}">
							<label class="col-sm-2 control-label" for="uploadfile">Upload Excel	File</label>
							<div class="col-sm-7">
							<table id="inputExcelTable" style="width: 100%;">
									<tbody>
										<c:forEach items="${executionBean.uiTestCaseSuitHolderList}"
											var="uiTestCaseHolderListObject"
											varStatus="uiTestCaseHolderListObjCount">
											<tr id='${uiTestCaseHolderListObjCount}'>
												<td><input name="dummyExcelName" id="dummyExcelName"
													type="text" class="form-control"
													placeholder="${uiTestCaseHolderListObject.excelSheetName}" disabled /></td>
											</tr>
										</c:forEach>
									</tbody>
								</table>
								</div>
							<div class="col-sm-3">
								<button type="button" class="btn btn-default btn-block" disabled>Submit</button>						
							</div>
						</div>						
						<div class="form-group" id="batchNameSection" style="display: block;">
							<label class="col-sm-2 control-label"  for="referenceOS">Batch Name</label>
							<div class="col-sm-10" >
								<label id="lblBatchName" path="lblBatchName" style="font-weight: normal;"  class="form-control">${executionBean.batchName}</label>								
							</div>
						</div>
						<div class="form-group">
							<label class="col-sm-2 control-label" for="referenceOS">Reference Browser/ OS Combination</label>
							<div class="col-sm-7">
								<form:select path="referenceOS" id="referenceOS" placeholder="Reference OS" onchange="pouplateBrowsers();" class="form-control" title="${executionBean.referenceOS}"/>	
								<font color="red"><form:errors path="referenceOS"></form:errors></font>														
							</div>
							<div class="col-sm-3">								
								<form:select path="combinedReferenceBrowserVer" id="referenceBrowser" placeholder="Reference Browser" class="form-control" title="${executionBean.referenceBrowser}-${executionBean.referenceBrowserVersion}"/>
								<font color="red"><form:errors path="combinedReferenceBrowserVer"></form:errors></font>								
							</div>
						</div>
						
						<div class="form-group">
							<label class="col-sm-2 control-label"  for="formFactor">Form Factor</label>
							<div class="col-sm-10">
								<form:select path="formFatcor" id="formFactor" placeholder="Form Factor" class="form-control" title="${executionBean.formFatcor}"/>
								<font color="red"><form:errors path="formFatcor"></form:errors></font>								
							</div>
						</div>
						<div class="form-group">
							<label class="col-sm-2 control-label"  for="sauceLabUrl">Enter Grid	Lab URL</label>
							<div class="col-sm-10">
								<font size="4px"><b>${executionBean.host}</b></font>
									<form:hidden path="host" id="sauceLabUrl"
									placeholder="Enter Grid Lab URL" class="form-control"
									required="true" />
							</div>
						</div>					
		<input type="hidden" title="${executionBean.testCaseList}" id="tastecaselistId">
<div>


	<label class="col-sm-2 control-label">URl Lists </label>
	<div class="col-sm-10">
	<c:forEach items="${executionBean.uiTestCaseSuitHolderList}"
					var="uiTestCaseSuitHolderListObj" varStatus="theCount">
	
	<label class="col-sm-2 control-label">${uiTestCaseSuitHolderListObj.excelSheetName}URls</label>
		<table class="table table-bordered" id="recordTable">
			<thead>
				<tr>
					<th colspan="2">Test Description</th>
					<th colspan="6">URL</th>
					<th><input id="selectAllurl" onclick="selectAllURLs();" type="checkbox" class="css-checkbox" /> Select </th>
				</tr>
			</thead>
			<tbody>
				<c:forEach items="${uiTestCaseSuitHolderListObj.uiTestCaseSuitList}"
					var="uITestCaseSuitList" varStatus="theCount">
					<tr>
						<td colspan="2">${uITestCaseSuitList.testDescription}</td>
						<td colspan="6">${uITestCaseSuitList.url}</td>
						<td><input type="checkbox"
							name="mavuno_urlname" value="${uITestCaseSuitList.url}"
							id="${uiTestCaseSuitHolderListObj.excelSheetName}---ENS---${uITestCaseSuitList.id}" onclick="selectTestURL(this.id, this.value);" class="css-checkbox" /> <label
							for="${uITestCaseSuitList.id}" class="css-label">&nbsp;</label></td>
					</tr>
				</c:forEach>
			</tbody>
		</table>
		
		<input type="hidden" id="hiddenBrowserMatrixData" value="${executionBean.htmlChunk}"/>
		<input type="hidden" id="hiddenBatchName" value="${executionBean.batchName}"/> 
	</c:forEach>
	 <div>
		 <label id ="testNumbers" value="blank" style="color:green; font-size: 15px;" ></label>
		 </div>
	</div>
</div>
						<div class="form-group">	
								<!-- Browser matrix table -->
								<div id="browserOSMatrix"></div>
								<div class="form-group">
	<div id="browserOSMatrix"></div>
	<div>
		<label class='col-sm-2 control-label' for='testcase'>OS
			Selection</label>
		<div class='col-sm-10'>
			<table class='table table-bordered' id='operatingSytsemRecordTable'
				style="margin-bottom: 7.5px !important;">
				<tr>
					<c:forEach items="${executionBean.oSBrowserBeanList}"
						var="oSBrowserBeanObj" varStatus="theCount">
						<td id="operatingSystemTd-${oSBrowserBeanObj.osName}'"
							style="cursor: pointer; border: 1px solid #aeaeae;"
							onfocus="this.className='btnHoverClass'">
							<div id='operatingSystemDiv-${oSBrowserBeanObj.osName}'
								name='${oSBrowserBeanObj.osName}'
								onclick='javascript:showBrowserOption(this.id);'>
								<img src='${oSBrowserBeanObj.imgName}' height="16px"
									width="16px" alt="" /> &nbsp;&nbsp;${oSBrowserBeanObj.osName}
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
			<table class='table table-borderedmodified' id='broswerOptionTableId'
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
			id="browVersLabelId" style="display: none; padding-top: 20px;">Browser
			Version</label>
		<div class='col-sm-10' id="browserVerDivId">
			<table class='table table-borderedmodified' id='broswerRecordTable'>
				<tr>
					<c:forEach items="${executionBean.oSBrowserBeanList}"
						var="oSBrowserBeanObj" varStatus="theCountOuter">
						<!-- 	<div id="browserVerDivId"> -->
						<c:forEach items="${oSBrowserBeanObj.browBeanList}"
							var="browBeanObj" varStatus="theCount">
							<table>
								<tr id='browserVersionRow-${oSBrowserBeanObj.osName}-${browBeanObj.browserName}'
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

<div id="selectedBrowserParentId" class="form-group">
	<label class='col-sm-2 control-label' id="selectedBrowserLabelId"
		style="display: block; padding-top: 20px;">Browsers</label>
	<div class='col-sm-10' id="displayDiv">
		<c:forEach items="${executionBean.executionMatrixForEachTest}"
								var="selectedOsBrowser" varStatus="ucount">
			<div class="showresult-outerdiv" id="resultOuterDivId-${ucount.index}">
				<div class="showresult-innerdiv" id="resultInnerDivId-${ucount.index}" data-osName="${selectedOsBrowser.operatingSystem}" data-brName="${selectedOsBrowser.selectedBroswer}" data-brVrName="${selectedOsBrowser.broswerVersion}">
					<c:choose>
						 <c:when test="${selectedOsBrowser.selectedBroswer == 'Chrome'}">
						 	<img src="resources/images/Chrome.png" width="160px" height="160px" alt="Chrome">
						 </c:when>
						 <c:when test="${selectedOsBrowser.selectedBroswer == 'FF'}">
						 	<img src="resources/images/FireFox.png" width="160px" height="160px" alt="FireFox">
						 </c:when>
						 <c:when test="${selectedOsBrowser.selectedBroswer == 'IE'}">
						 	<img src="resources/images/InternetExplorer.png" width="160px" height="160px" alt="InternetExplorer">
						 </c:when>
						 <c:when test="${selectedOsBrowser.selectedBroswer == 'Safari'}">
						 	<img src="resources/images/Safari.png" width="160px" height="160px" alt="InternetExplorer">
						 </c:when>
					</c:choose>	 						
						<div class="thumbnail-footer">  ${selectedOsBrowser.selectedBroswer}  ${selectedOsBrowser.broswerVersion} on ${selectedOsBrowser.operatingSystem}&nbsp;&nbsp;<img src="resources/images/deleteResult.png" width="20px" height="20px" alt="Delet" id="resultInnerDivId-${ucount.index}" onclick="javascript:deleteIcon(this.id);"></div>
				</div>
			</div>
		</c:forEach>	
		</div>
	</div>
</div>

<div class="form-group" id="deleteOptionDivId" style="display: block;">
	<input
		onclick="deleteOption();" type="button"
		class="btn btn-lg btn-success btn-block"
		name="Delete All Browser(s)" value="Delete All Browser(s)" />
</div>

</div>
	<input type="hidden" id="startExecution"/>
	        
					    <div class="panel panel-default" id="startExecution">
								<input type="button" class="btn btn-lg btn-success btn-block"
									onclick="startUIExecution();" id="startExecution2"
									name="Start Execution" value="Start Execution">
						</div>
						
						<form:hidden id="selectedTestUrlsMapValues" path="selectedURLMapValues" />
						<font color="red"><form:errors path="selectedURLMapValues"></form:errors></font>
						<font color="red"><span id="selectedURLMapValuesError"></span></font>
						<form:hidden id="selectedTestUrlsMapKeys" path="selectedURLMapKeys" />
						<font color="red"><form:errors path="selectedURLMapKeys"></form:errors></font>
						<font color="red"><span id="selectedURLMapKeysError"></span></font>
						<form:hidden path="selectedBroswer" id="selectedBrowsers2"/>
						<font color="red"><form:errors path="selectedBroswer"></form:errors></font>
						<font color="red"><span id="selectedBrowsersError"></span></font>
						<form:hidden path="batchName" id="batchName"/>
						<font color="red"><form:errors path="batchName"></form:errors></font>
						<form:hidden path="excel_File_Name" id="excel_File_Name"/>
						<font color="red"><span id="referenceOSError"></span></font>
						<font color="red"><span id="combinedReferenceBrowserVerError"></span></font>
						<font color="red"><span id="formFatcorError"></span></font>						
					</form:form>
			
				</div>
		</div>
	</div>
		
		<div class="footer">
		  <div class="footer-title">	   
				<p class="text-center">&copy; 2016 Capgemini Company Confidential </p>		
		  </div>
		</div>		
		
		<script type='text/javascript' src='resources/js/jquery.js'></script>
		<script type='text/javascript'
			src='resources/js/jquery.simplemodal.js'></script>
		<script type='text/javascript' src='resources/js/basic.js'></script>
		<script src="resources/js/jquery.multiple.select.js"></script>
		
		<script>			
			$(document).ready(function(){				
				var contextPath= "<%=request.getContextPath()%>";
				
				var ctx = "${pageContext.request.contextPath}";
				var items = [];
				$.getJSON(ctx + "/resources/js/referenceOSBrowserList.js", function( data ) {
					 items.push( "<option>" + "Please Select" + "</option>" );
					  $.each( data, function( key, val ) {
					    items.push( "<option>" + key + "</option>" );
					  });
					  
					  $("#referenceOS").html(items.toString());
					  browserMatrixData = data;
					  var ele=document.getElementById('referenceOS');
					  var refVal=document.getElementById('referenceOS').title;
					  for(var i=0; i<ele.options.length; i++){
						if ( ele.options[i].text == refVal ) {
								ele.selectedIndex = i;
								}
							}
					  pouplateBrowsers();
					  var ele=document.getElementById('referenceBrowser');
					  var refVal=document.getElementById('referenceBrowser').title;
						  for(var i=0; i<ele.options.length; i++){
							if ( ele.options[i].text == refVal ) {
									ele.selectedIndex = i;
									}
								}
				});
				
				
				$.getJSON(ctx + "/resources/json/formFactorList.json", function( data ) {
					var formFactorList = data.formFactors;
					var items = [];
					
					if(formFactorList && formFactorList.length > 0){
						items.push( "<option>" + "Please Select" + "</option>" );
						for(var i = 0; i < formFactorList.length; i++){
							items.push( "<option>" + formFactorList[i] + "</option>" );
						}
						 $("#formFactor").html(items.toString());
						 var ele=document.getElementById('formFactor');
						 var refVal=document.getElementById('formFactor').title;
						  for(var i=0; i<ele.options.length; i++){
							if ( ele.options[i].text == refVal ) {
									ele.selectedIndex = i;
									}
								}
					}
				});
				var inputElements = $("[name=mavuno_urlname]");
				var urlIndexes = $("#tastecaselistId").attr("title").replace("[","").replace("]","");
				var temp = new Array();
				temp = urlIndexes.split(",");				
				for(var i=0; i<inputElements.length; i++){
					var idOfInput = inputElements[i].getAttribute("id");
					for(j in temp){
						if(idOfInput==temp[j].trim()){
							inputElements[i].checked = true;
							selTestUrlsValues.push(inputElements[i].value);
							selTestUrlsKeys.push(idOfInput);
						}
					}
					
				}
				if($('input[name=mavuno_urlname]').filter(':not(:checked)').length === 0){
					$('#selectAllurl').prop('checked', true);
				}
				
				document.getElementById("testNumbers").innerHTML="Number of selected test cases are:" + selTestUrlsKeys.length;
				});
		</script>
		<input type="hidden" name="gridTypeHiddenFieldName" id="gridTypeHiddenFieldId" value="${executionBean.gridType}">
</body>
</html>