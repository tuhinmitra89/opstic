<!DOCTYPE html>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<meta name="description" content="" />
<meta name="keywords" content="Cross Browser Automation Tool" />
<link rel="shortcut icon" href="resources/images/capgemini_trademark.png">
<title>OPTIK Automation Tool</title>
<%@ page session="true"%>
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
</head>
<body>
	<div class="main-container execution-page">
		<div class="header">
			<div class="sub-header-top">
				<div class="container">
				<c:choose>
					<c:when test="${sessionScope.authenticated_user_role == null}">
					 <button id="loginBtn" name="login">Login</button>
					  <span>Next Generation Digital Testing Solution  | </span>
					   <div id="loginForm" class="login-form-container" style="">					 
								<form:form method="POST" modelAttribute="user" commandName="user" action="processLogin" class="login-form">
								
								<div class="form-group">
									<font color="red"> <form:errors path="error" element="div"></form:errors></font>
								  </div>
								<div class="form-group">							
									<form:input path="username" id="username" class="form-control" placeholder="Username"/>
									<font color="red">
										<form:errors path="username" element="div"></form:errors>
									</font>
								  </div>
								  <div class="form-group">							
									<form:input path="password" type="password" class="form-control" id="password" placeholder="Password"/>
									<font color="red">
										<form:errors path="password" element="div"></form:errors>
									</font>
								  </div>								 							  
								  <div class="form-group">							
									  <a href="viewResetPassword" style="color:#ffffff;">Reset Password</a>
								  </div>
								   <div class="form-group">							
									  <a href="viewUnlockUser" style="color:#ffffff;">Unlock User</a>
								  </div>
								  <button id="signInBtn" type="submit">Sign in</button>
								</form:form>			
						</div>
					</c:when>
					<c:otherwise>
					<span>Next Generation Digital Testing Solution  | Hello ${sessionScope.authenticated_user}</span>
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
							<li><a class="help-menu" href="listSubOrganizations">Sub Organization</a></li>
							<li><a class="help-menu" href="listContract">Contract</a></li>
							<li><a class="help-menu" href="listUser">User</a></li>
							<li><a href="settings">Settings</a></li>
						</c:if>
						<c:if
							test="${sessionScope.authenticated_user_role == 'ADMIN'}">
							<li><a class="help-menu" href="listUser">User</a></li>
							<li><a class="help-menu" href="results">Dashboard</a></li>
							<li><a href="settings">Settings</a></li>
						</c:if>
						<c:if test="${sessionScope.authenticated_user_role == 'USER' }">
						<li><a class="help-menu" href="newRecording">Recording</a></li>
						<li><a href="#">Execution</a>
							<ul class="navbar-submenu">
								<li><a href="execution">Functional Execution</a></li>
								<li><a href="executionUI">UI Execution</a></li>
								<li><a href="executionFunctionalUI">Functional UI Execution</a></li>
								<li><a href="benchmarkExecution">Benchmark Execution</a></li>
							</ul>						
						</li>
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
					<h2 style="font-weight: normal; font-size: 25px;">Frequently
						Asked Questions</h2>

					<ul style="padding-top: 20px;">
						<li class="customTopLi" onclick="openAnswer('que1','Que1');"><p
								class="">
								<strong style="font-size: 15px;">1.	What is the use of test suite document for recording?</strong><i
									name="Que1" class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<p class="squarelist" name="que1" style="display: none;">Test suite is the standard template used in OPTIK to execute the steps recorded in reference browser, operating system and form factor combination. Each and every step which you record on the reference browser will be captured in this test suite and then will be used as the input file for execution in OPTIK.</p>
							<ul class="squarelist"  style="display: none;">
							</ul></li>

						<li class="customTopLi" onclick="openAnswer('que2','Que2');"><p
								class="">
								<strong style="font-size: 15px;">2.	How Can I record the test script?</strong><i name="Que2" class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<p class="squarelist" name="que2" style="display: none;">For recording the test script, go to OPTIK Recorder and fill all the mandatory fields.</p>
							<ul class="squarelist" name="que2" style="display: none;">
								<li>URL: URL of the web application</li>
								<li>Select Test Suite: path of input file where you want to record the script</li>
								<li>Test Case Name: name of the Script. This will be created as a new workspace in input file</li>
								<li>OS : OS on which user wants to record test case</li>
								<li>Browser: Browser on which user wants to test the application. Choose from the drop down</li>
								<li>Device: Mobile device on which user wants to test the application. Choose from the drop down</li>
								<li>Test case Description: Brief description of test(Optional)</li>
								<li>Tester : Tester name(Optional)</li>								
								<li>After filling all mandatory fields, click on open browser. Selected browser will launch the application, then click on Start Recording, perform actions on web element and record it.
									For Example: If user needs to click on 'Submit' button, then click on button, select keyword (action) and record it by clicking on record button. Follow the same steps for every action.</li>
							</ul></li>						
						<li class="customTopLi" onclick="openAnswer('que3','Que3');"><p
								class="">
								<strong style="font-size: 15px;">3.	Can I Create the Excel document for the script, Can you please provide the format for same?</strong> <i
									name="Que3" class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<p class="squarelist" name="que3" style="display: none;">You do not need to create the excel document for the script recording. We have provided link to download excel from OPTIK application. </p>
							<ul class="squarelist" style="display: none;">
							</ul></li>
						<li class="customTopLi" onclick="openAnswer('que4','Que4');"><p
								class="">
								<strong style="font-size: 15px;">4. Can I upload any
									document type for execution?</strong> <i
									name="Que4" class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<p class="squarelist" name="que4" style="display: none;">You can only
								upload excel file provided in the standard format by OPTIK.</p>
							<ul class="squarelist" style="display: none;">
							</ul></li>
						<li class="customTopLi" onclick="openAnswer('que5','Que5');"><p
								class="">
								<strong style="font-size: 15px;">5.	What is minimum configuration required for recording the script?</strong> <i
									name="Que5" class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<p class="squarelist" name="que5" style="display: none;">You should have at least JRE-6 installed in your system to execute recording. Also user should have browser selected for recording on his/her machine.</p>
							<ul class="squarelist" style="display: none;">
							</ul></li>
						<li class="customTopLi" onclick="openAnswer('que6','Que6');"><p
								class="">
								<strong style="font-size: 15px;">6.	What are the different types of execution OPTIK can perform? Is the excel recording different for each one?</strong><i name="Que6" class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<p class="squarelist" name="que6" style="display: none;">OPTIK can do three types of execution:</p>
							<ul class="squarelist" name="que6" style="display: none;">
								<li>Functional Execution: Does end to end functional flow. For Functional execution, user should have standard input.xls provided by OPTIK.</li>
								<li>Functional UI Execution: Does functional as well as UI comparison across browsers. For Functional UI execution, you can use the same excel file as per Functional execution. The only difference is that user can opt for UI comparison of webpage of required step/s.</li>
								<li>UI Execution: Does UI comparison for webpage across browsers. For UI execution, OPTIK has provided another excel file called url.xls. This excel file contains as many number of URL's as possible.</li>
							</ul></li>
						<li class="customTopLi" onclick="openAnswer('que7','Que7');"><p
								class="">
								<strong style="font-size: 15px;">7. When to start
									recording?</strong> <i name="Que7" class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<p class="squarelist" name="que7" style="display: none;">Once user launches test application through 'Open Browser' button, he/she can start with recording actions on webpage.</p>
							<ul class="squarelist" style="display: none;">
							</ul></li>
						<li class="customTopLi" onclick="openAnswer('que8','Que8');"><p
								class="">
								<strong style="font-size: 15px;">8.	When to pause recording?</strong> <i name="Que8" class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<p class="squarelist" name="que8" style="display: none;">Whenever application is redirecting to new page or if webpage refreshes due to certain action, then user need to pause and start recording again.</p>
							<ul class="squarelist" style="display: none;">
							</ul></li>
						<li class="customTopLi" onclick="openAnswer('que9','Que9');"><p
								class="">
								<strong style="font-size: 15px;">9. How to select
									element on the screen and corresponding event on the recorder?
									Can I merge two test scripts into one for same site? </strong><i
									name="Que9" class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<p class="squarelist" name="que9" style="display: none;">For recording the
								corresponding event in the recorder you need to</p>
							<ul class="squarelist" name="que9" style="display: none;">
								<li>Open the OPTIKRecorder and fill the mandatory information on the same.</li>
								<li>After clicking on open browser, click on "Start Recording" which will start your recording.</li>
								<li>Click on any element for which you need to perform action and its releated event from Event selector dropdown and Click on Record.</li>
								<li>For eg.Enter value in text box and select event as "Entertextandtab" from event selector.</li>
								<li>Yes, We can merge two test script in one using "Linkscript" event</li>
							</ul></li>
						<li class="customTopLi" onclick="openAnswer('que10','Que10');"><p
								class="">
								<strong style="font-size: 15px;">10. What does 'Modify Test Suite' on OPTIK recorder do?</strong> <i name="Que10" class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<p class="squarelist" name="que10" style="display: none;">Through 'Modify Test Suite', user can update previously recorded scripts.</p>
							<ul class="squarelist" style="display: none;">
							</ul></li>						
						<li class="customTopLi" onclick="openAnswer('que11','Que11');"><p
								class="">
								<strong style="font-size: 15px;">11. How to inject
									Javascript? OR How do I execute Javascript directly?</strong><i
									name="Que11" class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<p class="squarelist" name="que11" style="display: none;">To execute java script
								you need to follow the below steps:</p>
							<ul class="squarelist" name="que11" style="display: none;">
								<li>Click on the checkbox "insert JS" on OPTIKRecorder.</li>
								<li>Put your javascript code in the text box.</li>
								<li>Select keyword as 'ExecuteJS' from dropdown and click on record button</li>
							</ul></li>
						<li class="customTopLi" onclick="openAnswer('que12','Que12');"><p
								class="">
								<strong style="font-size: 15px;">12. Where to get the
									result of test execution?</strong> <i
									name="Que12" class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<p class="squarelist" name="que12" style="display: none;">Login to OPTIK and go to Dashboard. Go to Completed Tab and search for your batch. Click on 'Download batch' for HTML format report or 'Download Report' for excel format.</p>
							<ul class="squarelist" style="display: none;">
							</ul></li>
						<li class="customTopLi" onclick="openAnswer('que13','Que13');"><p
								class="">
								<strong style="font-size: 15px;">13. Can I expect
									optimum output in all browsers without hassle?</strong> <i
									name="Que13" class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<p class="squarelist" name ="que13" style="display: none;">OPTIK uses algorithms of predictive analytics. You will get optimum output in all possible browser and OS combination. Output is completely depends on quality of recording, environment stability.</p>
							<ul class="squarelist" style="display: none;">
							</ul></li>
						<li class="customTopLi" onclick="openAnswer('que14','Que14');"><p
								class="">
								<strong style="font-size: 15px;">14. What is Wait Time
									on recording screen?</strong> <i
									name="Que14" class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<p class="squarelist" name ="que14" style="display: none;">Wait time is the time to take pause after executing the particular step. (Especially during redirecting to next page or webpage refreshes due to certain action).</p>
							<ul class="squarelist" style="display: none;">
							</ul></li>
						<li class="customTopLi" onclick="openAnswer('que15','Que15');"><p
								class="">
								<strong style="font-size: 15px;">15. How can I perform
									the validation on non-editable dynamic values? </strong> <i
									name="Que15" class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<p class="squarelist" name ="que15" style="display: none;">You have to choose the keyword as 'VerifyElementTextPresent' for Text validation/label validation from the OPTIK Recorder.</p>
							<ul class="squarelist" style="display: none;">
							</ul></li>
						<li class="customTopLi" onclick="openAnswer('que16','Que16');"><p
								class="">
								<strong style="font-size: 15px;">16. Does the start and pause recording, records all activities those I am performing during these two events?</strong> <i
									name="Que16" class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<p class="squarelist" name ="que16" style="display: none;">Yes it will record all the activities but it should be on same page (i.e. No page navigation) </p>
							<ul class="squarelist" style="display: none;">
							</ul></li>
						<li class="customTopLi" onclick="openAnswer('que17','Que17');"><p
								class="">
								<strong style="font-size: 15px;">17. My Application is
									having some random id generation and sometimes system is also
									having duplicate id. Does the system will work as expected?</strong> <i
									name="Que17" class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<p class="squarelist" name ="que17" style="display: none;">System will work as expected because system will take the Xpath for the component in this condition.</p>
							<ul class="squarelist" style="display: none;">
							</ul></li>
						<li class="customTopLi" onclick="openAnswer('que18','Que18');"><p
								class="">
								<strong style="font-size: 15px;">18. Does system
									support all UI frameworks for UI testing?</strong> <i
									name="Que18" class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<p class="squarelist" name ="que18" style="display: none;">Yes, OPTIK
								supports all possible JavaScript frameworks for UI testing.</p>
							<ul class="squarelist" style="display: none;">
							</ul></li>
						<li class="customTopLi" onclick="openAnswer('que19','Que19');"><p
								class="">
								<strong style="font-size: 15px;">19. Is it possible to schedule test case/s in OPTIK?</strong> <i name="Que19" class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<p class="squarelist" name ="que19" style="display: none;">Yes, OPTIK has provision to schedule test cases on provided date/time with 'Scheduled for later' function in execution tab.</p>
							<ul class="squarelist" style="display: none;">
							</ul></li>
						<li class="customTopLi" onclick="openAnswer('que20','Que20');"><p
								class="">
								<strong style="font-size: 15px;">20. How can I perform the execution of script? Minimum requirement for same?</strong><i
									name="Que20" class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<p class="squarelist" name ="que20" style="display: none;">For executing the script across different OS/Browsers, you need to perform the below steps:</p>
							<ul class="squarelist" name="que20" style="display: none;">
								<li>Login to the OPTIK.</li>
								<li>From the Execution tab, navigate to required execution type.</li>
								<li>Browse your test suite file where recording is done.</li>
								<li>Select Selenium Grid from dropdown.</li>
								<li>Click on submit button and test case/s will be displayed.</li>
								<li>Select test case from the option. </li>
								<li>Select reference and target browser and click on Start Execution button.</li>
								<li>You will be navigated to Dashboard.</li>
								<li>Click on In Progress tab and click on refresh button for checking the status of your batch.</li>
								<li>Once batch execution is done it will appear in the Completed tab. Here you can check the status of the completed batch & download the result as well.</li>								
							</ul></li>
						<li class="customTopLi" onclick="openAnswer('que21','Que21');"><p
								class="">
								<strong style="font-size: 15px;">21. If I am not able to view particular menu, what I should do, to whom I have to contact?</strong> <i name="Que21" class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<p class="squarelist" name ="que21" style="display: none;">You need to contact with the product support team.</p>
							<ul class="squarelist" style="display: none;">
							</ul></li>
						<li class="customTopLi" onclick="openAnswer('que22','Que22');"><p
								class="">
								<strong style="font-size: 15px;">22. My Xpath vary with different browser, whether this will give any issue?</strong> <i
									name="Que22" class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<p class="squarelist" name ="que22" style="display: none;">No it will not
								give any issue as Xpath varies from browser to browser.</p>
							<ul class="squarelist" style="display: none;">
							</ul></li>
						<li class="customTopLi" onclick="openAnswer('que23','Que23');"><p
								class="">
								<strong style="font-size: 15px;">23. Can I use any
									Selenium Grid provided by any Vendor. Any restriction for same?</strong>
								<i name="Que23" class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<p class="squarelist" name ="que23" style="display: none;">Yes, you can use
								any grid provided by any vendor.</p>
							<ul class="squarelist" style="display: none;">
							</ul></li>
						<li class="customTopLi" onclick="openAnswer('que24','Que24');"><p
								class="">
								<strong style="font-size: 15px;">24. Which tests should
									be automated first? Functional, UI, Functional UI Execution?</strong> <i
									name="Que24" class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<p class ="squarelist" name="que24" style="display: none;">There is no
								specific order to execute. You can automate any execution any
								time.</p>
							<ul class="squarelist" style="display: none;">
							</ul></li>
						<li class="customTopLi" onclick="openAnswer('que25','Que25');"><p
								class="">
								<strong style="font-size: 15px;">25. How 'Auto Execute Failed Test Cases' actually work?</strong> <i
									name="Que25" class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<p class ="squarelist" name="que25" style="display: none;">If user opts for 'Auto Execute Failed Test Cases' and script/s fails on any OS / Browser combination, then execution will be triggered again on failed OS / Browser until the provided 'Auto Execute Count'.</p>
							<ul class="squarelist" style="display: none;">
							</ul></li>
						<li class="customTopLi" onclick="openAnswer('que26','Que26');"><p
								class="">
								<strong style="font-size: 15px;">26. What is importance of 'Validate recording'?</strong> <i
									name="Que26" class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<p class="squarelist" name="que26" style="display: none;">OPTIK provides optional checkpoint to user to verify if recorded flow is correct or not through 'Validate recording'.</p>
							<ul class="squarelist" style="display: none;">
							</ul></li>
						<li class="customTopLi" onclick="openAnswer('que27','Que27');"><p
								class="">
								<strong style="font-size: 15px;">27. IE settings
									required for execution?</strong><i
									name="Que27" class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<p class="squarelist" name="que27" style="display: none;">To execute java script you need to follow the below steps:</p>
							<ul class="squarelist" name="que27" style="display: none;">
								<li>For IE 7 or higher versions on Windows Vista or Windows 7, the Protected Mode settings for each zone must be set to the same value. 
									The value can either be on or off, until it is the same for every zone. 
									To set/change the Protected Mode settings, choose "Internet Options..." from the Tools menu, and then click on the Security tab. 
									For each zone, there will be a check box at the bottom of the tab labeled "Enable Protected Mode".
									Additionally, "Enhanced Protected Mode" must be disabled for IE 10 and higher. 
       								This option is present in the advanced tab of the Internet Options dialog.</li>
								<li>The browser zoom level should be set to 100% so that native mouse events gets align to the correct coordinates.</li>
							</ul></li>
						<li class="customTopLi" onclick="openAnswer('que28','Que28');"><p
								class="">
								<strong style="font-size: 15px;">28. How to record
									dropdown?</strong> <i name="Que28" class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<p class ="squarelist" name="que28" style="display: none;">When selecting
								dropdown tag, the user must provide exact values of the selected
								option in the element value box.</p>
							<ul class="squarelist" style="display: none;">
							</ul></li>
						<li class="customTopLi" onclick="openAnswer('que29','Que29');"><p
								class="">
								<strong style="font-size: 15px;">29. Why can't we
									record cross domain I-Frame?</strong> <i
									name="Que29" class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<p class ="squarelist" name="que29" style="display: none;">Cross domain
								I-Frame can neither be recorded nor executed, due to W3C
								security specifications.</p>
							<ul class="squarelist" style="display: none;">
							</ul></li>
						<li class="customTopLi" onclick="openAnswer('que30','Que30');"><p
								class="">
								<strong style="font-size: 15px;">30. How many '~'
									separated value is needed?</strong> <i
									name="Que30" class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<p class ="squarelist" name="que30" style="display: none;">It will follow
								the simple rule of (target browser = no. of values) i.e. '~'
								will be the number of values we want. For e.g. if we start
								execution on 5 different browsers then we need 5 different
								values, and if we provide less than five (suppose 3) values,
								then the browser will take the values from first after the 3rd
								attempt.</p>
							<ul class="squarelist" style="display: none;">
							</ul></li>
						<li class="customTopLi" onclick="openAnswer('que31','Que31');"><p
								class="">
								<strong style="font-size: 15px;">31. How to solve Stop
									Script error coming IE and Firefox browsers?</strong><i
									name="Que31" class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<p name ="que31" style="display: none;">For IE:-</p>
							<ul class="squarelist" name="que31" style="display: none;">
								<li>Install "MicrosoftFixit50403.msi"</li>
							</ul>
							<p name ="que31" style="display: none;">For Firefox:-</p>
							<p name ="que31" style="display: none;">OPTION-1</p>
							<ul class="squarelist" name ="que31" style="display: none;">
								<li>In the Location bar, type about:config and
									press Enter.</li>
								<li>The about:config "This might void your
									warranty!" warning page may appear.</li>
								<li>'Click I'll be careful, I promise!' to
									continue to the about:config page.</li>
								<li>In the about:config page, search for the
									preference dom.max_script_run_time, and double-click on it.</li>
								<li>In the Enter integer value prompt, type 20</li>
							</ul>
							<p name ="que31" style="display: none;">OR</p>
							<ul class="squarelist" name ="que31" style="display: none;">
								<li>Enter 0. Firefox scripts now run
									indefinitely, and will not throw any script errors.</li>
								<li>Press OK.</li>
							</ul>

							<p name ="que31" style="display: none;">OPTION-2</p>
							<ul class="squarelist" name ="que31" style="display: none;">
								<li>Tools -> Options -> General Tab -> uncheck
									'Use hardware acceleration when available'.</li>
							</ul>
							<p name ="que31" style="display: none;">OPTION-3</p>
							<ul class="squarelist" name ="que31" style="display: none;">
								<li>Disable all add-ons on firefox.</li>
							</ul>						
							<li class="customTopLi" onclick="openAnswer('que32','Que32');"><p
								class="">
								<strong style="font-size: 15px;">32. What browsers and OS do we support?</strong><i
									name="Que32" class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<img class="app-logo" name="que32" style="display: none;" src="resources/images/os-browser.JPG">							
							<li class="customTopLi" onclick="openAnswer('que33','Que33');"><p
								class="">
								<strong style="font-size: 15px;">33. What is the
									advantage of re-run facility?</strong><i name="Que33"
									class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<ul class="squarelist" name="que33" style="display: none;">
								<li>We provide re-run facility in completed execution tab.</li>
								<li>This re-run button runs the whole set of testcases that
									we have selected earlier irrespective of them being fail/pass.</li>
							</ul></li>
							
							<li class="customTopLi" onclick="openAnswer('que34','Que34');"><p
								class="">
								<strong style="font-size: 15px;">34. What is the use of 'View' icon from Dashboard?</strong><i name="Que34"
									class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<ul class="squarelist" name="que34" style="display: none;">
								<li>After Click on 'View' button from dashboard, user can see the status, screenshots of script on provided target OS/Browser combination.</li>
							</ul></li>
							<li class="customTopLi" onclick="openAnswer('que35','Que35');"><p
								class="">
								<strong style="font-size: 15px;">35. What is the use of 'Utilities' tab from Application?</strong><i name="Que35"
									class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<ul class="squarelist" name="que35" style="display: none;">
								<li>Under 'Utilities', OPTIK provide user onscreen facility to update any recorded script/s through 'Modify Test Case' or 'Batch Update'.</li>
							</ul></li>
							<li class="customTopLi" onclick="openAnswer('que36','Que36');"><p
								class="">
								<strong style="font-size: 15px;">36. What are the useful settings that have to be done to execute the Test Cases properly?</strong><i name="Que36"
									class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<ul class="squarelist" name="que36" style="display: none;">
								<li>1.	Browser should be installed in proper folder structure. Ex. - c:/Program Files/Mozilla.</li>
								<li>2.	IE 9, 10 and 11 browser configuration : Disable multi tab functionality.</li>
							</ul></li>
							<li class="customTopLi" onclick="openAnswer('que37','Que37');"><p
								class="">
								<strong style="font-size: 15px;">37. What does 'Modify Test Suite' on OPTIK recorder do?</strong><i name="Que37"
									class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<ul class="squarelist" name="que37" style="display: none;">
								<li>Through 'Modify Test Suite', user can update previously recorded scripts.</li>
							</ul></li>
							<li class="customTopLi" onclick="openAnswer('que38','Que38');"><p
								class="">
								<strong style="font-size: 15px;">38. What is 'Failure Check' on recording screen?</strong><i name="Que38"
									class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<ul class="squarelist" name="que38" style="display: none;">
								<li>Failure check is optional for every step. During execution, if OPTIK is not able to identify the web element with its recorded properties (ID, Name and Xpath), then it will come out from execution and script will fail on the particular browser/s.</li>
							</ul></li>
							<li class="customTopLi" onclick="openAnswer('que39','Que39');"><p
								class="">
								<strong style="font-size: 15px;">39. What does 'Object Key' from input file represents for?</strong><i name="Que39"
									class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<ul class="squarelist" name="que39" style="display: none;">
								<li>Object key is specific to individual test step and it is generated automatically by OPTIK while recording. This key will be useful in 'Batch update' if user need to edit any filed value from that step in bulk across spreadsheet.</li>
							</ul></li>
							<li class="customTopLi" onclick="openAnswer('que40','Que40');"><p
								class="">
								<strong style="font-size: 15px;">40. What does 'Recording Details' tab on OPTIK recorder do?</strong><i name="Que40"
									class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<ul class="squarelist" name="que40" style="display: none;">
								<li>Once user complete with recording scenario, OPTIK provides user to edit details of scenario.</li>
							</ul></li>
							<li class="customTopLi" onclick="openAnswer('que41','Que41');"><p
								class="">
								<strong style="font-size: 15px;">41. Does User have the facility to stop the execution?</strong><i name="Que41"
									class="customArrow fa fa-chevron-down fa-2x"></i>
							</p>
							<ul class="squarelist" name="que41" style="display: none;">
								<li>Yes, OPTIK provides 'Kill' button on dashboard at Batch and target browser level. User can kill complete batch or individual browser if required.</li>
							</ul></li>
					</ul>
				</div>
			</div>
		</div>
		<div class="footer"
			style="position: relative; bottom: 0; width: 100%; height: 50px;">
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
</body>
</html>