var selTestUrlsValues = [];
var selTestUrlsKeys = [];
var browserMatrixData;

function selectTestURL(key, selectedUrl) {
		
		var testCases=document.getElementsByName("mavuno_urlname");
		var allChecked = true;
		for(var i=0; i < testCases.length; i++){
			if(!testCases[i].checked) {
				allChecked = false;
		}
	}
		
		var selectAllElement=document.getElementById("selectAllurl");
		if(!allChecked) {
			selectAllElement.checked = false;
		} else {
			selectAllElement.checked = true;
		}
		
		if (document.getElementById(key).checked) {
			selTestUrlsValues.push(selectedUrl);
			selTestUrlsKeys.push(key);
			
		} else if (!document.getElementById(key).checked) {
			selTestUrlsValues.splice(selTestUrlsValues.indexOf(selectedUrl), 1);
			selTestUrlsKeys.splice(selTestUrlsKeys.indexOf(key), 1);
		}
		
		$("#selectedTestUrlsMapValues").val(selTestUrlsValues);
		$("#selectedTestUrlsMapKeys").val(selTestUrlsKeys);
		document.getElementById("testNumbers").innerHTML="Number of selected test cases are:" + selTestUrlsKeys.length;
		startExecutionButtonVisibility2();
}	
	
function addingOption() {

		var selectedOS = document.getElementsByClassName("activeOSDiv")[0];
		var selectedOSName = selectedOS.getAttribute("name");

		var selectedBrowser = document
				.getElementsByClassName("activeBrowserDiv")[0];
		var selectedBrowserName = selectedBrowser.getAttribute("name");

		var selectedBrowserVersion = document
				.getElementsByClassName("activeBrowVersionDiv")[0];
		var selectedBrowserVersionName = selectedBrowserVersion
				.getAttribute("name");

		var resultShowDiv = document.getElementById("displayDiv");
		var divCount = resultShowDiv
				.getElementsByClassName("showresult-innerdiv");

		var newDiv = document.createElement("div");
		var resultDivClass = document.createAttribute("class");
		resultDivClass.value = "showresult-outerdiv";
		newDiv.setAttributeNode(resultDivClass);

		var resultDivOuterId = document.createAttribute("id");
		resultDivOuterId.value = "resultOuterDivId-" + divCount.length;
		newDiv.setAttributeNode(resultDivOuterId);

		var newInnerDiv = document.createElement("div");
		var resultDivInnerClass = document.createAttribute("class");
		resultDivInnerClass.value = "showresult-innerdiv";
		newInnerDiv.setAttributeNode(resultDivInnerClass);

		var resultDivInnerId = document.createAttribute("id");
		resultDivInnerId.value = "resultInnerDivId-" + divCount.length;
		newInnerDiv.setAttributeNode(resultDivInnerId);

		var osName = document.createAttribute("data-osName");
		osName.value = selectedOSName;
		newInnerDiv.setAttributeNode(osName);

		var brName = document.createAttribute("data-brName");
		brName.value = selectedBrowserName;
		newInnerDiv.setAttributeNode(brName);

		var brVrName = document.createAttribute("data-brVrName");
		brVrName.value = selectedBrowserVersionName;
		newInnerDiv.setAttributeNode(brVrName);

		var thumbnail = document.createElement("div");
		var thumbnailDivClass = document.createAttribute("class");
		thumbnailDivClass.value = "thumbnail-footer";
		thumbnail.setAttributeNode(thumbnailDivClass);

		var thumbText = "  "
				+ selectedBrowserName
				+ " "
				+ selectedBrowserVersionName
				+ " on "
				+ selectedOSName
				+ "&nbsp;&nbsp;<img src='resources/images/deleteResult.png' width='20px' height='20px' alt='Delet' id='resultInnerDivId-"
				+ divCount.length
				+ "'onclick='javascript:deleteIcon(this.id);'/>";
		thumbnail.innerHTML = thumbText;

		newInnerDiv.innerHTML = "<img src='resources/images/"+selectedBrowserName+".png' width='160px' height='160px' alt='"+selectedBrowserName+"'/>";
		newInnerDiv.appendChild(thumbnail);

		newDiv.appendChild(newInnerDiv);
		document.getElementById("selectedBrowserLabelId").style.display = "";
		document.getElementById("deleteOptionDivId").style.display = "";
		resultShowDiv.appendChild(newDiv);

		startExecutionButtonVisibility2();

}

function startExecutionButtonVisibility2(){
		 var selectedUrl = document.getElementById("selectedTestUrlsMapKeys").value;
		 var selectedTestCasesList = getSelectedTestCases();
		
		if(!selectedUrl == "" && selectedTestCasesList > 0){
			document.getElementById('startExecution2').style.display='block';
		} else {
			document.getElementById('startExecution2').style.display='none';
		} 	
}

