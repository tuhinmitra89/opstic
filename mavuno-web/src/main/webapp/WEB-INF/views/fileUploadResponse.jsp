<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<div class="form-group">
	<label class="col-sm-2 control-label">Recorded Test Suite</label>
	<div class="col-sm-10">
		<c:forEach items="${executionBean.testCaseHolderList}"
			var="testCaseHolderObject" varStatus="testCaseHolderListCount">

			<label class="col-sm-2 control-label"><p align="left">${testCaseHolderObject.excelSheet}</p></label>
			<table style="width: 100%;" class="table table-bordered">
				<thead>
					<tr>
						<th width="20%">Test Case Name</th>
						<th width="18%">Reference OS</th>
						<th width="20%">Reference Browser</th>
						<th width="18%">Form Factor</th>
						<th width="10%"><input id="selectAll"
							onclick="selectAllCases(this);"
							data-tableId="recordTable_${testCaseHolderListCount.index}"
							type="checkbox" class="css-checkbox" /> Select</th>
						<th width="14%">Priority</th>
					</tr>
				</thead>
				<tbody>
					<c:forEach items="${testCaseHolderObject.testCaseSuitList}"
						var="testSuitsList" varStatus="theCount">
						<tr>
							<td>${testSuitsList.testCaseName}</td>
							<td>${testSuitsList.referenceOS}</td>
							<td><select
								id="RBVC_${testCaseHolderObject.excelSheet}---ENS---${testSuitsList.testCaseName}">
									<option value="Select" label="Select">Select</option>
									<option value="Firefox_40" label="Firefox_40">Firefox_40</option>
									<option value="Firefox_39" label="Firefox_39">Firefox_39</option>
									<option value="Firefox_38" label="Firefox_38">Firefox_38</option>
									<option value="Firefox_37" label="Firefox_37">Firefox_37</option>
									<option value="Firefox_36" label="Firefox_36">Firefox_36</option>
									<option value="Firefox_35" label="Firefox_35">Firefox_35</option>
									<option value="Firefox_34" label="Firefox_34">Firefox_34</option>
									<option value="Firefox_33" label="Firefox_33">Firefox_33</option>
									<option value="Firefox_32" label="Firefox_32">Firefox_32</option>
									<option value="Firefox_31" label="Firefox_31">Firefox_31</option>
									<option value="Firefox_30" label="Firefox_30">Firefox_30</option>
									<option value="Firefox_29" label="Firefox_29">Firefox_29</option>
									<option value="Firefox_28" label="Firefox_28">Firefox_28</option>
									<option value="Firefox_27" label="Firefox_27">Firefox_27</option>
									<option value="Chrome_46" label="Chrome_46">Chrome_46</option>
									<option value="Chrome_45" label="Chrome_45">Chrome_45</option>
									<option value="Chrome_44" label="Chrome_44">Chrome_44</option>
									<option value="Chrome_43" label="Chrome_43">Chrome_43</option>
									<option value="Chrome_42" label="Chrome_42">Chrome_42</option>
									<option value="Chrome_41" label="Chrome_41">Chrome_41</option>
									<option value="Chrome_40" label="Chrome_40">Chrome_40</option>
									<option value="Chrome_39" label="Chrome_39">Chrome_39</option>
									<option value="Chrome_38" label="Chrome_38">Chrome_38</option>
									<option value="Chrome_37" label="Chrome_37">Chrome_37</option>
									<option value="Chrome_36" label="Chrome_36">Chrome_36</option>
									<option value="Chrome_35" label="Chrome_35">Chrome_35</option>
									<option value="Chrome_34" label="Chrome_34">Chrome_34</option>
									<option value="IE_11" label="IE_11">IE_11</option>
									<option value="IE_10" label="IE_10">IE_10</option>
							</select></td>
							<td>${testSuitsList.formFactor}</td>
							<td><input type="checkbox" name="mavuno_testcasename"
								id="${testCaseHolderObject.excelSheet}---ENS---${testSuitsList.testCaseName}"
								onclick="selectTestURL(this)" class="css-checkbox"
								data-tableId="recordTable_${testCaseHolderListCount.index}" />
								<label
								for="${testCaseHolderObject.excelSheet}---ENS---${testSuitsList.testCaseName}"
								class="css-label">&nbsp;</label></td>
							<!-- Dont Change the ID -->
							<td><select name="priorityDropdown"
								id="Drop_${testCaseHolderObject.excelSheet}---ENS---${testSuitsList.testCaseName}">
									<option selected="selected" value="Normal">Normal</option>
									<option value="High">High</option>
									<option value="Critical">Critical</option>
							</select></td>
						</tr>
					</c:forEach>
				</tbody>
			</table>
			<%-- <input type="hidden" id="isUserAdminALMEnabledId"
			name="isUserAdminALMEnabled"
			value='${executionBean.checkUserAlmEnabled}'> <input
			type="hidden" id="hiddenBrowserMatrixData"
			value="${executionBean.htmlChunk}" />--%>
			<input type="hidden" id="hiddenBatchName"
				value="${executionBean.batchName}" />
			<input type="hidden" id="hiddenOSBrowserBeanList"
				value="${executionBean.oSBrowserBeanList}" /> 
	&nbsp;&nbsp;&nbsp;
	   </c:forEach>
		<div>
			<font color="red"> <label id="testNumbers" value="blank"
				style="color: green; font-size: 15px;"></label>
			</font>
		</div>
	</div>
