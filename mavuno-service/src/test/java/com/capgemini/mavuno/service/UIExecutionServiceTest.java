package com.capgemini.mavuno.service;

import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Future;

import org.easymock.EasyMock;
import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Ignore;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.powermock.api.easymock.PowerMock;
import org.powermock.api.mockito.PowerMockito;
import org.powermock.core.classloader.annotations.PrepareForTest;
import org.powermock.modules.junit4.PowerMockRunner;
import org.springframework.context.ApplicationContext;
import org.springframework.core.io.Resource;
import org.springframework.scheduling.annotation.AsyncResult;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import com.capgemini.ip.mavuno.persistence.entity.Batch;
import com.capgemini.ip.mavuno.persistence.entity.Execution;
import com.capgemini.ip.mavuno.service.bean.executor.ExecutionBean;
import com.capgemini.ip.mavuno.service.bean.executor.SelectedBrowserOS;
import com.capgemini.ip.mavuno.service.bean.executor.SingleThreadExecutionBean;
import com.capgemini.ip.mavuno.service.bean.executor.UITestCaseSuit;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.service.dom.DomSanitizer;
import com.capgemini.ip.mavuno.service.email.EmailNotificationService;
import com.capgemini.ip.mavuno.service.execution.BatchExecutionBO;
import com.capgemini.ip.mavuno.service.execution.impl.UIExecutionService;
import com.capgemini.ip.mavuno.service.executor.Executor;
import com.capgemini.ip.mavuno.service.executor.ExecutorFactory;
import com.capgemini.ip.mavuno.utilities.ApplicationContextProvider;
import com.capgemini.ip.mavuno.utilities.UIHTMLReportWriter;
import com.google.common.base.Charsets;
import com.google.common.io.Files;

@Ignore
@RunWith(PowerMockRunner.class)
@PrepareForTest({Files.class, UIExecutionService.class, System.class})
public class UIExecutionServiceTest {

    private DomSanitizer domSanitizer;
    private BatchExecutionBO batchExecutionBO;
    private ExecutionBean executionBean;
    private UIExecutionService uiExecutionService;
    private ApplicationContextProvider applicationContextProvider;
    private ApplicationContext applicationContext;
    private Resource resource;
    private String selectedUrlsValues[];
    private File file;
    private Files files;
    private Batch batch;
    private UITestCaseSuit uiTestCaseSuit, uiTestCaseSuit2;
    private SelectedBrowserOS selectedBrowserOS;
    private Execution execution;
    private ExecutorFactory executorFactory;
    private SingleThreadExecutionBean singleThreadExecutionBean;
    private ThreadPoolTaskExecutor taskExecutor;
    private Executor executor;
    List<UITestCaseSuit> uITestCaseSuitList = new ArrayList<UITestCaseSuit>();
    List<String> testCaseList = new ArrayList<String>();
    JSONObject jo, jo1, mainObj;
    JSONArray ja, ja1;
    List<SelectedBrowserOS> listSelectedBrowserOS = new ArrayList<SelectedBrowserOS>();
    Set<Execution> batchTest = new HashSet<Execution>();
    private Future<Object> future;
    private UIHTMLReportWriter uiHTMLReportWriter;
    private final Long t = 10L;
    private AsyncResult<String> async, asyncV;


    EmailNotificationService emailNotificationService;

    // private WaittimeConfigDAO waittimeConfigDAO;
    // private WaittimeConfig waittimeConfig;
    // private UserDAO userDAO;
    // private User user, adminUser;


