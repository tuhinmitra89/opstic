            function loading(){
			
			document.getElementById("fileError").innerHTML = "";
			document.getElementById('startExecution').style.visibility='hidden';
			document.getElementById('testCaseMatrix').innerHTML = "";
			document.getElementById('browserOSMatrix').innerHTML = "";
				var areFilesValid = validateExcelFileNames();
				var isGridUrlValid = validateGridUrl();
				if((areFilesValid)&&(isGridUrlValid)){
				var fileUploadPath = createUploadPath() ;
				var excel_File_Name = createExcelFileNames();
				if(excel_File_Name!="ERRORINEXCEL"){
                $("#excel_File_Name").val(excel_File_Name) ;
                uploadFormData();
				}
				}
                }

                 function validateGridUrl() {
	             var gridUrlEle = document.getElementById("sauceLabUrl");
	             if (gridUrlEle.disabled == true) {
		         alert("Select grid url to proceed!");
		         return false;
	             }
	             return true;
                 }
                 
                 function hideGridViewDiv(){
                	 if(document.getElementById("gridViewDivId").style.display == "none"){
                	 document.getElementById("gridViewDivId").style.display="block";
                	 document.getElementById("machineDetailsDivId").style.display="block";
                	 }
                	 else{
                		 document.getElementById("gridViewDivId").style.display="none";
                		 document.getElementById("machineDetailsDivId").style.display="none";
                		 var machineDetailsClassList = document.getElementsByClassName("machineDetailsClass");
                		 for(var counter=0;counter<machineDetailsClassList.length;counter++){
                			 machineDetailsClassList[counter].style.display = "none";
                		 }
                	 }
                 }

function checkIndivudualExcelFile(){
	var excelFileName = "";
	var excelFileNameList = [] ;
	var inputExcelTableLength = inputExcelTable.rows.length;
	for(var counter = 0; counter<inputExcelTableLength; counter++){
		var eleId = "file["+counter+"]";
		var fileUploadPath = document.getElementById(eleId).value;
     	var excelFileNameLocal = fileUploadPath.replace(/^.*[\\\/]/, '');		
     	excelFileNameList.push(excelFileNameLocal);
	}
	
	for(var i=0;i<excelFileNameList.length;i++){
		var compExcelFile = excelFileNameList[i];
		for(var j=0;j<excelFileNameList.length;j++){
			var tempExcelFile = excelFileNameList[j];
			if(j!=i){
				if(tempExcelFile==compExcelFile){
					return false;
				}
			}
	}
	}
	return true;
}

function showMachineDetails(id){
	var detailDivs = document.getElementsByClassName("machineDetailsClass");
	for(var counter=0;counter<detailDivs.length;counter++){
		var thisDivid = detailDivs[counter].getAttribute("id");
		var ipOfId = thisDivid.split("_")[1];
		if(ipOfId != id){
			detailDivs[counter].style.display = "none";
		}else{
			detailDivs[counter].style.display = "block";
		}
	}
}

function validateExcelFileNames(){
	var inputExcelTableLength = inputExcelTable.rows.length;
	
	for(var counter = 0; counter<inputExcelTableLength; counter++){
		var eleId = "file["+counter+"]";
		var fileUploadPath = document.getElementById(eleId).value;
		if(fileUploadPath.length > 0){
			var fileExtension = fileUploadPath.substring(fileUploadPath.lastIndexOf('.') + 1).toLowerCase();
	       	if(fileExtension != "xls"){
	       		document.getElementById("fileError").innerHTML = "Please Upload Excel Files Only";
	       		return false;
	       	}
		}else{
			document.getElementById("fileError").innerHTML = "Please At Least Select Excel File To Upload";			
			return false;
		}
	}
	return true;
}

function createUploadPath(){
	var fileUploadPath = "";
	var inputExcelTableLength = inputExcelTable.rows.length;
	for(var counter = 0; counter<inputExcelTableLength; counter++){
		var eleId = "file["+counter+"]";
		var fileUploadPathLocal = document.getElementById(eleId).value;
		fileUploadPath = fileUploadPath +fileUploadPathLocal+",";
	}
	return fileUploadPath;
}

