var selTestCases = [];
var browserMatrixData;

function selectTestURL(ele) {

	var tableId = ele.getAttribute("data-tableId");
	var testCaseName = ele.getAttribute("id");

	var testCases = document.getElementsByName("mavuno_testcasename");

	var allChecked = true;

	for (var i = 0; i < testCases.length; i++) {
		if (testCases[i].getAttribute("data-tableId") == tableId) {
			if (!testCases[i].checked) {
				allChecked = false;
			}
		}
	}

	var selectAllElements = document.getElementsByClassName("css-checkbox");
	for (var counter = 0; counter < selectAllElements.length; counter++) {
		if (selectAllElements[counter].getAttribute("id") == "selectAll"
				&& selectAllElements[counter].getAttribute("data-tableId") == tableId) {
			if (!allChecked) {
				selectAllElements[counter].checked = false;
			} else {
				selectAllElements[counter].checked = true;
			}
		}
	}

	var batchName = document.getElementById("hiddenBatchName").value;
	
	
	
	if (ele.checked) {
		selTestCases.push(testCaseName);
	} else if (!document.getElementById(testCaseName).checked) {
		selTestCases.splice(selTestCases.indexOf(testCaseName), 1);
	}

	$("#selectedTestCases").val(selTestCases);
	document.getElementById("testNumbers").innerHTML = "Number of selected test cases : "
			+ selTestCases.length;
	startExecutionButtonVisibility();
}

function addingOption() {

	var selectedOS = document.getElementsByClassName("activeOSDiv")[0];
	var selectedOSName = selectedOS.getAttribute("name");

	var selectedBrowser = document.getElementsByClassName("activeBrowserDiv")[0];
	var selectedBrowserName = selectedBrowser.getAttribute("name");

	var selectedBrowserVersion = document
			.getElementsByClassName("activeBrowVersionDiv")[0];
	var selectedBrowserVersionName = selectedBrowserVersion
			.getAttribute("name");

	var resultShowDiv = document.getElementById("displayDiv");
	var divCount = resultShowDiv.getElementsByClassName("showresult-innerdiv");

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
			+ divCount.length + "'onclick='javascript:deleteIcon(this.id);'/>";
	thumbnail.innerHTML = thumbText;

	newInnerDiv.innerHTML = "<img src='resources/images/" + selectedBrowserName
			+ ".png' width='160px' height='160px' alt='" + selectedBrowserName
			+ "'/>";
	newInnerDiv.appendChild(thumbnail);

	newDiv.appendChild(newInnerDiv);
	/*	document.getElementById("selectedBrowserLabelId").style.display = "";*/
	document.getElementById("deleteOptionDivId").style.display = "";
	resultShowDiv.appendChild(newDiv);

	startExecutionButtonVisibility();

}

function addingMobile() {
	var selectedMobileDrop = document.getElementById("mobileDropdown");
	var selectedMobile = selectedMobileDrop.options[selectedMobileDrop.selectedIndex].value;

	var selectedMobileBrowserDrop = document
			.getElementById("mobileBrowserDropdown");
	var selectedMobileBrowser = selectedMobileBrowserDrop.options[selectedMobileBrowserDrop.selectedIndex].value;

	var selectedMobileOSDrop = document.getElementById("mobileOSDropdown");
	var selectedMobileOS = selectedMobileOSDrop.options[selectedMobileOSDrop.selectedIndex].value;

	var resultShowDiv = document.getElementById("displayDiv");
	var divCount = resultShowDiv.getElementsByClassName("showresult-innerdiv");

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
	osName.value = selectedMobileOS + "-MOBILEDEVICE-" + selectedMobile;
	newInnerDiv.setAttributeNode(osName);

	var brName = document.createAttribute("data-brName");
	brName.value = selectedMobileBrowser;
	newInnerDiv.setAttributeNode(brName);

	var brVrName = document.createAttribute("data-brVrName");
	brVrName.value = "0";
	newInnerDiv.setAttributeNode(brVrName);

	var thumbnail = document.createElement("div");
	var thumbnailDivClass = document.createAttribute("class");
	thumbnailDivClass.value = "thumbnail-footer";
	thumbnail.setAttributeNode(thumbnailDivClass);

	var thumbText = "  "
			+ selectedMobileBrowser
			+ " on "
			+ selectedMobile
			+ " using "
			+ selectedMobileOS
			+ "&nbsp;&nbsp;<img src='resources/images/deleteResult.png' width='20px' height='20px' alt='Delet' id='resultInnerDivId-"
			+ divCount.length + "'onclick='javascript:deleteIcon(this.id);'/>";
	thumbnail.innerHTML = thumbText;

	newInnerDiv.innerHTML = "<img src='resources/images/mobileDevice.png' width='160px' height='160px' alt='"
			+ selectedMobileBrowser + "'/>";
	newInnerDiv.appendChild(thumbnail);
	newDiv.appendChild(newInnerDiv);
	resultShowDiv.appendChild(newDiv);
	document.getElementById("deleteOptionDivId").style.display = "";
	startExecutionButtonVisibility();
}

