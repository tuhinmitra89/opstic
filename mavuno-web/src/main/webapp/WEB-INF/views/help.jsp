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
<%@ page session="true" %>
<link href="resources/css/bootstrap/css/bootstrap.css" rel="stylesheet">
<link href="resources/css/style.css" rel="stylesheet" type="text/css" />
<script src="resources/js/jquery.js"></script>
<script src="resources/js/bootstrap/js/bootstrap.min.js"></script>
<link href="resources/css/bootstrap/css/bootstrap.min.css" rel="stylesheet">    
<link href="resources/css/bootstrap/css/landing-page.css" rel="stylesheet">    
<link href="resources/css/font-awesome/css/font-awesome.min.css" rel="stylesheet" type="text/css">
<link href="http://fonts.googleapis.com/css?family=Lato:300,400,700,300italic,400italic,700italic" rel="stylesheet" type="text/css">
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
					  <div class="col-md-3">						
					  </div>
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
						<li class="active"><a class="help-menu" href="#">Help</a></li>	
						<li><img src="resources/images/logo.png" ></li>
					</ul>      
					<div style="clear:both"></div>
				</div>
			</div>  			
		</div>
<div class="intro-header">
        <div class="container">
            <div class="col-xs-12 title">
                <h1><b><font style="color: #519e53;font-weight: normal;">OPTIK Help Center</font></b></h1>
                <h2><font style="color: rgb(82, 80, 80)">How can we help you today?</font></h2>
            </div>
       
                    <div style="padding-top: 25px;" class="col-xs-offset-1 col-xs-10">                    
                        <div class="col-sm-3 col-xs-10">
                            <div class="action-panel" id="panel1" onmouseover="javascript:fun(this.id);" onmouseout="javascript:fun2(this.id);">
                                <a class="help" title="Tutorials" href="tutorial">
                                    <div class="panel-body">
                                        <i class="fa fa-play-circle-o fa-5x help" ></i>
                                        <h2 class="help">Get Started</h2>
                                        <p class="help">A guide To recording and execution.</p>
                                    </div>
                                </a>
                            </div>
                        </div>
                        <div class="col-sm-3 col-xs-12">
                            <div class="action-panel" id="panel2" onmouseover="javascript:fun(this.id);" onmouseout="javascript:fun2(this.id);">
                                <a class="help" title="FAQ" href="faq">                                
                                    <div class="panel-body">
                                        <i class="fa fa-book fa-5x help"></i>
                                        <h2 class="help">FAQ</h2>
                                        <p class="help">Have queries?? Check here.</p>
                                    </div>                                    
                                </a>
                            </div>
                        </div>
                        <div class="col-sm-3 col-xs-12">
                            <div class="action-panel" id="panel3" onmouseover="javascript:fun(this.id);" onmouseout="javascript:fun2(this.id);">
                                <a class="help" href="contactus">
                                    <div class="panel-body">
                                        <i class="fa fa-comments fa-5x help"></i>
                                        <h2 class="help">Support</h2>
                                        <p class="help">We are always ready to support.</p>
                                    </div>
                                </a>
                            </div>
                        </div>
                   <div class="col-sm-3 col-xs-12">
                            <div class="action-panel" id="panel4" onmouseover="javascript:fun(this.id);" onmouseout="javascript:fun2(this.id);">
                                <a class="help" href="aboutus">
                                    <div class="panel-body">
                                        <i class="fa fa-user fa-5x help"></i>
                                        <h2 class="help">About Us</h2>
                                        <p class="help">All you need to know about OPTIK Team</p>
                                    </div>
                                </a>
                            </div>
                        </div>

                    </div>
                </div>
           </div>  

	<div class="footer" style="position : fixed;bottom : 0;width:100%;height:60px;">
	  <div class="footer-title">	   
			<p class="text-center">&copy; 2016 Capgemini Company Confidential </p>		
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
    function fun(id){
    	var prev = document.getElementById(id);    	
		prev.setAttribute("style", "background-color : #E5E5E5;");	
    }
    
    function fun2(id){    	
		var prev = document.getElementById(id);	    	
		prev.setAttribute("style", "background-color : white;");
		
    }
    </script>
</div>
</body>
</html>