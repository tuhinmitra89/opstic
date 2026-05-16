<!DOCTYPE html>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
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
<script type="text/javascript">

$(document).on('click', '.close_box', function() {
	$(this).parent().hide();
});

function refreshGridView(ipAddr){
	ipAddr = ipAddr.split("image__")[1]
	ipAddr = ipAddr.split("http://")[1];
	
	var hubUrl = document.getElementById("sauceLabUrl").value;
	hubUrl = hubUrl.split("/wd")[0];
	hubUrl = hubUrl.split("http://")[1];
	
	var host = ipAddr;
	
	var contextPath = "<%=request.getContextPath()%>"; 
	$ .ajax({
		
		type : 'GET',
		url : contextPath + "/refreshGridView/"+host+"/"+hubUrl,
		dataType : "text",
		contentType : "application/json",
		success :function(data) {
			var gridBrowserList = JSON.parse(data);
			var htmlCode = '<p align="left">&nbsp;&nbsp;<img id="image__'+ipAddr+'" onclick="refreshGridView(this.id);" src="resources/images/Refresh.png" height="30px" width="30px" alt="Refresh">&nbsp;<font size="2"><b>REFRESH GRID VIEW</b></font><br>';
			if(gridBrowserList.length > 0){
				for(var i = 0; i < gridBrowserList.length; i++){
					htmlCode = htmlCode + 
					
					'<div style="height: 60px; width: 60px; float: left; position: relative; padding-left: 7.5px;"><div style="height: 55px; width: 55px;"><table border="1"><tr><td>'
					 +'<img src="resources/images/'+gridBrowserList[i].browserName+'_grid.png" height="52px" width="52px" alt="'+gridBrowserList[i].browserName+'">'
					 +'</td></tr><tr align="center"><td><font size="2"><b>'+gridBrowserList[i].browserVersion+'</b></font></td></tr></table></div></div>';
				}
				
				ipAddr = "#machineDet_"+ipAddr;
				 $(ipAddr).html("");
				 $(ipAddr).html(htmlCode);
				 document.getElementById(id).style.display = "block";
		} 
			alert("Updated!");
		},
		error : function() { 
			alert("There was an error! Please ty again later!");
		} });
}

		function uploadFormData() {
			selTestCases = [];			
			document.getElementById("fileError").innerHTML = "";
			var formData = new FormData($("#form2")[0]);
			var inputExcelTableLength = inputExcelTable.rows.length;
			
			for(var counter = 1; counter<inputExcelTableLength; counter++){
				var eleKey = "file["+counter+"]";
				formData.append(eleKey,$("#form2")[counter]);
			}
			
			document.getElementById("spinLoader").style.display='block';
			var gridType = document.getElementById("hiddenGridType").value;
			var formUrl = $("#form2").attr('action');
			var gridUrlValue = "";
			if(gridType == 'Selenium'){
			 gridUrlValue = document.getElementById("sauceLabUrl").value;
			gridUrlValue = gridUrlValue.split("http:")[1];
			gridUrlValue = gridUrlValue.split("/wd")[0]
			gridUrlValue = gridUrlValue.substring(2,gridUrlValue.length);
			}else{
				gridUrlValue = "-";	
			}
			formUrl = formUrl + "-gridtypeseperator-"+gridType+"-gridvalueseperator-"+gridUrlValue;
				$.ajax({
					type : "POST",
					url : formUrl,
					data : formData,
					enctype : 'multipart/form-data',
					cache : false,
					contentType : false,
					processData : false,
					statusCode: {
						    405: function() {
						      alert( "Session Expired. Please relogin to application." );
						      window.location.href = "${pageContext.request.contextPath}";
						    }
						  },
					success : function(uploadResponse) {
						$('#testCaseMatrix').html(uploadResponse);
							if($("#hiddenBrowserMatrixData").val() && $("#hiddenBrowserMatrixData").val().length > 0){
								//$("#browserOSMatrix").html($("#hiddenBrowserMatrixData").val());
								$("#hiddenBrowserMatrixData").val("");
							}
							$("#batchNameSection").show();
							$("#lblBatchName").text($('#hiddenBatchName').val());
							$("#batchName").val($('#hiddenBatchName').val());
							document.getElementById("spinLoader").style.display='none';
					},
					failure : function(executionBean) {
						document.getElementById("spinLoader").style.display='none';
						alert(executionBean);
						
					}
				});
				document.getElementById('testCaseMatrix').style.display='block';
				document.getElementById('browserOSMatrix').style.display='block';	
				document.getElementById("masterReferenceBrowserVersionCombo").selectedIndex = "0";
		}
		
		function checkExcel(){
			var tableRef = document.getElementById("inputExcelTable");
			var tableRowCount = tableRef.rows.length;
			if(tableRowCount>=10){
				alert( "You can add maximum 10 Excel Sheets." );
			} else{
				$('#inputExcelTable tbody').append('<tr id="inputExcelTable['+tableRowCount+']"><td height="40"><input name="file['+tableRowCount+']" id="file['+tableRowCount+']" type="file" class="form-control" /></td></tr>');
				$('#buttonTable tbody').append('<tr id="deleteExcelRow['+tableRowCount+']" onclick="deleteExcel(this.id);"><td height="40"><input type="button" class="btn btn-sm btn-delete btn-block" id="deleteExcel['+tableRowCount+']" name="Add Excel['+tableRowCount+']" value="Remove"/></td></tr>');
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
	<div class="main-container execution-page">
		<div class="header" style="z-index: 1;">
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
			<div class="panel panel-default">
				<div class="panel-heading"
					style="background-color: #5cb85c !important;">
					<font color="#2a6496" face="verdana" size="5px">FUNCTIONAL
						EXECUTION</font>
				</div>
				<div class="panel-body" id="panel">

					<form enctype="multipart/form-data" id="form2"
						class="form-horizontal" role="form" action="uploadExcel/FUN"
						method="POST">
						<font color="red"><span id="fileError"></span></font>
						<div class="form-group">
							<label class="col-sm-2 control-label" for="uploadfile">Upload
								Test Suite</label>
							<div class="col-sm-10">
								<div style="float: left; width: 87.5%;">
									<table id="inputExcelTable" style="width: 100%;">
										<tbody>
											<tr id="inputExcelTable[0]">
												<td height="40"><input name="file[0]" id="file[0]"
													type="file" class="form-control"></td>
											</tr>
										</tbody>
									</table>
								</div>

								<div style="float: left; width: 12.5%; padding-left: 1%;">
									<table id="buttonTable" width="93%">
										<tbody>
											<tr>
												<td height="40"><input type="button"
													class="btn btn-sm btn-success btn-block"
													onclick="checkExcel();" id="addExcel" name="Add Excel"
													value="Add"></td>
												<td>&nbsp;</td>
											</tr>
										</tbody>
									</table>
								</div>
							</div>
						</div>
					</form>
					<form:form id="tableForm" action="startFunctionalExecution"
						method="POST" modelAttribute="executionBean"
						commandName="executionBean" class="form-horizontal" role="form">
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
							<label class="col-sm-2 control-label">Grid Type : </label>
							<div class="col-sm-10">
								<form:select path="gridType" id="gridTypeId"
									onchange="getGridUrl(this.value);" class="form-control"
									required="true" />
								<font color="red"><form:errors path="gridType"></form:errors>
									<font color="red"><span id="gridTypeIdSpan"></span></font> </font>
							</div>
						</div>

						<input type="hidden" name="hiddenGridType" id="hiddenGridType">
						<div id="nonPerfectoGridDetailsDiv" style="display: none;">
							<div class="form-group">
								<label class="col-sm-2 control-label">Grid Details : </label>
								<div class="col-sm-10">
									<font style="size: 3px;"><b>
											<table width="99%" border="1">
												<tr>
													<td align="center" style="background-color: #E6E6FA;">Type</td>
													<td align="center"><div id="npgrdTypeDiv"></div></td>
													<td align="center" style="background-color: #E6E6FA;">URL</td>
													<td align="center"><div id="npgrdUrlDiv"></div></td>
												</tr>
											</table>
									</b> </font>
								</div>
							</div>
						</div>

						<div id="GridDetailsDiv" style="display: none;">
							<div class="form-group">
								<label class="col-sm-2 control-label">Grid Details : </label>
								<div class="col-sm-10">
									<font style="size: 3px;"><b>
											<table width="99%" border="1">
												<tr>
													<td align="center" style="background-color: #E6E6FA;">Type</td>
													<td align="center"><div id="grdTypeDiv"></div></td>
													<td align="center" style="background-color: #E6E6FA;">URL</td>
													<td align="center"><div id="grdUrlDiv"></div></td>
												</tr>
												<!-- <tr>
													<td align="center" style="background-color: #E6E6FA;">User</td>
													<td align="center">
														<div id="userNameDiv"></div>
													</td>
													<td align="center" style="background-color: #E6E6FA;">Password</td>
													<td align="center"><div id="PasswordDiv"></div></td>
												</tr> -->
											</table>
									</b> </font>
								</div>
							</div>
						</div>

						<div class="form-group">
							<label class="col-sm-2 control-label" for="sauceLabUrl">Grid
								Lab URL</label>
							<div class="col-sm-10">
								<table>
									<tr>
										<td width="90%"><form:input path="host" id="sauceLabUrl"
												placeholder="Enter Grid Lab URL" class="form-control"
												required="true" /></td>
										<td height="40" style="padding: 1%;"><input type="button"
											class="btn btn-md btn-success btn-block"
											onclick="javascript: loading();" id="Submit" name="Submit"
											value="Submit" /></td>
									</tr>
								</table>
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
							<label class="col-sm-2 control-label" for="strScheduledForLater">Scheduled
								for later</label>
							<div class="col-sm-1">
								<form:checkbox style="width: 20px;height: 20px;display: block;"
									path="strScheduledForLater" id="strScheduledForLater" value="Y"
									class="form-control" onchange="schedule();" />
								<font color="red"><span id="strScheduledForLaterError"></span></font>
							</div>
							<label class="col-sm-1 control-label" for="scheduledDate">
								Date </label>
							<div class="col-sm-2">
								<form:input type="text" path="scheduledDate" id="scheduledDate"
									class="form-control" />
								<font color="red"><span id="scheduledDateError"></span></font>
							</div>
							<label class="col-sm-1 control-label" for="scheduledHour">
								Hours</label>
							<div class="col-sm-2">
								<form:select type="number" path="scheduledHour"
									id="scheduledHour" class="form-control">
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
							<label class="col-sm-1 control-label" for="scheduledMin">
								Minutes</label>
							<div class="col-sm-2">
								<form:select type="number" path="scheduledMin" id="scheduledMin"
									class="form-control">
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
							<label class="col-sm-2 control-label"
								for="masterReferenceBrowserVersionCombo">Select
								Reference Browser</label>
							<div class="col-sm-5">
								<form:select path="masterReferenceBrowserVersionCombo"
									id="masterReferenceBrowserVersionCombo" class="form-control"
									onchange="masterRefereceBrowser();">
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
								for="strExecuteParallelTestcases">Execute Test Cases
								Parallely</label>
							<div class="col-sm-1">
								<form:checkbox style="width: 20px;height: 20px;display: block;"
									path="strExecuteParallelTestcases"
									id="strExecuteParallelTestcases" value="Y" class="form-control" />
							</div>
						</div>
						<c:if test="${executionBean.showAlm == true}">
							<div class="form-group">
								<label class="col-sm-2 control-label" for="almTestSetId">Sync
									ALM</label>
								<div class="col-sm-2">
									<form:checkbox style="width: 20px;height: 20px;display: block;"
										path="isAlmSynced" id="isAlmSyncdid" value="Y"
										class="form-control" onclick="toggleAlmFields();" />
								</div>

								<label class="col-sm-2 control-label" for="almTestSetId">TEST CONFIG ID</label>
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

						<%-- <div class="form-group">
							<label class="col-sm-2 control-label" for="almTestSetId">Execute Separately</label>
							<div class="col-sm-2">
								<form:checkbox style="width: 20px;height: 20px;display: block;" path="executeSeparateTestCases" id="executeSeparateTestCases" value="Y"
									class="form-control" />
							</div>
						</div> --%>

						<div id="testCaseMatrix"></div>
						<div id="browserOSMatrix"></div>

						<div class="panel panel-default" id="startExecution">
							<input onclick="submitForm();" type="button"
								class="btn btn-lg btn-success btn-block" id="startExecution"
								name="Start Execution" value="Start Execution">
						</div>




						<div class="clearBoth"></div>

						<form:hidden path="selectedBroswer" id="selectedBrowsers" />

						<!-- ALM CHANGES  START -->
						<form:hidden path="almTestCaseIds" id="almTestCaseIdsId" />
						<!-- ALM CHANGES  START -->

						<font color="red"><form:errors path="selectedBroswer"></form:errors></font>
						<font color="red"><span id="selectedBroswerError"></span></font>
						<form:hidden path="referenceBrowserVersionCombo"
							id="referenceBrowserVersionCombo" />
						<form:hidden path="testCaseNames" id="selectedTestCases" />
						<font color="red"><form:errors path="testCaseNames"></form:errors></font>
						<font color="red"><span id="testCaseNamesError"></span></font>
						<form:hidden path="batchName" id="batchName" />
						<font color="red"><form:errors path="batchName"></form:errors></font>
						<form:hidden path="excel_File_Name" id="excel_File_Name" />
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
		
		function populateGridTypes(){
				var contextPath = "<%=request.getContextPath()%>";
				$.ajax({url :
												contextPath + "/getGridTypes",success:function(result) {
					var
												obj=JSON.parse(result); var
												gridList=document.getElementById(
												"organizationId");
					gridList.options.lenght=1;
												gridList.options[0] =new Option("Select Grid Type", "");
					$.each(	obj,function(index,	value) {
						gridList.options[gridList.options.length] =new
												Option(value.name,value.id); 
							});
						},
					error
												: function() {alert("This is inside error");}
				});
	}		
		
			$(document).ready(function(){
				document.getElementById('autoExecuteLimitCount').disabled=true;
				document.getElementById('scheduledDate').disabled=true;
				document.getElementById('scheduledHour').disabled=true;
				document.getElementById('scheduledMin').disabled=true;
				if(document.getElementById('almTestSetIdId')!=null){
					document.getElementById('almTestSetIdId').disabled = true;
					}
				if(document.getElementById('testCaseFolderNameId')!=null){
					document.getElementById('testCaseFolderNameId').disabled = true;
					}
				document.getElementById('sauceLabUrl').disabled=true; 
                var ctx="${pageContext.request.contextPath}" ;
				var items=[];
				$.getJSON(ctx + "/resources/js/referenceOSBrowserList.js", function( data ) {
					 items.push( "<option>" + "Please Select" + "</option>" )
					  $.each( data, function( key, val ) {
					    items.push( "<option>" + key + "</option>" );
					  });
					  
					  $("#referenceOS").html(items.toString());
					  browserMatrixData=data;
												});
				
				$.getJSON(ctx + "/resources/json/formFactorList.json", function( data ) {
					var
												formFactorList=data.formFactors; var items=[];
												if(formFactorList && formFactorList.length>
												0){ 
													items.push( " <option>" + "Please Select" + "</option>" ); 
												
												for(var i = 0; i < formFactorList.length; i++){
												items.push( "<option>" + formFactorList[i] + "</option>" ); 
												} 
												
												$("#formFactor").html(items.toString()); } }); 
				var contextPath = "<%=request.getContextPath()%>"; 
				$ .ajax({ url : contextPath + "/getGridTypes", 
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
												var url = gridType.split(" : URL - ")[1]; var gridUrl =
												document.getElementById("sauceLabUrl"); gridUrl.value = url;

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
														/* var userNameDiv = document.getElementById("userNameDiv");
														var passwordDiv = document.getElementById("PasswordDiv"); */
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
															grdUrlDiv.innerHTML = gridObj.gridUrl;
															grdTypeDiv.innerHTML = gridObj.gridType;
															/* userNameDiv.innerHTML = gridObj.userName;
															passwordDiv.innerHTML = gridObj.password; */
															}else{
																npgrdTypeDiv.innerHTML = gridObj.gridType;
																npgrdUrlDiv.innerHTML = gridObj.gridUrl;
															}
															
															if(gridObj.gridType=="Perfecto"){
															var grdDetailsDiv = document.getElementById("GridDetailsDiv");
															if(grdDetailsDiv.style.display == "none"){
																grdDetailsDiv.style.display = "block";
															}
															
															var npgrdDetailsDiv = document.getElementById("nonPerfectoGridDetailsDiv");
															if(npgrdDetailsDiv.style.display == "block"){
																npgrdDetailsDiv.style.display = "none";
															}
															
															}else{
															var npgrdDetailsDiv = document.getElementById("nonPerfectoGridDetailsDiv");
															if(npgrdDetailsDiv.style.display == "none"){
																npgrdDetailsDiv.style.display = "block";
															}
															
															var grdDetailsDiv = document.getElementById("GridDetailsDiv");
															if(grdDetailsDiv.style.display == "block"){
																grdDetailsDiv.style.display = "none";
															}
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
			
			function populateUdidDropdown(deviceDetails){
				
				var deviceOS = deviceDetails.split(":")[0];
				var deviceName = deviceDetails.split(":")[1];
				
				var contextPath = "<%=request.getContextPath()%>";
				$
						.ajax({
							type : 'GET',
							url : contextPath + "/getDeviceUdidList/"
									+ deviceName,
							dataType : "text",
							contentType : "application/json",
							success : function(data) {
								var deviceList = JSON.parse(data)
								var items = [];
								if (deviceList.length > 0) {
									items.push("<option value='Select'>"
											+ "Please Select" + "</option>");
									for (var i = 0; i < deviceList.length; i++) {
										items
												.push("<option '"+deviceList[i].deviceOs+"'>"
														+ deviceList[i].udid
														+ "</option>");
									}
									$("#perfectoMobileUdidDropdown").html("");
									$("#perfectoMobileUdidDropdown").html(
											items.toString());
									document.getElementById("udidDiv").style.display = "block";
								}
							},
							error : function() {
								alert("There was an error! Please ty again later!");
							}
						});
			}
		</script>
	</div>
</body>
</html>