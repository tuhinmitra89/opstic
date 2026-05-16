<!DOCTYPE html>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<meta name="description" content="" />
<meta name="keywords" content="Cross Browser Automation Tool" />
<link rel="shortcut icon" href="resources/images/capgemini_trademark.png">
<title>OPTIK Automation Tool</title>
<%@ page session="true" %>
<link href="resources/css/bootstrap/css/bootstrap.css" rel="stylesheet">
<link href="resources/css/style.css" rel="stylesheet" type="text/css" />
<script src="resources/js/jquery.js"></script>
<script src="resources/js/bootstrap/js/bootstrap.min.js"></script>
</head>
<body>
<div class="main-container execution-page">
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
					  <div class="col-md-3"></div>
					</div>	
				</div>
			</div> 
			<div class="sub-header-navbar">	
				<div class="container">
					<ul class="navbar-menu">
						<li><a href="home">Home</a></li>
						<li><a href="excelUtilHome">Utilities</a></li>
						<li class="active"><a href="newRecording">Recording</a></li>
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
						<li><a href="help">Help</a></li>
						<li><img src="resources/images/logo.png" ></li>
					</ul>    
					<div style="clear:both"></div>
				</div>
			</div>  			
		</div>

	<div id="middle-wrapper" class="container content">
		
		<h3>Download Recorder</h3>
		<form action="#" method="get" class="form-horizontal" id="recordingForm">
			<h5><i>For recording the test cases, please download the recorder utility from the download links. If you already have downloaded the tool, you can reuse the same.<br/><br/>You will be required to download the Recoder if there is a version upgrade.
			Latest version of the OPTIK Recorder is version 1.6.10.</i></h5>
			<div class="clearBoth"></div>
			<!-- <p class="terms">
				<input id="terms" type="checkbox" value="Yes" name="terms" checked="checked">
				I agree to
				<a href="#">these terms</a>
			</p>	 -->	
			<div class="download-button-container">
				<button id="downloadBtn" class="download windows"><span class="icon-windows"></span><a href="resources/recorderResources/OPTIKResources.zip" download="OPTIK Resources.zip">For Windows</a></button>
				<div id="download">Your download should start shortly. If it doesn't, click<a href="resources/recorderResources/OPTIKResources.zip">&nbsp;here</a>.</div>
				<!-- <button class="download mac"><span class="icon-mac"></span>For Mac OS</button>
				<button class="download linux"><span class="icon-linux"></span>For Linux</button> -->
			</div>			
		</form>

	</div>

	<div class="footer">
	  <div class="footer-title">	   
			<p class="text-center">&copy; 2016 Capgemini Company Confidential </p>		
	  </div>
	</div>		
	
    <script>
    
     $(document).ready(function(){
		  $('#download').hide(); 
		  $('#downloadBtn').click(function(){
			if(!$('#download').is(':visible')){
			$('#download').show(); 
			}else{
			$('#download').hide();
			}
		}); 
});	  
    
    
		var recording="start";
		function startRecording(){
			
			var contextPath= "<%=request.getContextPath()%>";
			
			if(recording === "start"){
				data = {'url': $("#testurl").val() , 'browser': 'IE'};
				$.post( contextPath +'/startNewRecoding', data, function( response ) {
					alert(response);
				});
				$("#recordingLink.recording-button span").replaceWith("<span>Stop Recording</span>");
				recording="stop";
			}else{
				$.post( contextPath +'/stopNewRecoding', function( response ) {
					alert(response);
				});
				$("#recordingLink.recording-button span").replaceWith("<span>Start Recording</span>");
				recording="start";
			}
			
			$("#recordingLink.recording-button").toggleClass( "recording-start", recording==="start" );
			$("#recordingLink.recording-button").toggleClass( "recording-stop", recording==="stop" );
			
 			$("#recordingForm").submit();
		}
		
		

		
		
		function checkOS(){			
			var OSName="Unknown OS";
			if (navigator.appVersion.indexOf("Win")!=-1) OSName="Windows";
			if (navigator.appVersion.indexOf("Mac")!=-1) OSName="MacOS";
			if (navigator.appVersion.indexOf("X11")!=-1) OSName="UNIX";
			if (navigator.appVersion.indexOf("Linux")!=-1) OSName="Linux";
			
			switch(OSName){
				case 'Windows':
					$(".download-button-container  button.windows").addClass("active");
				break;
				case 'MacOs':
					$(".download-button-container  button.mac").addClass("active");
				break;
				case 'Linux':
					$(".download-button-container  button.linux").addClass("active");
				break;
			
			}		
			
		}		
		
		checkOS();
		
    </script>
</div>
</body>
</html>