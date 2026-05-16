<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div>


	<label class="col-sm-2 control-label">URl Lists </label>
	<div class="col-sm-10">
	<c:forEach items="${executionBean.uiTestCaseSuitHolderList}"
					var="uiTestCaseSuitHolderListObj" varStatus="theCount">
	
	<label class="col-sm-2 control-label">${uiTestCaseSuitHolderListObj.excelSheetName}URls</label>
		<table class="table table-bordered" id="recordTable">
			<thead>
				<tr>
					<th colspan="2">Test Description</th>
					<th colspan="6">URL</th>
					<th><input id="selectAllurl" onclick="selectAllURLs();" type="checkbox" class="css-checkbox" /> Select </th>
				</tr>
			</thead>
			<tbody>
				<c:forEach items="${uiTestCaseSuitHolderListObj.uiTestCaseSuitList}"
					var="uITestCaseSuitList" varStatus="theCount">
					<tr>
						<td colspan="2">${uITestCaseSuitList.testDescription}</td>
						<td colspan="6">${uITestCaseSuitList.url}</td>
						<td><input type="checkbox"
							name="mavuno_urlname" value="${uiTestCaseSuitHolderListObj.excelSheetName}###${uITestCaseSuitList.url}"
							id="${uiTestCaseSuitHolderListObj.excelSheetName}---ENS---${uITestCaseSuitList.id}" onclick="selectTestURL(this.id, this.value);" class="css-checkbox" /> <label
							for="${uITestCaseSuitList.id}" class="css-label">&nbsp;</label></td>
					</tr>
				</c:forEach>
			</tbody>
		</table>
		
		<input type="hidden" id="hiddenBrowserMatrixData" value="${executionBean.htmlChunk}"/>
		<input type="hidden" id="hiddenBatchName" value="${executionBean.batchName}"/> 
	</c:forEach>
	 <div>
		 <label id ="testNumbers" value="blank" style="color:green; font-size: 15px;" ></label>
		 </div>
	</div>
</div>


<div class="form-group">
	<div id="browserOSMatrix"></div>
	<div>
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
							<div id='operatingSystemDiv-${oSBrowserBeanObj.osName}'
								name='${oSBrowserBeanObj.osName}'
								onclick='javascript:showBrowserOption(this.id);'>
								<img src='${oSBrowserBeanObj.imgName}' height="16px"
									width="16px" alt="" /> &nbsp;&nbsp;${oSBrowserBeanObj.osName}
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
			<table class='table table-borderedmodified' id='broswerOptionTableId'
				style="margin-bottom: 8px !important;">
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
								<tr id='browserVersionRow-${oSBrowserBeanObj.osName}-${browBeanObj.browserName}'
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
					style="margin-top: 15px; border-radius: 6px; font-size: 12px; line-height: 1.43; padding: 7px 12px; color: #fff; background-color: #5CB85C; border-color: #5CB85C;"
					name="Add Browser" value="Add Browser" />
			</div>

		</div>
	</div>
	<br>
</div>

<div id="selectedBrowserParentId" class="form-group">
	<label class='col-sm-2 control-label' id="selectedBrowserLabelId"
		style="display: none; padding-top: 20px;">Browsers</label>
	<div class='col-sm-10' id="displayDiv"></div>
</div>

<div class="panel panel-default" id="deleteOptionDivId" style="display: none;padding:1.5%;padding-right:1.5%;border:0px !important;margin-bottom:0px !important;">
	 <input onclick="deleteOption();" type="button"
							class="btn btn-lg btn-success btn-block"
							id="saveExcelChangesButtonId" name="Delete All Browser(s)"
							value="Delete All Browser(s)">
</div>