    @Before
    public void setUp() throws Exception {
        batchExecutionBO = EasyMock.createMock(BatchExecutionBO.class);
        applicationContextProvider = EasyMock.createMock(ApplicationContextProvider.class);
        applicationContext = EasyMock.createMock(ApplicationContext.class);
        resource = EasyMock.createMock(Resource.class);
        file = EasyMock.createMock(File.class);
        files = PowerMockito.mock(Files.class);
        batchExecutionBO = EasyMock.createMock(BatchExecutionBO.class);
        domSanitizer = EasyMock.createMock(DomSanitizer.class);
        executorFactory = EasyMock.createMock(ExecutorFactory.class);
        singleThreadExecutionBean = new SingleThreadExecutionBean();
        executor = EasyMock.createMock(Executor.class);
        taskExecutor = EasyMock.createMock(ThreadPoolTaskExecutor.class);
        future = EasyMock.createMock(Future.class);
        uiHTMLReportWriter = PowerMock.createMock(UIHTMLReportWriter.class);
        async = PowerMock.createMock(AsyncResult.class);

        /*
         * userDAO = EasyMock.createMock(UserDAO.class); waittimeConfigDAO =
         * EasyMock.createMock(WaittimeConfigDAO.class);
         */
        emailNotificationService = EasyMock.createMock(EmailNotificationService.class);

        testCaseList.add("1");
        testCaseList.add("2");
        testCaseList.add("3");

        uiTestCaseSuit = new UITestCaseSuit();
        uiTestCaseSuit.setId(1);
        uiTestCaseSuit.setWaitTime("10");
        uiTestCaseSuit.setTestDescription("testDesc1");

        uiTestCaseSuit2 = new UITestCaseSuit();
        uiTestCaseSuit2.setId(2);
        uiTestCaseSuit2.setWaitTime("20");
        uiTestCaseSuit.setTestDescription("testDesc2");

        uITestCaseSuitList.add(uiTestCaseSuit);
        uITestCaseSuitList.add(uiTestCaseSuit2);

        jo = new JSONObject();
        jo1 = new JSONObject();
        mainObj = new JSONObject();
        ja = new JSONArray();
        ja1 = new JSONArray();

        jo.put("firstName", "A1");
        jo.put("lastName", "J1");

        jo1.put("firstName", "A2");
        jo1.put("lastName", "J2");

        ja.put(jo);
        ja1.put(jo1);

        mainObj.put("referenceList", ja);
        mainObj.put("LstDomMatch", ja1);

        selectedBrowserOS = new SelectedBrowserOS();
        selectedBrowserOS.setExecutionId(1);
        selectedBrowserOS.setBroswerVersion("12");
        selectedBrowserOS.setOperatingSystem("WINDOWS8");
        selectedBrowserOS.setSelectedBroswer("CHROME");
        listSelectedBrowserOS.add(selectedBrowserOS);

        batch = new Batch();
        execution = new Execution();
        execution.setTestScriptName("1");
        execution.setOs("WINDOWS8");
        execution.setBrowser("CHROME-32");
        execution.setExecutionId(1);
        execution.setRefExeInd(false);
        batchTest.add(execution);
        batch.setBatchTest(batchTest);

        uiExecutionService = new UIExecutionService();
        executionBean = new ExecutionBean();
        executionBean.setSelectedURLMapValues("selectedURLMapValues");
        executionBean.setuITestCaseSuitList(uITestCaseSuitList);
        executionBean.setTestCaseList(testCaseList);
        executionBean.setHost("host");
        executionBean.setReferenceBrowser("refBrowser");
        executionBean.setReferenceOS("refOS");
        executionBean.setWidth(10);
        executionBean.setHeight(20);
        executionBean.setReferenceBrowserVersion(12);
        executionBean.setUploadPath("uploadPath");
        executionBean.setBatchName("batchName");
        executionBean.setUserName("userName");
        executionBean.setFormFatcor("128");
        executionBean.setExecutionMatrixForEachTest(listSelectedBrowserOS);

        uiExecutionService.setBatchExecutionBO(batchExecutionBO);
        uiExecutionService.setApplicationContextProvider(applicationContextProvider);
        uiExecutionService.setDomSanitizer(domSanitizer);
        uiExecutionService.setExecutorFactory(executorFactory);
        uiExecutionService.setTaskExecutor(taskExecutor);
        uiExecutionService.setEmailNotificationService(emailNotificationService);
        /*
         * uiExecutionService.setWaittimeConfigDAO(waittimeConfigDAO);
         * uiExecutionService.setUserDAO(userDAO);
         * 
         * user = new User(); adminUser = new User(); adminUser.setId(1L);
         * waittimeConfig = new WaittimeConfig();
         * waittimeConfig.setEmailIndicator(true);
         */
        asyncV = new AsyncResult<String>("Complete");
    }

