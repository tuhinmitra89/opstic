<!DOCTYPE html>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<html>
<head>
<meta charset="UTF-8">
<link rel="shortcut icon"
	href="resources/images/capgemini_trademark.png">
<title>OPTIK Automation Tool</title>
<%@ page session="true"%>
<meta name="description" content="" />
<meta name="keywords" content="Cross Browser Automation Tool" />

<link href="resources/css/multiple-select.css" rel="stylesheet" />
<!-- Page styles -->
<link type='text/css' href='resources/css/demo.css' rel='stylesheet'
	media='screen' />
<!-- Contact Form CSS files -->
<link type='text/css' href='resources/css/basic.css' rel='stylesheet'
	media='screen' />
<link href="resources/css/bootstrap/css/bootstrap.css" rel="stylesheet">
<script src="resources/js/jquery.js"></script>
<script src="resources/js/html5shiv.js"></script>
<script src="resources/js/execution.js"></script>

<link href="resources/css/style.css" rel="stylesheet" type="text/css" />
<!-- <script src="resources/media/js/jquery.dataTables.js"></script> -->
<script src="resources/js/bootstrap/js/bootstrap.min.js"></script>
<script type="text/javascript" src="resources/js/functionalExecution.js"></script>
<script>
	function hideUploadDiv(id) {
		id = "execution_" + id;
		var uploadDiv = document.getElementById(id);
		if (uploadDiv.style.display == "none") {
			uploadDiv.style.display = "block";
		} else {
			uploadDiv.style.display = "none";
		}
	}
