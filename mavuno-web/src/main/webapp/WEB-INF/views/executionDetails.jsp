<!DOCTYPE html>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>

<html>
<head>
<meta charset="UTF-8">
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
<link href="resources/css/bootstrap/css/bootstrap.css" rel="stylesheet">
<link href="resources/css/style.css" rel="stylesheet" type="text/css" />
<script src="resources/js/jquery.js"></script>
<script src="resources/js/bootstrap/js/bootstrap.min.js"></script>
<link href="resources/css/bootstrap/css/bootstrap.min.css"
	rel="stylesheet">
<link href="resources/css/faq_css.css" rel="stylesheet">
<link href="resources/css/font-awesome/css/font-awesome.min.css"
	rel="stylesheet">
<link
	href="http://fonts.googleapis.com/css?family=Lato:300,400,700,300italic,400italic,700italic"
	rel="stylesheet" type="text/css">
<meta name="viewport" content="width=device-width, initial-scale=1">
<link rel="stylesheet"
	href="http://maxcdn.bootstrapcdn.com/bootstrap/3.2.0/css/bootstrap.min.css">
<script
	src="https://ajax.googleapis.com/ajax/libs/jquery/1.11.1/jquery.min.js"></script>
<script
	src="http://maxcdn.bootstrapcdn.com/bootstrap/3.2.0/js/bootstrap.min.js"></script>
<script>

