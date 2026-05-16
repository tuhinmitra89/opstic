<!DOCTYPE html>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html lang="en">
  <head>
    <meta charset="utf-8">
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <meta name="description" content="">
    <meta name="author" content="">
    <link rel="shortcut icon" href="resources/images/capgemini_trademark.png">
    <title>OPTIK Automation Tool</title>
    <!-- Bootstrap core CSS -->
    <link href="resources/css/bootstrap/css/bootstrap.css" rel="stylesheet">
    <!-- Custom styles for this template -->  
    <link href="resources/css/style.css" rel="stylesheet"> 	
    
    <script src="resources/js/jquery.js"></script>
    <script src="resources/js/bootstrap/js/bootstrap.min.js"></script>
	<script src="resources/js/main.js"></script>
	
	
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


<script type="text/javascript">



	function showModalForm() {
		document.getElementById("modelFormFDiv").style.display = "block";
	}

	$(document)
			.on(
					'click',
					'.close_box',
					function() {

						var modelFormDiv = document
								.getElementById("modelFormFDiv").style.display;
						var modelSuccessDiv = document
								.getElementById("modelSuccessDiv").style.display;
						if (modelFormDiv == "block") {
							document.getElementById("modelFormFDiv").style.display = "none";
						}
						if (modelSuccessDiv == "block") {
							document.getElementById("modelSuccessDiv").style.display = "none";
						}
					});

	function sendFormValue() {
		var userName = document.getElementById("userNameId").value;
		var emailId = document.getElementById("emailId").value;
		var contactId = document.getElementById("contactId").value;
		var message = document.getElementById("messageId").value;
		var parString = userName + "---" + emailId + "---" + contactId + "---"
				+ message;
		
		var ctx = "${pageContext.request.contextPath}";
		$
				.ajax({
					type : 'GET',
					url : ctx + '/getDemoRequest/hello',
					dataType : "text",
					contentType : "application/json",
					success : function(data) {
						
					},
				});
		
		document.getElementById("modelFormFDiv").style.display = "none";
		document.getElementById("modelSuccessDiv").style.display = "block";
	}
</script>
	
  </head>

 <body>   
 <div class="main-container landing-page">
	    <div class="header">			
			<div class="sub-header-top">
				<div class="container">