</script>
</head>
<body>
	<div class="main-container execution-page">
		<div class="header">
			<div class="sub-header-top">
				<div class="container">
					<span>Next Generation Digital Testing Solution | Hello
						${sessionScope.authenticated_user}</span> <b><span class="logoutSpan"><a
							href="viewResetPassword" style="color: #45BF4F;">Change
								Password</a>&nbsp;&nbsp;&nbsp;&nbsp;<a href="processLogOut"
							style="color: #45BF4F;">Logout</a></span></b>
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
						<li><a href="newRecording">Recording</a></li>
						<li><a href="#">Execution</a>
							<ul class="navbar-submenu">
								<li><a href="execution">Functional Execution</a></li>
								<li><a href="executionUI">UI Execution</a></li>
								<li><a href="executionFunctionalUI">Functional UI
										Execution</a></li>
								<li><a href="benchmarkExecution">Benchmark Execution</a></li>
							</ul></li>
						<li class="active"><a href="results">Dashboard</a></li>
						<li><a href="settings">Settings</a></li>
						<li><a href="help">Help</a></li>
						<li><img src="resources/images/logo.png"></li>
					</ul>
					<div style="clear: both"></div>
				</div>
			</div>
		</div>
		<div id="middle-wrapper" class="container content">
			<div class="panel panel-default">
				<div class="panel-heading"
					style="background-color: #f5f5f5 !important;">

					<c:choose>
						<c:when test="${benchMarkBatchBean.isParentNeeded eq 'Yes'}">
							<font color="#2a6496" face="verdana" size="5px">BENCHMARK
								EXECUTION COMPARISON</font>
						</c:when>
						<c:otherwise>
							<font color="#2a6496" face="verdana" size="5px">FUNCTIONAL
								UI EXECUTION COMPARISON</font>
						</c:otherwise>
					</c:choose>

				</div>

				<div class="panel-body">
					<div style="width: 100%; padding-left: 1%; padding-top: 1%;"
						class="comparisonDiv">
						<div style="width: 99%;">
							<table border="1" style="width: 100%;">
								<tbody>
									<tr>
										<c:choose>
											<c:when test="${benchMarkBatchBean.isParentNeeded eq 'Yes'}">
												<td
													style="padding: 2px; padding-left: 7px; background-color: #E6E6FA">
													<font style="size: 2px;"><b>BATCH CATEGORY</b></font>
												</td>
											</c:when>
											<c:otherwise>
												<td
													style="padding: 2px; padding-left: 7px; background-color: #E6E6FA">
													<font style="size: 2px;"><b>EXECUTION CATEGORY</b></font>
												</td>
											</c:otherwise>
										</c:choose>

										<c:choose>
											<c:when test="${benchMarkBatchBean.isParentNeeded eq 'Yes'}">
												<td style="padding: 2px; padding-left: 7px;"><font
													style="size: 2px;"><b>CURRENT</b></font></td>
												<td style="padding: 2px; padding-left: 7px;"><font
													style="size: 2px;"><b>PARENT</b></font></td>
											</c:when>
											<c:otherwise>
												<td style="padding: 2px; padding-left: 7px;"><font
													style="size: 2px;"><b>TARGET</b></font></td>
											</c:otherwise>
										</c:choose>

									</tr>
									<tr>
										<td
											style="padding: 2px; padding-left: 7px; background-color: #E6E6FA">
											<font style="size: 2px;"><b>Batch Name</b></font>
										</td>
										<c:choose>
											<c:when test="${benchMarkBatchBean.isParentNeeded eq 'Yes'}">
												<td style="padding: 2px; padding-left: 7px;"><font
													style="size: 2px;"><b>${benchMarkBatchBean.batchName}</b></font></td>
												<td style="padding: 2px; padding-left: 7px;"><font
													style="size: 2px;"><b>${benchMarkBatchBean.parentBatchName}</b></font></td>
											</c:when>
											<c:otherwise>
												<td style="padding: 2px; padding-left: 7px;"><font
													style="size: 2px;"><b>${benchMarkBatchBean.batchName}</b></font></td>

											</c:otherwise>
										</c:choose>

									</tr>

									<tr>
										<td
											style="padding: 2px; padding-left: 7px; background-color: #E6E6FA">
											<font style="size: 2px;"><b>Status</b></font>
										</td>
										<c:choose>
											<c:when test="${benchMarkBatchBean.isParentNeeded eq 'Yes'}">
												<td style="padding: 2px; padding-left: 7px;"><font
													style="size: 2px;"><b>${benchMarkBatchBean.batchStatus}</b></font></td>
												<td style="padding: 2px; padding-left: 7px;"><font
													style="size: 2px;"><b>${benchMarkBatchBean.parentBatchStatus}</b></font></td>
											</c:when>
											<c:otherwise>
												<td style="padding: 2px; padding-left: 7px;"><font
													style="size: 2px;"><b>${benchMarkBatchBean.batchStatus}</b></font></td>

											</c:otherwise>
										</c:choose>

									</tr>
									<tr>
										<td
											style="padding: 2px; padding-left: 7px; background-color: #E6E6FA">
											<font style="size: 2px;"><b>Host Url</b></font>
										</td>
										<c:choose>
											<c:when test="${benchMarkBatchBean.isParentNeeded eq 'Yes'}">
												<td style="padding: 2px; padding-left: 7px;"><font
													style="size: 2px;"><b>${benchMarkBatchBean.host}</b></font></td>
												<td style="padding: 2px; padding-left: 7px;"><font
													style="size: 2px;"><b>${benchMarkBatchBean.parentHost}</b></font></td>
											</c:when>
											<c:otherwise>
												<td style="padding: 2px; padding-left: 7px;"><font
													style="size: 2px;"><b>${benchMarkBatchBean.host}</b></font></td>

											</c:otherwise>
										</c:choose>

									</tr>
									<tr>
										<td
											style="padding: 2px; padding-left: 7px; background-color: #E6E6FA">
											<font style="size: 2px;"><b>Start Time</b></font>
										</td>
										<c:choose>
											<c:when test="${benchMarkBatchBean.isParentNeeded eq 'Yes'}">
												<td style="padding: 2px; padding-left: 7px;"><font
													style="size: 2px;"><b>${benchMarkBatchBean.startTime}</b></font></td>
												<td style="padding: 2px; padding-left: 7px;"><font
													style="size: 2px;"><b>${benchMarkBatchBean.parentStartTime}</b></font></td>
											</c:when>
											<c:otherwise>
												<td style="padding: 2px; padding-left: 7px;"><font
													style="size: 2px;"><b>${benchMarkBatchBean.startTime}</b></font></td>

											</c:otherwise>
										</c:choose>

									</tr>
									<tr>
										<td
											style="padding: 2px; padding-left: 7px; background-color: #E6E6FA">
											<font style="size: 2px;"><b>End Time</b></font>
										</td>
										<c:choose>
											<c:when test="${benchMarkBatchBean.isParentNeeded eq 'Yes'}">
												<td style="padding: 2px; padding-left: 7px;"><font
													style="size: 2px;"><b>${benchMarkBatchBean.endTime}</b></font></td>
												<td style="padding: 2px; padding-left: 7px;"><font
													style="size: 2px;"><b>${benchMarkBatchBean.parentEndTime}</b></font></td>
											</c:when>
											<c:otherwise>
												<td style="padding: 2px; padding-left: 7px;"><font
													style="size: 2px;"><b>${benchMarkBatchBean.endTime}</b></font></td>


											</c:otherwise>
										</c:choose>
									</tr>
								</tbody>
							</table>
						</div>
					</div>
				</div>
			</div>



			<%-- <c:forEach items="${benchMarkTestCaseBean.benchMarkTestCaseBeanList}" var="benchMarkTestCaseBean" varStatus="benchMarkTestCaseBeanCounter"> --%>
			<c:forEach items="${benchMarkBatchBean.benchMarkTestCaseBeanList}"
				var="benchMarkTestCaseBean" varStatus="benchMarkTestCaseBeanCounter">

				<hr size="30px"
					style="border-color: black; background-color: black;">
				<p align="center">
					<font size="5px"><b>${benchMarkTestCaseBean.testCaseName}</b></font>
				</p>


				<c:forEach items="${benchMarkTestCaseBean.benchmarkExecutionBeans}"
					var="benchmarkExecutionBeanObject"
					varStatus="benchmarkExecutionBeansCounter">

					<div class="panel panel-default">
						<div class="panel-heading">
							<table style="width: 100%;">
								<tr>
									<td><font color="#2a6496" face="verdana" size="5px">${benchmarkExecutionBeanObject.browser}</font></td>
									<td><div align="right">
											<img style="cursor: pointer;"
												onclick="javascript:hideUploadDiv(this.id);"
												src="resources/images/details.png" width="25px"
												height="25px"
												id="${benchmarkExecutionBeanObject.executionId}"
												alt="Hide Section">
										</div></td>
								</tr>
							</table>
						</div>

						<div id="execution_${benchmarkExecutionBeanObject.executionId}"
							style="display: none;">
							<div class="panel-body"
								id="executionDetails_${benchmarkExecutionBeanObject.executionId}">
								<div class="form-group">

									<table style="width: 100%;" border="1">
										<tr>
											<td
												style="padding: 2px; padding-left: 7px; background-color: #E6E6FA">
												<font style="size: 2px;"><b>Browser</b></font>
											</td>
											<td style="padding: 2px; padding-left: 7px;"><font
												style="size: 2px;"><b>${benchmarkExecutionBeanObject.browser}</b></font></td>
										</tr>
										<tr>
											<td
												style="padding: 2px; padding-left: 7px; background-color: #E6E6FA">
												<font style="size: 2px;"><b>Operating System</b></font>
											</td>
											<td style="padding: 2px; padding-left: 7px;"><font
												style="size: 2px;"><b>${benchmarkExecutionBeanObject.os}</b></font></td>
										</tr>
										<tr>
											<td
												style="padding: 2px; padding-left: 7px; background-color: #E6E6FA">
												<font style="size: 2px;"><b>Form Factor</b></font>
											</td>
											<td style="padding: 2px; padding-left: 7px;"><font
												style="size: 2px;"><b>${benchmarkExecutionBeanObject.formFactor}</b></font></td>
										</tr>
										<tr>
											<td
												style="padding: 2px; padding-left: 7px; background-color: #E6E6FA">
												<font style="size: 2px;"><b>Execution Status</b></font>
											</td>
											<td style="padding: 2px; padding-left: 7px;"><font
												style="size: 2px;"><b>${benchmarkExecutionBeanObject.exeStatus}</b></font></td>
										</tr>
										<tr>
											<td
												style="padding: 2px; padding-left: 7px; background-color: #E6E6FA">
												<font style="size: 2px;"><b>Start Date</b></font>
											</td>
											<td style="padding: 2px; padding-left: 7px;"><font
												style="size: 2px;"><b>${benchmarkExecutionBeanObject.startDtm}</b></font></td>
										</tr>
										<tr>
											<td
												style="padding: 2px; padding-left: 7px; background-color: #E6E6FA">
												<font style="size: 2px;"><b>End Date</b></font>
											</td>
											<td style="padding: 2px; padding-left: 7px;"><font
												style="size: 2px;"><b>${benchmarkExecutionBeanObject.endDtm}</b></font></td>
										</tr>
										<tr>
											<td
												style="padding: 2px; padding-left: 7px; background-color: #E6E6FA">
												<font style="size: 2px;"><b>Browser Width</b></font>
											</td>
											<td style="padding: 2px; padding-left: 7px;"><font
												style="size: 2px;"><b>${benchmarkExecutionBeanObject.browserWidth}</b></font></td>
										</tr>
										<tr>
											<td
												style="padding: 2px; padding-left: 7px; background-color: #E6E6FA">
												<font style="size: 2px;"><b>Excelsheet Name</b></font>
											</td>
											<td style="padding: 2px; padding-left: 7px;"><font
												style="size: 2px;"><b>${benchmarkExecutionBeanObject.excelSheetName}</b></font></td>
										</tr>
									</table>

								</div>
							</div>

							<c:choose>
								<c:when
									test="${fn:length(benchmarkExecutionBeanObject.benchMarkExeDetailList) gt 0}">
									<div class="panel-body"
										id="executionStepDetails_${benchmarkExecutionBeanObject.executionId}">
										<div style="width: 100%; padding-left: 1%; padding-top: 1%;"
											class="stepComparison_${benchmarkExecutionBeansCounter.index}">
											<div
												style="width: 99%; height: 250px; overflow-y: scroll; border: solid 1px;">
												<table border="1" style="width: 100%;">
													<thead>
														<tr>
															<th
																style="padding: 2px; padding-left: 7px; background-color: #E6E6FA"><p
																	align="center">Step Detail</p></th>
															<th
																style="padding: 2px; padding-left: 7px; background-color: #E6E6FA"><p
																	align="center">KeyWord</p></th>
															<th
																style="padding: 2px; padding-left: 7px; background-color: #E6E6FA"><p
																	align="center">Step Message</p></th>
															<th
																style="padding: 2px; padding-left: 7px; background-color: #E6E6FA">DOM
																DIFF.</th>
															<th
																style="padding: 2px; padding-left: 7px; background-color: #E6E6FA">X-RAY
																PER.</th>
															<th
																style="padding: 2px; padding-left: 7px; background-color: #E6E6FA">TRAN
																PER.</th>
															<c:choose>
																<c:when
																	test="${benchMarkBatchBean.isParentNeeded eq 'Yes'}">
																	<th
																		style="padding: 2px; padding-left: 7px; background-color: #E6E6FA"><p
																			align="center">Parent Status</p></th>
																	<th
																		style="padding: 2px; padding-left: 7px; background-color: #E6E6FA"><p
																			align="center">Current Status</p></th>
																</c:when>
																<c:otherwise>

																	<th
																		style="padding: 2px; padding-left: 7px; background-color: #E6E6FA"><p
																			align="center">Step Status</p></th>
																</c:otherwise>
															</c:choose>
															<th
																style="padding: 2px; padding-left: 7px; background-color: #E6E6FA"><p
																	align="center">UI COMPARISON</p></th>
														</tr>
													</thead>
													<tbody>
														<c:forEach
															items="${benchmarkExecutionBeanObject.benchMarkExeDetailList}"
															var="benchmarkExecutionDetailBean"
															varStatus="benchmarkExecutionDetailBeanCounter">
															<tr>
																<td style="padding: 2px; padding-left: 7px;"><font
																	style="size: 2px;"><b>${benchmarkExecutionDetailBean.stepDescription}
																	</b></font></td>
																<td style="padding: 2px; padding-left: 7px;"><font
																	style="size: 2px;"><b>${benchmarkExecutionDetailBean.keyWord}</b></font></td>
																<td style="padding: 2px; padding-left: 7px;"><font
																	style="size: 2px;"><b>${benchmarkExecutionDetailBean.stepMessage}
																	</b></font></td>
																<td style="padding: 2px; padding-left: 7px;"><font
																	style="size: 2px;"><b>${benchmarkExecutionDetailBean.domDifferences}
																	</b></font></td>
																<td style="padding: 2px; padding-left: 7px;"><font
																	style="size: 2px;"><b>${benchmarkExecutionDetailBean.xrayDifferencePercentage}
																	</b></font></td>
																<td style="padding: 2px; padding-left: 7px;"><font
																	style="size: 2px;"><b>${benchmarkExecutionDetailBean.transitionDifferencePercentage}
																	</b></font></td>
																<c:if
																	test="${benchMarkBatchBean.isParentNeeded eq 'Yes'}">
																	<c:choose>
																		<c:when
																			test="${benchmarkExecutionDetailBean.benchMarkExecutionDetailBeanForParent.stepStatus == 'Pass'}">
																			<td
																				style="padding: 2px; padding-left: 7px; background-color: #01DF01;"><font
																				style="size: 2px;"><b>${benchmarkExecutionDetailBean.benchMarkExecutionDetailBeanForParent.stepStatus}</b></font></td>
																		</c:when>
																		<c:otherwise>
																			<c:choose>
																				<c:when
																					test="${benchmarkExecutionDetailBean.benchMarkExecutionDetailBeanForParent.stepStatus == 'Fail'}">
																					<td
																						style="padding: 2px; padding-left: 7px; background-color: #FE2E2E;"><font
																						style="size: 2px;"><b>${benchmarkExecutionDetailBean.benchMarkExecutionDetailBeanForParent.stepStatus}</b></font></td>
																				</c:when>
																				<c:otherwise>
																					<td
																						style="padding: 2px; padding-left: 7px; background-color: #F7D358;"><font
																						style="size: 2px;"><b>${benchmarkExecutionDetailBean.benchMarkExecutionDetailBeanForParent.stepStatus}</b></font></td>
																				</c:otherwise>
																			</c:choose>
																		</c:otherwise>
																	</c:choose>
																</c:if>

																<c:choose>
																	<c:when
																		test="${benchmarkExecutionDetailBean.stepStatus == 'Pass'}">
																		<td
																			style="padding: 2px; padding-left: 7px; background-color: #01DF01;"><font
																			style="size: 2px;"><b>${benchmarkExecutionDetailBean.stepStatus}</b></font></td>
																	</c:when>
																	<c:otherwise>
																		<c:choose>
																			<c:when
																				test="${benchmarkExecutionDetailBean.stepStatus == 'Fail'}">
																				<td
																					style="padding: 2px; padding-left: 7px; background-color: #FE2E2E;"><font
																					style="size: 2px;"><b>${benchmarkExecutionDetailBean.stepStatus}</b></font></td>
																			</c:when>
																			<c:otherwise>
																				<td
																					style="padding: 2px; padding-left: 7px; background-color: #F7D358;"><font
																					style="size: 2px;"><b>${benchmarkExecutionDetailBean.stepStatus}</b></font></td>
																			</c:otherwise>
																		</c:choose>
																	</c:otherwise>
																</c:choose>


																<%-- <td style="padding: 2px; padding-left: 7px;"><font
															style="size: 2px;"><b>${benchmarkExecutionDetailBean.stepStatus}
															</b></font></td> --%>

																<td style="padding: 2px; padding-left: 7px;"><p
																		align="center">
																		<font style="size: 2px;"><b> <c:choose>
																					<c:when
																						test="${benchmarkExecutionDetailBean.screenShotPath != 'Not Available'}">
																						<a
																							href="showUIComaprison?executionDetailId=${benchmarkExecutionDetailBean.executionDetailsId}"><img
																							src="resources/images/keyword.png" width="40px"
																							height="40px" alt="UIComparison"></a>
																	</c:when>
																					<c:otherwise>
																	N/A
																	</c:otherwise>
																				</c:choose>
																		</b></font>
																	</p></td>
															</tr>
														</c:forEach>
													</tbody>
												</table>
											</div>
										</div>
									</div>
								</c:when>
								<c:otherwise>
									<div class="panel-body"
										id="executionStepDetails_${benchmarkExecutionBeanObject.executionId}">
										<div style="width: 100%; padding-left: 1%; padding-top: 1%;"
											class="stepComparison_${benchmarkExecutionBeansCounter.index}">
											<div
												style="width: 99%; height: 35px; border: solid 1px; background-color: #E6E6FA; align: center;">
												<p align="center">
													<font style="size: 4px;"><b> Either execution is going on or execution for this
															browser could not be executed.</b></font>
												</p>
											</div>
										</div>
									</div>
								</c:otherwise>
							</c:choose>
						</div>
					</div>
				</c:forEach>
			</c:forEach>

		</div>

		<div class="footer">
			<div class="footer-title">
				<p class="text-center">&copy; 2016 Capgemini Company
					Confidential</p>
			</div>
		</div>
	</div>
</body>
</html>