function addingPerfectoMobile() {

	var noOfTargets = document.getElementsByClassName("showresult-outerdiv");
	//if(noOfTargets==0){

	var selectedPerfectoMobileBrowser = "Chrome";
	var selectedPerfectoMobileBrowserVersion = "0";

	var selectedPefectoMobileDrop = document
			.getElementById("perfectoMobileDropdown");
	var perfectoMobileUdidDrop = document
			.getElementById("perfectoMobileUdidDropdown");

	var selectedPefectoMobileDropValue = selectedPefectoMobileDrop.options[selectedPefectoMobileDrop.selectedIndex].value;

	var selectedPerfectoMobileOS = selectedPefectoMobileDropValue.split(":")[0];
	var selectedPerfectoMobileUDID = perfectoMobileUdidDrop.options[perfectoMobileUdidDrop.selectedIndex].text;
	var selectedPerfcetoMobileGridType = perfectoMobileUdidDrop.options[perfectoMobileUdidDrop.selectedIndex].value;
	var selectedPerfectoMobile = selectedPefectoMobileDropValue.split(":")[1];
	
	if(selectedPerfectoMobile.startsWith("i")){
		selectedPerfectoMobileBrowser = "Safari";
	}else{
		selectedPerfectoMobileBrowser = "Chrome";
	}

	var resultShowDiv = document.getElementById("displayDiv");
	var divCount = resultShowDiv.getElementsByClassName("showresult-innerdiv");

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
	osName.value = selectedPerfectoMobileOS + "-MOBILEDEVICE-"
			+ selectedPerfectoMobile;
	newInnerDiv.setAttributeNode(osName);

	var brName = document.createAttribute("data-brName");
	brName.value = selectedPerfectoMobileBrowser;
	newInnerDiv.setAttributeNode(brName);

	var brVrName = document.createAttribute("data-brVrName");
	brVrName.value = "0";
	newInnerDiv.setAttributeNode(brVrName);

	var udidValue = document.createAttribute("data-udid");
	udidValue.value = selectedPerfectoMobileUDID;
	newInnerDiv.setAttributeNode(udidValue);

	var thumbnail = document.createElement("div");
	var thumbnailDivClass = document.createAttribute("class");
	thumbnailDivClass.value = "thumbnail-footer";
	thumbnail.setAttributeNode(thumbnailDivClass);

	/*var thumbText = "  "
			+ selectedPerfectoMobileBrowser
			+ " on "
			+ selectedPerfectoMobile
			+ " with UDID "
			+ selectedPerfectoMobileUDID
			+ " using "
			+ selectedPerfectoMobileOS
			+ "&nbsp;&nbsp;<img src='resources/images/deleteResult.png' width='10px' height='10px' alt='Delet' id='resultInnerDivId-"
			+ divCount.length + "'onclick='javascript:deleteIcon(this.id);'/>";*/
	var thumbText = "  "
		+ selectedPerfectoMobileBrowser
		+ " on "
		+ selectedPerfectoMobile
		+ " using "
		+ selectedPerfectoMobileOS
		+ "&nbsp;&nbsp;<img src='resources/images/deleteResult.png' width='10px' height='10px' alt='Delet' id='resultInnerDivId-"
		+ divCount.length + "'onclick='javascript:deleteIcon(this.id);'/>";
	thumbnail.innerHTML = thumbText;

	newInnerDiv.innerHTML = "<img src='resources/images/mobileDevice.png' width='160px' height='160px' alt='"
			+ selectedPerfectoMobileBrowser + "'/>";
	newInnerDiv.appendChild(thumbnail);
	newDiv.appendChild(newInnerDiv);
	resultShowDiv.appendChild(newDiv);
	document.getElementById("deleteOptionDivId").style.display = "";
	startExecutionButtonVisibility();
	/*}else{
		alert("Sorry you can run single device at a time!");
	}*/
}