function createExcelFileNames(){
	if(checkIndivudualExcelFile()){
	var excelFileName = "";
	var inputExcelTableLength = inputExcelTable.rows.length;
	for(var counter = 0; counter<inputExcelTableLength; counter++){
		var eleId = "file["+counter+"]";
		var fileUploadPath = document.getElementById(eleId).value;
     	var excelFileNameLocal = fileUploadPath.replace(/^.*[\\\/]/, '');		
		excelFileName = excelFileName +excelFileNameLocal+",";
	}
	return excelFileName;
	}else{
		alert("Select distinct excel files.");
		excelFileName = "ERRORINEXCEL";
		return excelFileName;
	}
}

function deleteOption() {
			var resultShowDivEles = document.getElementById("displayDiv");

			resultShowDivEles.innerHTML = "";
			var resultShowDiv = resultShowDivEles.getElementsByTagName("div");

			if (resultShowDiv.length == 0) {
				document.getElementById("deleteOptionDivId").style.display = "none";
				document.getElementById('startExecution').style.visibility='hidden';
			}
}

function deleteIcon(id) {
			var element = document.getElementById(id);
			var parElement = element.parentNode;
			parElement.removeChild(element);
			parElement.parentNode.removeChild(parElement);

			var resultShowDiv = document
					.getElementsByClassName("showresult-outerdiv");
			if (!resultShowDiv.length > 0) {
				document.getElementById("deleteOptionDivId").style.display = "none";
				document.getElementById('startExecution').style.visibility='hidden';
				var ele = document.getElementById("selectedBrowserLabelId");
				if(ele!=null){
				ele.style.display = "none";
				}
			}
			
			
}

function selectedBrowserVersion(id) {

			var selBrowserVersionDivIdSplit = id.split("-");
			
			//Remove existing classes for other version
			var divTable = document.getElementById("browserVerDivId");
			var divElements = divTable.getElementsByTagName("div");
			for ( var counter = 0; counter < divElements.length; counter++) {
				divElements[counter].className = "";

				var browVerId = divElements[counter].getAttribute("id");
				var browVerSplit = browVerId.split("-");
				var tdId = "browserVersionTd-" + browVerSplit[1]+"-"+browVerSplit[2]+"-"+browVerSplit[3];
				document.getElementById(tdId).className = "";
			}

			//Setting a specific class for selected Browser Version
			var selectedBrowVer = document.getElementById(id);
			var selectedBrowVerClass = document.createAttribute("class");
			selectedBrowVerClass.value = "activeBrowVersionDiv";

			var tdId = "browserVersionTd-" + selBrowserVersionDivIdSplit[1]+"-"+selBrowserVersionDivIdSplit[2]+"-"+selBrowserVersionDivIdSplit[3];

			document.getElementById(tdId).className = "activeOSDivTr";
			selectedBrowVer.setAttributeNode(selectedBrowVerClass);

			document.getElementById("addBrowserButton").style.display = "";
}		

function showBrowserVersionOption(id) {
			
			var idSplit = id.split("-");
			
			//Remove existing classes for other previously selected Browser Options
			var divTable = document.getElementById("browserOptionsDiv");
			var divElements = divTable.getElementsByTagName("div");
			for ( var counter = 0; counter < divElements.length; counter++) {
				divElements[counter].className = "";
				
				var browserOptionIdLoop = divElements[counter].getAttribute("id");
				var browserOptionIdLoopSplit = browserOptionIdLoop.split("-");

				var tdId = "browserNameTd-" + browserOptionIdLoopSplit[1]+"-"+browserOptionIdLoopSplit[2];
				document.getElementById(tdId).className = "";
			}
			
			//Setting a specific class for selected Browser Option
			var selectedBrowserDiv = document.getElementById(id);
			var selectedBrowserClass = document.createAttribute("class");
			selectedBrowserClass.value = "activeBrowserDiv";

			var tdId = "browserNameTd-" + idSplit[1]+"-"+idSplit[2];
			document.getElementById(tdId).className = "activeOSDivTr";

			selectedBrowserDiv.setAttributeNode(selectedBrowserClass);
			
			//Remove existing classes for other browser versions
			document.getElementById("browVersLabelId").style.display = "";
			document.getElementById("addBrowserButton").style.display = "none";
			
			var browserVerTableDiv = document.getElementById("browserVerDivId");
			var browserVerTables = browserVerTableDiv.getElementsByTagName("table");
			for ( var tabCount = 0; tabCount < browserVerTables.length; tabCount++) {
				var browserVerTableRows = browserVerTables[tabCount]
						.getElementsByTagName("tr");
				for ( var count = 0; count < browserVerTableRows.length; count++) {
					browserVerTableRows[count].style.display = "none";
				}
			}
			
			//Remove existing classes for other version
			var divTable = document.getElementById("browserVerDivId");
			var divElements = divTable.getElementsByTagName("div");
			for ( var counter = 0; counter < divElements.length; counter++) {
				divElements[counter].className = "";

				var browVerId = divElements[counter].getAttribute("id");
				var browVerSplit = browVerId.split("-");
				var tdId = "browserVersionTd-" + browVerSplit[1]+"-"+browVerSplit[2]+"-"+browVerSplit[3];
				document.getElementById(tdId).className = "";
			}
			
			var browserVersionRow = "browserVersionRow-"+idSplit[1]+"-"+idSplit[2];
			
			document.getElementById(browserVersionRow).style.display = "";
			document.getElementById("addBrowserButton").style.display = "none";
}

