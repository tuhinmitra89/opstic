<!DOCTYPE html>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<meta name="description" content="" />
<meta name="keywords" content="Cross Browser Automation Tool" />
<link rel="shortcut icon"
	href="resources/images/capgemini_trademark.png">
<title>OPTIK Automation Tool</title>
<%@ page session="true"%>
<link href="resources/css/bootstrap/css/bootstrap.css" rel="stylesheet">
<link href="resources/css/style.css" rel="stylesheet" type="text/css" />
<script src="resources/js/jquery.js"></script>
<script src="resources/js/bootstrap/js/bootstrap.min.js"></script>
<link href="resources/css/bootstrap/css/bootstrap.min.css"
	rel="stylesheet">
<link href="resources/css/tutorial_css.css" rel="stylesheet">
<link href="resources/css/font-awesome/css/font-awesome.min.css"
	rel="stylesheet">
<link
	href="http://fonts.googleapis.com/css?family=Lato:300,400,700,300italic,400italic,700italic"
	rel="stylesheet" type="text/css">
<style>
	table, th, td {
    	border: 1px solid black;
    	border-collapse: collapse;
	}	
</style>
</head>
<body>
	<div class="main-container execution-page">
		<div class="header">
			<div class="sub-header-top">
				<div class="container">
					<c:choose>
						<c:when test="${sessionScope.authenticated_user_role == null}">
							<button id="loginBtn" name="login">Login</button>
							<span>Next Generation Digital Testing Solution | </span>
							<div id="loginForm" class="login-form-container" style="">
								<form:form method="POST" modelAttribute="user"
									commandName="user" action="processLogin" class="login-form">

									<div class="form-group">
										<font color="red"> <form:errors path="error"
												element="div"></form:errors></font>
									</div>
									<div class="form-group">
										<form:input path="username" id="username" class="form-control"
											placeholder="Username" />
										<font color="red"> <form:errors path="username"
												element="div"></form:errors>
										</font>
									</div>
									<div class="form-group">
										<form:input path="password" type="password"
											class="form-control" id="password" placeholder="Password" />
										<font color="red"> <form:errors path="password"
												element="div"></form:errors>
										</font>
									</div>
									<div class="form-group">
										<a href="viewResetPassword" style="color: #ffffff;">Reset
											Password</a>
									</div>
									<div class="form-group">
										<a href="viewUnlockUser" style="color: #ffffff;">Unlock
											User</a>
									</div>
									<button id="signInBtn" type="submit">Sign in</button>
								</form:form>
							</div>
						</c:when>
						<c:otherwise>
							<span>Next Generation Digital Testing Solution | Hello
								${sessionScope.authenticated_user}</span>
							<b><span class="logoutSpan"><a href="viewResetPassword" style="color: #45BF4F;">Change Password</a>&nbsp;&nbsp;&nbsp;&nbsp;<a href="processLogOut" style="color: #45BF4F;">Logout</a></span></b>
						</c:otherwise>
					</c:choose>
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
						<c:choose>
							<c:when test="${sessionScope.authenticated_user_role == null}">
								<li><a class="help-menu" href="landing">Home</a></li>
							</c:when>
							<c:otherwise>
								<li><a class="help-menu" href="home">Home</a></li>
								<li><a href="excelUtilHome">Utilities</a></li>
							</c:otherwise>
						</c:choose>
						<c:if
							test="${sessionScope.authenticated_user_role == 'GLOBAL_ADMIN'}">
							<li><a class="help-menu" href="listOrganizations">Organization</a></li>
							<li><a class="help-menu" href="listSubOrganizations">Sub
									Organization</a></li>
							<li><a class="help-menu" href="listContract">Contract</a></li>
							<li><a class="help-menu" href="listUser">User</a></li>
							<li><a href="settings">Settings</a></li>
						</c:if>
						<c:if test="${sessionScope.authenticated_user_role == 'ADMIN'}">
							<li><a class="help-menu" href="listUser">User</a></li>
							<li><a class="help-menu" href="results">Dashboard</a></li>
							<li><a href="settings">Settings</a></li>
						</c:if>
						<c:if test="${sessionScope.authenticated_user_role == 'USER' }">
							<li><a class="help-menu" href="newRecording">Recording</a></li>
							<li><a class="help-menu" href="results">Execution</a>
								<ul class="navbar-submenu">
									<li><a class="help-menu" href="execution">Functional
											Execution</a></li>
									<li><a class="help-menu" href="executionUI">UI
											Execution</a></li>
									<li><a class="help-menu" href="executionFunctionalUI">Functional
											UI Execution</a></li>
											<li><a href="benchmarkExecution">Benchmark Execution</a></li>
								</ul></li>
							<li><a class="help-menu" href="results">Dashboard</a></li>
							<li><a href="settings">Settings</a></li>
						</c:if>
						<li class="active"><a class="help-menu" href="help">Help</a></li>
						<li><img src="resources/images/logo.png"></li>
					</ul>
					<div style="clear: both"></div>
				</div>
			</div>
		</div>
		<div style="padding-top: 20px;" class="intro-header">
			<div class="container">
				<div class="markdown-content">
					<h2 style="font-weight: normal; font-size: 30px;">OPTIK Recorder</h2>
					<p style="font-weight: normal; font-size: 16px;"><u>Brief description</u></p>
					<p style="font-weight: normal; font-size: 15px;">
						OPTIKRecorder is a keyword based approach to record all the
						possible events on a webpage. To record any testcase one have to
						enter the proper URL, test process name, test description, tester
						name, path for excel file, path for driver, reference operating
						system, reference browser and reference browser dimension in the
						appropriate field provided in OPTIKRecorder. After filling all the
						information click on open browser. It will open the web
						application in the selected browser then click on Start Recording
						and go to the browser and start recording a flow. For Example: If
						you want to click on any button or link, click on that and come
						back to OPTIKRecorder and in the "Properties of Clicked section"
						check for fields like Id, Name,and Xpath which gets auto
						populated for the respective component you clicked. After that choose your event from Event
						Dropdown. Put wait time if you want to specify.
						Click on Add to Excel button. Click on stop recording button.
						Follow above all steps for every action.</p>
						
					<p style="font-weight: normal; font-size: 15px; padding-top: 10px; text-decoration: underline;">If you want to check our OPTIK Execution Help Page <a href="executiontutorial"> Click Here</a> </p>
					<p style="font-weight: normal; font-size: 22px; padding-top: 10px;">OPTIK Recorder Keywords </p>

					<ul style="padding-top: 20px;">
						<li class="customTopLi" onclick="openAnswer('Alert','Alert1');"><p
								class="">
								<strong style="font-size: 15px;">Alert</strong><i name="Alert1"
									class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<ul name="Alert" style="display: none;">
								<li name="Alert">It is used to record alert pop-ups on the
									webpage. You have to click on start recording button in
									OPTIKRecorder while the alert is present on the Webpage. Then ,
									OPTIKRecorder will ask about the action required on that
									alert. After providing right action you just have to record it.</li>
									<li name="Alert">In recorded excel sheet it will look like this : </li>
									<table style="width:100%;margin-top:10px;"><tr>									  
									    <td>Keyword</td><td>Id</td><td>Name</td><td>Path</td><td>Data</td><td>Wait Time</td><td>Step Description</td><td>Compare UI with Reference</td><td>Take ScreenShot</td><td>Failure Check</td>
									  </tr><tr>
									    <td>alert</td><td></td><td></td><td></td><td>MavunoAlert{Hello! I am an alertbox.}</td><td>5</td><td></td><td>N</td><td>N</td><td>N</td>  
									  </tr></table>									
							</ul></li>

						<li class="customTopLi"
							onclick="openAnswer('AuthCredentials','AuthCredentials1');"><p
								class="">
								<strong style="font-size: 15px;">AuthCredentials</strong><i
									name="AuthCredentials1"
									class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<ul name="AuthCredentials" style="display: none;">
								<li name="AuthCredentials">It is used to record any windows
									authentication pop-up appeared on webpage. While recording you  must
									put the authentication details in proper format in the value
									field provided in OPTIKRecorder. The format is :
									Auth:user_name:password:wait_time_in_sec.</li>
									<li name="AuthCredentials">In recorded excel sheet it will look like this : </li>
									<table style="width:100%;margin-top:10px;"><tr>									  
									    <td>Keyword</td><td>Id</td><td>Name</td><td>Path</td><td>Data</td><td>Wait Time</td><td>Step Description</td><td>Compare UI with Reference</td><td>Take ScreenShot</td><td>Failure Check</td>
									  </tr><tr>
									    <td>authcredentials</td><td></td><td></td><td></td><td>AUTH:username:password:5</td><td>5</td><td></td><td>N</td><td>N</td><td>N</td> 
									  </tr></table>	
							</ul></li>
							
							<li class="customTopLi" onclick="openAnswer('Back','Back1');"><p
								class="">
								<strong style="font-size: 15px;">Back</strong><i
									name="Back1" class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<ul name="Back" style="display: none;">
								<li name="Back">It is used to record the step which will navigate back to the previous page.</li>
									<li name="Back">In recorded excel sheet it will look like this : </li>
									<table style="width:100%;margin-top:10px;"><tr>									  
									    <td>Keyword</td><td>Id</td><td>Name</td><td>Path</td><td>Data</td><td>Wait Time</td><td>Step Description</td><td>Compare UI with Reference</td><td>Take ScreenShot</td><td>Failure Check</td>
									  </tr><tr>
									    <td>back</td><td></td><td></td><td></td><td></td><td>5</td><td></td><td>N</td><td>N</td><td>N</td> 
									  </tr></table>	
							</ul></li>
							
							<li class="customTopLi" onclick="openAnswer('BackToParent','BackToParent1');"><p
								class="">
								<strong style="font-size: 15px;">BackToParent</strong><i
									name="BackToParent1" class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<ul name="BackToParent" style="display: none;">
								<li name="BackToParent">It is used to record the step which will close the child 
								browser that already opened and move the focus to parent browser.</li>
									<li name="BackToParent">In recorded excel sheet it will look like this : </li>
									<table style="width:100%;margin-top:10px;"><tr>									  
									    <td>Keyword</td><td>Id</td><td>Name</td><td>Path</td><td>Data</td><td>Wait Time</td><td>Step Description</td><td>Compare UI with Reference</td><td>Take ScreenShot</td><td>Failure Check</td>
									  </tr><tr>
									    <td>backtoparent</td><td></td><td></td><td></td><td></td><td>5</td><td></td><td>N</td><td>N</td><td>N</td> 
									  </tr></table>	
							</ul></li>

						<li class="customTopLi" onclick="openAnswer('Browse','Browse1');"><p
								class="">
								<strong style="font-size: 15px;">Browse</strong><i
									name="Browse1" class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<ul name="Browse" style="display: none;">
								<li name="Browse">It is used to record the file browsing
									functionality on a particular browse element of webpage. While
									recording you should put the fully qualified file location in the
									value field provided in OPTIKRecorder.</li>
									<li name="Browse">In recorded excel sheet it will look like this : </li>
									<table style="width:100%;margin-top:10px;"><tr>									  
									    <td>Keyword</td><td>Id</td><td>Name</td><td>Path</td><td>Data</td><td>Wait Time</td><td>Step Description</td><td>Compare UI with Reference</td><td>Take ScreenShot</td><td>Failure Check</td>
									  </tr><tr>
									    <td>browse</td><td>testID</td><td>testName</td><td>HTML/BODY[1]/DIV[2]</td>
									    <td>D:\users\testusers\Desktop\OPTIKTest.xls</td><td>5</td><td></td><td>N</td><td>N</td><td>N</td> 
									  </tr></table>	
							</ul></li>

						<li class="customTopLi"
							onclick="openAnswer('CheckBox','CheckBox1');"><p class="">
								<strong style="font-size: 15px;">CheckBox</strong><i
									name="CheckBox1" class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<ul name="CheckBox" style="display: none;">
								<li name="CheckBox">It is used to record either "Select" or
									"Deselect" event on a particular checkbox element of webpage.</li>
									<li name="CheckBox">In recorded excel sheet it will look like this : </li>
									<table style="width:100%;margin-top:10px;"><tr>									  
									    <td>Keyword</td><td>Id</td><td>Name</td><td>Path</td><td>Data</td><td>Wait Time</td><td>Step Description</td><td>Compare UI with Reference</td><td>Take ScreenShot</td><td>Failure Check</td>
									  </tr><tr>
									    <td>checkbox</td><td>testID</td><td>testName</td><td>HTML/BODY[1]/DIV[2]</td><td>check</td><td>5</td><td></td><td>Y</td><td>N</td><td>N</td>  
									  </tr></table>								
							</ul></li>

						<li class="customTopLi" onclick="openAnswer('Click','Click1');"><p
								class="">
								<strong style="font-size: 15px;">Click</strong><i name="Click1"
									class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<ul name="Click" style="display: none;">
								<li name="Click">It is used to record a "Click" event on a
									particular clickable element of webpage.</li>
									<li name="Click">In recorded excel sheet it will look like this : </li>
									<table style="width:100%;margin-top:10px;"><tr>									  
									    <td>Keyword</td><td>Id</td><td>Name</td><td>Path</td><td>Data</td><td>Wait Time</td><td>Step Description</td><td>Compare UI with Reference</td><td>Take ScreenShot</td><td>Failure Check</td>
									  </tr><tr>
									    <td>click</td><td>testID</td><td>testName</td><td>HTML/BODY[1]/DIV[2]</td><td></td><td>5</td><td></td><td>N</td><td>N</td><td>N</td> 
									  </tr></table>	
							</ul></li>

						<li class="customTopLi"
							onclick="openAnswer('CloseNavigatedUrl','CloseNavigatedUrl1');"><p
								class="">
								<strong style="font-size: 15px;">CloseNavigatedUrl</strong><i
									name="CloseNavigatedUrl1"
									class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<ul name="CloseNavigatedUrl" style="display: none;">
								<li name="CloseNavigatedUrl">It is used to record the step
									which will close the navigated URL page.</li>
									<li name="CloseNavigatedUrl">In recorded excel sheet it will look like this : </li>
									<table style="width:100%;margin-top:10px;"><tr>									  
									    <td>Keyword</td><td>Id</td><td>Name</td><td>Path</td><td>Data</td><td>Wait Time</td><td>Step Description</td><td>Compare UI with Reference</td><td>Take ScreenShot</td><td>Failure Check</td>
									  </tr><tr>
									    <td>closenavigatedurl</td><td></td><td></td><td></td><td></td><td>5</td><td></td><td>N</td><td>N</td><td>N</td> 
									  </tr></table>	
							</ul></li>

						<li class="customTopLi" onclick="openAnswer('Copy','Copy1');"><p
								class="">
								<strong style="font-size: 15px;">Copy</strong><i name="Copy1"
									class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<ul name="Copy" style="display: none;">
								<li name="Copy">It is used to copy the value of a
									particular element of webpage which can be used later. While
									recording one must put a name of copied value in the value
									field provided in OPTIKRecorder.</li>
									<li name="Copy">In recorded excel sheet it will look like this : </li>
									<table style="width:100%;margin-top:10px;"><tr>									  
									    <td>Keyword</td><td>Id</td><td>Name</td><td>Path</td><td>Data</td><td>Wait Time</td><td>Step Description</td><td>Compare UI with Reference</td><td>Take ScreenShot</td><td>Failure Check</td>
									  </tr><tr>
									    <td>copy</td><td>testID</td><td>testName</td><td>HTML/BODY[1]/DIV[2]</td><td>testData</td><td>5</td><td></td><td>N</td><td>N</td><td>N</td> 
									  </tr></table>	
							</ul></li>

						<li class="customTopLi"
							onclick="openAnswer('DropDown','DropDown1');"><p class="">
								<strong style="font-size: 15px;">DropDown</strong><i
									name="DropDown1" class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<ul name="DropDown" style="display: none;">
								<li name="DropDown">It is used to record a selected
									dropdown value from a particular "Select" element of webpage.</li>
									<li name="DropDown">In recorded excel sheet it will look like this : </li>
									<table style="width:100%;margin-top:10px;"><tr>									  
									    <td>Keyword</td><td>Id</td><td>Name</td><td>Path</td><td>Data</td><td>Wait Time</td><td>Step Description</td><td>Compare UI with Reference</td><td>Take ScreenShot</td><td>Failure Check</td>
									  </tr><tr>
									    <td>select</td><td>testID</td><td>testName</td><td>HTML/BODY[1]/DIV[2]</td><td>testData-mavunoselectdivider-3</td><td>5</td><td></td><td>Y</td><td>N</td><td>N</td>  
									  </tr></table>	
							</ul></li>						

						<li class="customTopLi"
							onclick="openAnswer('EndLoop','EndLoop1');"><p class="">
								<strong style="font-size: 15px;">EndLoop</strong><i
									name="EndLoop1" class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<ul name="EndLoop" style="display: none;">
								<li name="EndLoop">It is used to record the rtep which will
									signify end of "Conditional Loop" statement.</li>
									<li name="EndLoop">In recorded excel sheet it will look like this : </li>
									<table style="width:100%;margin-top:10px;"><tr>									  
									    <td>Keyword</td><td>Id</td><td>Name</td><td>Path</td><td>Data</td><td>Wait Time</td><td>Step Description</td><td>Compare UI with Reference</td><td>Take ScreenShot</td><td>Failure Check</td>
									  </tr><tr>
									    <td>endloop</td><td></td><td></td><td></td><td></td><td>5</td><td></td><td>N</td><td>N</td><td>N</td> 
									  </tr></table>	
							</ul></li>

						<li class="customTopLi"
							onclick="openAnswer('EnterText','EnterText1');"><p class="">
								<strong style="font-size: 15px;">EnterText</strong><i
									name="EnterText1" class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<ul name="EnterText" style="display: none;">
								<li name="EnterText">It is used to record the value entered in a particular textarea of a webpage.
									While recording one must put the value in the "Value" field
									provided in OPTIKRecorder.</li>
									<li name="EnterText">In recorded excel sheet it will look like this : </li>
									<table style="width:100%;margin-top:10px;"><tr>									  
									    <td>Keyword</td><td>Id</td><td>Name</td><td>Path</td><td>Data</td><td>Wait Time</td><td>Step Description</td><td>Compare UI with Reference</td><td>Take ScreenShot</td><td>Failure Check</td>
									  </tr><tr>
									    <td>entertext</td><td>testID</td><td>testName</td><td>HTML/BODY[1]/DIV[2]</td><td>testData</td><td>5</td><td></td><td>Y</td><td>N</td><td>N</td>  
									  </tr></table>	
							</ul></li>
							
							<li class="customTopLi"
							onclick="openAnswer('EnterTextAndTab','EnterTextAndTab1');"><p class="">
								<strong style="font-size: 15px;">EnterTextAndTab</strong><i
									name="EnterTextAndTab1" class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<ul name="EnterTextAndTab" style="display: none;">
								<li name="EnterTextAndTab">It is used to record the value entered in a particular textarea of a webpage and focusout from that element.
									While recording one must put the value in the "Value" field
									provided in OPTIKRecorder.</li>
									<li name="EnterTextAndTab">In recorded excel sheet it will look like this : </li>
									<table style="width:100%;margin-top:10px;"><tr>									  
									    <td>Keyword</td><td>Id</td><td>Name</td><td>Path</td><td>Data</td><td>Wait Time</td><td>Step Description</td><td>Compare UI with Reference</td><td>Take ScreenShot</td><td>Failure Check</td>
									  </tr><tr>
									    <td>entertextandtab</td><td>testID</td><td>testName</td><td>HTML/BODY[1]/DIV[2]</td><td>testData</td><td>5</td><td></td><td>Y</td><td>N</td><td>N</td>  
									  </tr></table>	
							</ul></li>

						<li class="customTopLi"
							onclick="openAnswer('ExecuteJS','ExecuteJS1');"><p class="">
								<strong style="font-size: 15px;">ExecuteJS</strong><i
									name="ExecuteJS1" class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<ul name="ExecuteJS" style="display: none;">
								<li name="ExecuteJS">It is used to record a step which will
									execute certain javaScript in the webpage. While recording
									after selecting the "executejs" keyword one have to check the
									'click to insert Js' checkbox to enable the textarea provided
									to write a javaScript.</li>
									<li name="ExecuteJS">In recorded excel sheet it will look like this : </li>
									<table style="width:100%;margin-top:10px;"><tr>									  
									    <td>Keyword</td><td>Id</td><td>Name</td><td>Path</td><td>Data</td><td>Wait Time</td><td>Step Description</td><td>Compare UI with Reference</td><td>Take ScreenShot</td><td>Failure Check</td>
									  </tr><tr>
									    <td>executejs</td><td></td><td></td><td>window.scrollTo(0,0);</td><td></td><td>5</td><td></td><td>N</td><td>N</td><td>N</td> 
									  </tr></table>	
							</ul></li>
							
							<li class="customTopLi" onclick="openAnswer('FocusOut','FocusOut1');"><p
								class="">
								<strong style="font-size: 15px;">FocusOut</strong><i name="FocusOut1"
									class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<ul name="FocusOut" style="display: none;">
								<li name="FocusOut">This keyword is used to remove focus from a HTML element on the web-page.</li>
									<li name="FocusOut">In recorded excel sheet it will look like this : </li>
									<table style="width:100%;margin-top:10px;"><tr>									  
									    <td>Keyword</td><td>Id</td><td>Name</td><td>Path</td><td>Data</td><td>Wait Time</td><td>Step Description</td><td>Compare UI with Reference</td><td>Take ScreenShot</td><td>Failure Check</td>
									  </tr><tr>
									    <td>focusout</td><td>testID</td><td>testName</td><td>HTML/BODY[1]/DIV[2]</td><td></td><td>5</td><td></td><td>N</td><td>N</td><td>N</td> 
									  </tr></table>	
							</ul></li>
							
							
							<li class="customTopLi" onclick="openAnswer('GoToChildWindow','GoToChildWindow1');"><p
								class="">
								<strong style="font-size: 15px;">GoToChildWindow</strong><i name="GoToChildWindow1"
									class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<ul name="GoToChildWindow" style="display: none;">
								<li name="GoToChildWindow">It is used to record the step
									which will move focus to the child window that is opened 
									after some recording actions such as click, dropdown etc.</li>
									<li name="GoToChildWindow">In recorded excel sheet it will look like this : </li>
									<table style="width:100%;margin-top:10px;"><tr>									  
									    <td>Keyword</td><td>Id</td><td>Name</td><td>Path</td><td>Data</td><td>Wait Time</td><td>Step Description</td><td>Compare UI with Reference</td><td>Take ScreenShot</td><td>Failure Check</td>
									  </tr><tr>
									    <td>gotochildwindow</td><td></td><td></td><td></td><td></td><td>5</td><td></td><td>N</td><td>N</td><td>N</td> 
									  </tr></table>	
							</ul></li>

						<li class="customTopLi" onclick="openAnswer('Hover','Hover1');"><p
								class="">
								<strong style="font-size: 15px;">Hover</strong><i name="Hover1"
									class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<ul name="Hover" style="display: none;">
								<li name="Hover">It is used to record the mousehover
									functionality on a particular element of a webpage.</li>
									<li name="Hover">In recorded excel sheet it will look like this : </li>
									<table style="width:100%;margin-top:10px;"><tr>									  
									    <td>Keyword</td><td>Id</td><td>Name</td><td>Path</td><td>Data</td><td>Wait Time</td><td>Step Description</td><td>Compare UI with Reference</td><td>Take ScreenShot</td><td>Failure Check</td>
									  </tr><tr>
									    <td>hover</td><td>testID</td><td>testName</td><td>HTML/BODY[1]/DIV[2]</td><td></td><td>5</td><td></td><td>Y</td><td>N</td><td>N</td>  
									  </tr></table>	
							</ul></li>

						<li class="customTopLi"
							onclick="openAnswer('LinkScript','LinkScript1');"><p
								class="">
								<strong style="font-size: 15px;">LinkScript</strong><i
									name="LinkScript1" class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<ul name="LinkScript" style="display: none;">
								<li name="LinkScript">It is used to record the step which
									will link another testCase. While recording one must put the
									"Tab" name of that testCase in the value field provided in
									OPTIKRecorder.</li>
									<li name="LinkScript">In recorded excel sheet it will look like this : </li>
									<table style="width:100%;margin-top:10px;"><tr>									  
									    <td>Keyword</td><td>Id</td><td>Name</td><td>Path</td><td>Data</td><td>Wait Time</td><td>Step Description</td><td>Compare UI with Reference</td><td>Take ScreenShot</td><td>Failure Check</td>
									  </tr><tr>
									    <td>linkscript</td><td></td><td></td><td></td><td>Script1,Script2</td><td>5</td><td></td><td>N</td><td>N</td><td>N</td> 
									  </tr></table>	
							</ul></li>

						<li class="customTopLi"
							onclick="openAnswer('NavigateToUrl','NavigateToUrl1');"><p
								class="">
								<strong style="font-size: 15px;">NavigateToUrl</strong><i
									name="NavigateToUrl1"
									class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<ul name="NavigateToUrl" style="display: none;">
								<li name="NavigateToUrl">It is used to record the step
									which will open the provided new URL in a new Tab of the
									Browser. While recording you should put the proper URL in the
									value field provided in OPTIKRecorder.</li>
									<li name="NavigateToUrl">In recorded excel sheet it will look like this : </li>
									<table style="width:100%;margin-top:10px;"><tr>									  
									    <td>Keyword</td><td>Id</td><td>Name</td><td>Path</td><td>Data</td><td>Wait Time</td><td>Step Description</td><td>Compare UI with Reference</td><td>Take ScreenShot</td><td>Failure Check</td>
									  </tr><tr>
									    <td>navigatetourl</td><td></td><td></td><td></td><td>http://www.capgemini.com</td><td>5</td><td></td><td>N</td><td>N</td><td>N</td> 
									  </tr></table>	
							</ul></li>

						<li class="customTopLi" onclick="openAnswer('Paste','Paste1');"><p
								class="">
								<strong style="font-size: 15px;">Paste</strong><i name="Paste1"
									class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<ul name="Paste" style="display: none;">
								<li name="Paste">It is used to paste the value which is
									copied earlier in a particular textarea element of a webpage.
									While recording one must select the exact name from the 'Paste
									Value Of' dropdown provided in OPTIKRecorder.</li>
									<li name="Paste">In recorded excel sheet it will look like this : </li>
									<table style="width:100%;margin-top:10px;"><tr>									  
									    <td>Keyword</td><td>Id</td><td>Name</td><td>Path</td><td>Data</td><td>Wait Time</td><td>Step Description</td><td>Compare UI with Reference</td><td>Take ScreenShot</td><td>Failure Check</td>
									  </tr><tr>
									    <td>paste</td><td>testID</td><td>testName</td><td>HTML/BODY[1]/DIV[2]</td><td>testData</td><td>5</td><td></td><td>N</td><td>N</td><td>N</td> 
									  </tr></table>	
							</ul></li>
							
							<li class="customTopLi" onclick="openAnswer('PressEnterKey','PressEnterKey1');"><p
								class="">
								<strong style="font-size: 15px;">PressEnterKey</strong><i
									name="PressEnterKey1" class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<ul name="PressEnterKey" style="display: none;">
								<li name="Tab">It is used to record a "Enter" key press event on a
									particular Element of Webpage.</li>
									<li name="PressEnterKey">In recorded excel sheet it will look like this : </li>
									<table style="width:100%;margin-top:10px;"><tr>									  
									    <td>Keyword</td><td>Id</td><td>Name</td><td>Path</td><td>Data</td><td>Wait Time</td><td>Step Description</td><td>Compare UI with Reference</td><td>Take ScreenShot</td><td>Failure Check</td>
									  </tr><tr>
									    <td>pressenterkey</td><td>testID</td><td>testName</td><td>HTML/BODY[1]/DIV[2]</td><td>testData</td><td>5</td><td></td><td>Y</td><td>N</td><td>N</td>  
									  </tr></table>	
							</ul></li>
							
							<li class="customTopLi" onclick="openAnswer('PressTabKey','PressTabKey1');"><p
								class="">
								<strong style="font-size: 15px;">PressTabKey</strong><i
									name="PressTabKey1" class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<ul name="PressTabKey" style="display: none;">
								<li name="PressTabKey">It is used to record a "Tab" key press event on a
									particular Element of Webpage.</li>
									<li name="PressTabKey">In recorded excel sheet it will look like this : </li>
									<table style="width:100%;margin-top:10px;"><tr>									  
									    <td>Keyword</td><td>Id</td><td>Name</td><td>Path</td><td>Data</td><td>Wait Time</td><td>Step Description</td><td>Compare UI with Reference</td><td>Take ScreenShot</td><td>Failure Check</td>
									  </tr><tr>
									    <td>presstabkey</td><td>testID</td><td>testName</td><td>HTML/BODY[1]/DIV[2]</td><td>testData</td><td>5</td><td></td><td>N</td><td>N</td><td>N</td> 
									  </tr></table>	
							</ul></li>												

						<li class="customTopLi"
							onclick="openAnswer('StartLoop','StartLoop1');"><p class="">
								<strong style="font-size: 15px;">StartLoop</strong><i
									name="StartLoop1" class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<ul name="StartLoop" style="display: none;">
								<li name="StartLoop">It is used to record the step which
									will signify start of "conditional Loop" statement. While
									recording you should put the integer value of LoopCount in the
									value field provided in OPTIKRecorder.</li>
									<li name="StartLoop">In recorded excel sheet it will look like this : </li>
									<table style="width:100%;margin-top:10px;"><tr>									  
									    <td>Keyword</td><td>Id</td><td>Name</td><td>Path</td><td>Data</td><td>Wait Time</td><td>Step Description</td><td>Compare UI with Reference</td><td>Take ScreenShot</td><td>Failure Check</td>
									  </tr><tr>
									    <td>startloop</td><td></td><td></td><td></td><td>5</td><td>5</td><td></td><td>N</td><td>N</td><td>N</td> 
									  </tr></table>	
							</ul></li>

						<li class="customTopLi" onclick="openAnswer('Submit','Submit1');"><p
								class="">
								<strong style="font-size: 15px;">Submit</strong><i
									name="Submit1" class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<ul name="Submit" style="display: none;">
								<li name="Submit">It is used to record a "Submit" event on a
									particular Submit Button/Element of Webpage.</li>
									<li name="Submit">In recorded excel sheet it will look like this : </li>
									<table style="width:100%;margin-top:10px;"><tr>									  
									    <td>Keyword</td><td>Id</td><td>Name</td><td>Path</td><td>Data</td><td>Wait Time</td><td>Step Description</td><td>Compare UI with Reference</td><td>Take ScreenShot</td><td>Failure Check</td>
									  </tr><tr>
									    <td>submit</td><td>testID</td><td>testName</td><td>HTML/BODY[1]/DIV[2]</td><td></td><td>5</td><td></td><td>Y</td><td>N</td><td>N</td>  
									  </tr></table>	
							</ul></li>						

						<li class="customTopLi"
							onclick="openAnswer('VerifyElementPresent','VerifyElementPresent1');"><p
								class="">
								<strong style="font-size: 15px;">VerifyElementPresent</strong><i
									name="VerifyElementPresent1"
									class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<ul name="VerifyElementPresent" style="display: none;">
								<li name="VerifyElementPresent">It is used to record a step
									which will check whether a particular "Element" is present in
									webpage or not.</li>
									<li name="VerifyElementPresent">In recorded excel sheet it will look like this : </li>
									<table style="width:100%;margin-top:10px;"><tr>									  
									    <td>Keyword</td><td>Id</td><td>Name</td><td>Path</td><td>Data</td><td>Wait Time</td><td>Step Description</td><td>Compare UI with Reference</td><td>Take ScreenShot</td><td>Failure Check</td>
									  </tr><tr>
									    <td>verifyelementpresent</td><td>testID</td><td>testName</td><td>HTML/BODY[1]/DIV[2]</td><td></td><td>5</td><td></td><td>N</td><td>N</td><td>N</td> 
									  </tr></table>	
							</ul></li>
							
							<li class="customTopLi"
							onclick="openAnswer('VerifyElementTextContain','VerifyElementTextContain1');"><p
								class="">
								<strong style="font-size: 15px;">VerifyElementTextContain</strong><i
									name="VerifyElementTextContain1"
									class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<ul name="VerifyElementTextContain" style="display: none;">
								<li name="VerifyElementTextContain">It is used to record a
									step which will check whether the "Text Value" of a particular
									element in webpage contains the recorded text or not.</li>
									<li name="VerifyElementTextContain">In recorded excel sheet it will look like this : </li>
									<table style="width:100%;margin-top:10px;"><tr>									  
									    <td>Keyword</td><td>Id</td><td>Name</td><td>Path</td><td>Data</td><td>Wait Time</td><td>Step Description</td><td>Compare UI with Reference</td><td>Take ScreenShot</td><td>Failure Check</td>
									  </tr><tr>
									    <td>verifyelementtextcontain</td><td>testID</td><td>testName</td><td>HTML/BODY[1]/DIV[2]</td><td>testData</td><td>5</td><td></td><td>Y</td><td>N</td><td>N</td>  
									  </tr></table>	
							</ul></li>

						<li class="customTopLi"
							onclick="openAnswer('VerifyElementTextPresent','VerifyElementTextPresent1');"><p
								class="">
								<strong style="font-size: 15px;">VerifyElementTextPresent</strong><i
									name="VerifyElementTextPresent1"
									class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<ul name="VerifyElementTextPresent" style="display: none;">
								<li name="VerifyElementTextPresent">It is used to record a
									step which will check whether the "Text Value" of a particular
									element in webpage is same as recorded or not.</li>
									<li name="VerifyElementTextPresent">In recorded excel sheet it will look like this : </li>
									<table style="width:100%;margin-top:10px;"><tr>									  
									    <td>Keyword</td><td>Id</td><td>Name</td><td>Path</td><td>Data</td><td>Wait Time</td><td>Step Description</td><td>Compare UI with Reference</td><td>Take ScreenShot</td><td>Failure Check</td>
									  </tr><tr>
									    <td>verifyelementtextpresent</td><td>testID</td><td>testName</td><td>HTML/BODY[1]/DIV[2]</td><td>testData</td><td>5</td><td></td><td>Y</td> 
									  </tr></table>	
							</ul></li>

						<li class="customTopLi"
							onclick="openAnswer('VerifyTitle','VerifyTitle1');"><p
								class="">
								<strong style="font-size: 15px;">VerifyTitle</strong><i
									name="VerifyTitle1"
									class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<ul name="VerifyTitle" style="display: none;">
								<li name="VerifyTitle">It is used to record a step which
									will check whether the "Title" of the Webpage is same or not.</li>
									<li name="VerifyTitle">In recorded excel sheet it will look like this : </li>
									<table style="width:100%;margin-top:10px;"><tr>									  
									    <td>Keyword</td><td>Id</td><td>Name</td><td>Path</td><td>Data</td><td>Wait Time</td><td>Step Description</td><td>Compare UI with Reference</td><td>Take ScreenShot</td><td>Failure Check</td>
									  </tr><tr>
									    <td>verifytitle</td><td></td><td></td><td></td><td>testTitle</td><td>5</td><td></td><td>N</td><td>N</td><td>N</td> 
									  </tr></table>	
							</ul></li>
					</ul>
				</div>
			</div>
			<div class="footer"
				style="position: relative; bottom: 0; width: 100%; height: 60px;">
				<div class="footer-title">
					<p class="text-center">&copy; 2016 Capgemini Company
						Confidential</p>
				</div>
			</div>

			<script>
    $(document).ready(function(){
		  $('#loginForm').hide(); 
		  var data = eval('('+ '${user.userLoginFlag}' +')');
		  if(!data){
			  $('#loginForm').show(); 
			 }
		  $('#loginBtn').click(function(){
			if(!$('#loginForm').is(':visible')){
			$('#loginForm').show(); 
			}else{
			$('#loginForm').hide();
			}
		}); 
});	 
    function openAnswer(a,b) {
		var myElements = document.getElementsByName(a);
		var ele = document.getElementsByName(b)[0];
		for ( var i = 0; i < myElements.length; i++) {
			if (myElements[i].style.display == 'block'){
				myElements[i].style.display = 'none';
				ele.className = 'customArrow fa fa-chevron-down fa-2x';
			}else{
				myElements[i].style.display = 'block';
				ele.className = 'customArrow fa fa-chevron-up fa-2x';
			}

		}

	}
    
    	
    </script>
		</div>
</body>
</html>