<!DOCTYPE html>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<html>
<head>
<meta charset="UTF-8">
<link rel="shortcut icon"
	href="resources/images/capgemini_trademark.png">
<title>OPTIK Automation Tool</title>
<%@ page session="true"%>
<meta name="description" content="" />
<meta name="keywords" content="Cross Browser Automation Tool" />
<!-- Page styles -->
<link type='text/css' href='resources/css/demo.css' rel='stylesheet'
	media='screen' />
<!-- Contact Form CSS files -->
<link type='text/css' href='resources/css/basic.css' rel='stylesheet'
	media='screen' />
<link href="resources/css/bootstrap/css/bootstrap.css" rel="stylesheet">
<link href="resources/css/style.css" rel="stylesheet" type="text/css" />
<script src="resources/js/html5shiv.js"></script>
<script src="resources/js/execution.js"></script>
<script type='text/javascript' src='resources/js/jquery.js'></script>
<script type='text/javascript' src='resources/js/jquery.simplemodal.js'></script>
<script type='text/javascript' src='resources/js/basic.js'></script>
<script src="resources/js/jquery.multiple.select.js"></script>
<script type='text/javascript' src='resources/js/uiExecution.js'></script>
<script src="resources/js/bootstrap/js/bootstrap.min.js"></script>
<script type="text/javascript">
	function uploadFormData() {
		selTestUrlsValues=[];
		selTestUrlsKeys=[];	
		document.getElementById("fileError").innerHTML = "";
		var formData = new FormData($("#form2")[0]);
		document.getElementById("spinLoader").style.display='block';
		$.ajax({
			type : "POST",
			url : "uploadUrlExcel",
			data : formData,
			enctype : 'multipart/form-data',
			cache : false,
			contentType : false,
			processData : false,
			success : function(uploadResponse) {
				$('#testCaseMatrix').html(uploadResponse);
				if ($("#hiddenBrowserMatrixData").val()
						&& $("#hiddenBrowserMatrixData").val().length > 0) {
					//$("#browserOSMatrix").html($("#hiddenBrowserMatrixData").val());
					$("#hiddenBrowserMatrixData").val("");
				}
				$("#batchNameSection").show();
				$("#lblBatchName").text($('#hiddenBatchName').val());
				$("#batchName").val($('#hiddenBatchName').val());
				document.getElementById("spinLoader").style.display='none';
				},failure : function() {
					document.getElementById("spinLoader").style.display='none';
				}
			});
				document.getElementById('testCaseMatrix').style.display='block';
				document.getElementById('browserOSMatrix').style.display='block';		
	       	}	
	
	function checkExcel(){
		var tableRef = document.getElementById("inputExcelTable");
		var tableRowCount = tableRef.rows.length;
		if(tableRowCount>=5){
			alert( "You can add maximum 5 Excel Sheets." );
		} else{
			$('#inputExcelTable tbody').append('<tr id="inputExcelTable['+tableRowCount+']"><td height="40"><input name="file['+tableRowCount+']" id="file['+tableRowCount+']" type="file" class="form-control" /></td></tr>');
			$('#buttonTable tbody').append('<tr id="deleteExcelRow['+tableRowCount+']" onclick="deleteExcel(this.id);"><td height="40"><input type="button" class="btn btn-sm btn-delete btn-block" id="deleteExcel['+tableRowCount+']" name="Add Excel['+tableRowCount+']" value="Delete Excel"/></td><td>&nbsp;</td></tr>');
		}			
	}
	
	function deleteExcel(id){
		var count = parseInt(id.slice(15, id.lastIndexOf("]")));
		document.getElementById("inputExcelTable").deleteRow(count);
		document.getElementById("buttonTable").deleteRow(count);
		var tableRef = document.getElementById("inputExcelTable");
		var tableRowCount = tableRef.rows.length;
		for(var i=count+1;i<=tableRowCount;i++){
			var newCount = i-1;				
			document.getElementById("inputExcelTable["+i+"]").setAttribute("id","inputExcelTable["+newCount+"]");
			document.getElementById("deleteExcelRow["+i+"]").setAttribute("id","deleteExcelRow["+newCount+"]");
			document.getElementById("file["+i+"]").setAttribute("id","file["+newCount+"]");
			document.getElementById("deleteExcel["+i+"]").setAttribute("id","deleteExcel["+newCount+"]");
			document.getElementsByName("file["+i+"]")[0].setAttribute("name","file["+newCount+"]");
			document.getElementsByName("Add Excel["+i+"]")[0].setAttribute("name","Add Excel["+newCount+"]");
		}
	}
	