function getSelectedTestCases(){
	 var selTestDivs = document.getElementById("displayDiv");
	 var divLength = selTestDivs.getElementsByClassName("showresult-outerdiv");
	 return divLength.length;
}
	
function selectAllURLs(){
		var testCases=document.getElementsByName("mavuno_urlname");
		var selectAllElement=document.getElementById("selectAllurl");
		selTestUrlsKeys = [];
		selTestUrlsValues = [];
		if(selectAllElement.checked){
			for(var i=0; i < testCases.length; i++){
				testCases[i].checked = true;
				selTestUrlsKeys.push(testCases[i].id);
				selTestUrlsValues.push(testCases[i].value);
			}
		}else{
			for(var i=0; i < testCases.length; i++){
				testCases[i].checked = false;
		}
	}
		$("#selectedTestUrlsMapValues").val(selTestUrlsValues);
		$("#selectedTestUrlsMapKeys").val(selTestUrlsKeys);
		document.getElementById("testNumbers").innerHTML="Number of selected test cases : " + selTestUrlsKeys.length;
		startExecutionButtonVisibility2();
}
	
function startUIExecution(){
		$.extend($, {
			Ping: function Ping(url, timeout) {
				timeout = timeout || 1500;
				var timer = null;		 
				return $.Deferred(function deferred(defer) {		 
					var img = new Image();
					img.onload = function () { success("onload"); };
					img.onerror = function () { success("onerror"); };		 
					var start = new Date();
					img.src = url += ("?cache=" + +start);
					timer = window.setTimeout(function timer() { fail(); }, timeout);		 
					function cleanup() {
						window.clearTimeout(timer);
						timer = img = null;
					}		 
					function success(on) {
						cleanup();
						defer.resolve(true, url, new Date() - start, on);
					}		 
					function fail() {
						cleanup();
						defer.reject(false, url, new Date() - start, "timeout");
					}		 
				}).promise();
			}
		});	
		var hub = document.getElementById("sauceLabUrl").value;
		var hubIp = hub.split("/wd/hub")[0];
		$.Ping(hubIp).done(function (success, url, time, on) {
			var objectString = "";		
			var displayDiv = document.getElementById("displayDiv");
			var resultDivs = displayDiv
					.getElementsByClassName("showresult-innerdiv");
			for ( var count = 0; count < resultDivs.length; count++) {
				var osName = resultDivs[count].getAttribute("data-osName");
				var browserName = resultDivs[count].getAttribute("data-brName");
				var browserVerName = resultDivs[count]
						.getAttribute("data-brVrName");
				var tempStr = osName + "," + browserName + "," + browserVerName
						+ ":";
				objectString = objectString + tempStr;
			}
			
			if(checkUiTestCaseVal()){
			$('#selectedBrowsers2').val(objectString);		
			$('#startUIFormId').submit();
			}else{
				alert("Test Case Validation Fails!");
			}
		}).fail(function (failure, url, time, on) {
			document.getElementById("sauceLabUrlError").innerHTML = "Hub Url is not reachable. Please provide a running Hub Url.";
		});			
}		

function checkUiTestCaseVal(){
	for(var counter1 = 0;counter1< selTestUrlsKeys.length;counter1++){
		var compTestCaseStr = selTestUrlsKeys[counter1];
		var compTestCaseStrArr =compTestCaseStr.split("---ENS---");
		var compTestCaseName = compTestCaseStrArr[1];
		
		for(var counter2 = 0;counter2< selTestUrlsKeys.length;counter2++){
			if(counter2!=counter1){
			var tempTestCaseStr =  selTestUrlsKeys[counter2];
			var tempTestCaseStrArr =tempTestCaseStr.split("---ENS---");
			var tempTestCaseName = tempTestCaseStrArr[1];
			if(compTestCaseName==tempTestCaseName){
				return false;
			}
			}
		}
	}
	return true;
}
		
function pouplateBrowsers(){
		var selectedVal = $("#referenceOS").val();
		var value;
		var items= [];
		$.each(browserMatrixData, function(key, val){
			if(key == selectedVal){
				value = val;
				return false;
			}
		});
		if(value.length > 0){
			 items.push( "<option>" + "Please Select" + "</option>" );
			for(var i = 0; i< value.length; i++){
				 items.push( "<option>" + value[i] + "</option>" );
			}
			$("#referenceBrowser").html(items.toString());					
		}
}		
	
function on_load(){
		document.getElementById('startExecution2').style.display='none';		
}
	
	