</div>

<c:if test="${fn:length(executionBean.gridMachineVOList) gt 0}">
	<div class="form-group">
		<div id="deviceSelectionDiv"></div>
		<label class='col-sm-2 control-label' for='testcase'>GRID
			DETAILS</label>
		<div class='col-sm-10'>
			<div class="panel panel-default">
				<div class="panel-heading">
					<table style="width: 100%;">
						<tr>
							<td><font color="#2a6496" face="verdana" size="5px">GRID
									MACHINES</font></td>
							<td><div align="right">
									<img style="cursor: pointer;"
										onclick="javascript:hideGridViewDiv();"
										src="resources/images/details.png" width="25px" height="25px"
										alt="Hide Section">
								</div></td>
						</tr>
					</table>
				</div>

				<div id="gridViewDivId" style="display: none;">
					<div class="panel-body">
						<div class="form-group">
							<table style="width: 100%;" border="1">
								<tr>
									<td>
										<div id="machineListDiv" style="overflow-y: scroll;">
											<table border="1" style="width: 100%;">
												<thead>
													<tr align="center">
														<th style="background-color: #E6E6FA;"><p
																align="center">Operating Sys.</p></th>
														<th style="background-color: #E6E6FA;"><p
																align="center">IP Address</p></th>
													</tr>
												</thead>
												<c:forEach items="${executionBean.gridMachineVOList}"
													var="gridMachineVOObj" varStatus="gridMachineVOCounter">
													<tr align="center" style="cursor: pointer;"
														id="${gridMachineVOObj.ipAddr}"
														onmouseover="this.style.background='Grey';"
														onmouseout="this.style.background='white';"
														onclick="showMachineDetails(this.id);">
														<td><b>${gridMachineVOObj.os}</b></td>
														<td><b>${gridMachineVOObj.ipAddr}</b></td>
													</tr>
												</c:forEach>
											</table>
										</div>
									</td>
								</tr>
							</table>
						</div>
					</div>
				</div>

				<div class="panel-body" id="machineDetailsDivId">
					<div class="form-group">
						<c:forEach items="${executionBean.gridMachineVOList}"
							var="gridMachineVOObj1" varStatus="gridMachineVOCounter1">
							<div
								style="position: relative; top: 0px; left: 0px; width: 100%; display: none;"
								border="1" id="machineDet_${gridMachineVOObj1.ipAddr}"
								class="machineDetailsClass">
								<p align="left">&nbsp;&nbsp;<img id="image__${gridMachineVOObj1.ipAddr}" onclick="refreshGridView(this.id);" src="resources/images/Refresh.png" height="30px" width="30px" alt="Refresh">&nbsp;<font size="2"><b>REFRESH GRID VIEW</b></font>
								
								<br>
								<c:forEach items="${gridMachineVOObj1.gridBrowserVOList}"
									var="gridBrowserObj" varStatus="gridBrowserVOListCounter">
									<div
										style="height: 60px; width: 60px; float: left; position: relative; padding-left: 7.5px;">
										<div style="height: 55px; width: 55px;">
											<table border="1">
												<tr>
													<td><img
														src="resources/images/${gridBrowserObj.browserName}_grid.png"
														height="52px" width="52px"
														alt="${gridBrowserObj.browserName}"></td>
												</tr>
												<tr align="center">
													<td><font size="2"><b>${gridBrowserObj.browserVersion}</b></font></td>
												</tr>
											</table>
										</div>
									</div>
								</c:forEach>
							</div>
						</c:forEach>
					</div>
				</div>
			</div>
		</div>
	</div>