</script>
</head>
<body onload="on_load()">
	<div class="main-container" id="execution-page">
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
								<li><a href="executionFunctionalUI">Functional UI
										Execution</a></li>
								<li><a href="benchmarkExecution">Benchmark Execution</a></li>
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
					<font color="#2a6496" face="verdana" size="5px">UI EXECUTION</font>
				</div>
			<div class="panel panel-default">
				<div class="panel-body">
					<form enctype="multipart/form-data" id="form2"
						class="form-horizontal" role="form">
						<font color="red"><span id="fileError"></span></font>
						<div class="form-group">
							<label class="col-sm-2 control-label" for="uploadfile">Upload Test Suite</label>
							<div class="col-sm-7">
								<table id="inputExcelTable" style="width: 100%;">
									<tbody>
										<tr id="inputExcelTable[0]">
											<td height="40"><input name="file[0]" id="file[0]" type="file"
												class="form-control" /></td>
										</tr>
									</tbody>
								</table>
							</div>
							<div class="col-sm-3">
								<table id="buttonTable">
								<tbody>
									<tr>
										<!-- <td height="40"><input type="button" class="btn btn-sm btn-success btn-block"
									onclick="checkExcel();" id="addExcel"
									name="Add Excel" value="&nbsp;&nbsp;&nbsp;Add Excel&nbsp;&nbsp;&nbsp;"/></td>
									<td>&nbsp;</td> -->
										<td height="40">
											<input type="button" class="btn btn-md btn-success btn-block"
									onclick="javascript: loading();" id="Submit"
									name="Submit" value="Submit"/>
										</td>
									</tr>
									</tbody>
								</table>
							</div>
						</div>
					</form>

					<form:form id="startUIFormId" action="startUIExecution"
						method="POST" modelAttribute="executionBean"
						commandName="executionBean" class="form-horizontal">
						
						<div class="form-group">
							<label class="col-sm-2 control-label">Grid
								Type : </label>
							<div class="col-sm-10">
								<form:select path="gridType" id="gridTypeId"
									onchange="getGridUrl(this.value);" class="form-control"
									required="true" />
								<font color="red"><form:errors path="gridType"></form:errors>
									<font color="red"><span id="gridTypeIdSpan"></span></font> </font>
							</div>
						</div>

                        <input type="hidden" name="hiddenGridType" id="hiddenGridType">
						<div id="nonPerfectoGridDetailsDiv" style="display:none;">
							<div class="form-group">
								<label class="col-sm-2 control-label">Grid
									Details : </label>
									<div class="col-sm-10">
									<font style="size:3px;"><b>
								<table width="99%" border="1">
									<tr>
										<td align="center" style="background-color: #E6E6FA;">Type</td>
										<td align="center"><div id="npgrdTypeDiv"></div></td>
										<td align="center" style="background-color: #E6E6FA;">URL</td>
										<td align="center"><div id="npgrdUrlDiv"></div></td>
									</tr>
								</table></b>
								</font>
								</div>
							</div>
						</div>
						
						<div id="GridDetailsDiv" style="display:none;">
							<div class="form-group">
								<label class="col-sm-2 control-label">Grid
									Details : </label>
									<div class="col-sm-10">
									<font style="size:3px;"><b>
								<table width="99%" border="1">
									<tr>
										<td align="center" style="background-color: #E6E6FA;">Type</td>
										<td align="center"><div id="grdTypeDiv"></div></td>
										<td align="center" style="background-color: #E6E6FA;">URL</td>
										<td align="center"><div id="grdUrlDiv"></div></td>
									</tr>
									<tr>
										<td align="center" style="background-color: #E6E6FA;">User</td>
										<td align="center"> <div id="userNameDiv"></div></td>
										<td align="center" style="background-color: #E6E6FA;">Password</td>
										<td align="center"><div id="PasswordDiv"></div></td>
									</tr>
								</table></b>
								</font>
								</div>
							</div>
						</div>
						

						<div class="form-group" id="batchNameSection"
							style="display: none;">
							<label class="col-sm-2 control-label" for="referenceOS">Batch
								Name</label>
							<div class="col-sm-10">
								<label id="lblBatchName" path="lblBatchName"
									style="font-weight: normal;" class="form-control"></label>
							</div>
						</div>
						<div class="form-group">
							<label class="col-sm-2 control-label" for="referenceOS">Reference
								Browser/ OS Combination</label>
							<div class="col-sm-7">
								<form:select path="referenceOS" id="referenceOS"
									placeholder="Reference OS" onchange="pouplateBrowsers();"
									class="form-control" />
								<font color="red"><form:errors path="referenceOS"></form:errors></font>
							</div>
							<div class="col-sm-3">
								<form:select path="combinedReferenceBrowserVer"
									id="referenceBrowser" placeholder="Reference Browser"
									class="form-control" />
								<font color="red"><form:errors
										path="combinedReferenceBrowserVer"></form:errors></font>
							</div>
						</div>

						<div class="form-group">
							<label class="col-sm-2 control-label" for="formFactor">Form
								Factor</label>
							<div class="col-sm-10">
								<form:select path="formFatcor" id="formFactor"
									placeholder="Form Factor" class="form-control" />
								<font color="red"><form:errors path="formFatcor"></form:errors></font>
							</div>
						</div>
						<div class="form-group">
							<label class="col-sm-2 control-label" for="sauceLabUrl">Enter
								Grid Lab URL</label>
							<div class="col-sm-10">
								<form:input path="host" id="sauceLabUrl"
									placeholder="Enter Grid Lab URL" class="form-control"
									required="true" />
								<font color="red"><form:errors path="host"></form:errors></font>
								<font color="red"><span id="sauceLabUrlError"></span></font>
							</div>
						</div>

						<div class="form-group">
							<!-- URL table -->
							<div id="testCaseMatrix"></div>
						</div>
												
						<div class="panel panel-default" id="startExecution2" style="display:none;">
								<input type="button" class="btn btn-lg btn-success btn-block"
									onclick="startUIExecution();" 
									value="Start Execution" name="Start Execution">
						</div>
						
						<div class="form-group">
							<!-- Browser matrix table -->
							<div id="browserOSMatrix"></div>
						</div>
								
						<input type="hidden" id="startExecution" />

						<form:hidden id="selectedTestUrlsMapValues"
							path="selectedURLMapValues" />
						<font color="red"><form:errors path="selectedURLMapValues"></form:errors></font>
						<font color="red"><span id="selectedURLMapValuesError"></span></font>
						<form:hidden id="selectedTestUrlsMapKeys"
							path="selectedURLMapKeys" />
						<font color="red"><form:errors path="selectedURLMapKeys"></form:errors></font>
						<font color="red"><span id="selectedURLMapKeysError"></span></font>
						<form:hidden path="selectedBroswer" id="selectedBrowsers2" />
						<font color="red"><form:errors path="selectedBroswer"></form:errors></font>
						<font color="red"><span id="selectedBrowsersError"></span></font>
						<form:hidden path="batchName" id="batchName" />
						<font color="red"><form:errors path="batchName"></form:errors></font>
						<form:hidden path="excel_File_Name" id="excel_File_Name" />
						<font color="red"><span id="referenceOSError"></span></font>
						<font color="red"><span
							id="combinedReferenceBrowserVerError"></span></font>
						<font color="red"><span id="formFatcorError"></span></font>
						<font color="red"><span id="sauceLabUrlError"></span></font>
					</form:form>
					<div class="spinner" id="spinLoader" style="display: none;">
						<div class="spinner-container container1">
							<div class="circle1"></div>
							<div class="circle2"></div>
							<div class="circle3"></div>
							<div class="circle4"></div>
						</div>
						<div class="spinner-container container2">
							<div class="circle1"></div>
							<div class="circle2"></div>
							<div class="circle3"></div>
							<div class="circle4"></div>
						</div>
						<div class="spinner-container container3">
							<div class="circle1"></div>
							<div class="circle2"></div>
							<div class="circle3"></div>
							<div class="circle4"></div>
						</div>
						<div class="spinner-custom-text">Loading</div>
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


		<script>			
			$(document).ready(function(){
				document.getElementById('sauceLabUrl').disabled=true;
				var contextPath= "<%=request.getContextPath()%>";
				var contextPath = "<%=request.getContextPath()%>"; 
				$ .ajax({ url : contextPath + "/getGridTypesForUI", 
					success :function(result) { var obj = JSON.parse(result); 
					var gridList = document.getElementById("gridTypeId");
					gridList.options.length = 1; gridList.options[0] = new Option( "Select Grid Type", "None"); 
					$ .each( obj,function(index, value) 
							{gridList.options[gridList.options.length] = new Option(
												value, value); }); }, 
												error : function() { alert("This is inside error"); 
												} }); 
												}); 
			
			function getGridUrl(gridType) {
												var url = gridType.split(" : URL - ")[1]; 
												var gridUrl = document.getElementById("sauceLabUrl"); 

												if (url === undefined) { 
													if (!gridUrl.disabled) {
												gridUrl.disabled = true; 
												gridUrl.value = ""; 
												var grdDetailsDiv = document.getElementById("GridDetailsDiv");
													grdDetailsDiv.style.display = "none";
												
												var npgrdDetailsDiv = document.getElementById("nonPerfectoGridDetailsDiv");
													npgrdDetailsDiv.style.display = "none";
												} 
													} else { 
														if(gridUrl.disabled) { 
														gridUrl.disabled = false;
														}
														
														var grdTypeDiv = document.getElementById("grdTypeDiv");
														var grdUrlDiv = document.getElementById("grdUrlDiv");
														var userNameDiv = document.getElementById("userNameDiv");
														var passwordDiv = document.getElementById("PasswordDiv");
														var npgrdTypeDiv = document.getElementById("npgrdTypeDiv");
														var npgrdUrlDiv = document.getElementById("npgrdUrlDiv");
														
														var selectedGrid = gridType.split(" : URL - ")[0];;
														var contextPath = "<%=request.getContextPath()%>"; 
														$ .ajax({ 
															type : 'GET',
															url : contextPath + "/getGridDetails/"+selectedGrid,
															dataType : "text",
															contentType : "application/json",
															success :function(result) { 
															var gridObj = JSON.parse(result);
															document.getElementById("hiddenGridType").value = gridObj.gridType;
															if(gridObj.gridType=="Perfecto"){
																alert("Please select selenium grid for UI Execution to proceed!");
															}else{
																npgrdTypeDiv.innerHTML = gridObj.gridType;
																npgrdUrlDiv.innerHTML = gridObj.gridUrl;
																
																var npgrdDetailsDiv = document.getElementById("nonPerfectoGridDetailsDiv");
																if(npgrdDetailsDiv.style.display == "none"){
																	npgrdDetailsDiv.style.display = "block";
																}
																
																var grdDetailsDiv = document.getElementById("GridDetailsDiv");
																if(grdDetailsDiv.style.display == "block"){
																	grdDetailsDiv.style.display = "none";
																}
																document.getElementById("sauceLabUrl"); gridUrl.value = url;
															}
															}, 
																						error : function() { alert("This is inside error"); 
																						} });
														}
													} 
			
			function checkUdidValues(){
			var gridType = document.getElementById("gridTypeHiddenFieldId").value;
			var selectedBrNames = "";
			if(gridType=="Perfecto"){
				var displayDiv = document.getElementById("displayDiv");
				var resultDivs = displayDiv.getElementsByClassName("showresult-innerdiv");
				for ( var count = 0; count < resultDivs.length; count++) {
					var browserName = resultDivs[count]
							.getAttribute("data-osName").split("-MOBILEDEVICE-")[1];
					selectedBrNames = selectedBrNames + ";"+browserName;
				}
				var consolidatedData = selectedBrNames +"---GRIDTYPE---"+gridType;
				var contextPath = "<%=request.getContextPath()%>";
				$ .ajax({ 
					type : 'GET',
					url : contextPath + "/getDeviceUdids/"+consolidatedData,
					dataType : "text",
					contentType : "application/json",
					success :function(result) {
						alert(result);
					}, 
												error : function() { alert("This is inside error"); 
												} });
				
			}
			}
			
			function populateUdidDropdown(deviceName){
				var contextPath = "<%=request.getContextPath()%>"; 
				$ .ajax({ 
					type : 'GET',
					url : contextPath + "/getDeviceUdidList/"+deviceName,
					dataType : "text",
					contentType : "application/json",
					success :function(data) {
						var deviceList = JSON.parse(data)
						var items = [];		
						alert(deviceList.length);
						alert(deviceList[1].udid);
						if(deviceList.length > 0){
							items.push( "<option value='Select'>" + "Please Select" + "</option>" );
							for(var i = 0; i < deviceList.length; i++){
								items.push( "<option '"+deviceList[i].deviceOs+"'>" + deviceList[i].udid + "</option>" );
							}
							alert(items);
							 $("#perfectoMobileUdidDropdown").html("");
							 $("#perfectoMobileUdidDropdown").html(items.toString());
							 document.getElementById("udidDiv").style.display = "block";
					} 
					},
					error : function() { 
						alert("There was an error! Please ty again later!");
					} });
			}

								var ctx = "${pageContext.request.contextPath}";
								var items = [];
								$
										.getJSON(
												ctx
														+ "/resources/js/referenceOSBrowserList.js",
												function(data) {
													items.push("<option>"
															+ "Please Select"
															+ "</option>");
													$.each(data, function(key,
															val) {
														items.push("<option>"
																+ key
																+ "</option>");
													});

													$("#referenceOS").html(
															items.toString());
													browserMatrixData = data;
												});

								$
										.getJSON(
												ctx
														+ "/resources/json/formFactorList.json",
												function(data) {
													var formFactorList = data.formFactors;
													var items = [];

													if (formFactorList
															&& formFactorList.length > 0) {
														items
																.push("<option>"
																		+ "Please Select"
																		+ "</option>");
														for (var i = 0; i < formFactorList.length; i++) {
															items
																	.push("<option>"
																			+ formFactorList[i]
																			+ "</option>");
														}
														$("#formFactor")
																.html(
																		items
																				.toString());
													}
							});
		</script>
	</div>
</body>
</html>