function logDefect(id){
	id = id.split("_")[1];
	var formId = "raiseDefectFormId_"+id;
	id = "defectFieldFormTable_"+id;
	var executionDetailsId = document.getElementById("executionDetailsIdId").value;
	var elementsLength = document.getElementById(id).rows.length;
	elementsLength = Number(elementsLength) - 3;
	
	var defectFieldStr = "";
	for(var count=0;count<elementsLength;count++){
		var defectFieldName = document.getElementById("formFieldName_"+count).value;
		var defectFieldDescription = document.getElementById("formFieldValue_"+count).value; 	
		defectFieldStr = defectFieldStr +  defectFieldName+":"+defectFieldDescription+",";
	}
	document.getElementById("defectFieldsId").value = defectFieldStr;
	document.getElementById(formId).submit();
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

	function showDefectForm(id) {
		id = "#defectFormField_" + id;
		$(id).toggle();
	}

	function loadImages() {
		var details = getDetails();
		var ctx = "${pageContext.request.contextPath}";
		$
				.ajax({
					type : 'GET',
					url : ctx + '/getExecutionDetailsVO/' + details,
					dataType : "text",
					contentType : "application/json",
					success : function(data) {
						var targetExecutionVOList = JSON.parse(data);
						for (var i = 0; i < targetExecutionVOList.length; i++) {
							var stepNumber = targetExecutionVOList[i].stepNumber;
							var keyword = targetExecutionVOList[i].keyWord;
							var imageList = targetExecutionVOList[i].imageList;
							var stepDescription = targetExecutionVOList[i].stepDesc;
							var stepStatus = targetExecutionVOList[i].status;
							var executionId = targetExecutionVOList[i].executionId;
							var statusString;
							var imageString;
							var startString = '<tr class="customTopLi" name="executionDetails" id="'+stepNumber+'_'+executionId+'">';
							var stepNuberString = '<td><strong style="font-size: 15px;"><font style="color: #787878;">'
									+ stepNumber + '</font></strong></td>';
							var keywordString = '<td><strong style="font-size: 15px;"><font style="color: #787878;">'
									+ keyword + '</font></strong></td>';
							var descriptionString = '<td><strong style="font-size: 15px;"><font style="color: #787878;">'
									+ stepDescription + '</font></strong></td>';
							if (stepStatus === "Pass") {
								statusString = '<td><strong style="font-size: 15px;"><font style="color: #00CC00;">'
										+ stepStatus + '</font></strong></td>';
							} else {
								statusString = '<td><strong style="font-size: 15px;"><font style="color: #FF3300;">'
										+ stepStatus + '</font></strong></td>';
							}
							for (var j = 0; j < imageList.length; j++) {
								imageString = '<td><div style="height: 50px; width: 60px;" id="'+stepNumber+''+j+'">';
								if (imageList[j] === "N/A") {
									imageString = imageString
											+ '&nbsp;&nbsp;&nbsp;N/A</div></td>';
								} else {
									imageString = imageString
											+ '<img style="cursor: pointer;" onclick="showCarouselDiv(this);" src="data:image/png;base64,'
											+ imageList[j]
											+ '" height="45px" width="55px"></div></td>';
								}
							}
							var endString = '</tr>';
							$('#stepDetailsTableId tr:last').after(
									startString + stepNuberString
											+ keywordString + descriptionString
											+ statusString + imageString
											+ endString);
						}
						if (data != "COMPLETED") {
							refreshPage();
						}
					},
				});
	}

	function refreshPage() {
		setTimeout(loadImages, 6000);
	}

	function showCarouselDiv(img) {
		$("#carouselDivId").toggle();
		var src = img.getAttribute("src");
		$("#image").attr("src", src);
	}

	$(document).on('click', '.close_box', function() {
		$(this).parent().hide();
	});

	function returnDashboard() {
		var formElement = document.getElementById("returnToResultFormId");
		formElement.submit();
	}

	function returnSummary() {
		var formElement = document.getElementById("returnToSummaryFormId");
		formElement.submit();
	}
</script>
</head>
<body onload="refreshPage()">
	<div class="main-container" id="result-page">
		<div class="header" style="z-index: 1;">
			<div class="sub-header-top">
				<div class="container">
					<span>Next Generation Digital Testing Solution | Hello
						${sessionScope.authenticated_user}</span> <b><span class="logoutSpan"><a
							href="viewResetPassword" style="color: #45BF4F;">Change
								Password</a>&nbsp;&nbsp;&nbsp;&nbsp;<a href="processLogOut"
							style="color: #45BF4F;">Logout</a></span></b>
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
						<li><a href="home">Home</a></li>
						<li><a href="excelUtilHome">Utilities</a></li>
						<c:if test="${sessionScope.authenticated_user_role == 'ADMIN'}">
							<li><a href="listUser">User</a></li>
							<li class="active"><a href="results">Dashboard</a></li>
							<li><a href="settings">Settings</a></li>
						</c:if>
						<c:if test="${sessionScope.authenticated_user_role == 'USER' }">
							<li><a href="newRecording">Recording</a></li>
							<li><a href="#">Execution</a>
								<ul class="navbar-submenu">
									<li><a href="execution">Functional Execution</a></li>
									<li><a href="executionUI">UI Execution</a></li>
									<li><a href="executionFunctionalUI">Functional UI
											Execution</a></li>
									<li><a href="benchmarkExecution">Benchmark Execution</a></li>
								</ul></li>
							<li class="active"><a href="results">Dashboard</a></li>
							<li><a href="settings">Settings</a></li>
						</c:if>
						<li><a href="help">Help</a></li>
						<li><img src="resources/images/logo.png"></li>
					</ul>
					<div style="clear: both"></div>
				</div>
			</div>
		</div>
		<div style="padding-top: 20px;" class="intro-header">
			<div class="container">
				<div class="markdown-content">
					<div class="panel-heading">
						<div style="position: relative; float: right;">
							<div
								style="height: 60px; width: 60px; position: relative; float: right; padding-top: 2px;">
								<a href="#"><img src="resources/images/SummaryRet.png"
									height="60px" width="60px" alt="Dash Board"
									onclick="returnDashboard();"><font size="2px">Dashboard</font></a>
							</div>
							<div
								style="height: 60px; width: 60px; position: relative; float: right; padding-top: 2px;">
								<a href="#"><img src="resources/images/SummaryRet.png"
									height="60px" width="60px" alt="Dash Board"
									onclick="returnSummary();"><font size="2px">Summary</font></a>
							</div>
						</div>
						<h2 style="font-weight: normal; font-size: 25px;">Step
							Execution Details || OS : ${executionDetailsVOList[0].os} ||
							Browser : ${executionDetailsVOList[0].browser}</h2>
					</div>
					<ul style="padding-top: 20px;">
						<li class="customTopLi">
							<table>
								<col width="75px">
								<col width="190px">
								<col width="240px">
								<col width="190px;">
								<col width="200px;">
								<col width="140px;">
								<tr>
									<td align="left"><strong style="font-size: 15px;">Step #</strong>
									<td align="left"><strong style="font-size: 15px;">Keyword</strong>
									<td align="left"><strong style="font-size: 15px;">Step
											Description</strong>
									<td align="left"><strong style="font-size: 15px;">Step Status</strong>
									<td align="left"><strong style="font-size: 15px;">Screenshot</strong>
									
									<!-- CODE FOR DISPLAY OF DEFECT RAISING IN DETAILS PAGE-->	
									
									<c:if test="${executionDetailsVOList[0].almSynced eq 'Y'}">
									<td align="left"><strong style="font-size: 15px;">Defect
											Action</strong>
											</td>
									</c:if>		
									<!-- CODE FOR DISPLAY OF DEFECT RAISING IN DETAILS PAGE-->	
								</tr>
							</table>
							<ul class="squarelist" style="display: none;">
							</ul>
						</li>

						<div>
							<table id="stepDetailsTableId">
								<col width="75px;">
								<col width="190px;">
								<col width="240px;">
								<col width="190px;">
								<col width="200px;">
								<col width="140px;">
								<c:forEach items="${executionDetailsVOList}"
									var="targetExecutionObject">
									<tr name="executionDetails" class="customTopLi"
										id='${targetExecutionObject.stepNumber}_${targetExecutionObject.executionId}'>
										<td><strong style="font-size: 15px;"><font
												style="color: #787878;">${targetExecutionObject.stepNumber}</font></strong>
										</td>
										<td><strong style="font-size: 15px;"><font
												style="color: #787878;">${targetExecutionObject.keyWord}</font></strong></td>
										<td><strong style="font-size: 15px;"><font
												style="color: #787878;">${targetExecutionObject.stepDesc}</font></strong>
										</td>
										<c:choose>
											<c:when test="${targetExecutionObject.status eq 'Pass'}">
												<td><strong style="font-size: 15px;"><font
														style="color: #00CC00;">${targetExecutionObject.status}</font></strong>
												</td>
											</c:when>
											<c:otherwise>
												<td><strong style="font-size: 15px;"><font
														style="color: #FF3300;">${targetExecutionObject.status}</font></strong>
												</td>
											</c:otherwise>
										</c:choose>
										<td><c:forEach items="${targetExecutionObject.imageList}"
												varStatus="count" var="imageObj">
												<div
													style="height: 50px; width: 60px; display: inline-block; white-space: nowrap;"
													id="${targetExecutionObject.stepNumber}${count}">
													<c:choose>
														<c:when test="${imageObj eq 'N/A'}">
																&nbsp;&nbsp;&nbsp;N/A
															</c:when>
														<c:otherwise>
															<img style="cursor: pointer;"
																onclick="showCarouselDiv(this);"
																src='data:image/png;base64,${imageObj}' height="45px"
																width="55px">
														</c:otherwise>
													</c:choose>
												</div>
											</c:forEach></td>
											
										<!-- CODE FOR DISPLAY OF DEFECT RAISING IN DETAILS PAGE-->	
										
										<td><c:if
												test="${targetExecutionObject.status eq 'Fail' && targetExecutionObject.defectId=='0' && targetExecutionObject.almSynced eq 'Y' }">
												<img style="cursor: pointer;"
													src='resources/images/reportDefect.png'
													id="${targetExecutionObject.stepNumber}" height="45px"
													width="45px" onclick="showDefectForm(this.id);">
											</c:if>
											<c:if test="${targetExecutionObject.defectId!='0'}">
													<font size="4" color="red"><b>Defect Id :&nbsp;${targetExecutionObject.defectId}</b></font>
											</c:if>
										</td>
										
										<!-- CODE FOR DISPLAY OF DEFECT RAISING IN DETAILS PAGE-->
										
									</tr>
									<c:if
										test="${targetExecutionObject.status eq 'Fail'}">
										<br>
										<tr>
											<td></td>
											<td colspan="5">
												<div
													id="defectFormField_${targetExecutionObject.stepNumber}"
													style="display: none;">
													<form method="POST" action="raiseDefect"
														class="form-horizontal" role="form" id="raiseDefectFormId_${targetExecutionObject.stepNumber}">
														
														<input type="hidden" name="executionDetailsId" id="executionDetailsIdId"
															value="${targetExecutionObject.executionId}-stepId-${targetExecutionObject.stepNumber}">
														<input type="hidden" name="defectFields" id="defectFieldsId">
															
														<table id="defectFieldFormTable_${targetExecutionObject.stepNumber}">
															<c:forEach
																items="${targetExecutionObject.defectFieldValues}"
																varStatus="countOne" var="defectFieldObj">
																<tr>
																	<td><font size="4"><b> <input
														type="hidden" id="formFieldName_${countOne.index}"
																				value="${defectFieldObj.fieldName}" >
																				<label class="col-sm-2 control-label" >${defectFieldObj.fieldName}</label>
																				<%-- ${defectFieldObj.fieldName}&nbsp;&nbsp;: --%></b></font></td>
																	<td>&nbsp;&nbsp;<input type="text" class="form-control"
																		id="formFieldValue_${countOne.index}"
																		value="${defectFieldObj.fieldDescription}"></td>
																</tr>
															</c:forEach>
															<tr><td>&nbsp;</td><td>&nbsp;</td></tr>
															<tr><td></td><td><input type="button" class="btn btn-lg btn-success btn-block" name="Log Defect" value="Log Defect" id="defectFormButton_${targetExecutionObject.stepNumber}"
															onclick="logDefect(this.id);" ></td></tr>
															<tr><td></td><td>&nbsp;</td></tr>
														</table>
													</form>
												</div>
											</td>
										</tr>
									</c:if>
								</c:forEach>
							</table>
							</div>
							</ul>
						</div>					
				</div>
			</div>
			</div>
		
	
	<div id="carouselDivId"
		style="color: #FFF; left: 0px; bottom: 0px; width: 100%; height: 100%; padding: 5px; margin-left: 0; margin-top: 0; display: none; opacity: 5; background-color: rgba(0, 0, 0, 0.65); text-overflow: ellipsis; z-index: 1000; position: fixed; overflow: scroll;">
		<div class="close_box"
			style="cursor: pointer; position: absolute; right: 15px; top: 5px;">
			<font style="font-size: 25px;">X</font>
		</div>
		<div class="container" id="imageContainer" style='position: relative;'>
			<img id="image" src=""
				style='display: inline-block; height: 80% !important; width: 80% !important; float: left; left: 35% !important; top: 35% !important;' />
		</div>
	</div>
	<form name="returnToSummary" action="returnToSummary" method="POST"
		id="returnToSummaryFormId">
		<input type="hidden" name="executionIdName" id="executionIdNo"
			value='${executionDetailsVOList[0].executionId}'>
	</form>
	<form name="returnToResult" action="returnToResult" method="POST"
		id="returnToResultFormId">
		<input type="hidden" name="executionIdName" id="executionIdNo"
			value='${executionDetailsVOList[0].executionId}'>
	</form>
	<div class="footer"
		style="position: relative; top: 100% !important; bottom: 0px; width: 100%; height: 60px;">
		<div class="footer-title">
			<p class="text-center">&copy; 2016 Capgemini Company Confidential</p>
		</div>
	</div>
</body>
</html>