</c:if>

<c:if test="${executionBean.gridType ne'Perfecto'}">
	<div class="form-group">
		<div id="deviceSelectionDiv"></div>
		<label class='col-sm-2 control-label' for='testcase'>Select
			Target Platform</label>
		<div class='col-sm-10'>
			<table class='table table-bordered' id='deviceSelectionDiv'
				style="margin-bottom: 7.5px !important;">
				<tr>
					<td><div class="form-group">
							<label class="col-sm-8 control-label">Desktop</label>
							<div class="col-sm-1">
								<input type="checkbox"
									style="width: 20px; height: 20px; display: block;"
									value="Desktop" class="form-control"
									onclick="toggleDeviceSelectionDiv('desktopDeviceSelectionId');">
							</div>
						</div></td>
					<td><div class="form-group">
							<label class="col-sm-8 control-label">Mobile</label>
							<div class="col-sm-1">
								<input type="checkbox"
									style="width: 20px; height: 20px; display: block;"
									value="Mobile" class="form-control"
									onclick="toggleDeviceSelectionDiv('mobileSelectionDivId');">
							</div>
						</div></td>
					<td style="display: none;"><div class="form-group">
							<label class="col-sm-8 control-label">Tablet Execution</label>
							<div class="col-sm-1">
								<input type="checkbox" style="width: 20px; height: 20px;"
									value="Tablet" class="form-control"
									onclick="toggleDeviceSelectionDiv('tabletSelectionDivId');">
							</div>
						</div></td>
				</tr>
			</table>
		</div>
	</div>

	<div class="panel panel-default" id="desktopDeviceSelectionId"
		style="display: none;">
		<div class="panel-heading"
			style="background-color: #E5E5E5 !important;"
			id="testCaseDiv_${testCase.referenceObject.testScriptName}">
			<font face="verdana" size="5px" color="rgb(82, 80, 80)">Desktop
				Execution</font>
		</div>
		<div class="panel-body" style=""
			id="PanelBod_${testCase.referenceObject.testScriptName}">
			<div class="form-group">
				<div id="browserOSMatrix"></div>
				<label class='col-sm-2 control-label' for='testcase'>OS
					Selection</label>
				<div class='col-sm-10'>
					<table class='table table-bordered' id='operatingSytsemRecordTable'
						style="margin-bottom: 7.5px !important;">
						<tr>
							<c:forEach items="${executionBean.oSBrowserBeanList}"
								var="oSBrowserBeanObj" varStatus="theCount">
								<td id="operatingSystemTd-${oSBrowserBeanObj.osName}'"
									style="cursor: pointer; border: 1px solid #aeaeae;"
									onfocus="this.className='btnHoverClass'">
									<div style="font-size: 9px;"
										id='operatingSystemDiv-${oSBrowserBeanObj.osName}'
										name='${oSBrowserBeanObj.osName}'
										onclick='javascript:showBrowserOption(this.id);'>
										<img src='${oSBrowserBeanObj.imgName}' height="16px"
											width="16px" alt="" /> ${oSBrowserBeanObj.osName}
									</div>
								</td>
							</c:forEach>
						</tr>
					</table>
				</div>
			</div>
			<div>
				<label class='col-sm-2 control-label' for='testcase'
					id="browserOptionLabelId" style="display: none;">Browser
					Selection</label>
				<div class='col-sm-10' id="browserOptionsDiv">
					<table class='table table-borderedmodified'
						id='broswerOptionTableId' style="margin-bottom: 8px !important;">
						<tr>
							<c:forEach items="${executionBean.oSBrowserBeanList}"
								var="oSBrowserBeanObj" varStatus="theCountOuter">
								<table>
									<tr id='browserNameRow-${oSBrowserBeanObj.osName}'
										style="display: none;" class="checkRow">
										<c:forEach items="${oSBrowserBeanObj.browBeanList}"
											var="browBeanObj" varStatus="theCount">
											<td
												id='browserNameTd-${oSBrowserBeanObj.osName}-${browBeanObj.browserName}'>
												<div
													style="height: 32px; width: 140px; padding-top: 3px; cursor: pointer; border: 1px solid #aeaeae;"
													id='browserNameDiv-${oSBrowserBeanObj.osName}-${browBeanObj.browserName}'
													name='${browBeanObj.browserName}'
													onclick='javascript:showBrowserVersionOption(this.id);'>
													<p align="center">
														<img src='${browBeanObj.browserImg}' height="20px"
															width="20px" alt="" />&nbsp;&nbsp;${browBeanObj.browserName}
													</p>
												</div>
											</td>
										</c:forEach>
									</tr>
								</table>
							</c:forEach>
						</tr>
					</table>
				</div>
			</div>

			<div>
				<label class='col-sm-2 control-label' for='testcase'
					id="browVersLabelId" style="display: none; padding-top: 20px;">Browser
					Version</label>
				<div class='col-sm-10' id="browserVerDivId">
					<table class='table table-borderedmodified' id='broswerRecordTable'>
						<tr>
							<c:forEach items="${executionBean.oSBrowserBeanList}"
								var="oSBrowserBeanObj" varStatus="theCountOuter">
								<!-- 	<div id="browserVerDivId"> -->
								<c:forEach items="${oSBrowserBeanObj.browBeanList}"
									var="browBeanObj" varStatus="theCount">
									<table>
										<tr
											id='browserVersionRow-${oSBrowserBeanObj.osName}-${browBeanObj.browserName}'
											class="checkRowInner" style="display: none;">
											<c:forEach items="${browBeanObj.browserVersion}"
												var="browBeanObjVersion" varStatus="theCountInner">
												<td
													id='browserVersionTd-${oSBrowserBeanObj.osName}-${browBeanObj.browserName}-${browBeanObjVersion}'>
													<div
														style="height: 26px; width: 35px; cursor: pointer; border: 1px solid #aeaeae;"
														id='browserVersionDiv-${oSBrowserBeanObj.osName}-${browBeanObj.browserName}-${browBeanObjVersion}'
														name='${browBeanObjVersion}'
														onclick='javascript:selectedBrowserVersion(this.id);'>
														<p align="center">${browBeanObjVersion}</p>
													</div>
											</c:forEach>
										</tr>

									</table>
								</c:forEach>
							</c:forEach>
						</tr>
					</table>
				</div>
				<div style="padding-left: 170px;">
					<div id="addBrowserButton" style="display: none;">
						<input onclick="addingOption();" type="button"
							style="margin-top: 10px; border-radius: 6px; font-size: 12px; line-height: 1.43; padding: 7px 12px; color: #fff; background-color: #5CB85C; border-color: #5CB85C;"
							name="Add Browser" value="Add Browser" />
					</div>

				</div>
			</div>
		</div>
	</div>
	<div class="panel panel-default" id="mobileSelectionDivId"
		style="display: none;">
		<div class="panel-heading"
			style="background-color: #E5E5E5 !important;" id="">
			<font face="verdana" size="5px" color="rgb(82, 80, 80)">Mobile
				Execution</font>
		</div>
		<div class="panel-body" style=""
			id="PanelBod_${testCase.referenceObject.testScriptName}">
			<div class="form-group">
				<div id="browserOSMatrix"></div>
				<label class='col-sm-2 control-label' for='testcase'>Mobile
					Device </label>
				<div class='col-sm-10'>
					<table class='table table-bordered' id='operatingSytsemRecordTable'
						style="margin-bottom: 7.5px !important;">
						<tr>
							<div class="col-sm-3">
								<select id="mobileOSDropdown" class="form-control"
									onchange="configureDropDownLists(this,document.getElementById('mobileDropdown'),document.getElementById('mobileBrowserDropdown'))">
									<option value="Android">Android</option>
									<option value="iOS">iOS</option>
								</select>
							</div>
							<div class="col-sm-3">
								<select id="mobileDropdown" class="form-control">
								</select>
							</div>
						</tr>
						<tr>
							<div class="col-sm-3">
								<select id="mobileBrowserDropdown" class="form-control">
								</select>
							</div>
							<div id="addBrowserButton">
								<input onclick="addingMobile();" type="button"
									style="border-radius: 6px; font-size: 12px; line-height: 1.43; padding: 7px 12px; color: #fff; background-color: #5CB85C; border-color: #5CB85C;"
									name="Add Device" value="Add Device" />
							</div>
						</tr>
					</table>
				</div>
			</div>
			<div style="padding-left: 170px;"></div>
		</div>
	</div>
	<div class="panel panel-default" id="tabletSelectionDivId"
		style="display: none;">
		<div class="panel-heading"
			style="background-color: #E5E5E5 !important;" id="">
			<font face="verdana" size="5px" color="rgb(82, 80, 80)">Tablet
				Execution</font>
		</div>
		<div class="panel-body" style=""
			id="PanelBod_${testCase.referenceObject.testScriptName}">
			<div class="form-group">
				<div id="browserOSMatrix"></div>
				<label class='col-sm-2 control-label' for='testcase'>Tablet
					Device</label>
				<div class='col-sm-10'>
					<table class='table table-bordered' id='operatingSytsemRecordTable'
						style="margin-bottom: 7.5px !important;">
						<tr>
							<div class="col-sm-3">
								<select id="tabletOSDropdown" class="form-control">
									<option value="Android">Android</option>
									<option value="iOS">iOS</option>
								</select>
							</div>
							<div class="col-sm-3">
								<select id="tabletDropdown" class="form-control">
									<option value="Apple iPad 1">Apple iPad 1</option>
									<option value="Samsung Tab">Samsung Tab</option>
									<option value="Amazon Kindle">Amazon Kindle</option>
									<option value="LG Optimus Tab">LG Optimus Tab</option>
								</select>
							</div>
						</tr>
						<tr>
							<div class="col-sm-3">
								<select id="tabletBrowserDropdown" class="form-control">
									<option value="Chrome">Chrome</option>
								</select>
							</div>
						</tr>
						<div id="addBrowserButton">
							<input onclick="addingTablet();" type="button"
								style="border-radius: 6px; font-size: 12px; line-height: 1.43; padding: 7px 12px; color: #fff; background-color: #5CB85C; border-color: #5CB85C;"
								name="Add Device" value="Add Device" />
						</div>
						</tr>
					</table>
				</div>
			</div>
		</div>
	</div>
