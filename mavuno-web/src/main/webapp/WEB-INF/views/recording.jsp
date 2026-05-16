<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Welcome To Cross Browser Automation Tool</title>
<meta name="description" content="" />
<meta name="keywords" content="Cross Browser Automation Tool" />
<link href="css/style.css" rel="stylesheet" type="text/css" />
<link href="css/multiple-select.css" rel="stylesheet"/>
<script src="js/jquery.min.js"></script>
<script src="js/html5shiv.js"></script>


</head>
<body>
<div id="wrapper">
	 <header>
		<div id="headerWrapper">
			<div id="logo">
				<a href="home.html"><img src="images/logo.png" alt="Capgemini" title="Capgemini" /></a>
			</div>
			<h3>Cross Browser Automation Tool</h3>
		</div>
		<div class="clearBoth"></div>
		<div id="navigation">
		<nav>
			<img src="images/nav-topcurve.png" alt="Top Curve" title="Top Curve" class="topcurve"/>
			<ul class="nav-list">
				<li><a href="home.html">Home</a></li>
				<li><a href="recording.html" class="active">Recording</a></li>
				<li><a href="execution.html">Execution</a></li>
				<li><a href="#">Results</a></li>
				<li class="last"><a href="#">Object Spy</a></li>
			</ul>
		</nav>
		</div>
	</header>
	<div class="clearBoth"></div>
	<div id="middle-wrapper">
		<form action="#" method="get" class="form-horizontal">
		<div class="control-group">
		<label class="control-label" for="testurl">Enter Test URL</label>
		<div class="controls">
		<input type="text" id="testurl" placeholder="Enter Test URL">
		</div>
		</div>
		<div class="control-group">
		<label class="control-label" for="testcase">Test Case Name</label>
		<div class="controls">
		<input type="text" id="testcase" placeholder="Test Case Name">
		</div>
		</div>
		<div class="control-group control-group-textarea">
		<label class="control-label" for="testcaseDescr">Test Case Description</label>
		<div class="controls">
		<textarea rows="3" id="testcaseDescr" placeholder="Enter Test Case Description"></textarea>
		</div>
		</div>
		<div class="control-group">
		<label class="control-label" for="browser">Browser</label>
		<div class="controls" id="browser">
		<select id="ie-browser">
			<option value="6">6</option>
			<option value="7">7</option>
			<option value="8">8</option>
			<option value="9">9</option>
		</select>
		<select id="moz-browser">
			<option value="6">6</option>
			<option value="7">7</option>
			<option value="8">8</option>
			<option value="9">9</option>
		</select>
		<select id="chrome-browser">
			
			<option value="6">6</option>
			<option value="7">7</option>
			<option value="8">8</option>
			<option value="9">9</option>
		</select>
		<select id="opera-browser">
			
			<option value="6">6</option>
			<option value="7">7</option>
			<option value="8">8</option>
			<option value="9">9</option>
		</select>
		</div>
		</div>
		<div class="control-group">
		<label class="control-label">&nbsp;</label>
		<div class="controls">
		<a href="#" class="recording-button recording-disable"><span>Start Recording</span></a>
		</div>
		</div>
		<div class="control-group">
		<label class="control-label">&nbsp;</label>
		<div class="controls">
			<div class="timer">
				<div class="timerInner">00:00:00</div>
			</div>
		</div>
		</div>
		<div class="clearBoth"></div>
		</form>
		<div class="clearBoth"></div>
	</div>
	<div class="clearBoth"></div>
	<footer>
		<div class="footerInner">
			<div class="footerLinks">
				<ul>
					<li><a href="#">Help</a></li>
					<li><a href="#">Support</a></li>
				</ul>
			</div>
			<div class="copyright-text">&copy; Capgemini India Pvt Ltd</div>
		</div>
	</footer>
	<script type='text/javascript' src='js/jquery.js'></script>
	<script src="js/jquery.multiple.select.js"></script>
	
    
</div>
</body>
</html>