function showBrowserOption(id) {
			
			 var idSplit = id.split("-");
			 var operatingSystemName  =  idSplit[1];
			
			//Remove existing classes for other OS
			var divTable = document.getElementById("operatingSytsemRecordTable");
			var divElements = divTable.getElementsByTagName("div");
			
			for ( var counter = 0; counter < divElements.length; counter++) {
				
				var operatingSystemDivIdLoop = divElements[counter].getAttribute("id");
				var operatingSystemNameLoop =  operatingSystemDivIdLoop.split("-");
				var operatingSystemColumnId = "operatingSystemTd-" + operatingSystemNameLoop[1] + "'";
				
				divElements[counter].className = "";
				document.getElementById(operatingSystemColumnId).className = "";
			}
			
			//Setting a specific class for selected Operating System
			var selectedOS = document.getElementById(id);
			var selectedOSClass = document.createAttribute("class");
			selectedOSClass.value = "activeOSDiv";

			var operatingSystemColumnId = "operatingSystemTd-"+operatingSystemName+"'";
			document.getElementById(operatingSystemColumnId).className = "activeOSDivTr";

			selectedOS.setAttributeNode(selectedOSClass);
			
			if (document.getElementById("browserOptionLabelId").style.display == "none") {
				document.getElementById("browserOptionLabelId").style.display = "";
			}

			//Remove existing classes for other previously selected Browser Options
			var divTable = document.getElementById("browserOptionsDiv");
			var divElements = divTable.getElementsByTagName("div");
			for ( var counter = 0; counter < divElements.length; counter++) {
				divElements[counter].className = "";
				
				var browserOptionIdLoop = divElements[counter].getAttribute("id");
				var browserOptionIdLoopSplit = browserOptionIdLoop.split("-");

				var tdId = "browserNameTd-" + browserOptionIdLoopSplit[1]+"-"+browserOptionIdLoopSplit[2];
				document.getElementById(tdId).className = "";
			}
			
			var initialiseAllTables = document.getElementsByClassName("checkRow");

			for ( var i = 0; i < initialiseAllTables.length; i++) {
				if (initialiseAllTables[i].style.display == "") {
					initialiseAllTables[i].style.display = "none";
				}
			}

			var browserNameRowId = "browserNameRow-"+operatingSystemName;
			document.getElementById(browserNameRowId).style.display = "";
			
			//Remove existing classes for other browser versions
			document.getElementById("browVersLabelId").style.display = "none";
			document.getElementById("addBrowserButton").style.display = "none";
			
			var browserVerTableDiv = document.getElementById("browserVerDivId");
			var browserVerTables = browserVerTableDiv.getElementsByTagName("table");
			for ( var tabCount = 0; tabCount < browserVerTables.length; tabCount++) {
				var browserVerTableRows = browserVerTables[tabCount]
						.getElementsByTagName("tr");
				for ( var count = 0; count < browserVerTableRows.length; count++) {
					browserVerTableRows[count].style.display = "none";
				}
			}
			
			//Remove existing classes for other version
			var divTable = document.getElementById("browserVerDivId");
			var divElements = divTable.getElementsByTagName("div");
			for ( var counter = 0; counter < divElements.length; counter++) {
				divElements[counter].className = "";

				var browVerId = divElements[counter].getAttribute("id");
				var browVerSplit = browVerId.split("-");
				var tdId = "browserVersionTd-" + browVerSplit[1]+"-"+browVerSplit[2]+"-"+browVerSplit[3];
				document.getElementById(tdId).className = "";
			}		
}	