</c:if>
<c:if test="${executionBean.gridType=='Perfecto'}">
	<div class="panel panel-default" id="perfectoSelectionDivId">
		<div class="panel-heading"
			style="background-color: #E5E5E5 !important;" id="">
			<font face="verdana" size="5px" color="rgb(82, 80, 80)">Perfecto
				Execution</font>
		</div>
		<div class="panel-body" style="">
			<div class="form-group">
				<!-- <div id="browserOSMatrix"></div> -->
				<label class='col-sm-2 control-label'>Mobile Devices </label>
				<div class='col-sm-10'>
					<table class='table table-bordered'
						style="margin-bottom: 7.5px !important;">
						<tr>
							<div class="col-sm-3">
								<select id="perfectoMobileDropdown"
									onchange="populateUdidDropdown(this.value);"
									class="form-control">
									<option value='Select'>Select</option>
									<c:forEach items="${executionBean.perfectoDeviceList}"
										var="perfectoDevice" varStatus="perfectoDeviceCount">
										<option
											value='${perfectoDevice.deviceOs}:${perfectoDevice.deviceName}'>${perfectoDevice.deviceName}</option>
									</c:forEach>
								</select>
							</div>

							<div class="col-sm-3" id="udidDiv" style="display: none;">
								<select id="perfectoMobileUdidDropdown"
									name="perfectoMobileUdidDropdown" class="form-control">
								</select>
							</div>
						</tr>

						<tr>
							<div id="addBrowserButton">
								<input onclick="addingPerfectoMobile();" type="button"
									style="border-radius: 6px; font-size: 12px; line-height: 1.43; padding: 7px 12px; color: #fff; background-color: #5CB85C; border-color: #5CB85C;"
									name="Add Device" value="Add Device" />
							</div>
						</tr>
					</table>
				</div>
			</div>
			<div style="padding-left: 170px;"></div>
		</div>
	</div>