<!-- 					  	<button id="loginBtn" name="login">Login</button>	 -->
					   	<span class="sessionScope">Next Generation Digital Testing Solution  | Hello ${sessionScope.authenticated_user}</span> 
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
						<li  class="active"><a href="home">Home</a></li>
					 
						<c:if
							test="${sessionScope.authenticated_user_role == 'GLOBAL_ADMIN'}">
							<li><a href="listOrganizations">Organization</a></li>
							<li><a href="listSubOrganizations">Sub Organization</a></li>
							<li><a href="listContract">Contract</a></li>
							<li><a href="listUser">User</a></li>
							<li><a href="settings">Settings</a></li>
						</c:if>
						<c:if
							test="${sessionScope.authenticated_user_role == 'ADMIN'}">
							<li><a href="excelUtilHome">Utilities</a></li>
							<li><a href="listUser">User</a></li>
							<li><a href="results">Dashboard</a></li>
							<li><a href="settings">Settings</a></li>
						</c:if>
						<c:if test="${sessionScope.authenticated_user_role == 'USER' }">
						<li><a href="excelUtilHome">Utilities</a></li>
						<li><a href="newRecording">Recording</a></li>
						<li><a href="#">Execution</a>
							<ul class="navbar-submenu">
								<li><a href="execution">Functional Execution</a></li>
								<li><a href="executionUI">UI Execution</a></li>
								<li><a href="executionFunctionalUI">Functional UI Execution</a></li>
								<li><a href="benchmarkExecution">Benchmark Execution</a></li>
							</ul>						
						</li>
						<li><a href="results">Dashboard</a></li>
						<li><a href="settings">Settings</a></li>
						</c:if>
						<li><a href="help">Help</a></li>
						<%-- <c:if test="${sessionScope.authenticated_user_role == 'USER' }">
						<li><a href="myProfile"><img src="resources/images/MyAccount.png" height="25px" width="25px" alt="My Profile" name="My Profile"></a></li>
						</c:if> --%>
						<li><img src="resources/images/logo.png" ></li>
					</ul>      
					<div style="clear:both"></div>
				</div>
			</div>  			
		</div> 
 
 
	  <div id="myCarousel" class="carousel slide" data-ride="carousel">   
     
      <div class="carousel-inner">
        <div class="item active">
			<img src="resources/images/banner_image.png"   alt="First slide"> 
			<div class="container">
				<div class="carousel-title">
				  <h1>Digital Testing - Redefined</h1>
				</div>
				<div class="carousel-description">
				  <p>Is testing your websites taking too long? Are you
							struggling to provide sufficient testing coverage across large
							number of browser, platform combinations? Are you spending too
							much time on automation? Are you want to test your application on
							tablet and mobile also? Is manually user interface comparison of
							your application taking huge time? OPTIK is a powerful solution
							that enables your Engineering/QA teams resolve above mentioned
							challenges</p>
					</div>
					<div class="carousel-button-container">
						<p>
							<button onclick="requestDemo();">Request a Demo</button>
						</p>
				</div>				
         	 </div>			
        </div>
          <!-- <div class="item">
          <img src="resources/images/banner_image.png"  alt="Second slide">
          <div class="container">
				<div class="carousel-title">
				  <h1>Digital Testing - Redefined</h1>
				</div>
				<div class="carousel-description">
				  <p>Is testing your websites taking too long? Are you struggling to provide sufficient testing coverage across large number of browser, platform combinations? Are you spending too much on automation?
					OPTIK is a powerful solution that enables your Engineering/QA teams resolve above mentioned challenges</p>
				</div>
				<div class="carousel-button-container">
				  <p><button>Request a Demo</button></p>
				</div>				
         	 </div>	
        </div>
        <div class="item">
         <img src="resources/images/banner_image.png"  alt="Third slide">
          <div class="container">
				<div class="carousel-title">
				  <h1>Digital Testing - Redefined</h1>
				</div>
				<div class="carousel-description">
				  <p>Is testing your websites taking too long? Are you struggling to provide sufficient testing coverage across large number of browser, platform combinations? Are you spending too much on automation?
					OPTIK is a powerful solution that enables your Engineering/QA teams resolve above mentioned challenges</p>
				</div>
				<div class="carousel-button-container">
				  <p><button>Request a Demo</button></p>
				</div>				
         	 </div>	
          </div> -->
      </div>
     <a class="left carousel-control" href="#myCarousel" data-slide="prev"  ></a>
      <a class="right carousel-control" href="#myCarousel" data-slide="next" ></a>
    </div>
	
	
		<div class="container-fluid container-explore marketing ">
		<h1>Explore OPTIK</h1>
		<div class="container">
			<div class="row">
				<div class="col-md-1"></div>
				<div class="col-md-5">
					<ul class="v-list">
						<li>
							<div class="row">
								<div class="col-md-2">
									<img class="img-explore" src="resources/images/support.png" />
								</div>
								<div class="col-md-10">Supports major OS and browsers</div>
							</div>
						</li>
						<li>
							<div class="row">
								<div class="col-md-2">
									<img class="img-explore" src="resources/images/scriptless.png" />
								</div>
								<div class="col-md-10">Script-less record and play without
									automation or programming skills</div>
							</div>
						</li>
						<li>
							<div class="row">
								<div class="col-md-2">
									<img class="img-explore" src="resources/images/automation.png" />
								</div>
								<div class="col-md-10">Automated functional testing
									without use of licensed automation tools</div>
							</div>
						</li>
						<li>
							<div class="row">
								<div class="col-md-2">
									<img class="img-explore"
										src="resources/images/screencapture.png" />
								</div>
								<div class="col-md-10">Configurable screen capture for
									every step in the process</div>
							</div>
						</li>
					</ul>
					<!-- <video preload="none" controls
						poster="resources/images/video-dummy.jpg">
						<source src="resources/videos/OPTIK.mp4" type="video/mp4">
						<source src="resources/videos/OPTIK.ogg" type="video/ogg">
						Your browser does not support the video tag.
					</video> -->
				</div>
				<div class="col-md-5">
					<ul class="v-list">
						<li>
							<div class="row">
								<div class="col-md-2">
									<img class="img-explore"
										src="resources/images/uicomparison.png" />
								</div>
								<div class="col-md-10">User interface comparison across
									browsers</div>
							</div>
						</li>
						<li>
							<div class="row">
								<div class="col-md-2">
									<img class="img-explore" src="resources/images/multipleUi.png" />
								</div>
								<div class="col-md-10">Supports multiple devices and
									platforms</div>
							</div>
						</li>
						<li>
							<div class="row">
								<div class="col-md-2">
									<img class="img-explore"
										src="resources/images/mobileTablet.png" />
								</div>
								<div class="col-md-10">Supports Android and iOS devices
									(Mobile & Tablet)</div>
							</div>
						</li>
						<li>
							<div class="row">
								<div class="col-md-2">
									<img class="img-explore" src="resources/images/vdi.jpg" />
								</div>
								<div class="col-md-10">Virtual Desktop Infrastructure
									(VDI) compatibility</div>
							</div>
						</li>
					</ul>
				</div>
			</div>
		</div>
	</div>  

		<div class="container-fluid marketing" style="background-color:#f2f2f2">
					<h1 style="color:#519e53;">Introducing OPTIK</h1>			 
					<div class="container">
					<div class="row">
						<div class="col-lg-4">
						  <img class="img-marketing" src="resources/images/icon1.png" alt="Generic placeholder image">
						  <h2>Codeless Automation</h2>
						  <p class="marketing-description">OPTIK's unique IDE allows manual testers to generate automation test scripts without having to write any code. </br> The IDE works on any browser & OS combination of choice.</p>
						  
						</div>
						<div class="col-lg-4">
						  <img class="img-marketing" src="resources/images/icon2.png" alt="Generic placeholder image">
						  <h2>Cloud Ready</h2>
						  <p class="marketing-description">OPTIK can easily be configured to run either against an external cloud based Selenium Grid or an internal captive Grid. This provides complete flexibility to choose any underlying infrastructure.</p>
						  
						</div>
						<div class="col-lg-4">
						  <img class="img-marketing" src="resources/images/icon3.png" alt="Generic placeholder image">
						  <h2>Automate Everything</h2>
						  <p class="marketing-description">OPTIK has the capability to automate all aspects of front end testing. Through codeless automation, it enables functional as well as layout testing.Powerful algorithms enable OPTIK to automatically detach any layout issues that crop up between various browser, OS combinations
						  
						</div>
				  </div> 
				  </div>
		</div>
		<div class="container-fluid marketing">	 
				<h1>Why OPTIK?</h1>
				<div class="container">
					<div class="row">
						<div class="col-md-1"></div>
						<div class="col-md-5">
						  <p class="lead">
						  Below are some of the vexing questions in front of project teams.How do you perform rigorous front end testing across a multitude of platforms, devices and browsers with velocity that is able to keep pace with the agile delivery model? By rigorous testing, we mean functional testing as well as user interface testing.	
							
						  </p>
						</div>
						<div class="col-md-5">
						  <p class="lead">
							OPTIK can help reduce your digital testing cost by upto 40% & reduce your test case execution time up to 80%. The secret sauce powering OPTIK are our algorithms that really push the frontiers of "what can be automated".</p>
						</div>
					</div>    
				</div>
		</div>
		
		<div id="modelFormFDiv"
			style="border-radius: 25px; background: #8AC007; padding: 20px; left: 0px; bottom: 0px; width: 100%; height: 100%; padding: 5px; margin-left: 0; margin-top: 0; display: none; opacity: 5; background-color: rgba(0, 0, 0, 0.65); text-overflow: ellipsis; z-index: 1000; position: fixed; overflow: scroll;">
			<div
				style='border-radius: 25px; background: #8AC007; padding: 20px; height: 500px; width: 475px; position: relative; align: center; left: 400px; top: 220px;'>
				<div class="close_box"
						style="cursor: pointer; position: absolute; height: 25px; width: 25px; right: 9px; top:9px;margin: 0.5px;">
						<p align="center">
							<font color="white" style="font-size: 25px;">X</font>
						</p>
					</div>
				<div
					style="height: 480px; width: 465px; position: relative; top: 10px; left: 5px;">
					
					<div class="panel-body">
						<p>
							<font color="black" face="verdana" size="4px"><b>Demo
									Request Details</b></font>
						</p>
						<br>
						<table>
							<tr>
								<td>
									<div class="form-group">
										<p>
											<label style="width: 20%;"><font size="3"
												color="black">Name</font></label>:&nbsp;&nbsp;<input type="text"
												name="username" id="userNameId" placeholder="Your Name"
												maxlength="40">
										</p>
									</div>
								</td>
							</tr>
							<tr>
								<td>
									<div class="form-group">
										<p>
											<label style="width: 20%;"><font size="3"
												color="black"> Email-Id</font></label>:&nbsp;&nbsp;<input
												name="email" id="emailId" placeholder="Your Email"
												type="text" maxlength="40">
										</p>
									</div>
								</td>
							</tr>
							<tr>
								<td>
									<div class="form-group">
										<p>
											<label style="width: 20%;"><font size="3"
												color="black">Contact</font></label>:&nbsp; <input name="contact"
												id="contactId" placeholder="Contact Number" type="text"
												maxlength="40">
										</p>
									</div>
								</td>
							</tr>
							<tr>
								<td>
									<div class="form-group">
										<p>
											<label style="width: 20%;"><font size="3"
												color="black">Message</font></label>
											<textarea rows="15" cols="65" maxlength="100" name="message"
												id="messageId"
												placeholder=" Your message is to be written here. "></textarea>
										</p>
									</div>
								</td>
							</tr>
						</table>
					</div>
					<div class="carousel-button-container">
						<p align="center">
							<button style="background-color: #519e53;"
								onclick="sendFormValue()">Send Request</button>
						</p>
					</div>
				</div>
			</div>
		</div>
		<div id="modelSuccessDiv"
			style="border-radius: 25px; background: #8AC007; left: 0px; bottom: 0px; width: 100%; height: 100%; padding: 5px; margin-left: 0; margin-top: 0; display: none; opacity: 5; background-color: rgba(0, 0, 0, 0.65); text-overflow: ellipsis; z-index: 1000; position: fixed; overflow: scroll;">
			<div
				style='border-radius: 25px; background: #8AC007; height: 500px; width: 500px; position: relative; align: center; left: 400px; top: 220px;'>
				<div class="close_box"
					style="cursor: pointer; position: absolute; right: 10px; top: 5px;">
					<font color="black" size="5">X</font>
				</div>
				<div
					style="height: 430px; width: 430px; position: relative; top: 35px; left: 35px;">
					<div class="panel-body" style="top:80px;">
						<p>
							<font color="black" size="6">Your request
								was successfully sent!<br><br></font></p>
								<p><font color="black" size="6"> We will get back to you as soon as possible! </font>
						</p>
						<!-- <img src="resources/images/Tick.jpg" hspace="0px" width="450px" height="400px"> -->
					</div>
				</div>
			</div>
		</div>
		<div class="footer">
		  <div class="footer-title">	   
				<p class="text-center">&copy; 2016 Capgemini Company Confidential </p>		
		  </div>
		</div>		
	</div>

	<script>
		$(document).ready(function(){
			  $('#loginForm').hide(); 
			  $('#loginBtn').click(function(){
				if(!$('#loginForm').is(':visible')){
				$('#loginForm').show(); 
				}else{
				$('#loginForm').hide();
				}
			}); 
	});	 
		function requestDemo() {
			var email = "testingtcoe_usabilitytesting_cbt.fssbu@capgemini.com";
			var cc = "vinil.peter@capgemini.com";
			var emailId = document.getElementById("emailId").value;
			var subject = "Request for demo";
			var body = "I am very much interested in this application. So, please provide me a demo of the application.";
			var disclaimer = "* This message is intended only for OPTIK Team. If you are not the intended recipient you are notified that disclosing, copying, distributing or taking any action in reliance on the contents of this information is strictly prohibited.";
			var emailBody = escape("Hello OPTIK Team,"
					+ String.fromCharCode(13) + String.fromCharCode(13) + body
					+ String.fromCharCode(13) + String.fromCharCode(13)
					+ "Thanks," + String.fromCharCode(13) + "Name : "
					+ String.fromCharCode(13) + "Email Id : "
					+ String.fromCharCode(13) + String.fromCharCode(13)
					+ disclaimer);
			window.location = 'mailto:' + email + '&cc=' + cc + '?subject='
					+ subject + '&body=' + emailBody;
		}
	</script>	
	
</body>
</html>