function addingTablet() {

	var selectedTabletDrop = document.getElementById("tabletDropdown");
	var selectedTablet = selectedTabletDrop.options[selectedTabletDrop.selectedIndex].value;

	var selectedTabletBrowserDrop = document
			.getElementById("tabletBrowserDropdown");
	var selectedTabletBrowser = selectedTabletBrowserDrop.options[selectedTabletBrowserDrop.selectedIndex].value;

	var selectedTabletOSDrop = document.getElementById("tabletOSDropdown");
	var selectedTabletOS = selectedTabletOSDrop.options[selectedTabletOSDrop.selectedIndex].value;

	var resultShowDiv = document.getElementById("displayDiv");
	var divCount = resultShowDiv.getElementsByClassName("showresult-innerdiv");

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
	osName.value = selectedTabletOS + "-MOBILEDEVICE-" + selectedTablet;
	newInnerDiv.setAttributeNode(osName);

	var brName = document.createAttribute("data-brName");
	brName.value = selectedTabletBrowser;
	newInnerDiv.setAttributeNode(brName);

	var brVrName = document.createAttribute("data-brVrName");
	brVrName.value = "0";
	newInnerDiv.setAttributeNode(brVrName);

	var thumbnail = document.createElement("div");
	var thumbnailDivClass = document.createAttribute("class");
	thumbnailDivClass.value = "thumbnail-footer";
	thumbnail.setAttributeNode(thumbnailDivClass);

	var thumbText = "  "
			+ selectedTabletBrowser
			+ " on "
			+ selectedTablet
			+ " using "
			+ selectedTabletOS
			+ "&nbsp;&nbsp;<img src='resources/images/deleteResult.png' width='20px' height='20px' alt='Delet' id='resultInnerDivId-"
			+ divCount.length + "'onclick='javascript:deleteIcon(this.id);'/>";
	thumbnail.innerHTML = thumbText;

	newInnerDiv.innerHTML = "<img src='resources/images/mobileDevice.png' width='160px' height='160px' alt='"
			+ selectedTabletBrowser + "'/>";
	newInnerDiv.appendChild(thumbnail);
	newDiv.appendChild(newInnerDiv);
	resultShowDiv.appendChild(newDiv);
	startExecutionButtonVisibility();
}

function on_load() {
	document.getElementById('startExecution').style.visibility = 'hidden';
}

function startExecutionButtonVisibility() {
	var selectedTestCasesList = getSelectedTestCases();
	var selectedTestCases = document.getElementById("selectedTestCases").value;
	if (selectedTestCasesList > 0 && !selectedTestCases == "") {
		document.getElementById('startExecution').style.visibility = 'visible';
	} else {
		document.getElementById('startExecution').style.visibility = 'hidden';
	}
}

function getSelectedTestCases() {
	var selTestDivs = document.getElementById("displayDiv");
	var divLength = selTestDivs.getElementsByClassName("showresult-outerdiv");
	return divLength.length;
}
function selectAllCases() {
	var testCases = document.getElementsByName("mavuno_testcasename");
	var selectAllElement = document.getElementById("selectAll");
	selTestCases = [];
	if (selectAllElement.checked) {
		for (var i = 0; i < testCases.length; i++) {
			testCases[i].checked = true;
			selTestCases.push(testCases[i].id);
		}
	} else {
		for (var i = 0; i < testCases.length; i++) {
			testCases[i].checked = false;
		}
	}
	$("#selectedTestCases").val(selTestCases);
	document.getElementById("testNumbers").innerHTML = "Number of selected test cases are : "
			+ selTestCases.length;
	startExecutionButtonVisibility();
}