    @Test
    public void testExecutionService() throws Throwable {

        EasyMock.expect(batchExecutionBO.insertBatchDetails(executionBean, KeyConstants.TEST_SCRIPT_TYPE_UI)).andReturn(1)
            .anyTimes();

        EasyMock.expect(applicationContextProvider.getApplicationContext()).andReturn(applicationContext).anyTimes();

        EasyMock.expect(applicationContext.getResource("classpath:com/capgemini/ip/mavuno/scripts/domExtractor.js")).andReturn(
            resource);

        EasyMock.expect(resource.getFile()).andReturn(file).anyTimes();

        PowerMockito.mockStatic(Files.class);

        PowerMockito.when(files.toString(file, Charsets.UTF_8)).thenReturn("injectionScript");

        EasyMock.expect(applicationContext.getResource("classpath:com/capgemini/ip/mavuno/templates")).andReturn(resource);

        EasyMock.expect(file.getAbsolutePath()).andReturn("AbsolutePath");


        EasyMock.expect(applicationContext.getResource("classpath:com/capgemini/ip/mavuno/scripts/disableScrollBars.js"))
            .andReturn(resource);

        PowerMockito.when(files.toString(file, Charsets.UTF_8)).thenReturn("scroll_script");

        EasyMock.expect(batchExecutionBO.updateStatusForTargetTestScript(1, "1", KeyConstants.EXECUTION_INITIALIZED))
            .andReturn(true).anyTimes();

        EasyMock.expect(
            domSanitizer.getReferenceDOM(executionBean.getHost(), executionBean.getReferenceBrowser(), "UI",
                "selectedURLMapValues", "10", executionBean.getReferenceOS(), executionBean.getWidth(), executionBean.getHeight(),
                executionBean.getReferenceBrowserVersion() != -1 ? String.valueOf(executionBean.getReferenceBrowserVersion())
                    : null, executionBean.getUploadPath(), executionBean.getUserName(), "1", "scroll_script", executionBean
                    .getBatchName(), "scroll_script", 1,null)).andReturn(mainObj);

        EasyMock.expect(batchExecutionBO.getBatchTestScriptDetail(1)).andReturn(batch);

        EasyMock.expect(
            executorFactory.getExecutor(EasyMock.anyString(), EasyMock.anyObject(SingleThreadExecutionBean.class),
                EasyMock.anyString(), EasyMock.anyString())).andReturn(executor);

        EasyMock.expect(
            batchExecutionBO.updateTestScriptStatus(EasyMock.anyObject(SingleThreadExecutionBean.class), EasyMock.anyString()))
            .andReturn(true);

        EasyMock.expect((Future<Object>) taskExecutor.submit(EasyMock.anyObject(Executor.class))).andReturn(future);

        PowerMock.expectNew(UIHTMLReportWriter.class).andReturn(uiHTMLReportWriter).anyTimes();

        PowerMockito.mockStatic(System.class);

        PowerMockito.when(System.currentTimeMillis()).thenReturn(t);

        uiHTMLReportWriter.writeHTMLReport(EasyMock.anyString(), EasyMock.anyObject(List.class), EasyMock.anyLong(),
            EasyMock.anyLong(), EasyMock.anyString(), EasyMock.anyString(), EasyMock.anyString(), EasyMock.anyString(),
            EasyMock.anyString(), EasyMock.anyString(), EasyMock.anyString(), EasyMock.anyString(), EasyMock.anyString(),
            EasyMock.anyString(), EasyMock.anyString());

        PowerMock.expectLastCall();

        EasyMock.expect(
            batchExecutionBO.updateBatchTestDetailStatus(EasyMock.anyInt(), EasyMock.anyString(), EasyMock.anyBoolean()))
            .andReturn("Y");

        uiHTMLReportWriter.writeUIBatchSummary(EasyMock.anyObject(List.class), EasyMock.anyString(),
            EasyMock.anyObject(List.class), EasyMock.anyString(), EasyMock.anyString(), EasyMock.anyString(),
            EasyMock.anyObject(ExecutionBean.class));

        PowerMock.expectLastCall();

        /*
         * EasyMock.expect(userDAO.getUserByUsername("userName")).andReturn(user
         * ); EasyMock.expect(userDAO.getAdminUser(user)).andReturn(adminUser);
         * EasyMock.expect(waittimeConfigDAO.getWaittimeConfig(1L)).andReturn(
         * waittimeConfig); // emailNotificationService.sendEmail(1);
         * EasyMock.expectLastCall();
         */
        emailNotificationService.sendEmail(executionBean);

        PowerMock.expectNew(AsyncResult.class, "Complete").andReturn(asyncV);

        EasyMock.replay(batchExecutionBO, applicationContextProvider, applicationContext, resource, file, domSanitizer,
            executorFactory, taskExecutor);


        PowerMock.replay(uiHTMLReportWriter, UIHTMLReportWriter.class);

        PowerMock.replay(async, AsyncResult.class);

        uiExecutionService.executeBatchTest(executionBean);

        EasyMock.verify(batchExecutionBO, applicationContextProvider, applicationContext, resource, file, domSanitizer,
            executorFactory, taskExecutor);

        PowerMock.verify(uiHTMLReportWriter, UIHTMLReportWriter.class);

        PowerMock.verify(async, AsyncResult.class);

        Assert.assertNotNull(asyncV);
        Assert.assertEquals(asyncV.get(), "Complete");
    }
}