</c:if>

<div id="selectedBrowserParentId" class="form-group">
	<!--<label class='col-sm-2 control-label' id="selectedBrowserLabelId"
		style="display: none; padding-top: 20px;">Browsers</label>-->
	<div class='col-sm-10' id="displayDiv"
		style="width: 100% !important; padding-left: 2.5% !important; padding-right: 2.5% !important;"></div>
</div>

<div class="panel panel-default" id="deleteOptionDivId"
	style="display: none;">
	<input onclick="deleteOption();" type="button"
		class="btn btn-lg btn-success btn-block" id="saveExcelChangesButtonId"
		name="Delete All Browser(s)" value="Delete All Browser(s)">
</div>

<div id="middle-wrapper-alm" class="container content"
	style="display: none; color: #FFF; left: 0px; bottom: 0px; width: 100%; height: 100%; padding: 5px; margin-left: 0; margin-top: 0; display: none; opacity: 5; background-color: rgba(0, 0, 0, 0.65); text-overflow: ellipsis; z-index: 1000; position: fixed; overflow: scroll;">
	<div class="close_box"
		style="cursor: pointer; position: absolute; right: 20px; top: 20px;">
		<font style="font-size: 25px;">X</font>
	</div>
	<div class="panel panel-default"
		style="width: 95%; position: relative; display: inline-block; width: 80% !important; float: left; left: 12.5% !important; top: 15% !important;"
		id="almDetailsDivId"></div>
</div>

<div id="middle-wrapper-testcase_order" class="container content"
	style="display: none; color: #FFF; left: 0px; bottom: 0px; width: 100%; height: 100%; padding: 5px; margin-left: 0; margin-top: 0; display: none; opacity: 5; background-color: rgba(0, 0, 0, 0.65); text-overflow: ellipsis; z-index: 1000; position: fixed; overflow: scroll;">
	<div class="close_box"
		style="cursor: pointer; position: absolute; right: 20px; top: 20px;">
		<font style="font-size: 25px;">X</font>
	</div>
	<div class="panel panel-default"
		style="width: 95%; position: relative; display: inline-block; width: 80% !important; float: left; left: 12.5% !important; top: 15% !important;"
		id="testcaseOrderId"></div>
</div>

<input type="hidden" name="gridTypeHiddenFieldName"
	id="gridTypeHiddenFieldId" value="${executionBean.gridType}">