function selectAllCases(ele) {
	var tableIdOfThisSelect = ele.getAttribute("data-tableId");

	var testCases = document.getElementsByName("mavuno_testcasename");

	if (ele.checked) {
		selTestCases = [];
		for (var i = 0; i < testCases.length; i++) {
			if (testCases[i].getAttribute("data-tableId") == tableIdOfThisSelect) {
				testCases[i].checked = true;
			}
		}

		for (var i = 0; i < testCases.length; i++) {
			if (testCases[i].checked) {
				selTestCases.push(testCases[i].id);
			}
		}

		var existingSelectedTestCaseValue = "";

		for (var counter = 0; counter < selTestCases.length; counter++) {
			if (existingSelectedTestCaseValue.length > 0) {
				existingSelectedTestCaseValue = existingSelectedTestCaseValue
						+ "," + selTestCases[counter];
			} else {
				existingSelectedTestCaseValue = selTestCases[counter];
			}
		}

		$("#selectedTestCases").val(existingSelectedTestCaseValue);
		document.getElementById("testNumbers").innerHTML = "Number of selected test cases : "
				+ selTestCases.length;
		startExecutionButtonVisibility();

	} else {
		selTestCases = [];
		for (var i = 0; i < testCases.length; i++) {
			if (testCases[i].getAttribute("data-tableId") == tableIdOfThisSelect) {
				testCases[i].checked = false;
			}
		}

		for (var i = 0; i < testCases.length; i++) {
			if (testCases[i].checked) {
				selTestCases.push(testCases[i].id);
			}
		}

		var newTestSelectedString = "";

		for (var counter = 0; counter < selTestCases.length; counter++) {
			if (newTestSelectedString.length > 0) {
				newTestSelectedString = newTestSelectedString + ","
						+ selTestCases[counter];
			} else {
				newTestSelectedString = selTestCases[counter];
			}
		}

		$("#selectedTestCases").val(newTestSelectedString);
		document.getElementById("testNumbers").innerHTML = "Number of selected test cases : "
				+ selTestCases.length;
		startExecutionButtonVisibility();
	}

}

function submitForm() {
	$.extend($, {
		Ping : function Ping(url, timeout) {
			timeout = timeout || 1500;
			var timer = null;
			return $.Deferred(function deferred(defer) {
				var img = new Image();
				img.onload = function() {
					success("onload");
				};
				img.onerror = function() {
					success("onerror");
				};
				var start = new Date();
				img.src = url += ("?cache=" + +start);
				timer = window.setTimeout(function timer() {
					fail();
				}, timeout);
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

	$
			.Ping(hubIp)
			.done(
					function(success, url, time, on) {
						//checkUdidValues();
						var objectString = "";
						var displayDiv = document.getElementById("displayDiv");
						var resultDivs = displayDiv
								.getElementsByClassName("showresult-innerdiv");
						for (var count = 0; count < resultDivs.length; count++) {
							var osName = resultDivs[count]
									.getAttribute("data-osName");
							var browserName = resultDivs[count]
									.getAttribute("data-brName");
							var browserVerName = resultDivs[count]
									.getAttribute("data-brVrName");
							var udid = resultDivs[count]
									.getAttribute("data-udid");
							var tempStr = osName + "," + browserName + ","
									+ browserVerName + "," + udid + ":";
							objectString = objectString + tempStr;
						}
						if (checkUniqueTestCase()) {
							$('#selectedBrowsers').val(objectString);
							if (checkVersionOfReference()) {
								buildTestCaseOrder();
								$('#tableForm').submit();
							} else {
								alert("Select reference browser version(s) for selected test case(s)!");
							}
						} else {
							alert("Select distinct test cases from same or different excels to proceed!");
						}
						//checkAlmIntegration();
					})
			.fail(
					function(failure, url, time, on) {
						var objectString = "";
						var displayDiv = document.getElementById("displayDiv");
						var resultDivs = displayDiv
								.getElementsByClassName("showresult-innerdiv");
						for (var count = 0; count < resultDivs.length; count++) {
							var osName = resultDivs[count]
									.getAttribute("data-osName");
							var browserName = resultDivs[count]
									.getAttribute("data-brName");
							var browserVerName = resultDivs[count]
									.getAttribute("data-brVrName");
							var udid = resultDivs[count]
									.getAttribute("data-udid");
							var tempStr = osName + "," + browserName + ","
									+ browserVerName + "," + udid + ":";
							objectString = objectString + tempStr;
						}
						if (checkUniqueTestCase()) {
							$('#selectedBrowsers').val(objectString);
							if (checkVersionOfReference()) {
								if(checkAlmDetails()){
								buildTestCaseOrder();
								$('#tableForm').submit();
								}else{
									alert("Enter proper alm field values!");
								}
							} else {
								alert("Select reference browser version(s) for selected test case(s)!");
							}
						} else {
							alert("Select distinct test cases from same or different excels to proceed!");
						}
					});
}

function checkAlmDetails(){
	var checkBoxEle = document.getElementById("isAlmSyncdid");
	if(checkBoxEle!=null){
if(document.getElementById("isAlmSyncdid").checked){
	if(document.getElementById("almTestSetIdId").value.length>0 && document.getElementById("testCaseFolderNameId").value.length>0){
		return true;
	}else{
		return false;
	}
}
return true;
	}else{
		return true;
	}
}

function checkVersionOfReference() {

	var isReferenceRequiredCheckBoxFlag = true;
	var isReferenceRequiredCheckBox = document
			.getElementById("referenceExeRequired");
	if (isReferenceRequiredCheckBox != null) {
		isReferenceRequiredCheckBoxFlag = isReferenceRequiredCheckBox.checked;
	}

	if (isReferenceRequiredCheckBoxFlag) {

		var overallReferenceBrowser = document
				.getElementById("masterReferenceBrowserVersionCombo");
		if (overallReferenceBrowser.selectedIndex > 0) {
			return true;
		} else {
			var checkBoxes = document.getElementsByClassName("css-checkbox");

			var isSelectAllSelected = document.getElementById("selectAll");

			if (isSelectAllSelected.checked) {
				for (var checkBoxCounter = 0; checkBoxCounter < checkBoxes.length; checkBoxCounter++) {
					var thisCheckboxId = checkBoxes[checkBoxCounter].id;
					if (thisCheckboxId != "selectAll") {
						var thisDropDownId = "RBVC_" + thisCheckboxId;
						var thisDropDown = document
								.getElementById(thisDropDownId);
						if (thisDropDown.value == "Select") {
							return false;
						}
					}
				}
			} else {
				for (var checkBoxCounter = 0; checkBoxCounter < checkBoxes.length; checkBoxCounter++) {
					if (checkBoxes[checkBoxCounter].checked) {
						var thisCheckboxId = checkBoxes[checkBoxCounter].id;
						if (thisCheckboxId != "selectAll") {
							var thisDropDownId = "RBVC_" + thisCheckboxId;
							var thisDropDown = document
									.getElementById(thisDropDownId);
							if (thisDropDown.value == "Select") {
								return false;
							}
						}
					}
				}
			}
		}
	}
	return true;
}

function checkUniqueTestCase() {
	for (var counter = 0; counter < selTestCases.length; counter++) {
		var compExcelAndTestCaseStr = selTestCases[counter];

		var compExcelAndTestCaseArr = compExcelAndTestCaseStr
				.split("---ENS---");
		var excelSheet = compExcelAndTestCaseArr[0];
		var testCaseName = compExcelAndTestCaseArr[1];

		for (var counter2 = 0; counter2 < selTestCases.length; counter2++) {
			if (counter2 != counter) {
				var tempSelTestCases = selTestCases[counter2];
				var tempSelTestCasesArr = tempSelTestCases.split("---ENS---");

				var tempTestCaseName = tempSelTestCasesArr[1];
				if (tempTestCaseName == testCaseName) {
					return false;
				}
			}
		}
	}
	return true;
}

function buildTestCaseOrder() {
	var criticalTestCases = [];
	var highTestCases = [];
	var normalTestCases = [];
	var selectedTestCases = "";
	var selectedRefBrowVerCombo = "";
	var selectedRefBrowVerComboList = [];
	var priorityDropDowns = document.getElementsByName("priorityDropdown");
	for (var dropDownCount = 0; dropDownCount < priorityDropDowns.length; dropDownCount++) {
		var dropDownValue = priorityDropDowns[dropDownCount].value;
		var testCaseName = priorityDropDowns[dropDownCount].getAttribute("id");
		var testCaseNameArrayId = testCaseName
				.substring(5, testCaseName.length);
		if (document.getElementById(testCaseNameArrayId).checked) {
			if (dropDownValue == "Critical") {
				criticalTestCases.push(testCaseNameArrayId);
			}
			if (dropDownValue == "High") {
				highTestCases.push(testCaseNameArrayId);
			}
			if (dropDownValue == "Normal") {
				normalTestCases.push(testCaseNameArrayId);
			}
			var eleSelect = document.getElementById("RBVC_"
					+ testCaseNameArrayId);
			if (eleSelect[eleSelect.selectedIndex] !== undefined) {
				selectedRefBrowVerComboList.push(testCaseNameArrayId
						.split("---ENS---")[1]
						+ "---RBVC---"
						+ eleSelect[eleSelect.selectedIndex].value);
			} else {
				selectedRefBrowVerComboList.push(testCaseNameArrayId
						.split("---ENS---")[1]
						+ "---RBVC---Firefox_37");
			}
		}
	}
	for (var criticalCount = 0; criticalCount < criticalTestCases.length; criticalCount++) {
		selectedTestCases = selectedTestCases
				+ criticalTestCases[criticalCount] + ",";
	}
	for (var highTestCasesCount = 0; highTestCasesCount < highTestCases.length; highTestCasesCount++) {
		selectedTestCases = selectedTestCases
				+ highTestCases[highTestCasesCount] + ",";
	}
	for (var normalTestCasesCount = 0; normalTestCasesCount < normalTestCases.length; normalTestCasesCount++) {
		selectedTestCases = selectedTestCases
				+ normalTestCases[normalTestCasesCount] + ",";
	}
	for (var rbvcCount = 0; rbvcCount < selectedRefBrowVerComboList.length; rbvcCount++) {
		selectedRefBrowVerCombo = selectedRefBrowVerCombo
				+ selectedRefBrowVerComboList[rbvcCount] + ",";
	}
	document.getElementById("selectedTestCases").value = selectedTestCases;
	document.getElementById("referenceBrowserVersionCombo").value = selectedRefBrowVerCombo;
}

function checkAlmIntegration() {
	var isUserALMEnabled = document.getElementById("isUserAdminALMEnabledId").value;
	if (isUserALMEnabled == "true") {
		var userChoice = confirm("Do you want to integrate the execution result in ALM?");
		if (userChoice) {
			showAlmDetailsDiv();
		} else {
			$('#tableForm').submit();
		}
	} else {
		$('#tableForm').submit();
	}
}

function showAlmDetailsDiv() {
	var existingAlminnerHTML = document.getElementById("almDetailsDivId").innerHTML;
	existingAlminnerHTML = existingAlminnerHTML.trim();
	if (existingAlminnerHTML == "") {
		var innerHTMLString = '<div class="panel-heading"><font color="#2a6496" face="verdana" size="5px">HP LIFECYCLE MANAGEMENT</font></div><div class="panel-body"><p><font color="red" face="verdana" size="1px">* All Fields are Required</font></p><div class="form-group"><label class="col-sm-3 control-label"><font color="#2a6496" face="verdana" size="3px">Link ALM Test Id : </font></label><div class="col-sm-4"><input type="text" name="testSetId" id="testSetIdId" class="form-control"/></div><font color="#2a6496" face="verdana" size="3px">&nbsp;To Selected Batch  </font></div>';
		for (var count = 0; count < selTestCases.length; count++) {
			var testCaseName = selTestCases[count];
			var testCaseNameId = testCaseName + "_Id";
			innerHTMLString = innerHTMLString
					+ '<div class="form-group"><label class="col-sm-3 control-label"><font color="#2a6496" face="verdana" size="3px">Link Test Case Id : </font>&nbsp;&nbsp;&nbsp;</label><div class="col-sm-4"><input type="text" class="form-control" name="testSetId" id="'
					+ testCaseNameId
					+ '"/></div><font color="#2a6496" face="verdana" size="3px">&nbsp;To Test Case : '
					+ testCaseName + '</font></div>';
		}
		innerHTMLString = innerHTMLString + '</div>';
		innerHTMLString = innerHTMLString
				+ '<div class="form-group" id="startExecution2"><div class="col-sm-offset-4 col-sm-4"><input type="button" class="btn btn-lg btn-success btn-block"  onclick="submitForm2();" id="startExecution2" name="Submit" value="Submit"></div></div>';
		document.getElementById("almDetailsDivId").innerHTML = innerHTMLString;
	}
	if (document.getElementById("middle-wrapper-alm").style.display == 'none') {
		document.getElementById("middle-wrapper-alm").style.display = 'block';
	} else {
		document.getElementById("middle-wrapper-alm").style.display = 'none';
	}
}

function submitForm2() {
	buildAlmDetailsForFormSubmit();
	$('#tableForm').submit();
}

function showTestCaseOrderDiv() {

	var selectedTestCasesString = document.getElementById("selectedTestCases").value;
	var selectedTestCaseArray = selectedTestCasesString.split(",");

	var innerHTMLString = '<div class="panel-heading"><font color="#2a6496" face="verdana" size="5px">SET TEST CASE PRIORITY</font></div><div class="panel-body"><p><font color="red" face="verdana" size="1px">* 0 is of highest priority.</font></p>';

	for (var count = 0; count < selectedTestCaseArray.length; count++) {
		var testCaseName = selectedTestCaseArray[count];
		var testCaseNameId = testCaseName + "_ReorderId";

		innerHTMLString = innerHTMLString
				+ '<div class="form-group"><label class="col-sm-3 control-label"><font color="#2a6496" face="verdana" size="3px">Priority of Test Case "'
				+ testCaseName
				+ '" : </font>&nbsp;&nbsp;&nbsp;</label><div class="col-sm-4"><input type="text" class="form-control" name="testSetId" id="'
				+ testCaseNameId + '"/></div></div>';
	}

	innerHTMLString = innerHTMLString + '</div>';
	innerHTMLString = innerHTMLString
			+ '<div class="form-group" id="startExecution3"><div class="col-sm-offset-4 col-sm-4"><input type="button" class="btn btn-lg btn-success btn-block"  onclick="submitForm3();" id="startExecution3" name="Proceed" value="Proceed"></div></div>';
	document.getElementById("middle-wrapper-testcase_order").innerHTML = innerHTMLString;

	if (document.getElementById("middle-wrapper-testcase_order").style.display == 'none') {
		document.getElementById("middle-wrapper-testcase_order").style.display = 'block';
	} else {
		document.getElementById("middle-wrapper-testcase_order").style.display = 'none';
	}
}

function submitForm3() {
	var isValid = validateSetPriority();
	var prevSelectedTestCase = document.getElementById("selectedTestCases").value;
	alert("Selected Test Case in Submit Form 3 : " + prevSelectedTestCase);

	document.getElementById("selectedTestCases").value = "";
	if (isValid) {
	} else {
		alert("Please proper (UNIQUE and NUMERIC) priority for each test case between 0 - "
				+ selectedTestCaseList.length);
	}
}

function buildAlmDetailsForFormSubmit() {
	var almTestId = document.getElementById("testSetIdId");
	if (almTestId != null) {
		var almTestIdValue = almTestId.value;
		var almTestCaseId = "";
		for (var i = 0; i < selTestCases.length; i++) {
			var elementId = selTestCases[i] + "_Id";
			var testCaseIdValue = document.getElementById(elementId).value;
			almTestCaseId = almTestCaseId + selTestCases[i] + ":"
					+ testCaseIdValue + ",";
		}
		if (almTestIdValue.length > 0) {
			$('#almTestSetIdId').val(almTestIdValue);
		} else {
			alert("Enter proper ALM Test Id.");
		}
		if (almTestCaseId.length > 0) {
			$('#almTestCaseIdsId').val(almTestCaseId);
		} else {
			alert("Enter proper ALM Test Case Id.");
		}
	}
}

function addAnotherExcel() {
	alert("In addAnotherExcel!");
}

function configureDropDownLists(ddl1, ddl2, ddl3) {
	var androidDevices = new Array('Google Nexus 4', 'Google Nexus 5',
			'Google Nexus 6', 'Google Nexus 7', 'Google Nexus 10',
			'Google Nexus S', 'Samsung Galaxy Note', 'Samsung Galaxy Note II',
			'Samsung Galaxy SIII', 'Samsung Galaxy Tab',
			'Samsung Galaxy S3 Emulator', 'Samsung Galaxy S4 Emulator',
			'Google Nexus 7C Emulator', 'LG Nexus 4 Emulator', 'Motorola G3',
			'LG Optimus');
	var iOSDevices = new Array("iPhone Simulator", "Iphone5c", 'iPhone 6',
			'iPad 2', 'iPad Air', 'iPad Retina', 'iPhone 4s', 'iPhone 5',
			'iPhone 5s');

	switch (ddl1.value) {
	case 'Android':
		ddl2.options.length = 0;
		ddl3.options.length = 0;
		for (i = 0; i < androidDevices.length; i++) {
			createOption(ddl2, androidDevices[i]);
		}
		createOption(ddl3, "Chrome");
		break;
	case 'iOS':
		ddl2.options.length = 0;
		ddl3.options.length = 0;
		for (i = 0; i < iOSDevices.length; i++) {
			createOption(ddl2, iOSDevices[i]);
		}
		createOption(ddl3, "Safari");
		ddl3.options.add(opt);
		break;
	default:
		ddl2.options.length = 0;
		ddl3.options.length = 0;
		break;
	}
}

function createOption(ddl, text) {
	var opt = document.createElement('option');
	opt.value = text;
	opt.text = text;
	ddl.options.add(opt);
}

function toggleDeviceSelectionDiv(divId) {

	var divisionId = "#" + divId;
	$(divisionId).toggle();
	configureDropDownLists(document.getElementById('mobileOSDropdown'),
			document.getElementById('mobileDropdown'), document
					.getElementById('mobileBrowserDropdown'));
}
function masterRefereceBrowser() {
	var selectEle = document
			.getElementById("masterReferenceBrowserVersionCombo");
	if (selectEle.options[selectEle.selectedIndex].value == "0") {
		var priorityDropDowns = document.getElementsByName("priorityDropdown");
		for (var dropDownCount = 0; dropDownCount < priorityDropDowns.length; dropDownCount++) {
			var testCaseName = priorityDropDowns[dropDownCount]
					.getAttribute("id");
			var testCaseNameArrayId = testCaseName.substring(5,
					testCaseName.length);
			document.getElementById("RBVC_" + testCaseNameArrayId).disabled = false;
			document.getElementById("RBVC_" + testCaseNameArrayId).style.backgroundColor = 'white';
			document.getElementById("RBVC_" + testCaseNameArrayId).selectedIndex = "0";
		}
	} else {
		var priorityDropDowns = document.getElementsByName("priorityDropdown");
		for (var dropDownCount = 0; dropDownCount < priorityDropDowns.length; dropDownCount++) {
			var testCaseName = priorityDropDowns[dropDownCount]
					.getAttribute("id");
			var testCaseNameArrayId = testCaseName.substring(5,
					testCaseName.length);
			document.getElementById("RBVC_" + testCaseNameArrayId).disabled = true;
			document.getElementById("RBVC_" + testCaseNameArrayId).style.backgroundColor = 'grey';
			document.getElementById("RBVC_" + testCaseNameArrayId).value = "select";
		}
	}
}

function rerun() {
	if (document.getElementById('strAutoExecuteFailedTestcases').checked) {
		document.getElementById('autoExecuteLimitCount').disabled = false;
		document.getElementById('autoExecuteLimitCount').selectedIndex = 1;
	} else {
		document.getElementById('autoExecuteLimitCount').disabled = true;
		document.getElementById('autoExecuteLimitCount').selectedIndex = 0;
	}
}

function schedule() {
	if (document.getElementById('strScheduledForLater').checked) {
		document.getElementById('scheduledDate').disabled = false;
		document.getElementById('scheduledHour').disabled = false;
		document.getElementById('scheduledMin').disabled = false;
	} else {
		document.getElementById('scheduledDate').disabled = true;
		document.getElementById('scheduledHour').disabled = true;
		document.getElementById('scheduledMin').disabled = true;
	}
	var dateToday = new Date();
	$(function() {
		$("#scheduledDate").datepicker({
			minDate : dateToday
		});
	});
}

function toggleAlmFields() {
	if (document.getElementById("isAlmSyncdid").checked) {
		document.getElementById('almTestSetIdId').disabled = false;
		document.getElementById('testCaseFolderNameId').disabled = false;
	} else {
		document.getElementById('almTestSetIdId').disabled = true;
		document.getElementById('testCaseFolderNameId').disabled = true;
	}
}