package com.capgemini.ip.mavuno.recorder.ui;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import javax.imageio.ImageIO;
import javax.swing.DefaultCellEditor;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;

import jxl.Workbook;
import jxl.read.biff.BiffException;

import org.apache.log4j.Logger;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.json.JSONException;
import org.json.JSONObject;
import org.openqa.selenium.Alert;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.UnhandledAlertException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.capgemini.ip.mavuno.recorder.driver.InstantiateDriver;
import com.capgemini.ip.mavuno.recorder.enums.EventEnum;
import com.capgemini.ip.mavuno.recorder.execution.bean.MiniRecorderBean;
import com.capgemini.ip.mavuno.recorder.execution.bean.RecordingInformation;
import com.capgemini.ip.mavuno.recorder.execution.bean.StepDetails;
import com.capgemini.ip.mavuno.recorder.utilities.CreateTestCase;
import com.capgemini.ip.mavuno.recorder.utilities.ExcelPrefiller;
import com.capgemini.ip.mavuno.recorder.utilities.ExcelReader;
import com.capgemini.ip.mavuno.recorder.utilities.InsertField;
import com.capgemini.ip.mavuno.recorder.utilities.RecorderConstants;
import com.capgemini.ip.mavuno.recorder.utilities.StartExecution;
import com.capgemini.ip.mavuno.recorder.utilities.StopExecution;
import com.capgemini.ip.mavuno.recorder.utilities.WriteStepsToExcel;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.utilities.DateUtility;


/**
 * The Class RecorderUI.
 *
 * @author tumitra
 */

@SuppressWarnings({ "serial" })
public class RecorderUI extends JFrame {

	/** The Constant logger. */
	private static final Logger logger = Logger.getLogger(RecorderUI.class);

	/** The recording details close browser button. */
	private JButton recordingDetailsCloseBrowserButton;

	/** The mini recorder button. */
	private JButton miniRecorderButton;

	/** The excel back button. */
	private JButton excelBackButton;

	/** The excel button. */
	private JButton excelButton;

	/** The excel button panel. */
	private JPanel excelButtonPanel;

	/** The device combo box. */
	@SuppressWarnings("rawtypes")
	private JComboBox deviceComboBox;

	/** The device icon. */
	private JLabel deviceIcon;

	/** The device label. */
	private JLabel deviceLabel;

	/** The rec info panel. */
	private JPanel recInfoPanel;

	/** The failure check box. */
	private JCheckBox failureCheckBox;

	/** The button panel. */
	private JPanel buttonPanel;

	/** The script info panel. */
	private JPanel scriptInfoPanel;

	/** The j tabbed pane1. */
	private JTabbedPane mainTabPane;

	/** The heading panel. */
	private JPanel headingPanel;

	/** The instruction panel. */
	private JPanel instructionPanel;

	/** The master failure check. */
	private JCheckBox masterFailureCheck;

	/** The master ui check. */
	private JCheckBox masterUICheck;

	/** The j label5. */
	private JLabel jLabel5;

	/** The first lable. */
	private JLabel firstLable;

	/** The second label. */
	private JLabel secondLabel;

	/** The third label. */
	private JLabel thirdLabel;

	/** The fourth label. */
	private JLabel fourthLabel;

	/** The fifth label. */
	private JLabel fifthLabel;

	/** The sixth label. */
	private JLabel sixthLabel;

	/** The seventh label. */
	private JLabel seventhLabel;

	/** The eigth label. */
	private JLabel eigthLabel;

	/** The ninth label. */
	private JLabel ninthLabel;

	/** The tenth label. */
	private JLabel tenthLabel;

	/** The eleventh label. */
	private JLabel eleventhLabel;

	/** The twl label. */
	private JLabel twlLabel;

	/** The instructions label. */
	private JLabel instructionsLabel;

	/** The add ele. */
	private JButton addEle;

	/** The browser combo box. */
	@SuppressWarnings("rawtypes")
	private JComboBox browserComboBox;

	/** The browser dimensions. */
	@SuppressWarnings("rawtypes")
	private JComboBox browserDimensions;

	/** The browser dimensions label. */
	private JLabel browserDimensionsLabel;

	/** The child browser. */
	private JButton childBrowser;

	/** The choose file. */
	private JButton chooseFile;

	/** The des label. */
	private JLabel desLabel;

	/** The des txt. */
	private JTextField desTxt;

	/** The id label. */
	private JLabel idLabel;

	/** The id txt. */
	private JTextField idTxt;

	/** The item to be paste label. */
	private JLabel itemToBePasteLabel;

	/** The item to be paste. */
	@SuppressWarnings("rawtypes")
	private JComboBox itemToBePaste;

	/** The j panel1. */
	private JPanel recDetailsPanel;

	/** The j scroll pane1. */
	private JScrollPane jScrollPane1;

	/** The j scroll pane2. */
	private JScrollPane jScrollPane2;

	/** The j scroll pane3. */
	private JScrollPane jScrollPane3;

	/** The j scroll pane4. */
	private JScrollPane jScrollPane4;

	/** The j scroll pane5. */
	private JScrollPane recExcelScrollPanel;

	/** The js check box. */
	private JCheckBox jsCheckBox;

	/** The js text area. */
	private JTextArea jsTextArea;

	/** The mavuno label. */
	private JLabel mavunoLabel;

	/** The name label. */
	private JLabel nameLabel;

	/** The name txt. */
	private JTextField nameTxt;

	/** The navigation button. */
	private JButton navigationButton;

	/** The open browser. */
	private JButton openBrowser;

	/** The os combo box. */
	@SuppressWarnings("rawtypes")
	private JComboBox osComboBox;

	/** The os label. */
	private JLabel osLabel;

	/** The parent browser. */
	private JButton parentBrowser;

	/** The path label. */
	private JLabel pathLabel;

	/** The path txt. */
	private JTextField pathTxt;

	/** The process label. */
	private JLabel processLabel;

	/** The process txt. */
	private JTextField processTxt;

	/** The ref browser label. */
	private JLabel refBrowserLabel;

	/** The select tag. */
	private JLabel selectTag;

	/** The select tagcombo. */
	@SuppressWarnings("rawtypes")
	private JComboBox selectTagcombo;

	/** The start spy. */
	private JButton startSpy;

	/** The step ui check. */
	private JCheckBox stepUICheck;

	/** The alert checkbox. */
	private JCheckBox alertCheckbox;

	/** The stepdes label. */
	private JLabel stepdesLabel;

	/** The stepdescription text. */
	private JTextArea stepdescriptionText;

	/** The stop spy. */
	private JButton stopSpy;

	/** The tag label. */
	private JLabel tagLabel;

	/** The tag txt. */
	private JTextField tagTxt;

	/** The tester label. */
	private JLabel testerLabel;

	/** The tester txt. */
	private JTextField testerTxt;

	/** The url label. */
	private JLabel urlLabel;

	/** The url txt. */
	private JTextField urlTxt;

	/** The value clicked text. */
	private JTextArea valueClickedText;

	/** The value label. */
	private JLabel valueLabel;

	/** The wait combo box. */
	@SuppressWarnings("rawtypes")
	private JComboBox waitComboBox;

	/** The wait label. */
	private JLabel waitLabel;

	/** The xpath label. */
	private JLabel xpathLabel;

	/** The xpath txt. */
	private JTextArea xpathTxt;

	/** The sceenShot txt. */
	private JCheckBox screenShotCheckBox;

	/** The os img label. */
	private JLabel osImgLabel;

	/** The browser img label. */
	private JLabel browserImgLabel;

	/** The dimension img label. */
	private JLabel dimensionImgLabel;

	/** The capgemini logo lable. */
	private JLabel capgeminiLogoLable;

	/** The testing coe lable. */
	private JLabel testingCOELable;

	/** The j scroll pane6. */
	private JScrollPane jScrollPane6;

	/** The close browser ri. */
	private JButton closeBrowserRI;

	/** The comments input label. */
	private JLabel commentsInputLabel;

	/** The comments input text. */
	private JTextField commentsInputText;

	/** The recording table. */
	private JTable recordingTable;

	/** The selected_browser. */
	private String selectedBrowser;

	/** The selected_ os. */
	private String selectedOS = null;

	/** The selected_ tag. */
	private String selectedTag = null;

	/** The dimensions. */
	private String dimensions = null;

	/** The height. */
	private int height = 0;

	/** The width. */
	private int width = 0;

	/** The child count. */
	private int childCount;

	/** The wait time. */
	private String waitTime;

	/** The driver. */
	private WebDriver driver = null;

	/** The url. */
	private String url = null;

	/** The executor. */
	private ExecutorService executor;

	/** The sr. */
	private StartExecution sr;

	/** The selected_path. */
	@SuppressWarnings("unused")
	private String selectedPath = null;

	/** The testcase_name. */
	private String testcaseName = null;

	/** The element. */
	private JSONObject element = null;

	/** The element list. */
	private List<JSONObject> elementList = new ArrayList<JSONObject>();

	/** The is recording. */
	private boolean isRecording = false;

	/** The is ui check. */
	@SuppressWarnings("unused")
	private String isUICheck;

	/** The is ui check. */
	@SuppressWarnings("unused")
	private String isScreenShotCheck;

	/** The is failure check. */
	@SuppressWarnings("unused")
	private String isFailureCheck;

	/** The previous_window. */
	private final List<String> previousWindow = new ArrayList<String>();

	/** The propagation flag. */
	boolean propagationFlag;

	/** The img_stop. */
	private ImageIcon imgStop = null;

	/** The img_record. */
	private ImageIcon imgRecord = null;

	/** The img_logo. */
	private ImageIcon imgLogo = null;

	/** The img_folder. */
	@SuppressWarnings("unused")
	private ImageIcon imgFolder = null;

	/** The img_browser. */
	private ImageIcon imgBrowser = null;

	/** The img_start. */
	private ImageIcon imgStart = null;

	/** The img_close. */
	private ImageIcon imgClose = null;

	/** The img_navigate. */
	private ImageIcon imgNavigate = null;

	/** The icon img. */
	private ImageIcon iconImg = null;

	/** The img ff. */
	private ImageIcon imgFF = null;

	/** The img chrome. */
	private ImageIcon imgChrome = null;

	/** The img ie. */
	private ImageIcon imgIE = null;

	/** The img win. */
	private ImageIcon imgWin = null;

	/** The img mac. */
	private ImageIcon imgMac = null;

	/** The img linux. */
	private ImageIcon imgLinux = null;

	/** The img desk. */
	private ImageIcon imgDesk = null;

	/** The img middesk. */
	private ImageIcon imgMiddesk = null;

	/** The img lap. */
	private ImageIcon imgLap = null;

	/** The img lap. */
	private ImageIcon capgImg = null;

	/** The img lap. */
	private ImageIcon coeImg = null;

	/** The and img. */
	private ImageIcon andImg = null;

	/** The phn img. */
	private ImageIcon phnImg = null;

	/** The mini recorder flag. */
	public static boolean miniRecorderFlag = false;

	/** The device name. */
	public String deviceName;

	/** The model. */
	private DefaultTableModel model;

	/** The tablepopup menu. */
	private JPopupMenu tablepopupMenu;

	/** The row delete item. */
	private JMenuItem rowDeleteItem;

	/** The model modify. */
	private DefaultTableModel modelModify;

	/** The tablepopup menu modify. */
	private JPopupMenu tablepopupMenuModify;

	/** The row delete item modify. */
	private JMenuItem rowDeleteItemModify;

	/** The excel path label. */
	private JLabel excelPathLabel;

	/** The test case label. */
	private JLabel testCaseLabel;

	/** The excel browse button. */
	private JButton excelBrowseButton;

	/** The excel upload button. */
	private JButton excelUploadButton;

	/** The back modify button. */
	private JButton backModifyButton;

	/** The modify excel button. */
	private JButton modifyExcelButton;

	/** The upload test case button. */
	private JButton uploadTestCaseButton;

	/** The test case combo. */
	@SuppressWarnings("rawtypes")
	private JComboBox testCaseCombo;

	/** The modify test case panel. */
	private JPanel modifyTestCasePanel;

	/** The modify test case table. */
	private JTable modifyTestCaseTable;

	/** The excel path text field. */
	private JTextField excelPathTextField;

	/** The test case combo string. */
	private String testCaseComboString;

	/** The object key label. */
	private JLabel objectKeyLabel;

	/** The Object key text field. */
	private JTextField objectKeyTextField;

	/** The excel mandate label. */
	private JLabel excelMandateLabel;

	/** The url mandate label. */
	private JLabel urlMandateLabel;

	/** The test case mandate label. */
	private JLabel testCaseMandateLabel;

	/** The os mandate label. */
	private JLabel osMandateLabel;

	/** The browser mandate label. */
	private JLabel browserMandateLabel;

	/** The device mandate label. */
	private JLabel deviceMandateLabel;

	/** The comments list label. */
	private JLabel commentsListLabel;

	/** The comments list combo. */
	@SuppressWarnings("rawtypes")
	private JComboBox commentsListCombo;

	/** The comment text. */
	public String commentText;

	/** The auto recording check box. */
	private JCheckBox autoRecordingCheckBox;

	/** The row add item modify. */
	private JMenuItem rowAddItemModify;

	/** The row add item. */
	private JMenuItem rowAddItem;

	/** The row menu. */
	private JMenu rowMenu;

	/** The row menu modify. */
	private JMenu rowMenuModify;

	/** The edit checkbox. */
	private JCheckBox editCheckbox;

	/**
	 * Gets the element list.
	 *
	 * @return the element list
	 */
	public List<JSONObject> getElementList() {
		return elementList;
	}

	/**
	 * Sets the element list.
	 *
	 * @param elementList
	 *            the new element list
	 */
	public void setElementList(final List<JSONObject> elementList) {
		this.elementList = elementList;
	}

	/**
	 * Instantiates a new recorder ui.
	 */
	public RecorderUI() {
		initComponents();
	}

	/**
	 * This method is called from within the constructor to initialize the form.
	 * WARNING: Do NOT modify this code. The content of this method is always
	 * regenerated by the Form Editor.
	 */

	@SuppressWarnings({ "unchecked", "rawtypes" })
	private void initComponents() {

		headingPanel = new JPanel();
		recDetailsPanel = new JPanel();
		miniRecorderButton = new JButton();
		jLabel5 = new JLabel();
		firstLable = new JLabel();
		secondLabel = new JLabel();
		thirdLabel = new JLabel();
		fourthLabel = new JLabel();
		fifthLabel = new JLabel();
		sixthLabel = new JLabel();
		seventhLabel = new JLabel();
		eigthLabel = new JLabel();
		ninthLabel = new JLabel();
		tenthLabel = new JLabel();
		eleventhLabel = new JLabel();
		twlLabel = new JLabel();
		instructionsLabel = new JLabel();
		masterFailureCheck = new JCheckBox();
		masterUICheck = new JCheckBox();
		failureCheckBox = new JCheckBox();
		instructionPanel = new JPanel();
		mavunoLabel = new JLabel();
		capgeminiLogoLable = new JLabel();
		testingCOELable = new JLabel();
		mainTabPane = new JTabbedPane();
		scriptInfoPanel = new JPanel();
		urlLabel = new JLabel();
		processLabel = new JLabel();
		processTxt = new JTextField();
		desLabel = new JLabel();
		testerLabel = new JLabel();
		testerTxt = new JTextField();
		pathLabel = new JLabel();
		pathTxt = new JTextField();
		chooseFile = new JButton();
		refBrowserLabel = new JLabel();
		browserComboBox = new JComboBox();
		browserDimensionsLabel = new JLabel();
		browserDimensions = new JComboBox();
		osLabel = new JLabel();
		osComboBox = new JComboBox();
		buttonPanel = new JPanel();
		openBrowser = new JButton();
		urlTxt = new JTextField();
		desTxt = new JTextField();
		browserImgLabel = new JLabel();
		osImgLabel = new JLabel();
		dimensionImgLabel = new JLabel();
		recInfoPanel = new JPanel();
		stepdesLabel = new JLabel();
		jScrollPane1 = new JScrollPane();
		stepdescriptionText = new JTextArea();
		idLabel = new JLabel();
		idTxt = new JTextField();
		nameLabel = new JLabel();
		nameTxt = new JTextField();
		xpathLabel = new JLabel();
		jScrollPane2 = new JScrollPane();
		xpathTxt = new JTextArea();
		valueLabel = new JLabel();
		jScrollPane3 = new JScrollPane();
		valueClickedText = new JTextArea();
		itemToBePasteLabel = new JLabel();
		itemToBePaste = new JComboBox();
		selectTag = new JLabel();
		selectTagcombo = new JComboBox();
		waitLabel = new JLabel();
		waitComboBox = new JComboBox();
		tagLabel = new JLabel();
		tagTxt = new JTextField();
		jsCheckBox = new JCheckBox();
		jScrollPane4 = new JScrollPane();
		jsTextArea = new JTextArea();
		stepUICheck = new JCheckBox();
		alertCheckbox = new JCheckBox();
		screenShotCheckBox = new JCheckBox();
		startSpy = new JButton();
		navigationButton = new JButton();
		stopSpy = new JButton();
		childBrowser = new JButton();
		parentBrowser = new JButton();
		addEle = new JButton();
		commentsInputLabel = new JLabel();
		commentsInputText = new JTextField();
		closeBrowserRI = new JButton();
		deviceLabel = new JLabel();
		deviceComboBox = new JComboBox();
		deviceIcon = new JLabel();
		recordingTable = new JTable();
		recExcelScrollPanel = new JScrollPane();
		excelBackButton = new JButton();
		excelButton = new JButton();
		excelButtonPanel = new JPanel();
		recordingDetailsCloseBrowserButton = new JButton();
		tablepopupMenu = new JPopupMenu();
		rowDeleteItem = new JMenuItem("Delete");
		rowAddItem = new JMenuItem("Add");
		excelPathLabel = new JLabel();
		testCaseLabel = new JLabel();
		excelBrowseButton = new JButton();
		excelUploadButton = new JButton();
		backModifyButton = new JButton();
		modifyExcelButton = new JButton();
		uploadTestCaseButton = new JButton();
		testCaseCombo = new JComboBox();
		modifyTestCasePanel = new JPanel();
		modifyTestCaseTable = new JTable();
		excelPathTextField = new JTextField();
		jScrollPane6 = new JScrollPane();
		tablepopupMenuModify = new JPopupMenu();
		rowDeleteItemModify = new JMenuItem("Delete");
		rowAddItemModify = new JMenuItem("Add");
		objectKeyLabel = new JLabel();
		objectKeyTextField = new JTextField();
		excelMandateLabel = new JLabel();
		urlMandateLabel = new JLabel();
		testCaseMandateLabel = new JLabel();
		osMandateLabel = new JLabel();
		browserMandateLabel = new JLabel();
		deviceMandateLabel = new JLabel();
		commentsListLabel = new JLabel();
		commentsListCombo = new JComboBox();
		autoRecordingCheckBox = new JCheckBox();
		rowMenu = new JMenu("Action");
		rowMenuModify = new JMenu("Action");
		editCheckbox = new JCheckBox();

		setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
		final InputStream streamLogo = getClass().getResourceAsStream(RecorderConstants.LOGO_IMG_PATH);
		final InputStream streamBrowser = getClass().getResourceAsStream(RecorderConstants.BROWSER_IMG_PATH);
		final InputStream streamStart = getClass().getResourceAsStream(RecorderConstants.START_ICON_PATH);
		final InputStream streamStop = getClass().getResourceAsStream(RecorderConstants.STOP_ICON_PATH);
		final InputStream streamClose = getClass().getResourceAsStream(RecorderConstants.CLOSE_BROWSER_IMG_PATH);
		final InputStream streamRecord = getClass().getResourceAsStream(RecorderConstants.RECORDER_IMG_PATH);
		final InputStream streamFolder = getClass().getResourceAsStream(RecorderConstants.FOLDER_IMG_PATH);
		final InputStream streamNavigation = getClass().getResourceAsStream(RecorderConstants.NAVIGATION_IMG_PATH);
		final InputStream streamIcon = getClass().getResourceAsStream(RecorderConstants.ICON_IMG_PATH);
		final InputStream streamFFImg = getClass().getResourceAsStream(RecorderConstants.FF_IMG_PATH);
		final InputStream streamChromeImg = getClass().getResourceAsStream(RecorderConstants.CHROME_IMG_PATH);
		final InputStream streamIEImg = getClass().getResourceAsStream(RecorderConstants.IE_IMG_PATH);
		final InputStream streamWinImg = getClass().getResourceAsStream(RecorderConstants.WINDOWS_IMG_PATH);
		final InputStream streamMacImg = getClass().getResourceAsStream(RecorderConstants.MAC_IMG_PATH);
		final InputStream streamLinuxImg = getClass().getResourceAsStream(RecorderConstants.LINUX_IMG_PATH);
		final InputStream streamDeskImg = getClass().getResourceAsStream(RecorderConstants.DESK_IMG_PATH);
		final InputStream streamMiddeskImg = getClass().getResourceAsStream(RecorderConstants.MIDDESK_IMG_PATH);
		final InputStream streamLapImg = getClass().getResourceAsStream(RecorderConstants.LAP_IMG_PATH);
		final InputStream streamCpg = getClass().getResourceAsStream(RecorderConstants.CAPG_LOGO_LABLE);
		final InputStream streamCOE = getClass().getResourceAsStream(RecorderConstants.TCOE_LOGO);
		final InputStream streamAndro = getClass().getResourceAsStream(RecorderConstants.ANDRO_IMG_PATH);
		final InputStream streamPhn = getClass().getResourceAsStream(RecorderConstants.PHONE_ICON);
		try {
			iconImg = new ImageIcon(ImageIO.read(streamIcon));
			imgBrowser = new ImageIcon(ImageIO.read(streamBrowser));
			imgStart = new ImageIcon(ImageIO.read(streamStart));
			imgStop = new ImageIcon(ImageIO.read(streamStop));
			imgNavigate = new ImageIcon(ImageIO.read(streamNavigation));
			imgClose = new ImageIcon(ImageIO.read(streamClose));
			imgRecord = new ImageIcon(ImageIO.read(streamRecord));
			imgFolder = new ImageIcon(ImageIO.read(streamFolder));
			imgLogo = new ImageIcon(ImageIO.read(streamLogo));
			imgFF = new ImageIcon(ImageIO.read(streamFFImg));
			imgChrome = new ImageIcon(ImageIO.read(streamChromeImg));
			imgIE = new ImageIcon(ImageIO.read(streamIEImg));
			imgWin = new ImageIcon(ImageIO.read(streamWinImg));
			imgMac = new ImageIcon(ImageIO.read(streamMacImg));
			imgLinux = new ImageIcon(ImageIO.read(streamLinuxImg));
			imgDesk = new ImageIcon(ImageIO.read(streamDeskImg));
			imgMiddesk = new ImageIcon(ImageIO.read(streamMiddeskImg));
			imgLap = new ImageIcon(ImageIO.read(streamLapImg));
			capgImg = new ImageIcon(ImageIO.read(streamCpg));
			coeImg = new ImageIcon(ImageIO.read(streamCOE));
			andImg = new ImageIcon(ImageIO.read(streamAndro));
			phnImg = new ImageIcon(ImageIO.read(streamPhn));
		} catch (final IOException e) {
			logger.error(e.getMessage(), e);
		}

		setTitle(KeyConstants.OPTIK_RECORDER_TITLE_WITH_VERSION);
		setResizable(false);
		setIconImage(iconImg.getImage());

		headingPanel.setBackground(new java.awt.Color(255, 255, 255));

		mavunoLabel.setIcon(imgLogo);
		capgeminiLogoLable.setIcon(capgImg);
		testingCOELable.setIcon(coeImg);

		final javax.swing.GroupLayout headingPanelLayout = new javax.swing.GroupLayout(headingPanel);
		headingPanel.setLayout(headingPanelLayout);
		headingPanelLayout.setHorizontalGroup(headingPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
			.addGroup(
				headingPanelLayout
					.createSequentialGroup()
					.addComponent(capgeminiLogoLable, javax.swing.GroupLayout.PREFERRED_SIZE, 100,
						javax.swing.GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE,
						Short.MAX_VALUE)
					.addComponent(mavunoLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
					.addGap(298, 298, 298)
					.addComponent(testingCOELable, javax.swing.GroupLayout.PREFERRED_SIZE, 100,
						javax.swing.GroupLayout.PREFERRED_SIZE)));
		headingPanelLayout
			.setVerticalGroup(headingPanelLayout
				.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
				.addComponent(capgeminiLogoLable, javax.swing.GroupLayout.PREFERRED_SIZE, 41,
					javax.swing.GroupLayout.PREFERRED_SIZE)
				.addGroup(
					javax.swing.GroupLayout.Alignment.TRAILING,
					headingPanelLayout
						.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
						.addComponent(testingCOELable, javax.swing.GroupLayout.PREFERRED_SIZE, 41,
							javax.swing.GroupLayout.PREFERRED_SIZE)
						.addComponent(mavunoLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 41,
							javax.swing.GroupLayout.PREFERRED_SIZE)));

		mainTabPane.setBackground(new java.awt.Color(255, 255, 255));
		mainTabPane.setForeground(new java.awt.Color(0, 0, 255));
		mainTabPane.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
		instructionPanel.setBackground(new java.awt.Color(255, 255, 255));

		instructionsLabel.setFont(new java.awt.Font("Trebuchet MS", 1, 18));
		instructionsLabel.setForeground(new java.awt.Color(0, 0, 255));
		instructionsLabel.setText("Do's & Don'ts:");

		firstLable.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		firstLable
			.setText("<html>1. Recording has  two parts. One is Scripts information and other is Recording information.</html>");

		secondLabel.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		secondLabel
			.setText("<html>2. Scripts information has the details about inputs required for recording scripts. For E.g. Test case name, Tester, Application URL etc.</html>");

		thirdLabel.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		thirdLabel.setText("<html>3. All fields are mandatory in Script information tab and should be in specified format.</html>");

		fourthLabel.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		fourthLabel
			.setText("<html>4. Make sure to provide reference browser/Reference OS which is available in Grid structure.</html>");

		fifthLabel.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		fifthLabel
			.setText("<html>5. After filling all mandatory fields, Click on Open Browser which will navigate you to Recording information tab.</html>");

		sixthLabel.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		sixthLabel
			.setText("<html>6. Recording information will capture all actions performed by the user on Application URL.</html>");

		seventhLabel.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		seventhLabel.setText("<html>7. After capturing element and selecting event, make sure to click on Record button.</html>");

		eigthLabel.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		eigthLabel
			.setText("<html>8. Try using right click for capturing element, if left click is not working through Mouse.</html>");

		ninthLabel.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		ninthLabel
			.setText("<html>9. After completing recording, DO NOT close the application directly. Please use Close Browser button available in script information tab.</html>");

		twlLabel.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		twlLabel.setText("<html>12. Happy Recording and Keep Navigating!!!!!!</html>");

		tenthLabel.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		tenthLabel
			.setText("<html>10. Please make sure to Pause and start recording if webpage is getting refreshed or navigating to next page.</html>");

		eleventhLabel.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		eleventhLabel
			.setText("<html>11. Move to the Recorindg Details tab edit the steps if required and generate the test case.</html>");

		twlLabel.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		twlLabel.setText("<html>12.Happy Recording and Keep Navigating!!!!!!</html>");

		final javax.swing.GroupLayout instructionPanelLayout = new javax.swing.GroupLayout(instructionPanel);
		instructionPanel.setLayout(instructionPanelLayout);
		instructionPanelLayout.setHorizontalGroup(instructionPanelLayout.createParallelGroup(
			javax.swing.GroupLayout.Alignment.LEADING).addGroup(
			instructionPanelLayout
				.createSequentialGroup()
				.addGap(25, 25, 25)
				.addGroup(
					instructionPanelLayout
						.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
						.addGroup(
							instructionPanelLayout
								.createSequentialGroup()
								.addGap(40, 40, 40)
								.addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE,
									Short.MAX_VALUE))
						.addComponent(firstLable)
						.addComponent(secondLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
						.addComponent(thirdLabel)
						.addComponent(fourthLabel)
						.addComponent(fifthLabel)
						.addComponent(sixthLabel)
						.addComponent(seventhLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
						.addComponent(eigthLabel)
						.addComponent(ninthLabel)
						.addComponent(twlLabel)
						.addComponent(tenthLabel)
						.addGroup(
							instructionPanelLayout
								.createSequentialGroup()
								.addComponent(instructionsLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 397,
									javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 0, Short.MAX_VALUE))
						.addComponent(eleventhLabel)).addContainerGap()));
		instructionPanelLayout.setVerticalGroup(instructionPanelLayout.createParallelGroup(
			javax.swing.GroupLayout.Alignment.LEADING).addGroup(
			instructionPanelLayout.createSequentialGroup().addComponent(instructionsLabel).addGap(3, 3, 3).addComponent(jLabel5)
				.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
				.addComponent(firstLable, javax.swing.GroupLayout.PREFERRED_SIZE, 11, javax.swing.GroupLayout.PREFERRED_SIZE)
				.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
				.addComponent(secondLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 11, javax.swing.GroupLayout.PREFERRED_SIZE)
				.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
				.addComponent(thirdLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 11, javax.swing.GroupLayout.PREFERRED_SIZE)
				.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
				.addComponent(fourthLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 11, javax.swing.GroupLayout.PREFERRED_SIZE)
				.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
				.addComponent(fifthLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 11, javax.swing.GroupLayout.PREFERRED_SIZE)
				.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
				.addComponent(sixthLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 11, javax.swing.GroupLayout.PREFERRED_SIZE)
				.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
				.addComponent(seventhLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 11, javax.swing.GroupLayout.PREFERRED_SIZE)
				.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
				.addComponent(eigthLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 11, javax.swing.GroupLayout.PREFERRED_SIZE)
				.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
				.addComponent(ninthLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 11, javax.swing.GroupLayout.PREFERRED_SIZE)
				.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
				.addComponent(tenthLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 11, javax.swing.GroupLayout.PREFERRED_SIZE)
				.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
				.addComponent(eleventhLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 11, javax.swing.GroupLayout.PREFERRED_SIZE)
				.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
				.addComponent(twlLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 11, javax.swing.GroupLayout.PREFERRED_SIZE)
				.addContainerGap(75, Short.MAX_VALUE)));


		mainTabPane.addTab("               Instructions               ", instructionPanel);

		scriptInfoPanel.setBackground(new java.awt.Color(255, 255, 255));
		scriptInfoPanel
			.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED, new java.awt.Color(153, 153,
				153), new java.awt.Color(153, 153, 153), new java.awt.Color(153, 153, 153), new java.awt.Color(153, 153, 153)));

		urlLabel.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		urlLabel.setForeground(new java.awt.Color(0, 0, 255));
		urlLabel.setText("URL");

		urlTxt.setToolTipText("http://www.example.com OR https://www.example.com");

		processLabel.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		processLabel.setForeground(new java.awt.Color(0, 0, 255));
		processLabel.setText("Test Case Name");

		processTxt.setToolTipText("Provide Test Case Name");

		desLabel.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		desLabel.setForeground(new java.awt.Color(0, 0, 255));
		desLabel.setText("Test Case Description");

		desTxt.setToolTipText("Provide Test Case Description");

		testerLabel.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		testerLabel.setForeground(new java.awt.Color(0, 0, 255));
		testerLabel.setText("Tester");

		testerTxt.setToolTipText("Enter Tester Name");

		pathLabel.setFont(new Font("Trebuchet MS", 1, 11));
		pathLabel.setForeground(new java.awt.Color(0, 0, 255));
		pathLabel.setText("Select Test Suite");

		pathTxt.setToolTipText("Path for test suite");
		pathTxt.setEditable(false);
		chooseFile.setFont(new java.awt.Font("Trebuchet MS", 1, 10));
		chooseFile.setText("Browse");

		refBrowserLabel.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		refBrowserLabel.setForeground(new java.awt.Color(0, 0, 255));
		refBrowserLabel.setText("Browser");

		browserComboBox.setFont(new java.awt.Font("Trebuchet MS", 1, 10));
		browserComboBox.setModel(new javax.swing.DefaultComboBoxModel(RecorderConstants.BROWSERS_LIST));
		browserComboBox.setFocusable(true);

		browserDimensionsLabel.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		browserDimensionsLabel.setForeground(new java.awt.Color(0, 0, 255));
		browserDimensionsLabel.setText("Dimension");

		browserDimensions.setFont(new java.awt.Font("Trebuchet MS", 1, 10));
		browserDimensions.setModel(new javax.swing.DefaultComboBoxModel(RecorderConstants.DIMENSIONS_LIST));
		browserDimensions.setFocusable(true);

		osLabel.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		osLabel.setForeground(new java.awt.Color(0, 0, 255));
		osLabel.setText("OS");

		osComboBox.setFont(new java.awt.Font("Trebuchet MS", 1, 10));
		osComboBox.setModel(new javax.swing.DefaultComboBoxModel(RecorderConstants.OS_LIST));
		osComboBox.setFocusable(true);

		buttonPanel.setBackground(new java.awt.Color(248, 248, 255));

		openBrowser.setFont(new java.awt.Font("Trebuchet MS", 1, 10));
		openBrowser.setText("Open Browser");
		openBrowser.setIcon(imgBrowser);

		masterFailureCheck.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		masterFailureCheck.setForeground(new java.awt.Color(0, 0, 255));
		masterFailureCheck.setText("Master Failure Check");

		masterUICheck.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		masterUICheck.setForeground(new java.awt.Color(0, 0, 255));
		masterUICheck.setText("Master UI Check");

		deviceLabel.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		deviceLabel.setForeground(new java.awt.Color(0, 0, 255));
		deviceLabel.setText("Device");

		deviceComboBox.setFont(new java.awt.Font("Trebuchet MS", 1, 10));
		deviceComboBox.setModel(new javax.swing.DefaultComboBoxModel(RecorderConstants.DEVICE_LIST_UI));
		deviceComboBox.setFocusable(true);

		urlMandateLabel.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		urlMandateLabel.setForeground(new java.awt.Color(255, 0, 0));
		urlMandateLabel.setText("*");

		testCaseMandateLabel.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		testCaseMandateLabel.setForeground(new java.awt.Color(255, 0, 0));
		testCaseMandateLabel.setText("*");

		excelMandateLabel.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		excelMandateLabel.setForeground(new java.awt.Color(255, 0, 0));
		excelMandateLabel.setText("*");

		osMandateLabel.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		osMandateLabel.setForeground(new java.awt.Color(255, 0, 0));
		osMandateLabel.setText("*");

		browserMandateLabel.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		browserMandateLabel.setForeground(new java.awt.Color(255, 0, 0));
		browserMandateLabel.setText("*");

		deviceMandateLabel.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		deviceMandateLabel.setForeground(new java.awt.Color(255, 0, 0));
		deviceMandateLabel.setText("*");

		buttonPanel.setBackground(new java.awt.Color(255, 255, 255));

		final javax.swing.GroupLayout buttonPanelLayout = new javax.swing.GroupLayout(buttonPanel);
		buttonPanel.setLayout(buttonPanelLayout);
		buttonPanelLayout.setHorizontalGroup(buttonPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
			.addGap(0, 414, Short.MAX_VALUE));
		buttonPanelLayout.setVerticalGroup(buttonPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGap(
			0, 43, Short.MAX_VALUE));

		final javax.swing.GroupLayout scriptInfoPanelLayout = new javax.swing.GroupLayout(scriptInfoPanel);
		scriptInfoPanel.setLayout(scriptInfoPanelLayout);
		scriptInfoPanelLayout
			.setHorizontalGroup(scriptInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
				.addGroup(
					scriptInfoPanelLayout
						.createSequentialGroup()
						.addContainerGap()
						.addGroup(
							scriptInfoPanelLayout
								.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
								.addGroup(
									scriptInfoPanelLayout
										.createSequentialGroup()
										.addGroup(
											scriptInfoPanelLayout
												.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
												.addGroup(
													scriptInfoPanelLayout
														.createSequentialGroup()
														.addComponent(pathTxt)
														.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
														.addComponent(chooseFile, javax.swing.GroupLayout.PREFERRED_SIZE, 87,
															javax.swing.GroupLayout.PREFERRED_SIZE))
												.addComponent(desTxt)
												.addGroup(
													javax.swing.GroupLayout.Alignment.TRAILING,
													scriptInfoPanelLayout
														.createSequentialGroup()
														.addGroup(
															scriptInfoPanelLayout
																.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
																.addGroup(
																	scriptInfoPanelLayout
																		.createSequentialGroup()
																		.addComponent(processLabel)
																		.addPreferredGap(
																			javax.swing.LayoutStyle.ComponentPlacement.RELATED)
																		.addComponent(testCaseMandateLabel))
																.addComponent(desLabel, javax.swing.GroupLayout.PREFERRED_SIZE,
																	118, javax.swing.GroupLayout.PREFERRED_SIZE)
																.addComponent(processTxt, javax.swing.GroupLayout.PREFERRED_SIZE,
																	354, javax.swing.GroupLayout.PREFERRED_SIZE))
														.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
														.addGroup(
															scriptInfoPanelLayout
																.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
																.addComponent(testerTxt)
																.addGroup(
																	scriptInfoPanelLayout
																		.createSequentialGroup()
																		.addComponent(testerLabel,
																			javax.swing.GroupLayout.PREFERRED_SIZE, 48,
																			javax.swing.GroupLayout.PREFERRED_SIZE)
																		.addGap(0, 124, Short.MAX_VALUE)))).addComponent(urlTxt))
										.addGap(34, 34, 34)
										.addGroup(
											scriptInfoPanelLayout
												.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
												.addComponent(browserDimensionsLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 63,
													javax.swing.GroupLayout.PREFERRED_SIZE)
												.addGroup(
													scriptInfoPanelLayout
														.createSequentialGroup()
														.addComponent(deviceLabel)
														.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
														.addComponent(deviceMandateLabel, javax.swing.GroupLayout.PREFERRED_SIZE,
															15, javax.swing.GroupLayout.PREFERRED_SIZE))
												.addGroup(
													scriptInfoPanelLayout
														.createSequentialGroup()
														.addComponent(refBrowserLabel)
														.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
														.addComponent(browserMandateLabel, javax.swing.GroupLayout.DEFAULT_SIZE,
															javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
												.addGroup(
													scriptInfoPanelLayout.createSequentialGroup().addComponent(osLabel)
														.addGap(5, 5, 5).addComponent(osMandateLabel))).addGap(23, 23, 23))
								.addGroup(
									scriptInfoPanelLayout.createSequentialGroup().addGap(0, 0, Short.MAX_VALUE)
										.addComponent(masterFailureCheck).addGap(30, 30, 30).addComponent(masterUICheck)
										.addGap(18, 18, 18))
								.addGroup(
									scriptInfoPanelLayout
										.createSequentialGroup()
										.addGroup(
											scriptInfoPanelLayout
												.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
												.addComponent(buttonPanel, javax.swing.GroupLayout.PREFERRED_SIZE,
													javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
												.addGroup(
													scriptInfoPanelLayout.createSequentialGroup().addComponent(urlLabel)
														.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
														.addComponent(urlMandateLabel))
												.addGroup(
													scriptInfoPanelLayout.createSequentialGroup().addComponent(pathLabel)
														.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
														.addComponent(excelMandateLabel)))
										.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED,
											javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
						.addGroup(
							scriptInfoPanelLayout
								.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
								.addGroup(
									scriptInfoPanelLayout
										.createSequentialGroup()
										.addGroup(
											scriptInfoPanelLayout
												.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
												.addComponent(osComboBox, 0, 157, Short.MAX_VALUE)
												.addComponent(browserDimensions, 0, javax.swing.GroupLayout.DEFAULT_SIZE,
													Short.MAX_VALUE)
												.addComponent(browserComboBox, 0, javax.swing.GroupLayout.DEFAULT_SIZE,
													Short.MAX_VALUE)
												.addComponent(deviceComboBox, 0, javax.swing.GroupLayout.DEFAULT_SIZE,
													Short.MAX_VALUE))
										.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
										.addGroup(
											scriptInfoPanelLayout
												.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
												.addComponent(dimensionImgLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 40,
													javax.swing.GroupLayout.PREFERRED_SIZE)
												.addComponent(osImgLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 50,
													javax.swing.GroupLayout.PREFERRED_SIZE)
												.addComponent(browserImgLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 40,
													javax.swing.GroupLayout.PREFERRED_SIZE)
												.addComponent(deviceIcon, javax.swing.GroupLayout.PREFERRED_SIZE, 40,
													javax.swing.GroupLayout.PREFERRED_SIZE)))
								.addComponent(openBrowser, javax.swing.GroupLayout.PREFERRED_SIZE, 207,
									javax.swing.GroupLayout.PREFERRED_SIZE)).addContainerGap(16, Short.MAX_VALUE)));
		scriptInfoPanelLayout.setVerticalGroup(scriptInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
			.addGroup(
				scriptInfoPanelLayout
					.createSequentialGroup()
					.addGap(12, 12, 12)
					.addGroup(
						scriptInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
							.addComponent(urlLabel).addComponent(urlMandateLabel))
					.addGap(4, 4, 4)
					.addGroup(
						scriptInfoPanelLayout
							.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
							.addComponent(urlTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE,
								javax.swing.GroupLayout.PREFERRED_SIZE)
							.addComponent(osComboBox)
							.addComponent(osImgLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 28,
								javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(osLabel).addComponent(osMandateLabel))
					.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
					.addGroup(
						scriptInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
							.addComponent(pathLabel).addComponent(excelMandateLabel))
					.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
					.addGroup(
						scriptInfoPanelLayout
							.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
							.addComponent(pathTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE,
								javax.swing.GroupLayout.PREFERRED_SIZE)
							.addComponent(chooseFile)
							.addComponent(browserDimensions, javax.swing.GroupLayout.PREFERRED_SIZE,
								javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
							.addComponent(dimensionImgLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 27,
								javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(browserDimensionsLabel))
					.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
					.addGroup(
						scriptInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
							.addComponent(processLabel).addComponent(testerLabel).addComponent(testCaseMandateLabel))
					.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
					.addGroup(
						scriptInfoPanelLayout
							.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
							.addComponent(processTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE,
								javax.swing.GroupLayout.PREFERRED_SIZE)
							.addComponent(testerTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE,
								javax.swing.GroupLayout.PREFERRED_SIZE)
							.addComponent(browserComboBox, javax.swing.GroupLayout.PREFERRED_SIZE,
								javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
							.addComponent(browserImgLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 29,
								javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(refBrowserLabel)
							.addComponent(browserMandateLabel))
					.addGroup(
						scriptInfoPanelLayout
							.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
							.addGroup(
								scriptInfoPanelLayout
									.createSequentialGroup()
									.addGap(10, 10, 10)
									.addComponent(desLabel)
									.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
									.addGroup(
										scriptInfoPanelLayout
											.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
											.addComponent(desTxt, javax.swing.GroupLayout.PREFERRED_SIZE,
												javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
											.addComponent(deviceComboBox, javax.swing.GroupLayout.PREFERRED_SIZE,
												javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
											.addComponent(deviceLabel).addComponent(deviceMandateLabel)))
							.addGroup(
								javax.swing.GroupLayout.Alignment.TRAILING,
								scriptInfoPanelLayout
									.createSequentialGroup()
									.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
									.addComponent(deviceIcon, javax.swing.GroupLayout.PREFERRED_SIZE, 27,
										javax.swing.GroupLayout.PREFERRED_SIZE)))
					.addGap(8, 8, 8)
					.addGroup(
						scriptInfoPanelLayout
							.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
							.addComponent(openBrowser, javax.swing.GroupLayout.PREFERRED_SIZE, 47,
								javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(masterUICheck)
							.addComponent(masterFailureCheck))
					.addGap(168, 168, 168)
					.addComponent(buttonPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE,
						javax.swing.GroupLayout.PREFERRED_SIZE).addContainerGap()));
		mainTabPane.addTab("          Script Information          ", scriptInfoPanel);

		recInfoPanel.setBackground(new java.awt.Color(255, 255, 255));

		stepdesLabel.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		stepdesLabel.setForeground(new java.awt.Color(0, 0, 255));
		stepdesLabel.setText("Step Description");

		stepdescriptionText.setColumns(20);
		stepdescriptionText.setFont(new Font("Arial Unicode MS", Font.BOLD, 10));
		stepdescriptionText.setRows(5);
		jScrollPane1.setViewportView(stepdescriptionText);

		idLabel.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		idLabel.setForeground(new java.awt.Color(0, 0, 255));
		idLabel.setText("Id");

		nameLabel.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		nameLabel.setForeground(new java.awt.Color(0, 0, 255));
		nameLabel.setText("Name");

		xpathLabel.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		xpathLabel.setForeground(new java.awt.Color(0, 0, 255));
		xpathLabel.setText("Xpath");

		xpathTxt.setColumns(20);
		xpathTxt.setFont(new java.awt.Font("Monospaced", 0, 11));
		xpathTxt.setRows(5);
		jScrollPane2.setViewportView(xpathTxt);

		valueLabel.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		valueLabel.setForeground(new java.awt.Color(0, 0, 255));
		valueLabel.setText("Text or Value");

		valueClickedText.setColumns(20);
		valueClickedText.setRows(5);
		valueClickedText.setFont(new Font("Arial Unicode MS", Font.BOLD, 10));
		jScrollPane3.setViewportView(valueClickedText);

		itemToBePasteLabel.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		itemToBePasteLabel.setForeground(new java.awt.Color(0, 0, 255));
		itemToBePasteLabel.setText("Paste Value of");

		itemToBePaste.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "" }));
		itemToBePaste.setEnabled(false);

		selectTag.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		selectTag.setForeground(new java.awt.Color(0, 0, 255));
		selectTag.setText("Select KeyWord");

		selectTagcombo.setModel(new javax.swing.DefaultComboBoxModel(RecorderConstants.EVENTS_LIST));
		selectTagcombo.setFont(new java.awt.Font("Trebuchet MS", 1, 10));
		selectTagcombo.setFocusable(true);

		waitLabel.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		waitLabel.setForeground(new java.awt.Color(0, 0, 255));
		waitLabel.setText("WaitTime");

		waitComboBox.setModel(new javax.swing.DefaultComboBoxModel(RecorderConstants.WAITTIME_LIST));
		waitComboBox.setFont(new java.awt.Font("Trebuchet MS", 1, 10));
		waitComboBox.setFocusable(true);

		tagLabel.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		tagLabel.setForeground(new java.awt.Color(0, 0, 255));
		tagLabel.setText("Tag");

		jsCheckBox.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		jsCheckBox.setForeground(new java.awt.Color(0, 0, 255));
		jsCheckBox.setText("Insert JS");

		jsTextArea.setColumns(20);
		jsTextArea.setFont(new java.awt.Font("Monospaced", 0, 11));
		jsTextArea.setRows(5);
		jScrollPane4.setViewportView(jsTextArea);
		jsTextArea.setEnabled(false);

		stepUICheck.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		stepUICheck.setForeground(new java.awt.Color(0, 0, 255));
		stepUICheck.setText("UI");

		alertCheckbox.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		alertCheckbox.setForeground(new java.awt.Color(0, 0, 255));
		alertCheckbox.setText("Alert");

		screenShotCheckBox.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		screenShotCheckBox.setForeground(new java.awt.Color(0, 0, 255));
		screenShotCheckBox.setText("ScreenShot");
		screenShotCheckBox.setSelected(true);

		startSpy.setFont(new java.awt.Font("Trebuchet MS", 1, 10));
		startSpy.setText("Start Recording");
		startSpy.setIcon(imgStart);
		startSpy.setEnabled(false);

		navigationButton.setFont(new java.awt.Font("Trebuchet MS", 1, 10));
		navigationButton.setText("Navigation Stopped");
		navigationButton.setIcon(imgClose);
		navigationButton.setEnabled(false);

		stopSpy.setFont(new java.awt.Font("Trebuchet MS", 1, 10));
		stopSpy.setText("Pause Recording");
		stopSpy.setIcon(imgStop);
		stopSpy.setEnabled(false);

		childBrowser.setFont(new java.awt.Font("Trebuchet MS", 1, 10));
		childBrowser.setText("Goto Child");
		childBrowser.setIcon(imgBrowser);
		childBrowser.setEnabled(false);

		parentBrowser.setFont(new java.awt.Font("Trebuchet MS", 1, 10));
		parentBrowser.setText("Goto Parent");
		parentBrowser.setIcon(imgBrowser);
		parentBrowser.setEnabled(false);

		addEle.setFont(new java.awt.Font("Trebuchet MS", 1, 10));
		addEle.setText("Record");
		addEle.setIcon(imgRecord);
		addEle.setEnabled(false);

		failureCheckBox.setFont(new java.awt.Font("Trebuchet MS", 1, 10));
		failureCheckBox.setForeground(new java.awt.Color(0, 0, 255));
		failureCheckBox.setText("Failure Check");

		autoRecordingCheckBox.setFont(new java.awt.Font("Trebuchet MS", 1, 10));
		autoRecordingCheckBox.setForeground(new java.awt.Color(0, 0, 255));
		autoRecordingCheckBox.setText("Auto Recording");

		commentsInputLabel.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		commentsInputLabel.setForeground(new java.awt.Color(0, 0, 255));
		commentsInputLabel.setText("Comments");

		closeBrowserRI.setFont(new java.awt.Font("Trebuchet MS", 1, 10));
		closeBrowserRI.setText("Close Browser");
		closeBrowserRI.setEnabled(false);

		miniRecorderButton.setFont(new java.awt.Font("Trebuchet MS", 1, 10));
		miniRecorderButton.setText("MiniRecoder");
		miniRecorderButton.setEnabled(false);

		objectKeyLabel.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		objectKeyLabel.setForeground(new java.awt.Color(0, 0, 255));
		objectKeyLabel.setText("Object Key");

		commentsListCombo.setFont(new java.awt.Font("Trebuchet MS", 1, 10));
		//final ExcelReader excelReader = new ExcelReader();
		//commentsListCombo.setModel(new javax.swing.DefaultComboBoxModel(excelReader.readTestDataReferenceKey()));
		commentsListCombo.setFocusable(true);

		commentsListLabel.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		commentsListLabel.setForeground(new java.awt.Color(0, 0, 255));
		commentsListLabel.setText("Test Data Reference List");

		final javax.swing.GroupLayout recInfoPanelLayout = new javax.swing.GroupLayout(recInfoPanel);
		recInfoPanel.setLayout(recInfoPanelLayout);
		recInfoPanelLayout
			.setHorizontalGroup(recInfoPanelLayout
				.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
				.addGroup(
					recInfoPanelLayout
						.createSequentialGroup()
						.addGap(14, 14, 14)
						.addGroup(
							recInfoPanelLayout
								.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
								.addGroup(
									recInfoPanelLayout
										.createSequentialGroup()
										.addComponent(objectKeyLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 65,
											javax.swing.GroupLayout.PREFERRED_SIZE)
										.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
										.addComponent(objectKeyTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 471,
											javax.swing.GroupLayout.PREFERRED_SIZE)
										.addGap(22, 22, 22)
										.addComponent(addEle, javax.swing.GroupLayout.PREFERRED_SIZE, 161,
											javax.swing.GroupLayout.PREFERRED_SIZE)
										.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
										.addComponent(miniRecorderButton, javax.swing.GroupLayout.PREFERRED_SIZE, 135,
											javax.swing.GroupLayout.PREFERRED_SIZE))
								.addGroup(
									recInfoPanelLayout
										.createSequentialGroup()
										.addGroup(
											recInfoPanelLayout
												.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
												.addComponent(xpathLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 35,
													javax.swing.GroupLayout.PREFERRED_SIZE)
												.addComponent(stepdesLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 90,
													javax.swing.GroupLayout.PREFERRED_SIZE)
												.addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 360,
													javax.swing.GroupLayout.PREFERRED_SIZE)
												.addGroup(
													recInfoPanelLayout
														.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
														.addGroup(
															recInfoPanelLayout
																.createSequentialGroup()
																.addGroup(
																	recInfoPanelLayout
																		.createParallelGroup(
																			javax.swing.GroupLayout.Alignment.LEADING)
																		.addComponent(idLabel,
																			javax.swing.GroupLayout.PREFERRED_SIZE, 18,
																			javax.swing.GroupLayout.PREFERRED_SIZE)
																		.addComponent(idTxt,
																			javax.swing.GroupLayout.PREFERRED_SIZE, 96,
																			javax.swing.GroupLayout.PREFERRED_SIZE))
																.addGap(18, 18, 18)
																.addGroup(
																	recInfoPanelLayout
																		.createParallelGroup(
																			javax.swing.GroupLayout.Alignment.LEADING)
																		.addComponent(nameLabel,
																			javax.swing.GroupLayout.PREFERRED_SIZE, 39,
																			javax.swing.GroupLayout.PREFERRED_SIZE)
																		.addComponent(nameTxt,
																			javax.swing.GroupLayout.PREFERRED_SIZE, 111,
																			javax.swing.GroupLayout.PREFERRED_SIZE))
																.addPreferredGap(
																	javax.swing.LayoutStyle.ComponentPlacement.RELATED, 26,
																	Short.MAX_VALUE)
																.addGroup(
																	recInfoPanelLayout
																		.createParallelGroup(
																			javax.swing.GroupLayout.Alignment.LEADING)
																		.addComponent(tagLabel,
																			javax.swing.GroupLayout.PREFERRED_SIZE, 28,
																			javax.swing.GroupLayout.PREFERRED_SIZE)
																		.addComponent(tagTxt,
																			javax.swing.GroupLayout.PREFERRED_SIZE, 109,
																			javax.swing.GroupLayout.PREFERRED_SIZE)))
														.addComponent(valueLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 90,
															javax.swing.GroupLayout.PREFERRED_SIZE)
														.addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING)
														.addComponent(jScrollPane3)))
										.addGroup(
											recInfoPanelLayout
												.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
												.addGroup(
													recInfoPanelLayout
														.createSequentialGroup()
														.addGap(37, 37, 37)
														.addGroup(
															recInfoPanelLayout
																.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
																.addComponent(jScrollPane4)
																.addGroup(
																	recInfoPanelLayout
																		.createSequentialGroup()
																		.addGroup(
																			recInfoPanelLayout
																				.createParallelGroup(
																					javax.swing.GroupLayout.Alignment.LEADING)
																				.addGroup(
																					recInfoPanelLayout
																						.createSequentialGroup()
																						.addComponent(jsCheckBox)
																						.addPreferredGap(
																							javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
																						.addComponent(autoRecordingCheckBox)
																						.addPreferredGap(
																							javax.swing.LayoutStyle.ComponentPlacement.RELATED,
																							javax.swing.GroupLayout.DEFAULT_SIZE,
																							Short.MAX_VALUE)
																						.addComponent(alertCheckbox))
																				.addGroup(
																					recInfoPanelLayout
																						.createParallelGroup(
																							javax.swing.GroupLayout.Alignment.TRAILING,
																							false)
																						.addComponent(
																							commentsListCombo,
																							javax.swing.GroupLayout.Alignment.LEADING,
																							0,
																							javax.swing.GroupLayout.DEFAULT_SIZE,
																							Short.MAX_VALUE)
																						.addGroup(
																							javax.swing.GroupLayout.Alignment.LEADING,
																							recInfoPanelLayout
																								.createSequentialGroup()
																								.addGroup(
																									recInfoPanelLayout
																										.createParallelGroup(
																											javax.swing.GroupLayout.Alignment.TRAILING,
																											false)
																										.addComponent(
																											commentsListLabel,
																											javax.swing.GroupLayout.Alignment.LEADING)
																										.addComponent(
																											itemToBePasteLabel,
																											javax.swing.GroupLayout.Alignment.LEADING)
																										.addComponent(
																											itemToBePaste,
																											javax.swing.GroupLayout.Alignment.LEADING,
																											javax.swing.GroupLayout.PREFERRED_SIZE,
																											116,
																											javax.swing.GroupLayout.PREFERRED_SIZE))
																								.addGap(34, 34, 34)
																								.addGroup(
																									recInfoPanelLayout
																										.createParallelGroup(
																											javax.swing.GroupLayout.Alignment.LEADING,
																											false)
																										.addGroup(
																											recInfoPanelLayout
																												.createSequentialGroup()
																												.addComponent(
																													waitLabel,
																													javax.swing.GroupLayout.PREFERRED_SIZE,
																													52,
																													javax.swing.GroupLayout.PREFERRED_SIZE)
																												.addGap(17, 17, 17))
																										.addComponent(
																											waitComboBox,
																											javax.swing.GroupLayout.PREFERRED_SIZE,
																											69,
																											javax.swing.GroupLayout.PREFERRED_SIZE)))))
																		.addGroup(
																			recInfoPanelLayout
																				.createParallelGroup(
																					javax.swing.GroupLayout.Alignment.LEADING)
																				.addGroup(
																					recInfoPanelLayout
																						.createSequentialGroup()
																						.addGap(18, 18, 18)
																						.addGroup(
																							recInfoPanelLayout
																								.createParallelGroup(
																									javax.swing.GroupLayout.Alignment.LEADING)
																								.addComponent(
																									commentsInputText,
																									javax.swing.GroupLayout.Alignment.TRAILING)
																								.addComponent(
																									selectTagcombo,
																									0,
																									javax.swing.GroupLayout.DEFAULT_SIZE,
																									Short.MAX_VALUE)
																								.addGroup(
																									recInfoPanelLayout
																										.createSequentialGroup()
																										.addGroup(
																											recInfoPanelLayout
																												.createParallelGroup(
																													javax.swing.GroupLayout.Alignment.LEADING)
																												.addComponent(
																													selectTag,
																													javax.swing.GroupLayout.PREFERRED_SIZE,
																													97,
																													javax.swing.GroupLayout.PREFERRED_SIZE)
																												.addComponent(
																													commentsInputLabel,
																													javax.swing.GroupLayout.PREFERRED_SIZE,
																													120,
																													javax.swing.GroupLayout.PREFERRED_SIZE))
																										.addGap(0, 0,
																											Short.MAX_VALUE))))
																				.addGroup(
																					recInfoPanelLayout
																						.createSequentialGroup()
																						.addGap(18, 18, 18)
																						.addComponent(stepUICheck)
																						.addGap(18, 18, 18)
																						.addComponent(screenShotCheckBox)
																						.addPreferredGap(
																							javax.swing.LayoutStyle.ComponentPlacement.RELATED,
																							javax.swing.GroupLayout.DEFAULT_SIZE,
																							Short.MAX_VALUE)
																						.addComponent(failureCheckBox))))))
												.addGroup(
													javax.swing.GroupLayout.Alignment.TRAILING,
													recInfoPanelLayout
														.createSequentialGroup()
														.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED,
															javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
														.addGroup(
															recInfoPanelLayout
																.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
																.addGroup(
																	recInfoPanelLayout
																		.createSequentialGroup()
																		.addComponent(startSpy,
																			javax.swing.GroupLayout.PREFERRED_SIZE, 151,
																			javax.swing.GroupLayout.PREFERRED_SIZE)
																		.addGap(18, 18, 18)
																		.addComponent(navigationButton,
																			javax.swing.GroupLayout.PREFERRED_SIZE, 161,
																			javax.swing.GroupLayout.PREFERRED_SIZE)
																		.addPreferredGap(
																			javax.swing.LayoutStyle.ComponentPlacement.RELATED)
																		.addComponent(stopSpy,
																			javax.swing.GroupLayout.PREFERRED_SIZE, 135,
																			javax.swing.GroupLayout.PREFERRED_SIZE))
																.addGroup(
																	recInfoPanelLayout
																		.createSequentialGroup()
																		.addComponent(childBrowser,
																			javax.swing.GroupLayout.PREFERRED_SIZE, 151,
																			javax.swing.GroupLayout.PREFERRED_SIZE)
																		.addGap(18, 18, 18)
																		.addComponent(closeBrowserRI,
																			javax.swing.GroupLayout.PREFERRED_SIZE, 161,
																			javax.swing.GroupLayout.PREFERRED_SIZE)
																		.addPreferredGap(
																			javax.swing.LayoutStyle.ComponentPlacement.RELATED)
																		.addComponent(parentBrowser,
																			javax.swing.GroupLayout.PREFERRED_SIZE, 135,
																			javax.swing.GroupLayout.PREFERRED_SIZE)))))))
						.addGap(27, 27, 27)));
		recInfoPanelLayout.setVerticalGroup(recInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
			.addGroup(
				recInfoPanelLayout
					.createSequentialGroup()
					.addGap(6, 6, 6)
					.addGroup(
						recInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
							.addComponent(stepdesLabel).addComponent(itemToBePasteLabel).addComponent(waitLabel)
							.addComponent(selectTag))
					.addGap(7, 7, 7)
					.addGroup(
						recInfoPanelLayout
							.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
							.addGroup(
								recInfoPanelLayout
									.createSequentialGroup()
									.addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 40,
										javax.swing.GroupLayout.PREFERRED_SIZE)
									.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
									.addGroup(
										recInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
											.addComponent(nameLabel).addComponent(idLabel).addComponent(tagLabel))
									.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
									.addGroup(
										recInfoPanelLayout
											.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
											.addComponent(idTxt, javax.swing.GroupLayout.PREFERRED_SIZE,
												javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
											.addComponent(nameTxt, javax.swing.GroupLayout.PREFERRED_SIZE,
												javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
											.addComponent(tagTxt, javax.swing.GroupLayout.PREFERRED_SIZE,
												javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
									.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
									.addComponent(xpathLabel)
									.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
									.addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 44,
										javax.swing.GroupLayout.PREFERRED_SIZE)
									.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
									.addComponent(valueLabel)
									.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
									.addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 44,
										javax.swing.GroupLayout.PREFERRED_SIZE)
									.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED))
							.addGroup(
								recInfoPanelLayout
									.createSequentialGroup()
									.addGroup(
										recInfoPanelLayout
											.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
											.addComponent(itemToBePaste, javax.swing.GroupLayout.Alignment.TRAILING,
												javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE,
												javax.swing.GroupLayout.PREFERRED_SIZE)
											.addComponent(waitComboBox, javax.swing.GroupLayout.Alignment.TRAILING,
												javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE,
												javax.swing.GroupLayout.PREFERRED_SIZE)
											.addComponent(selectTagcombo, javax.swing.GroupLayout.PREFERRED_SIZE,
												javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
									.addGroup(
										recInfoPanelLayout
											.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
											.addGroup(
												recInfoPanelLayout
													.createSequentialGroup()
													.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
													.addGroup(
														recInfoPanelLayout
															.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
															.addComponent(commentsInputLabel).addComponent(commentsListLabel)))
											.addGroup(
												recInfoPanelLayout
													.createSequentialGroup()
													.addGap(26, 26, 26)
													.addGroup(
														recInfoPanelLayout
															.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
															.addComponent(commentsListCombo,
																javax.swing.GroupLayout.PREFERRED_SIZE,
																javax.swing.GroupLayout.DEFAULT_SIZE,
																javax.swing.GroupLayout.PREFERRED_SIZE)
															.addComponent(commentsInputText,
																javax.swing.GroupLayout.PREFERRED_SIZE,
																javax.swing.GroupLayout.DEFAULT_SIZE,
																javax.swing.GroupLayout.PREFERRED_SIZE))))
									.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
									.addGroup(
										recInfoPanelLayout
											.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
											.addGroup(
												recInfoPanelLayout
													.createSequentialGroup()
													.addGap(0, 0, Short.MAX_VALUE)
													.addGroup(
														recInfoPanelLayout
															.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
															.addComponent(jsCheckBox).addComponent(failureCheckBox)
															.addComponent(autoRecordingCheckBox)))
											.addGroup(
												recInfoPanelLayout
													.createSequentialGroup()
													.addGroup(
														recInfoPanelLayout
															.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
															.addComponent(alertCheckbox).addComponent(stepUICheck)
															.addComponent(screenShotCheckBox)).addGap(0, 0, Short.MAX_VALUE)))
									.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
									.addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 40,
										javax.swing.GroupLayout.PREFERRED_SIZE)
									.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
									.addGroup(
										recInfoPanelLayout
											.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
											.addComponent(startSpy, javax.swing.GroupLayout.PREFERRED_SIZE, 25,
												javax.swing.GroupLayout.PREFERRED_SIZE)
											.addComponent(navigationButton, javax.swing.GroupLayout.PREFERRED_SIZE, 25,
												javax.swing.GroupLayout.PREFERRED_SIZE)
											.addComponent(stopSpy, javax.swing.GroupLayout.PREFERRED_SIZE, 25,
												javax.swing.GroupLayout.PREFERRED_SIZE))
									.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
									.addGroup(
										recInfoPanelLayout
											.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
											.addComponent(parentBrowser, javax.swing.GroupLayout.PREFERRED_SIZE, 25,
												javax.swing.GroupLayout.PREFERRED_SIZE)
											.addComponent(closeBrowserRI, javax.swing.GroupLayout.PREFERRED_SIZE, 25,
												javax.swing.GroupLayout.PREFERRED_SIZE)
											.addComponent(childBrowser, javax.swing.GroupLayout.PREFERRED_SIZE, 25,
												javax.swing.GroupLayout.PREFERRED_SIZE)).addGap(15, 15, 15)))
					.addGroup(
						recInfoPanelLayout
							.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
							.addComponent(objectKeyLabel)
							.addGroup(
								recInfoPanelLayout
									.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
									.addComponent(objectKeyTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 28,
										javax.swing.GroupLayout.PREFERRED_SIZE)
									.addComponent(miniRecorderButton, javax.swing.GroupLayout.PREFERRED_SIZE, 28,
										javax.swing.GroupLayout.PREFERRED_SIZE)
									.addComponent(addEle, javax.swing.GroupLayout.PREFERRED_SIZE, 28,
										javax.swing.GroupLayout.PREFERRED_SIZE))).addContainerGap(25, Short.MAX_VALUE)));

		mainTabPane.addTab("          Recording Information          ", recInfoPanel);
		model = new DefaultTableModel(new Object[][] {

		},
		new String[] { "Keyword", "Id", "Name", "Path", "Data", "Time", "Description", "UI", "SS", " CH", "", "Comments",
		"Edit" }) {
			Class[] types = new Class[] { java.lang.String.class, java.lang.String.class, java.lang.String.class,
				java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class,
				java.lang.Boolean.class, java.lang.Boolean.class, java.lang.Boolean.class, java.lang.String.class,
				java.lang.String.class, java.lang.Boolean.class };
			boolean[] canEdit = new boolean[] { true, true, true, true, true, true, true, true, true, true, false, true, true };

			@Override
			public Class getColumnClass(final int columnIndex) {
				return types[columnIndex];
			}

			@Override
			public boolean isCellEditable(final int rowIndex, final int columnIndex) {
				return canEdit[columnIndex];
			}
		};

		recordingTable.setFont(new java.awt.Font("Trebuchet MS", 1, 10));
		recordingTable.setModel(model);
		recordingTable.getColumnModel().getColumn(0).setPreferredWidth(90);
		recordingTable.getColumnModel().getColumn(1).setPreferredWidth(50);
		recordingTable.getColumnModel().getColumn(2).setPreferredWidth(50);
		recordingTable.getColumnModel().getColumn(3).setPreferredWidth(50);
		recordingTable.getColumnModel().getColumn(4).setPreferredWidth(80);
		recordingTable.getColumnModel().getColumn(5).setPreferredWidth(3);
		recordingTable.getColumnModel().getColumn(6).setPreferredWidth(85);
		recordingTable.getColumnModel().getColumn(7).setPreferredWidth(3);
		recordingTable.getColumnModel().getColumn(8).setPreferredWidth(3);
		recordingTable.getColumnModel().getColumn(9).setPreferredWidth(3);
		recordingTable.getColumnModel().getColumn(11).setPreferredWidth(50);
		recordingTable.getColumnModel().getColumn(10).setMinWidth(0);
		recordingTable.getColumnModel().getColumn(10).setMaxWidth(0);
		recordingTable.getColumnModel().getColumn(10).setWidth(0);
		recordingTable.getColumnModel().getColumn(12).setPreferredWidth(3);
		recordingDetailsCloseBrowserButton.setFont(new java.awt.Font("Trebuchet MS", 1, 10));
		recordingDetailsCloseBrowserButton.setText("Close Browser");
		recordingDetailsCloseBrowserButton.setEnabled(false);
		recExcelScrollPanel.setViewportView(recordingTable);
		excelButton.setFont(new java.awt.Font("Trebuchet MS", 1, 10));
		excelButton.setText("Generate Test Case");
		excelButton.setEnabled(false);
		excelBackButton.setFont(new java.awt.Font("Trebuchet MS", 1, 10));
		excelBackButton.setText("Back");
		excelBackButton.setEnabled(false);
		editCheckbox.setFont(new java.awt.Font("Trebuchet MS", 1, 10));
		editCheckbox.setText("Edit Mode");
		editCheckbox.setEnabled(false);

		rowMenu.add(rowAddItem);
		rowMenu.add(rowDeleteItem);
		tablepopupMenu.add(rowMenu);
		recordingTable.setComponentPopupMenu(tablepopupMenu);

		rowDeleteItem.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(final ActionEvent e) {
				final int[] selectedRows = recordingTable.getSelectedRows();
				if (selectedRows.length > 0) {
					for (int i = selectedRows.length - 1; i >= 0; i--) {
						model.removeRow(selectedRows[i]);
					}
				} else {
					JOptionPane.showMessageDialog(null, "Please select a row to delete");
				}
			}
		});

		rowAddItem.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(final ActionEvent e) {
				final int selectedRow = recordingTable.getSelectedRow();
				if (selectedRow >= 0) {
					setUpKeywordColumn(recordingTable, recordingTable.getColumnModel().getColumn(0));
					model.insertRow(selectedRow, new Object[] { "click", "", "", "", "", 0, "", false, false, false, "", "" });
				} else {
					JOptionPane.showMessageDialog(null, "Please select a row to add");
				}
			}
		});


		final javax.swing.GroupLayout excelButtonPanelLayout = new javax.swing.GroupLayout(excelButtonPanel);
		excelButtonPanel.setLayout(excelButtonPanelLayout);
		excelButtonPanelLayout.setHorizontalGroup(excelButtonPanelLayout.createParallelGroup(
			javax.swing.GroupLayout.Alignment.LEADING).addGroup(
				excelButtonPanelLayout
				.createSequentialGroup()
				.addComponent(recordingDetailsCloseBrowserButton, javax.swing.GroupLayout.PREFERRED_SIZE, 209,
					javax.swing.GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 92, Short.MAX_VALUE)
					.addComponent(excelButton, javax.swing.GroupLayout.PREFERRED_SIZE, 217, javax.swing.GroupLayout.PREFERRED_SIZE)
					.addGap(116, 116, 116).addComponent(editCheckbox).addGap(123, 123, 123).addComponent(excelBackButton)));
		excelButtonPanelLayout.setVerticalGroup(excelButtonPanelLayout.createParallelGroup(
			javax.swing.GroupLayout.Alignment.LEADING).addGroup(
				excelButtonPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(excelButton)
				.addComponent(excelBackButton).addComponent(editCheckbox).addComponent(recordingDetailsCloseBrowserButton)));

		final javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(recDetailsPanel);
		recDetailsPanel.setLayout(jPanel1Layout);
		jPanel1Layout.setHorizontalGroup(jPanel1Layout
			.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
			.addComponent(recExcelScrollPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 905, Short.MAX_VALUE)
			.addGroup(
				jPanel1Layout
					.createSequentialGroup()
					.addContainerGap()
					.addComponent(excelButtonPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE,
						Short.MAX_VALUE).addContainerGap()));
		jPanel1Layout.setVerticalGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(
			jPanel1Layout
				.createSequentialGroup()
				.addComponent(recExcelScrollPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 274, Short.MAX_VALUE)
				.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
				.addComponent(excelButtonPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE,
					javax.swing.GroupLayout.PREFERRED_SIZE)));


		mainTabPane.addTab("          Recording Details          ", recDetailsPanel);

		final javax.swing.GroupLayout modifyTestCasePanelLayout = new javax.swing.GroupLayout(modifyTestCasePanel);
		modifyTestCasePanel.setLayout(modifyTestCasePanelLayout);
		modifyTestCasePanelLayout.setHorizontalGroup(modifyTestCasePanelLayout.createParallelGroup(
			javax.swing.GroupLayout.Alignment.LEADING)
			.addGroup(
				modifyTestCasePanelLayout
					.createSequentialGroup()
					.addGroup(
						modifyTestCasePanelLayout
							.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
							.addGroup(
								modifyTestCasePanelLayout
									.createSequentialGroup()
									.addContainerGap()
									.addGroup(
										modifyTestCasePanelLayout
											.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
											.addComponent(jScrollPane6)
											.addGroup(
												modifyTestCasePanelLayout
													.createSequentialGroup()
													.addGroup(
														modifyTestCasePanelLayout
															.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
															.addComponent(testCaseLabel)
															.addComponent(excelPathLabel, javax.swing.GroupLayout.PREFERRED_SIZE,
																89, javax.swing.GroupLayout.PREFERRED_SIZE))
													.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
													.addGroup(
														modifyTestCasePanelLayout
															.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
															.addGroup(
																modifyTestCasePanelLayout
																	.createSequentialGroup()
																	.addComponent(testCaseCombo,
																		javax.swing.GroupLayout.PREFERRED_SIZE, 247,
																		javax.swing.GroupLayout.PREFERRED_SIZE)
																	.addPreferredGap(
																		javax.swing.LayoutStyle.ComponentPlacement.RELATED)
																	.addComponent(uploadTestCaseButton,
																		javax.swing.GroupLayout.PREFERRED_SIZE, 127,
																		javax.swing.GroupLayout.PREFERRED_SIZE))
															.addGroup(
																modifyTestCasePanelLayout
																	.createSequentialGroup()
																	.addGap(1, 1, 1)
																	.addComponent(excelPathTextField,
																		javax.swing.GroupLayout.PREFERRED_SIZE, 412,
																		javax.swing.GroupLayout.PREFERRED_SIZE)
																	.addGap(18, 18, 18)
																	.addComponent(excelBrowseButton,
																		javax.swing.GroupLayout.PREFERRED_SIZE, 98,
																		javax.swing.GroupLayout.PREFERRED_SIZE)
																	.addGap(18, 18, 18)
																	.addComponent(excelUploadButton,
																		javax.swing.GroupLayout.PREFERRED_SIZE, 131,
																		javax.swing.GroupLayout.PREFERRED_SIZE)))
													.addGap(0, 114, Short.MAX_VALUE))))
							.addGroup(
								modifyTestCasePanelLayout
									.createSequentialGroup()
									.addGap(199, 199, 199)
									.addComponent(modifyExcelButton, javax.swing.GroupLayout.PREFERRED_SIZE, 180,
										javax.swing.GroupLayout.PREFERRED_SIZE)
									.addGap(156, 156, 156)
									.addComponent(backModifyButton, javax.swing.GroupLayout.PREFERRED_SIZE, 180,
										javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 0, Short.MAX_VALUE))).addContainerGap()));
		modifyTestCasePanelLayout.setVerticalGroup(modifyTestCasePanelLayout.createParallelGroup(
			javax.swing.GroupLayout.Alignment.LEADING).addGroup(
			javax.swing.GroupLayout.Alignment.TRAILING,
			modifyTestCasePanelLayout
				.createSequentialGroup()
				.addContainerGap()
				.addGroup(
					modifyTestCasePanelLayout
						.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
						.addComponent(excelPathTextField, javax.swing.GroupLayout.PREFERRED_SIZE,
							javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
						.addComponent(excelBrowseButton).addComponent(excelPathLabel).addComponent(excelUploadButton))
				.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
				.addGroup(
					modifyTestCasePanelLayout
						.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
						.addComponent(testCaseCombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE,
							javax.swing.GroupLayout.PREFERRED_SIZE)
						.addComponent(uploadTestCaseButton, javax.swing.GroupLayout.DEFAULT_SIZE,
							javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE).addComponent(testCaseLabel))
				.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
				.addComponent(jScrollPane6, javax.swing.GroupLayout.PREFERRED_SIZE, 188, javax.swing.GroupLayout.PREFERRED_SIZE)
				.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
				.addGroup(
					modifyTestCasePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
						.addComponent(backModifyButton).addComponent(modifyExcelButton)).addContainerGap()));

		modelModify = new DefaultTableModel(new Object[][] {

		}, new String[] { "Keyword", "Id", "Name", "Path", "Data", "Time", "Description", "UI", "SS", " CH", "", "Comments" }) {
			Class[] types = new Class[] { java.lang.String.class, java.lang.String.class, java.lang.String.class,
				java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class,
				java.lang.Boolean.class, java.lang.Boolean.class, java.lang.Boolean.class, java.lang.String.class,
				java.lang.String.class };
			boolean[] canEdit = new boolean[] { true, true, true, true, true, true, true, true, true, true, false, true };

			@Override
			public Class getColumnClass(final int columnIndex) {
				return types[columnIndex];
			}

			@Override
			public boolean isCellEditable(final int rowIndex, final int columnIndex) {
				return canEdit[columnIndex];
			}
		};

		modifyTestCaseTable.setFont(new java.awt.Font("Trebuchet MS", 1, 10));
		modifyTestCaseTable.setModel(modelModify);
		modifyTestCaseTable.getColumnModel().getColumn(0).setPreferredWidth(90);
		modifyTestCaseTable.getColumnModel().getColumn(1).setPreferredWidth(50);
		modifyTestCaseTable.getColumnModel().getColumn(2).setPreferredWidth(50);
		modifyTestCaseTable.getColumnModel().getColumn(3).setPreferredWidth(50);
		modifyTestCaseTable.getColumnModel().getColumn(4).setPreferredWidth(80);
		modifyTestCaseTable.getColumnModel().getColumn(5).setPreferredWidth(3);
		modifyTestCaseTable.getColumnModel().getColumn(6).setPreferredWidth(85);
		modifyTestCaseTable.getColumnModel().getColumn(7).setPreferredWidth(3);
		modifyTestCaseTable.getColumnModel().getColumn(8).setPreferredWidth(3);
		modifyTestCaseTable.getColumnModel().getColumn(9).setPreferredWidth(3);
		modifyTestCaseTable.getColumnModel().getColumn(11).setPreferredWidth(50);
		modifyTestCaseTable.getColumnModel().getColumn(10).setMinWidth(0);
		modifyTestCaseTable.getColumnModel().getColumn(10).setMaxWidth(0);
		modifyTestCaseTable.getColumnModel().getColumn(10).setWidth(0);

		jScrollPane6.setViewportView(modifyTestCaseTable);
		rowMenuModify.add(rowAddItemModify);
		rowMenuModify.add(rowDeleteItemModify);
		tablepopupMenuModify.add(rowMenuModify);
		modifyTestCaseTable.setComponentPopupMenu(tablepopupMenuModify);

		rowDeleteItemModify.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(final ActionEvent e) {
				final int[] selectedRows = modifyTestCaseTable.getSelectedRows();
				if (selectedRows.length > 0) {
					for (int i = selectedRows.length - 1; i >= 0; i--) {
						modelModify.removeRow(selectedRows[i]);
					}
				} else {
					JOptionPane.showMessageDialog(null, "Please select a row to delete");
				}
			}
		});

		rowAddItemModify.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(final ActionEvent e) {
				final int selectedRow = modifyTestCaseTable.getSelectedRow();
				if (selectedRow >= 0) {
					setUpKeywordColumn(modifyTestCaseTable, modifyTestCaseTable.getColumnModel().getColumn(0));
					modelModify
					.insertRow(selectedRow, new Object[] { "click", "", "", "", "", 0, "", false, false, false, "", "" });
				} else {
					JOptionPane.showMessageDialog(null, "Please select a row to add");
				}
			}
		});

		mainTabPane.addTab("     Modify Test Case     ", modifyTestCasePanel);
		jScrollPane6.setViewportView(modifyTestCaseTable);

		excelPathLabel.setFont(new java.awt.Font("Trebuchet MS", 1, 10));
		excelPathLabel.setForeground(new java.awt.Color(0, 0, 255));
		excelPathLabel.setText("Select Test Suite");

		excelBrowseButton.setFont(new java.awt.Font("Trebuchet MS", 1, 10));
		excelBrowseButton.setText("Browse");

		testCaseLabel.setFont(new java.awt.Font("Trebuchet MS", 1, 10));
		testCaseLabel.setForeground(new java.awt.Color(0, 0, 255));
		testCaseLabel.setText("Test Case");

		uploadTestCaseButton.setFont(new java.awt.Font("Trebuchet MS", 1, 10));
		uploadTestCaseButton.setText("Upload Test Case");

		excelUploadButton.setFont(new java.awt.Font("Trebuchet MS", 1, 10));
		excelUploadButton.setText("Upload Test Suite");

		modifyExcelButton.setFont(new java.awt.Font("Trebuchet MS", 1, 10));
		modifyExcelButton.setText("Modify Test Case");

		backModifyButton.setFont(new java.awt.Font("Trebuchet MS", 1, 10));
		backModifyButton.setText("Back");

		final javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
		getContentPane().setLayout(layout);
		layout
			.setHorizontalGroup(layout
				.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
				.addComponent(headingPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE,
					Short.MAX_VALUE).addComponent(mainTabPane));
		layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(
			layout
				.createSequentialGroup()
				.addComponent(headingPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE,
					javax.swing.GroupLayout.PREFERRED_SIZE).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
				.addComponent(mainTabPane, javax.swing.GroupLayout.PREFERRED_SIZE, 331, Short.MAX_VALUE)));

		excelBrowseButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(final ActionEvent e) {
				final JFileChooser fileDialog = new JFileChooser();
				fileDialog.setFileSelectionMode(JFileChooser.FILES_AND_DIRECTORIES);
				fileDialog.showOpenDialog(null);
				final File file = fileDialog.getSelectedFile();
				String filePath = null;
				try {
					filePath = file.getAbsolutePath();
				} catch (final Exception exp) {
					logger.error(exp.getMessage(), exp);
				}
				excelPathTextField.setText(filePath);
				testCaseCombo.setModel(new javax.swing.DefaultComboBoxModel(new String[0]));
				excelUploadButton.setEnabled(true);
				uploadTestCaseButton.setEnabled(false);
			}

		});

		backModifyButton.addActionListener(new java.awt.event.ActionListener() {
			@Override
			public void actionPerformed(final java.awt.event.ActionEvent evt) {
				dispose();
				setVisible(false);
			}
		});

		excelUploadButton.addActionListener(new java.awt.event.ActionListener() {
			@Override
			public void actionPerformed(final java.awt.event.ActionEvent evt) {
				if (excelPathTextField.getText().contains("xls") && !excelPathTextField.getText().contains("xlsx")) {
					testCaseCombo.setModel(new javax.swing.DefaultComboBoxModel(new String[0]));
					for (int i = modelModify.getRowCount() - 1; i >= 0; i--) {
						modelModify.removeRow(i);
					}
					uploadExcel(excelPathTextField.getText());
					uploadTestCaseButton.setEnabled(true);
				} else {
					JOptionPane.showMessageDialog(null, "Please Enter Valid Excel with 'xls' extension");
				}
			}
		});

		modifyExcelButton.addActionListener(new java.awt.event.ActionListener() {
			@Override
			public void actionPerformed(final java.awt.event.ActionEvent evt) {
				modifyExcel(excelPathTextField.getText(), testCaseComboString);
				logger.info(DateUtility.getSystemInfo() + " : Test Case modification process completed");
			}
		});

		uploadTestCaseButton.addActionListener(new java.awt.event.ActionListener() {
			@Override
			public void actionPerformed(final java.awt.event.ActionEvent evt) {
				for (int i = modelModify.getRowCount() - 1; i >= 0; i--) {
					modelModify.removeRow(i);
				}
				testCaseComboString = (String) testCaseCombo.getSelectedItem();
				prefillExcel(excelPathTextField.getText(), testCaseComboString, modifyTestCaseTable, modelModify);
			}
		});


		recordingDetailsCloseBrowserButton.addActionListener(new java.awt.event.ActionListener() {
			@Override
			public void actionPerformed(final java.awt.event.ActionEvent evt) {
				closeBrowserMethod();
			}
		});

		excelButton.addActionListener(new java.awt.event.ActionListener() {
			@Override
			public void actionPerformed(final java.awt.event.ActionEvent evt) {
				addtoExcel();
				logger.info(DateUtility.getSystemInfo() + " : Test Case recording process completed");
			}
		});

		excelBackButton.addActionListener(new java.awt.event.ActionListener() {
			@Override
			public void actionPerformed(final java.awt.event.ActionEvent evt) {
				dispose();
				setVisible(false);
			}
		});

		miniRecorderButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(final ActionEvent evt) {
				if (!autoRecordingCheckBox.isSelected()) {
					openMiniRecorder();
				} else {
					JOptionPane.showMessageDialog(null, "Please stop auto recording to go to Mini Recorder");
				}
			}
		});

		closeBrowserRI.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(final ActionEvent e) {
				closeBrowserMethod();

			}

		});

		commentsListCombo.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(final ActionEvent e) {
				commentText = (String) ((JComboBox) e.getSource()).getSelectedItem();
				if (commentText.equalsIgnoreCase("select")) {
					commentsInputText.setText("");
					commentsInputText.setEnabled(false);
				} else if (commentText.equalsIgnoreCase("custom reference")) {
					commentsInputText.setText("");
					commentsInputText.setEnabled(true);
				} else {
					commentsInputText.setText(commentText);
					commentsInputText.setEnabled(false);
				}
			}
		});

		masterFailureCheck.addItemListener(new ItemListener() {
			@Override
			public void itemStateChanged(final ItemEvent e) {
				if (masterFailureCheck.isSelected()) {
					failureCheckBox.setSelected(true);
				} else if (!masterFailureCheck.isSelected()) {
					failureCheckBox.setSelected(false);
				}
			}
		});

		masterUICheck.addItemListener(new ItemListener() {
			@Override
			public void itemStateChanged(final ItemEvent e) {
				if (masterUICheck.isSelected()) {
					stepUICheck.setSelected(true);
				} else if (!masterUICheck.isSelected()) {
					stepUICheck.setSelected(false);
				}
			}
		});

		autoRecordingCheckBox.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(final ActionEvent e) {
				final boolean isSelected = ((JCheckBox) e.getSource()).isSelected();
				if (!isRecording) {
					if (isSelected) {
						addEle.setEnabled(false);
						navigationButton.setEnabled(false);
						waitComboBox.setEnabled(false);
						selectTagcombo.setEnabled(false);
						commentsListCombo.setEnabled(false);
						jsCheckBox.setEnabled(false);
						stepUICheck.setEnabled(false);
						screenShotCheckBox.setEnabled(false);
						failureCheckBox.setEnabled(false);
						alertCheckbox.setEnabled(false);
					} else {
						addEle.setEnabled(true);
						navigationButton.setEnabled(true);
						waitComboBox.setEnabled(true);
						selectTagcombo.setEnabled(true);
						commentsListCombo.setEnabled(true);
						jsCheckBox.setEnabled(true);
						stepUICheck.setEnabled(true);
						screenShotCheckBox.setEnabled(true);
						failureCheckBox.setEnabled(true);
						alertCheckbox.setEnabled(true);
					}
				} else {
					autoRecordingCheckBox.setSelected(!isSelected);
					logger.error(DateUtility.getSystemInfo() + " : Please stop the recording on parent window.");
					JOptionPane.showMessageDialog(null, "Please stop the recording on parent window.");
				}

			}
		});

		jsCheckBox.addItemListener(new ItemListener() {
			@Override
			public void itemStateChanged(final ItemEvent e) {

				if (e.getStateChange() == 1) {
					xpathTxt.setEnabled(false);
					jsTextArea.setText(null);
					jsTextArea.setEnabled(true);
					jsTextArea.setEditable(true);

				} else {
					xpathTxt.setEnabled(true);
					jsTextArea.setEnabled(false);
					jsTextArea.setEditable(false);

				}

			}
		});

		chooseFile.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(final ActionEvent e) {
				final JFileChooser fileDialog = new JFileChooser();
				fileDialog.setFileSelectionMode(JFileChooser.FILES_AND_DIRECTORIES);
				fileDialog.showOpenDialog(null);
				final File file = fileDialog.getSelectedFile();
				String filePath = null;
				try {
					filePath = file.getAbsolutePath();
				} catch (final Exception exp) {
					logger.error(exp.getMessage(), exp);
				}
				pathTxt.setText(filePath);
			}

		});

		browserDimensions.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(final ActionEvent e) {
				dimensions = (String) ((JComboBox) e.getSource()).getSelectedItem();
				if (dimensions.startsWith("1280x1024")) {
					dimensionImgLabel.setIcon(imgMiddesk);
				} else if (dimensions.startsWith("1024x768")) {
					dimensionImgLabel.setIcon(imgDesk);
				} else if (dimensions.startsWith("800x600")) {
					dimensionImgLabel.setIcon(imgLap);
				} else if (dimensions.equalsIgnoreCase("select")) {
					dimensionImgLabel.setIcon(null);
				}
			}
		});

		browserComboBox.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(final ActionEvent e) {
				selectedBrowser = (String) ((JComboBox) e.getSource()).getSelectedItem();
				if (selectedBrowser.startsWith("Firefox")) {
					browserImgLabel.setIcon(imgFF);
				} else if (selectedBrowser.startsWith("Chrome")) {
					browserImgLabel.setIcon(imgChrome);
				} else if (selectedBrowser.startsWith("IE")) {
					browserImgLabel.setIcon(imgIE);
				} else if (selectedBrowser.equalsIgnoreCase("select")) {
					browserImgLabel.setIcon(null);
				}
			}
		});

		stepUICheck.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(final ActionEvent e) {
				if (stepUICheck.isSelected()) {
					screenShotCheckBox.setSelected(true);
				}
			}
		});

		screenShotCheckBox.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(final ActionEvent e) {
				if (!screenShotCheckBox.isSelected()) {
					stepUICheck.setSelected(false);
				}
			}
		});

		osComboBox.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(final ActionEvent e) {
				selectedOS = (String) ((JComboBox) e.getSource()).getSelectedItem();
				browserImgLabel.setIcon(null);
				browserComboBox.setModel(new javax.swing.DefaultComboBoxModel(RecorderConstants.BROWSERS_LIST));
				deviceComboBox.setModel(new javax.swing.DefaultComboBoxModel(RecorderConstants.DEVICE_LIST_UI));
				browserDimensions.setModel(new javax.swing.DefaultComboBoxModel(RecorderConstants.DIMENSIONS_LIST));
				osImgLabel.setIcon(null);
				dimensionImgLabel.setIcon(null);
				browserImgLabel.setIcon(null);
				deviceIcon.setIcon(null);
				if (selectedOS.startsWith("Windows")) {
					browserComboBox.setModel(new javax.swing.DefaultComboBoxModel(RecorderConstants.BROWSERS_LIST));
					browserDimensions.setEnabled(false);
					deviceComboBox.setEnabled(false);
					osImgLabel.setIcon(imgWin);
					browserDimensions.setSelectedItem("1280x1024");
				} else if (selectedOS.startsWith("MAC")) {
					browserComboBox.setModel(new javax.swing.DefaultComboBoxModel(RecorderConstants.BROWSERS_LIST));
					browserDimensions.setEnabled(false);
					deviceComboBox.setEnabled(false);
					osImgLabel.setIcon(imgMac);
				} else if (selectedOS.startsWith("Linux")) {
					browserComboBox.setModel(new javax.swing.DefaultComboBoxModel(RecorderConstants.BROWSERS_LIST));
					browserDimensions.setEnabled(false);
					deviceComboBox.setEnabled(false);
					osImgLabel.setIcon(imgLinux);
				} else if (selectedOS.startsWith("Android")) {
					osImgLabel.setIcon(andImg);
					browserComboBox.setModel(new javax.swing.DefaultComboBoxModel(RecorderConstants.BROWSERS_LIST_DEVICE));
					browserDimensions.setEnabled(false);
					deviceComboBox.setEnabled(true);
					browserDimensions.setSelectedItem("N/A");
				} else if (selectedOS.equalsIgnoreCase("select")) {
					browserComboBox.setModel(new javax.swing.DefaultComboBoxModel(RecorderConstants.BROWSERS_LIST));
					browserDimensions.setEnabled(false);
					deviceComboBox.setEnabled(false);
					osImgLabel.setIcon(null);
					browserImgLabel.setIcon(null);
					browserDimensions.setSelectedItem("Select");
				}
			}
		});

		deviceComboBox.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(final ActionEvent e) {
				deviceName = (String) ((JComboBox) e.getSource()).getSelectedItem();
				if (deviceName.equalsIgnoreCase("select")) {
					deviceIcon.setIcon(null);
				} else {
					deviceIcon.setIcon(phnImg);
					dimensions = "N/A";
				}
			}
		});

		selectTagcombo.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(final ActionEvent e) {
				selectedTag = (String) ((JComboBox) e.getSource()).getSelectedItem();
				if (!miniRecorderFlag && selectedTag.equals("Checkbox") && !autoRecordingCheckBox.isSelected()) {
					checkboxTagHandler();
				}
				if (!selectedTag.equals("Select")) {
					tagTxt.setText(selectedTag);
					populateStepDescription(selectedTag);
				} else {
					tagTxt.setText(null);
					stepdescriptionText.setText(null);
				}
				itemToBePaste.setEnabled(false);
				if (tagTxt.getText().equals("Paste") || tagTxt.getText().equals("VerifyElementTextPresent")
					|| tagTxt.getText().equals("VerifyElementTextContain")) {
					itemToBePaste.setEnabled(true);
				} else {
					itemToBePaste.setEnabled(false);
				}
			}
		});

		waitComboBox.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(final ActionEvent e) {
				waitTime = (String) ((JComboBox) e.getSource()).getSelectedItem();
				if (waitTime != null && waitTime.equals("Auto")) {
					waitTime = "0";
				}

			}
		});

		openBrowser.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(final ActionEvent e) {
				File file = null;
				FileChannel channel = null;
				FileLock lock = null;
				try {
					if (pathTxt.getText() != null && pathTxt.getText().length() > 0
						&& pathTxt.getText().toLowerCase().endsWith("xls")) {
						file = new File(pathTxt.getText());
					} else {
						file = null;
					}

				} catch (final Exception exp) {
					JOptionPane.showMessageDialog(null, "Excel file not present.");
				}

				try {
					if (file != null) {
						channel = new RandomAccessFile(file, "rw").getChannel();
						lock = channel.tryLock();
					} else {
						channel = null;
						lock = null;
					}
					selectedPath = pathTxt.getText();
					startSpy.setEnabled(true);
					miniRecorderButton.setEnabled(true);
					excelButton.setEnabled(false);
					excelBackButton.setEnabled(false);
					mainTabPane.setEnabledAt(0, false);
					mainTabPane.setEnabledAt(1, false);
					mainTabPane.setEnabledAt(2, true);
					mainTabPane.setEnabledAt(3, true);
					mainTabPane.setEnabledAt(4, false);
					closeBrowserRI.setEnabled(true);
					recordingDetailsCloseBrowserButton.setEnabled(true);
					openBrowser.setEnabled(false);
					editCheckbox.setEnabled(true);
					selectedBrowser = (String) browserComboBox.getSelectedItem();
					selectedOS = (String) osComboBox.getSelectedItem();
					dimensions = selectedOS.equals("Android") ? "N/A" : (String) browserDimensions.getSelectedItem();

					if (urlTxt.getText() != null && urlTxt.getText().trim().length() > 0 && processTxt.getText() != null
						&& processTxt.getText().trim().length() > 0 && pathTxt.getText() != null && pathTxt.getText().length() > 0) {

						if (!processTxt.getText().trim().contains(".") && !processTxt.getText().trim().contains("#")) {

							if (urlTxt.getText() != null && urlTxt.getText().trim().length() > 0
								&& (urlTxt.getText().startsWith("http://") || urlTxt.getText().startsWith("https://"))) {

								if (pathTxt.getText().contains("xls") && !pathTxt.getText().contains("xlsx")) {
									url = urlTxt.getText();
									if (selectedOS != null && !selectedOS.equals("Select")) {
										if (selectedBrowser != null && !selectedBrowser.equals("Select")) {
											String[] parts = null;
											if (dimensions != null && dimensions != "Select") {
												if (dimensions.contains("x")) {
													parts = dimensions.split("x");
													width = Integer.parseInt(parts[0]);
													height = Integer.parseInt(parts[1]);
												}
												if (checkExcel(pathTxt.getText())) {
													driver = InstantiateDriver.createDriver(selectedBrowser, url, height, width,
														selectedOS, deviceName);
													try {
														driver.get(url);
														mainTabPane.setSelectedIndex(2);
														commentsInputText.setEnabled(false);
														openMiniRecorder();
													} catch (final Exception exp) {
														logger.error(" Error in Instatiating Driver for " + selectedBrowser
															+ " And " + url
															+ "showing message: Please check your network connection");
														JOptionPane.showMessageDialog(null, "Please check your network connection");
													}
													if (selectedOS.equals("Android")) {
														final int viewportWidth = ((Long) ((JavascriptExecutor) driver)
															.executeScript("return document.body.clientWidth")).intValue();
														final int viewportHeight = ((Long) ((JavascriptExecutor) driver)
															.executeScript("return window.innerHeight")).intValue();
														driver.manage().window()
															.setSize(new Dimension(viewportWidth, viewportHeight));
													}
													if (driver == null) {
														startSpy.setEnabled(false);
														closeBrowserRI.setEnabled(false);
														recordingDetailsCloseBrowserButton.setEnabled(false);
														openBrowser.setEnabled(true);
														JOptionPane.showMessageDialog(null,
															"Driver could not be loaded. Please try again.");
													} else {
														if (!previousWindow.contains(driver.getWindowHandle())) {
															previousWindow.add(driver.getWindowHandle());

														}
													}
												} else {
													startSpy.setEnabled(false);
													closeBrowserRI.setEnabled(false);
													recordingDetailsCloseBrowserButton.setEnabled(false);
													openBrowser.setEnabled(true);
													JOptionPane.showMessageDialog(null,
														"Excel File doesn't exist. Please provide a valid Excel file.");
												}
											} else {
												startSpy.setEnabled(false);
												closeBrowserRI.setEnabled(false);
												recordingDetailsCloseBrowserButton.setEnabled(false);
												openBrowser.setEnabled(true);
												JOptionPane.showMessageDialog(null, "Please select browser dimensions");
											}
										} else {
											startSpy.setEnabled(false);
											closeBrowserRI.setEnabled(false);
											recordingDetailsCloseBrowserButton.setEnabled(false);
											openBrowser.setEnabled(true);
											JOptionPane.showMessageDialog(null, "Please select Browser");
										}
									} else {
										startSpy.setEnabled(false);
										closeBrowserRI.setEnabled(false);
										recordingDetailsCloseBrowserButton.setEnabled(false);
										openBrowser.setEnabled(true);
										JOptionPane.showMessageDialog(null, "Please select operating system");
									}
								} else {
									startSpy.setEnabled(false);
									closeBrowserRI.setEnabled(false);
									recordingDetailsCloseBrowserButton.setEnabled(false);
									openBrowser.setEnabled(true);
									JOptionPane.showMessageDialog(null, "Please Enter Valid Excel with 'xls' extension");
								}
							} else {
								startSpy.setEnabled(false);
								closeBrowserRI.setEnabled(false);
								recordingDetailsCloseBrowserButton.setEnabled(false);
								openBrowser.setEnabled(true);
								JOptionPane.showMessageDialog(null,
									"Please Enter Valid Url that starts with either 'http://'or 'https://'");
							}
						} else {
							startSpy.setEnabled(false);
							closeBrowserRI.setEnabled(false);
							recordingDetailsCloseBrowserButton.setEnabled(false);
							openBrowser.setEnabled(true);
							JOptionPane.showMessageDialog(null, "Please remove '.' or '#' special character from Test Case Name.");
						}
					} else {
						startSpy.setEnabled(false);
						closeBrowserRI.setEnabled(false);
						recordingDetailsCloseBrowserButton.setEnabled(false);
						openBrowser.setEnabled(true);
						JOptionPane.showMessageDialog(null, "Please fill all Mandatory Fields marked *");
					}

				} catch (final Exception e4) {
					logger.error(DateUtility.getSystemInfo() + " : Please close the selected excel file");
					logger.error(e4.getMessage(), e4);
					startSpy.setEnabled(false);
					closeBrowserRI.setEnabled(false);
					recordingDetailsCloseBrowserButton.setEnabled(false);
					openBrowser.setEnabled(true);
					JOptionPane.showMessageDialog(null, "Please close the selected excel file");
				} finally {
					if (lock != null && lock.isValid()) {
						try {
							channel.close();
							lock.release();

						} catch (final Exception e1) {
							logger.error(e1.getMessage(), e1);
						}
					}
					if (file != null) {
						file = null;
					}
					prefillExcel(pathTxt.getText(), processTxt.getText(), recordingTable, model);
				}
			}

		});

		childBrowser.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(final ActionEvent e) {
				if (!isRecording) {
					final Set<String> windows = driver.getWindowHandles();
					final Iterator<String> itr = windows.iterator();
					String lastWindow = "";
					while (itr.hasNext()) {
						lastWindow = itr.next();
					}
					if (windows.size() <= 1) {
						logger.error(DateUtility.getSystemInfo() + " : No child window is open");
						JOptionPane.showMessageDialog(null, "No child window is open.");
					} else {
						driver.switchTo().window(lastWindow);
						if (!previousWindow.contains(lastWindow)) {
							previousWindow.add(lastWindow);
						}
						String tableWaitTime;
						boolean uiCheck = false;
						boolean screenShotCheck = false;
						boolean failureCheck = false;
						if (waitTime == null || waitTime == "Auto") {
							waitTime = "0";
							tableWaitTime = waitTime;
						} else {
							tableWaitTime = waitTime;
						}

						if (stepUICheck.isSelected()) {
							uiCheck = true;
						}

						if (screenShotCheckBox.isSelected()) {
							screenShotCheck = true;
						}
						if (failureCheckBox.isSelected()) {
							failureCheck = true;
						}

						model.addRow(new Object[] { "gotochildwindow", "", "", "", "", tableWaitTime, "Go to child window",
							uiCheck, screenShotCheck, failureCheck, commentsInputText.getText(), objectKeyTextField.getText() });
					}

				} else {
					logger.error(DateUtility.getSystemInfo() + " : Please stop the recording on parent window.");
					JOptionPane.showMessageDialog(null, "Please stop the recording on parent window.");
				}

			}
		});

		parentBrowser.addActionListener(new ActionListener() {

			/*
			 * (non-Javadoc)
			 * 
			 * @see
			 * java.awt.event.ActionListener#actionPerformed(java.awt.event.
			 * ActionEvent)
			 */
			@Override
			public void actionPerformed(final ActionEvent e) {
				String parentHandler = null;
				if (!isRecording) {
					// String childhandler = null;
					try {
						@SuppressWarnings("unused")
						final String childhandler = driver.getWindowHandle();
						driver.close();
						parentHandler = previousWindow.get(previousWindow.size() - 2);
					} catch (final Exception exp) {
						logger.error(exp.getMessage(), exp);
						parentHandler = previousWindow.get(previousWindow.size() - 2);
					}

					if (parentHandler != null) {
						driver.switchTo().window(parentHandler);
						previousWindow.remove(previousWindow.size() - 1);
						String tableWaitTime;
						boolean uiCheck = false;
						boolean screenShotCheck = false;
						boolean failureCheck = false;
						if (waitTime == null || waitTime == "Auto") {
							waitTime = "0";
							tableWaitTime = waitTime;
						} else {
							tableWaitTime = waitTime;
						}

						if (stepUICheck.isSelected()) {
							uiCheck = true;
						}

						if (screenShotCheckBox.isSelected()) {
							screenShotCheck = true;
						}
						if (failureCheckBox.isSelected()) {
							failureCheck = true;
						}

						model.addRow(new Object[] { "backtoparent", "", "", "", "", tableWaitTime, "Return to parent window",
							uiCheck, screenShotCheck, failureCheck, commentsInputText.getText(), objectKeyTextField.getText() });

					} else {
						logger.error(DateUtility.getSystemInfo() + " : There is no parent window.");
						JOptionPane.showMessageDialog(null, "There is no parent window.");
					}
				} else {
					logger.error(DateUtility.getSystemInfo() + " : Please stop the recording on child window.");
					JOptionPane.showMessageDialog(null, "Please stop the recording on child window.");
				}
			}
		});

		startSpy.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(final ActionEvent e) {
				try {
					if (alertCheckbox.isSelected() && checkAlert()) {
						handleAlertBefore();
					}
					if (autoRecordingCheckBox.isSelected()) {
						startAutoRecording();
					} else {
						startRecording();
					}
					Thread.sleep(1000);

				} catch (final UnhandledAlertException uexp) {
					logger.error(uexp.getMessage(), uexp);
					handleAlert(uexp);
				} catch (final Exception e1) {
					logger.error(e1.getMessage(), e1);
				}
			}
		});

		stopSpy.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(final ActionEvent e) {
				navigationButton.setEnabled(false);
				alertCheckbox.setSelected(false);
				stopRecording();
			}
		});

		addEle.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(final ActionEvent e) {
				addElementToTable();

			}
		});
		navigationButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(final ActionEvent e) {
				if (!propagationFlag) {
					propagationFlag = true;
					navigationButton.setText("Navigation Allowed");
					navigationButton.setFont(new Font("Tahoma", Font.BOLD, 10));
					navigationButton.setIcon(imgNavigate);
					InsertField.executeScript("var mrh = document.getElementById('mavunoRecHid'); if(mrh) { mrh.value=''; }",
						driver);
					StartExecution.propagationFlag = propagationFlag;
				} else {
					propagationFlag = false;
					navigationButton.setIcon(imgClose);
					navigationButton.setText("Navigation Stopped");
					navigationButton.setFont(new Font("Tahoma", Font.BOLD, 10));
					StartExecution.propagationFlag = propagationFlag;
				}

			}
		});
		pack();
	}

	/**
	 * Upload excel.
	 *
	 * @param uploadPath
	 *            the upload path
	 */
	@SuppressWarnings({ "unchecked", "rawtypes" })
	private void uploadExcel(final String uploadPath) {
		FileInputStream filein = null;
		try {
			filein = new FileInputStream(uploadPath);
		} catch (final IOException ex) {
			logger.error(DateUtility.getSystemInfo() + " : Excel File doesn't exist. Please provide a valid Excel file.");
			logger.error(ex.getMessage(), ex);
			JOptionPane.showMessageDialog(null, "Excel File doesn't exist. Please provide a valid Excel file.");
		}
		Workbook workBook = null;
		List<String> testCaseList = new ArrayList<String>();
		if (filein != null) {
			try {
				workBook = Workbook.getWorkbook(filein);
				testCaseList = Arrays.asList(workBook.getSheetNames());
			} catch (final BiffException e) {
				logger.error(e.getMessage());
			} catch (final IOException e1) {
				logger.error(e1.getMessage());
			}
			testCaseCombo.setModel(new javax.swing.DefaultComboBoxModel(testCaseList.toArray(new String[testCaseList.size()])));
		}
	}

	/**
	 * Check excel.
	 *
	 * @param path
	 *            the path
	 * @return true, if successful
	 */
	private boolean checkExcel(final String path) {
		final File file = new File(path);
		return file.isFile();
	}

	/**
	 * Prefill excel.
	 *
	 * @param excelPath
	 *            the excel path
	 * @param testcaseName
	 *            the testcase name
	 * @param table
	 *            the table
	 * @param model
	 *            the model
	 */
	private void prefillExcel(final String excelPath, final String testcaseName, final JTable table, final DefaultTableModel model) {
		final ExcelPrefiller excelPrefiller = new ExcelPrefiller();
		final List<StepDetails> stepDetailsList = excelPrefiller.readFromExcelSheet(excelPath, testcaseName);
		if (stepDetailsList != null && stepDetailsList.size() > 0) {
			setUpKeywordColumn(table, table.getColumnModel().getColumn(0));
			for (final StepDetails sep : stepDetailsList) {
				model.addRow(new Object[] { sep.getKeyword(), sep.getId(), sep.getName(), sep.getXpath(), sep.getData(),
					sep.getWaitTime(), sep.getStepDescription(), sep.isUIRequired(), sep.isScreenshotRequired(),
					sep.isFailureCheck(), sep.getObjectKey(), sep.getComments() });
			}
		}
	}

	/**
	 * Stop recording.
	 */
	private void stopRecording() {
		logger.info(DateUtility.getSystemInfo() + " : Recording Paused.");
		startSpy.setEnabled(true);
		closeBrowserRI.setEnabled(true);
		recordingDetailsCloseBrowserButton.setEnabled(true);
		childBrowser.setEnabled(true);
		parentBrowser.setEnabled(true);
		try {
			if (executor != null && !executor.isTerminated() && !executor.isShutdown()) {
				StartExecution.loop = false;
				executor.shutdownNow();
				idTxt.setText(null);
				nameTxt.setText(null);
				xpathTxt.setText(null);
				valueClickedText.setText(null);
				tagTxt.setText(null);
				commentsInputText.setText(null);
				selectTagcombo.setSelectedIndex(0);
				waitComboBox.setSelectedIndex(0);
				jsCheckBox.setSelected(false);
				jsTextArea.setText(null);
				stepdescriptionText.setText(null);
				objectKeyTextField.setText(null);
				//commentsListCombo.setSelectedIndex(0);
			}
			StopExecution.removeScript(driver);
			isRecording = false;
			stopSpy.setEnabled(false);
		} catch (final Exception exp) {
			logger.error(DateUtility.getSystemInfo() + " : Recording not running.");
			logger.error(exp.getMessage(), exp);
			JOptionPane.showMessageDialog(null, "Recording not running");
		}
		logger.info(DateUtility.getSystemInfo() + " : Recording resumed.");
	}

	/**
	 * Start recording.
	 *
	 * @throws JSONException
	 *             the JSON exception
	 */
	private void startRecording() throws JSONException {
		navigationButton.setEnabled(true);
		addEle.setEnabled(true);
		stopSpy.setEnabled(true);
		closeBrowserRI.setEnabled(false);
		recordingDetailsCloseBrowserButton.setEnabled(false);
		startSpy.setEnabled(false);
		if (pathTxt.getText() != null && pathTxt.getText().trim().length() > 0) {
			if (driver != null) {
				sr = new StartExecution(driver, idTxt, nameTxt, xpathTxt, valueClickedText, tagTxt, childCount, selectTagcombo,
					null, commentsInputText, objectKeyTextField, autoRecordingCheckBox.isSelected());
				executor = Executors.newSingleThreadExecutor();
				executor.execute(sr);
				isRecording = true;
			}
		} else {
			logger.error(DateUtility.getSystemInfo() + " : Excel file not selected.");
			JOptionPane.showMessageDialog(null, "Excel file not selected");
		}
		InsertField.insertHighlighter(driver);
		logger.info(DateUtility.getSystemInfo() + " : Recording started.");
	}

	/**
	 * Start recording.
	 *
	 * @throws JSONException
	 *             the JSON exception
	 */
	private void startAutoRecording() throws JSONException {
		navigationButton.setEnabled(true);
		addEle.setEnabled(false);
		stopSpy.setEnabled(true);
		closeBrowserRI.setEnabled(false);
		recordingDetailsCloseBrowserButton.setEnabled(false);
		startSpy.setEnabled(false);
		String tableWaitTime;
		boolean uiCheck = false;
		boolean screenShotCheck = false;
		boolean failureCheck = false;
		if (waitTime == null || waitTime == "Auto") {
			waitTime = "0";
			tableWaitTime = waitTime;
		} else {
			tableWaitTime = waitTime;
		}

		if (stepUICheck.isSelected()) {
			uiCheck = true;
		}

		if (screenShotCheckBox.isSelected()) {
			screenShotCheck = true;
		}
		if (failureCheckBox.isSelected()) {
			failureCheck = true;
		}
		if (pathTxt.getText() != null && pathTxt.getText().trim().length() > 0) {
			if (driver != null) {
				sr = new StartExecution(driver, idTxt, nameTxt, xpathTxt, valueClickedText, tagTxt, childCount, selectTagcombo,
					null, commentsInputText, objectKeyTextField, model, tableWaitTime, uiCheck, screenShotCheck, failureCheck,
					autoRecordingCheckBox.isSelected(), recordingTable);
				executor = Executors.newSingleThreadExecutor();
				executor.execute(sr);
				isRecording = true;
			}
		} else {
			logger.error(DateUtility.getSystemInfo() + " : Excel file not selected.");
			JOptionPane.showMessageDialog(null, "Excel file not selected");
		}
		InsertField.insertHighlighter(driver);
		logger.info(DateUtility.getSystemInfo() + " : Recording started.");
	}


	/**
	 * Adds the element to table.
	 *
	 * @return true, if successful
	 */
	@SuppressWarnings("unchecked")
	private boolean addElementToTable() {
		final boolean returnValue = false;
		if (!selectedTag.equals("Select")) {
			String tableWaitTime;
			String tableXpath;
			String dataValue;
			boolean uiCheck = false;
			boolean screenShotCheck = false;
			boolean failureCheck = false;
			if (waitTime == null || waitTime == "Auto") {
				waitTime = "0";
				tableWaitTime = waitTime;
			} else {
				tableWaitTime = waitTime;
			}

			if (jsCheckBox.isSelected()) {
				tableXpath = jsTextArea.getText();

			} else {
				tableXpath = xpathTxt.getText();
			}

			if (stepUICheck.isSelected()) {
				uiCheck = true;
			}

			if (screenShotCheckBox.isSelected()) {
				screenShotCheck = true;
			}
			if (failureCheckBox.isSelected()) {
				failureCheck = true;
			}

			childCount = StartExecution.childCount;
			if (tagTxt.getText().equals("Copy")) {

				if (childCount > 0) {
					logger.error(DateUtility.getSystemInfo()
						+ " : Recorder can't copy this element. Recorder can copy only text or Labels.");
					JOptionPane
					.showMessageDialog(null, "Recorder can't copy this element. Recorder can copy only text or Labels. ");
					return returnValue;
				}
				if (valueClickedText.getText() == null || valueClickedText.getText().length() == 0) {
					logger.error(DateUtility.getSystemInfo() + " : Please provide value Text.");
					JOptionPane.showMessageDialog(null, "Please provide value Text");
					return returnValue;
				} else {
					itemToBePaste.addItem(valueClickedText.getText());
					dataValue = KeyConstants.STARTING_REGEX_FOR_COPIED_VALUE + valueClickedText.getText()
						+ KeyConstants.ENDING_REGEX_FOR_COPIED_VALUE;

				}
			} else {
				dataValue = valueClickedText.getText();
			}
			final String pasteValue = itemToBePaste.getSelectedItem().toString();
			if (tagTxt.getText().equals("Paste")) {
				if (pasteValue != null && pasteValue.length() > 0) {
					valueClickedText.setText(itemToBePaste.getSelectedItem().toString());
					dataValue = KeyConstants.STARTING_REGEX_FOR_COPIED_VALUE + valueClickedText.getText()
						+ KeyConstants.ENDING_REGEX_FOR_COPIED_VALUE;

				} else {
					logger.error(DateUtility.getSystemInfo() + " : Please select a value from paste combo-box.");
					JOptionPane.showMessageDialog(null, "Please select a value from paste combo-box.");
					return returnValue;
				}
			}
			if (tagTxt.getText().equals("VerifyElementTextPresent") || tagTxt.getText().equals("VerifyElementTextContain")) {
				if (pasteValue != null && pasteValue.length() > 0) {
					valueClickedText.setText(pasteValue);
					dataValue = KeyConstants.STARTING_REGEX_FOR_COPIED_VALUE + valueClickedText.getText()
						+ KeyConstants.ENDING_REGEX_FOR_COPIED_VALUE;

				}
			}
			if (tagTxt.getText().equals("NavigateToUrl")) {
				if (!isRecording) {
					if (selectTagcombo.getSelectedIndex() != 0) {
						navigateToUrl();
					} else {
						logger.error(DateUtility.getSystemInfo() + " : Please select a Proper Keyword");
						JOptionPane.showMessageDialog(null, "Please select a Proper Keyword");
						return returnValue;
					}
				} else {
					logger.error(DateUtility.getSystemInfo() + " : Please stop the recording on parent window.");
					JOptionPane.showMessageDialog(null, "Please stop the recording on parent window.");
					return returnValue;
				}

			} else {
				if (tagTxt.getText().equals("CloseNavigatedUrl")) {
					closeNavigatedUrl();
				}
			}
			final List<Integer> numData = new ArrayList<Integer>();
			for (int count = 0; count < model.getRowCount(); count++) {
				if (model.getValueAt(count, 12) != null && (Boolean) model.getValueAt(count, 12)) {
					numData.add(count);
				}
			}
			if (numData.size() > 0 && !editCheckbox.isSelected()) {
				logger.error(DateUtility.getSystemInfo() + " : To edit the selected row edit mode should be enabled.");
				JOptionPane.showMessageDialog(null, " To edit the selected row edit mode should be enabled.");
			} else if (editCheckbox.isSelected()) {
				if (numData.size() != 1) {
					logger.error(DateUtility.getSystemInfo() + " : Edit mode is enabled. Please select only one row to edit.");
					JOptionPane.showMessageDialog(null, "Edit mode is enabled. Please select only one row to edit.");
				} else {
					setUpKeywordColumn(recordingTable, recordingTable.getColumnModel().getColumn(0));
					model.insertRow(numData.get(0), new Object[] { selectedTag.toLowerCase(), idTxt.getText(), nameTxt.getText(),
						tableXpath, dataValue, tableWaitTime, stepdescriptionText.getText(), uiCheck, screenShotCheck,
						failureCheck, objectKeyTextField.getText(), commentsInputText.getText() });
					model.removeRow(numData.get(0) + 1);
					editCheckbox.setSelected(false);
				}
			} else {
				setUpKeywordColumn(recordingTable, recordingTable.getColumnModel().getColumn(0));
				model.addRow(new Object[] { selectedTag.toLowerCase(), idTxt.getText(), nameTxt.getText(), tableXpath, dataValue,
					tableWaitTime, stepdescriptionText.getText(), uiCheck, screenShotCheck, failureCheck,
					objectKeyTextField.getText(), commentsInputText.getText() });
			}

			selectTagcombo.setSelectedIndex(0);
			waitComboBox.setSelectedIndex(0);
			jsTextArea.setText(null);
			stepdescriptionText.setText(null);
			jsCheckBox.setSelected(false);
			stepUICheck.setSelected(false);
			screenShotCheckBox.setSelected(true);
			alertCheckbox.setSelected(false);
			idTxt.setText(null);
			nameTxt.setText(null);
			xpathTxt.setText(null);
			valueClickedText.setText(null);
			commentsInputText.setText(null);
			objectKeyTextField.setText(null);

			if (masterFailureCheck.isSelected()) {
				failureCheckBox.setSelected(true);
			} else {
				failureCheckBox.setSelected(false);
			}

			if (masterUICheck.isSelected()) {
				stepUICheck.setSelected(true);
			} else {
				stepUICheck.setSelected(false);
			}

			if (tagTxt.getText().equals("Copy")) {
				if (valueClickedText.getText() != null && valueClickedText.getText().length() > 0) {
					itemToBePaste.addItem(valueClickedText.getText());
				}
			}
			tagTxt.setText(null);
			valueClickedText.setText(null);
			childCount = 0;
			itemToBePaste.setSelectedIndex(0);
			return true;
		}
		return returnValue;
	}

	/**
	 * Adds the element.
	 *
	 * @return true, if successful
	 */
	@SuppressWarnings({ "unused", "unchecked" })
	private boolean addElement() {
		final boolean returnValue = false;
		if (processTxt.getText() != null && processTxt.getText().trim().length() > 0) {
			testcaseName = processTxt.getText().trim();
			populateStepDescription(selectedTag);
			url = urlTxt.getText();

			try {
				element = new JSONObject();
				element.put("id", idTxt.getText());
				element.put("name", nameTxt.getText());

				element.put("tagName", tagTxt.getText());
				element.put("stepDes", stepdescriptionText.getText());
				element.put("comments", commentsInputText.getText());
				element.put("objectKey", objectKeyTextField.getText());

				if (waitTime == null || waitTime == "Auto") {
					waitTime = "0";
					element.put("waitTime", waitTime);
				} else {
					element.put("waitTime", waitTime);
				}

				if (jsCheckBox.isSelected()) {
					element.put("path", jsTextArea.getText());
				} else {
					element.put("path", xpathTxt.getText());
				}

				if (stepUICheck.isSelected()) {
					element.put("uiCheck", "Y");
				} else {
					element.put("uiCheck", "N");
				}

				if (screenShotCheckBox.isSelected()) {
					element.put("screenshotFlag", "Y");
				} else {
					element.put("screenshotFlag", "N");
				}

				if (failureCheckBox.isSelected()) {
					element.put("failureCheck", "Y");
				} else {
					element.put("failureCheck", "N");
				}

				childCount = StartExecution.childCount;
				if (tagTxt.getText().equals("Copy")) {

					if (childCount > 0) {
						logger.error(DateUtility.getSystemInfo()
							+ " : Recorder can't copy this element. Recorder can copy only text or Labels.");
						JOptionPane.showMessageDialog(null,
							"Recorder can't copy this element. Recorder can copy only text or Labels. ");
						return returnValue;
					}
					if (valueClickedText.getText() == null || valueClickedText.getText().length() == 0) {
						logger.error(DateUtility.getSystemInfo() + " : Please provide value Text.");
						JOptionPane.showMessageDialog(null, "Please provide value Text");
						return returnValue;
					} else {
						itemToBePaste.addItem(valueClickedText.getText());
						element.put("value", KeyConstants.STARTING_REGEX_FOR_COPIED_VALUE + valueClickedText.getText()
							+ KeyConstants.ENDING_REGEX_FOR_COPIED_VALUE);
					}
				} else {
					element.put("value", valueClickedText.getText());
				}
				final String pasteValue = itemToBePaste.getSelectedItem().toString();
				if (tagTxt.getText().equals("Paste")) {
					if (pasteValue != null && pasteValue.length() > 0) {
						valueClickedText.setText(itemToBePaste.getSelectedItem().toString());
						element.put("value", KeyConstants.STARTING_REGEX_FOR_COPIED_VALUE + valueClickedText.getText()
							+ KeyConstants.ENDING_REGEX_FOR_COPIED_VALUE);
					} else {
						logger.error(DateUtility.getSystemInfo() + " : Please select a value from paste combo-box.");
						JOptionPane.showMessageDialog(null, "Please select a value from paste combo-box.");
						return returnValue;
					}
				}
				if (tagTxt.getText().equals("VerifyElementTextPresent") || tagTxt.getText().equals("VerifyElementTextContain")) {
					if (pasteValue != null && pasteValue.length() > 0) {
						valueClickedText.setText(pasteValue);
						element.put("value", KeyConstants.STARTING_REGEX_FOR_COPIED_VALUE + valueClickedText.getText()
							+ KeyConstants.ENDING_REGEX_FOR_COPIED_VALUE);
					}
				}

				if (tagTxt.getText().equals("NavigateToUrl")) {
					if (!isRecording) {
						final CreateTestCase testCaseCreator = new CreateTestCase();
						if (selectTagcombo.getSelectedIndex() != 0) {
							if (pathTxt.getText() != null && pathTxt.getText().length() > 0
								&& pathTxt.getText().toLowerCase().endsWith("xls")) {
								testCaseCreator.testCase(element, testcaseName, pathTxt.getText(), desTxt.getText(),
									testerTxt.getText(), getElementList(), dimensions, selectedBrowser, url, selectedOS, driver,
									previousWindow, deviceName);
							} else {
								logger.error(DateUtility.getSystemInfo()
									+ " : Please enter proper excel sheet path with .xls extention");
								JOptionPane.showMessageDialog(null, "Please enter proper excel sheet path with .xls extention");
								return returnValue;
							}
						} else {
							logger.error(DateUtility.getSystemInfo() + " : Please select a Proper Keyword");
							JOptionPane.showMessageDialog(null, "Please select a Proper Keyword");
							return returnValue;
						}
					} else {
						logger.error(DateUtility.getSystemInfo() + " : Please stop the recording on parent window.");
						JOptionPane.showMessageDialog(null, "Please stop the recording on parent window.");
						return returnValue;
					}

				} else {
					if (tagTxt.getText().equals("CloseNavigatedUrl")) {
						closeNavigatedUrl();
					}
					final CreateTestCase testCaseCreator = new CreateTestCase();
					if (selectTagcombo.getSelectedIndex() != 0) {
						if (pathTxt.getText() != null && pathTxt.getText().length() > 0
							&& pathTxt.getText().toLowerCase().endsWith("xls")) {
							testCaseCreator.testCase(element, testcaseName, pathTxt.getText(), desTxt.getText(),
								testerTxt.getText(), getElementList(), dimensions, selectedBrowser, url, selectedOS, driver,
								previousWindow, deviceName);
						} else {
							logger.error(DateUtility.getSystemInfo()
								+ " : Please enter proper excel sheet path with .xls extention");
							JOptionPane.showMessageDialog(null, "Please enter proper excel sheet path with .xls extention");
							return returnValue;
						}
					} else {
						logger.error(DateUtility.getSystemInfo() + " : Please select a Proper Keyword");
						JOptionPane.showMessageDialog(null, "Please select a Proper Keyword");
						return returnValue;
					}
				}

				selectTagcombo.setSelectedIndex(0);
				waitComboBox.setSelectedIndex(0);
				jsTextArea.setText(null);
				stepdescriptionText.setText(null);
				jsCheckBox.setSelected(false);
				stepUICheck.setSelected(false);
				screenShotCheckBox.setSelected(true);
				idTxt.setText(null);
				nameTxt.setText(null);
				xpathTxt.setText(null);
				valueClickedText.setText(null);
				commentsInputText.setText(null);
				objectKeyTextField.setText(null);
				//commentsListCombo.setSelectedIndex(0);
				commentsInputText.setEnabled(false);
				if (masterFailureCheck.isSelected()) {
					failureCheckBox.setSelected(true);
				} else {
					failureCheckBox.setSelected(false);
				}

				if (masterUICheck.isSelected()) {
					stepUICheck.setSelected(true);
				} else {
					stepUICheck.setSelected(false);
				}

				if (tagTxt.getText().equals("Copy")) {
					if (valueClickedText.getText() != null && valueClickedText.getText().length() > 0) {
						itemToBePaste.addItem(valueClickedText.getText());
					}
				}
				tagTxt.setText(null);
				valueClickedText.setText(null);
				childCount = 0;
				itemToBePaste.setSelectedIndex(0);
				return true;
			} catch (final InvalidFormatException exp) {
				logger.error(DateUtility.getSystemInfo() + " : Please enter test case name");
				logger.error(exp.getMessage(), exp);
				JOptionPane.showMessageDialog(null, "Please enter test case name");
				return returnValue;

			} catch (final JSONException exp1) {
				logger.error(DateUtility.getSystemInfo() + " : Please enter test case name");
				logger.error(exp1.getMessage(), exp1);
				JOptionPane.showMessageDialog(null, "Please enter test case name");
				return returnValue;
			}

		} else {
			logger.error(DateUtility.getSystemInfo() + " : Please enter test case name");
			JOptionPane.showMessageDialog(null, "Please enter test case name");
			return returnValue;
		}
	}

	/**
	 * Close navigated url.
	 */
	private void closeNavigatedUrl() {
		if (!isRecording) {
			String parentHandler = null;
			try {
				driver.close();
				parentHandler = previousWindow.get(previousWindow.size() - 2);
			} catch (final Exception exp) {
				logger.error(exp.getMessage(), exp);
				parentHandler = previousWindow.get(previousWindow.size() - 2);
			}
			if (parentHandler != null) {
				driver.switchTo().window(parentHandler);
				previousWindow.remove(previousWindow.size() - 1);
			} else {
				logger.error(DateUtility.getSystemInfo() + " : There is no parent window.");
				JOptionPane.showMessageDialog(null, "There is no parent window.");
			}
		} else {
			logger.error(DateUtility.getSystemInfo() + " : Please stop the recording on navigated window.");
			JOptionPane.showMessageDialog(null, "Please stop the recording on navigated window.");
		}
	}

	/**
	 * Checkbox tag handler.
	 */
	private void checkboxTagHandler() {
		final Object[] options1 = { "Check", "Uncheck", "Toggle" };
		final int result = JOptionPane
			.showOptionDialog(null, "Action to be performed on checkbox", "Action to be performed on checkbox",
				JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE, null, options1, null);
		String data = valueClickedText.getText();
		if (result == JOptionPane.YES_OPTION) {
			data = "check";
		} else if (result == JOptionPane.NO_OPTION) {
			data = "uncheck";
		} else if (result == JOptionPane.CANCEL_OPTION) {
			data = "toggle";
		}
		valueClickedText.setText(data);
	}

	/**
	 * Handle alert.
	 *
	 * @param uexp
	 *            the uexp
	 */
	private void handleAlert(final UnhandledAlertException uexp) {
		int eventCount = 0;
		Alert alert = null;
		String alertType = null;
		String alertText = uexp.getAlertText();
		if (alertText == null) {
			alert = driver.switchTo().alert();
			alertText = alert.getText();

		}

		final Object[] options1 = { "Accept Alert", "Dismiss Alert" };
		final int result = JOptionPane.showOptionDialog(null, "Accept or Dismiss Alert", "Accept or Dismiss Alert",
			JOptionPane.YES_NO_OPTION, JOptionPane.PLAIN_MESSAGE, null, options1, null);
		if (result == JOptionPane.YES_OPTION) {
			alertType = "accept";
			if (alert != null) {
				alert.accept();
			}
		} else if (result == JOptionPane.NO_OPTION) {
			alertType = "dismiss";
			if (alert != null) {
				alert.dismiss();
			}
		}
		for (int i = 0; i < RecorderConstants.EVENTS_LIST.length; i++) {
			final String event = RecorderConstants.EVENTS_LIST[i].toString();
			if (event.equalsIgnoreCase("alert")) {
				eventCount = i;
				break;
			}
		}
		selectTagcombo.setSelectedIndex(eventCount);
		tagTxt.setText("alert");
		valueClickedText.setText(KeyConstants.MAVUNO_ALERT + "{" + alertText + "}#selectedValue[" + alertType + "]");
		driver.switchTo().defaultContent();
	}

	/**
	 * Populate step description.
	 *
	 * @param keyWord
	 *            the key word
	 */
	private void populateStepDescription(final String keyWord) {
		final EventEnum eventEnum = EventEnum.valueOf(keyWord.toLowerCase().trim().replaceAll("\\s+", ""));
		switch (eventEnum) {
		case entertext:
			stepdescriptionText.setText("Enter text value " + valueClickedText.getText());
			break;

		case click:
			stepdescriptionText.setText("Click on " + valueClickedText.getText());
			break;

		case dropdown:
			stepdescriptionText.setText("Select from dropdown "
				+ valueClickedText.getText().split(KeyConstants.MAVUNO_SELECT_DIVIDER)[0]);
			break;

		case submit:
			stepdescriptionText.setText("Submit form ");
			break;

		case executejs:
			stepdescriptionText.setText("Execute javascript ");
			break;

		case verifytitle:
			stepdescriptionText.setText("Verify Title of WebPage ");
			break;

		case gotochildwindow:
			stepdescriptionText.setText("Go to child window ");
			break;

		case backtoparent:
			stepdescriptionText.setText("Return to parent window ");
			break;

		case verifyelementpresent:
			stepdescriptionText.setText("Verify if element is present on WebPage ");
			break;

		case verifyelementtextpresent:
			stepdescriptionText.setText("Verify the text '" + valueClickedText.getText() + "'");
			break;

		case hover:
			stepdescriptionText.setText("Hover over element " + valueClickedText.getText());
			break;

		case copy:
			stepdescriptionText.setText("Copy element value " + valueClickedText.getText());
			break;

		case paste:
			stepdescriptionText.setText("Paste element value " + itemToBePaste.getSelectedItem());
			break;

		case browse:
			stepdescriptionText.setText("Browse and select file " + itemToBePaste.getSelectedItem());
			break;

		case alert:
			stepdescriptionText.setText("Alert pop-up recorded ");
			break;

		case navigatetourl:
			stepdescriptionText.setText("Navigating to a differnt url " + valueClickedText.getText());
			break;

		case closenavigatedurl:
			stepdescriptionText.setText("Close the  window of the navigated URL ");
			break;

		case authcredentials:
			stepdescriptionText.setText("");
			break;

		case linkscript:
			stepdescriptionText.setText("Attach the test-cases " + valueClickedText.getText() + " to the current test-case");
			break;

		case startloop:
			stepdescriptionText.setText("Start of loop");
			break;

		case endloop:
			stepdescriptionText.setText("End of loop");
			break;

		case startif:
			stepdescriptionText.setText("");
			break;

		case then:
			stepdescriptionText.setText("");
			break;

		case startelse:
			stepdescriptionText.setText("");
			break;

		case endif:
			stepdescriptionText.setText("");
			break;

		case scroll:
			stepdescriptionText.setText("");
			break;

		case presstabkey:
			stepdescriptionText.setText("Press tab key on " + valueClickedText.getText());
			break;

		case pressenterkey:
			stepdescriptionText.setText("Press enter key on " + valueClickedText.getText());
			break;

		case verifyelementtextcontain:
			stepdescriptionText.setText("Verify if text contains the string '" + valueClickedText.getText() + "'");
			break;

		case focusout:
			stepdescriptionText.setText("Remove focus from " + valueClickedText.getText());
			break;

		case tollcheck:
			stepdescriptionText.setText("Check for previous step failures ");
			break;

		case checkbox:
			final String data = valueClickedText.getText();
			if (data.equals("check")) {
				stepdescriptionText.setText("Check Checkbox ");
			} else if (data.equals("uncheck")) {
				stepdescriptionText.setText("Uncheck Checkbox  ");
			} else if (data.equals("toggle")) {
				stepdescriptionText.setText("Toggle Checkbox  ");
			}
			break;

		case entertextandtab:
			stepdescriptionText.setText("Enter text value " + valueClickedText.getText());
			break;

		case back:
			stepdescriptionText.setText("Move back to previous page.");
			break;

		case drag:
			stepdescriptionText.setText("Drag element");
			break;

		case drop:
			stepdescriptionText.setText("Drop element");
			break;

		default:
			break;
		}
	}

	/**
	 * Close browser method.
	 */
	private void closeBrowserMethod() {

		openBrowser.setEnabled(true);
		excelButton.setEnabled(true);
		excelBackButton.setEnabled(true);
		startSpy.setEnabled(false);
		addEle.setEnabled(false);
		parentBrowser.setEnabled(false);
		childBrowser.setEnabled(false);
		mainTabPane.setEnabledAt(0, true);
		mainTabPane.setEnabledAt(1, true);
		miniRecorderButton.setEnabled(false);
		editCheckbox.setEnabled(false);

		if (!isRecording) {
			try {
				driver.quit();
				idTxt.setText(null);
				nameTxt.setText(null);
				xpathTxt.setText(null);
				valueClickedText.setText(null);
				tagTxt.setText(null);
			} catch (final Exception exp) {
				logger.error(DateUtility.getSystemInfo() + " : Browser is not running.");
				logger.error(exp.getMessage(), exp);
				JOptionPane.showMessageDialog(null, "Browser is not running");
			}

		} else {
			logger.error(DateUtility.getSystemInfo() + " : Please stop the recording.");
			JOptionPane.showMessageDialog(null, "Please stop the recording.");
		}
		closeBrowserRI.setEnabled(false);
		recordingDetailsCloseBrowserButton.setEnabled(false);
		mainTabPane.setSelectedIndex(3);

	}

	/**
	 * Open mini recorder.
	 */
	private void openMiniRecorder() {
		if (!isRecording) {
			miniRecorderFlag = true;
			setState(ICONIFIED);

			navigationButton.setEnabled(false);
			parentBrowser.setEnabled(false);
			startSpy.setEnabled(false);
			stopSpy.setEnabled(false);
			closeBrowserRI.setEnabled(false);
			recordingDetailsCloseBrowserButton.setEnabled(false);
			childBrowser.setEnabled(false);
			addEle.setEnabled(false);

			final MiniRecorderUI miniRecorderUI = new MiniRecorderUI();
			final MiniRecorderBean miniRecorderBean = new MiniRecorderBean();
			miniRecorderBean.setNavigationButton(navigationButton);
			miniRecorderBean.setParentBrowser(parentBrowser);
			miniRecorderBean.setStartSpy(startSpy);
			miniRecorderBean.setStopSpy(stopSpy);
			miniRecorderBean.setCloseBrowserRI(closeBrowserRI);
			miniRecorderBean.setRecordingDetailsCloseBrowserButton(recordingDetailsCloseBrowserButton);
			miniRecorderBean.setChildBrowser(childBrowser);
			miniRecorderBean.setAddEle(addEle);
			miniRecorderBean.setMiniRecorderButton(miniRecorderButton);
			miniRecorderBean.setScreenShotCheckBox(screenShotCheckBox);
			miniRecorderBean.setChildCount(childCount);
			miniRecorderBean.setDriver(driver);
			miniRecorderBean.setIdTxt(idTxt);
			miniRecorderBean.setNameTxt(nameTxt);
			miniRecorderBean.setFailureCheckBox(failureCheckBox);
			miniRecorderBean.setUiCheckBox(stepUICheck);
			miniRecorderBean.setRecFrame(this);
			miniRecorderBean.setPathTxt(pathTxt);
			miniRecorderBean.setXpathTxt(xpathTxt);
			miniRecorderBean.setTagTxt(tagTxt);
			miniRecorderBean.setFailureCheckBox(failureCheckBox);
			miniRecorderBean.setValueClickedText(valueClickedText);
			miniRecorderBean.setSelectTagcombo(selectTagcombo);
			miniRecorderBean.setStepdescriptionText(stepdescriptionText);
			miniRecorderBean.setWaitComboBox(waitComboBox);
			miniRecorderBean.setJsCheckBox(jsCheckBox);
			miniRecorderBean.setJsTextArea(jsTextArea);
			miniRecorderBean.setProcessTxt(processTxt);
			miniRecorderBean.setCommentsInputText(commentsInputText);
			miniRecorderBean.setObjectKeyText(objectKeyTextField);
			miniRecorderBean.setDesTxt(desTxt);
			miniRecorderBean.setTesterTxt(testerTxt);
			miniRecorderBean.setUrl(urlTxt.getText());
			miniRecorderBean.setSelectedBrowser(selectedBrowser);
			miniRecorderBean.setSelectedOS(selectedOS);
			miniRecorderBean.setDimensions(dimensions);
			miniRecorderBean.setElementList(elementList);
			miniRecorderBean.setPreviousWindow(previousWindow);
			miniRecorderBean.setWaitTime(waitTime);
			miniRecorderBean.setDeviceName(deviceName);
			miniRecorderBean.setRecordingTable(recordingTable);
			miniRecorderBean.setModel(model);

			miniRecorderUI.miniRecorderUI(miniRecorderBean);
		} else {
			JOptionPane.showMessageDialog(null, "Please pause recording to go to Mini Recorder");
		}

	}

	/**
	 * Navigate to url.
	 */
	private void navigateToUrl() {

		if (valueClickedText.getText() == null || valueClickedText.getText().length() == 0) {
			JOptionPane.showMessageDialog(null, "Please provide a proper URL.");
		} else {
			((JavascriptExecutor) driver).executeScript("window.open()");
			final ArrayList<String> windows = new ArrayList<String>(driver.getWindowHandles());
			if (windows.size() <= 1) {
				logger.error(DateUtility.getSystemInfo() + " : No child window is open");
				JOptionPane.showMessageDialog(null, "No child window is open.");
			} else {
				final String lastWindow = windows.get(windows.size() - 1);
				driver.switchTo().window(lastWindow);
				driver.navigate().to(valueClickedText.getText());
				if (!previousWindow.contains(lastWindow)) {
					previousWindow.add(lastWindow);
				}
			}
		}

	}

	/**
	 * Addto excel.
	 *
	 * @return true, if successful
	 */
	private boolean addtoExcel() {
		final boolean returnValue = false;
		if (model.getRowCount() > 0) {
			if (processTxt.getText() != null && processTxt.getText().trim().length() > 0) {
				final List<StepDetails> stepDetailsList = new ArrayList<StepDetails>();

				final RecordingInformation recInfo = new RecordingInformation(processTxt.getText(), desTxt.getText(),
					testerTxt.getText(), deviceName, dimensions, selectedBrowser, selectedOS, urlTxt.getText(), pathTxt.getText());

				for (int count = 0; count < model.getRowCount(); count++) {
					final StepDetails sDetails = new StepDetails(model.getValueAt(count, 0).toString(), model.getValueAt(count, 1)
						.toString(), model.getValueAt(count, 2).toString(), model.getValueAt(count, 3).toString(), model
						.getValueAt(count, 4).toString(), model.getValueAt(count, 5).toString(), model.getValueAt(count, 6)
						.toString(), (Boolean) model.getValueAt(count, 7), (Boolean) model.getValueAt(count, 8),
						(Boolean) model.getValueAt(count, 9), model.getValueAt(count, 10).toString(), model.getValueAt(count, 11)
						.toString());
					stepDetailsList.add(sDetails);
				}
				final WriteStepsToExcel writeStepsToExcel = new WriteStepsToExcel();
				writeStepsToExcel.populateExcel(stepDetailsList, recInfo, false);
				excelButton.setEnabled(false);
				try {
					Thread.sleep(5000);
				} catch (final InterruptedException e) {

				}
				for (int i = model.getRowCount() - 1; i >= 0; i--) {
					model.removeRow(i);
				}

				return returnValue;
			} else {
				logger.error(DateUtility.getSystemInfo() + " : Please enter test case name");
				JOptionPane.showMessageDialog(null, "Please enter test case name");
				return returnValue;
			}
		} else {
			JOptionPane.showMessageDialog(null, "No records found.");
			return returnValue;
		}

	}

	/**
	 * Modify excel.
	 *
	 * @param uploadPath
	 *            the upload path
	 * @param testCaseName
	 *            the test case name
	 * @return true, if successful
	 */
	private boolean modifyExcel(final String uploadPath, final String testCaseName) {
		final RecordingInformation recInfo = new RecordingInformation();
		recInfo.setExcelFilePath(uploadPath);
		recInfo.setTestcaseName(testCaseName);
		final boolean returnValue = false;
		final boolean isForModify = true;
		if (modelModify.getRowCount() > 0) {
			final List<StepDetails> stepDetailsList = new ArrayList<StepDetails>();
			for (int count = 0; count < modelModify.getRowCount(); count++) {
				final StepDetails sDetails = new StepDetails(modelModify.getValueAt(count, 0).toString(), modelModify.getValueAt(
					count, 1).toString(), modelModify.getValueAt(count, 2).toString(), modelModify.getValueAt(count, 3).toString(),
					modelModify.getValueAt(count, 4).toString(), modelModify.getValueAt(count, 5).toString(), modelModify
						.getValueAt(count, 6).toString(), (Boolean) modelModify.getValueAt(count, 7),
					(Boolean) modelModify.getValueAt(count, 8), (Boolean) modelModify.getValueAt(count, 9), modelModify.getValueAt(
						count, 10).toString(), modelModify.getValueAt(count, 11).toString());
				stepDetailsList.add(sDetails);
			}
			final WriteStepsToExcel writeStepsToExcel = new WriteStepsToExcel();
			writeStepsToExcel.populateExcel(stepDetailsList, recInfo, isForModify);
			modifyExcelButton.setEnabled(false);
			try {
				Thread.sleep(5000);
			} catch (final InterruptedException e) {

			}
			for (int i = modelModify.getRowCount() - 1; i >= 0; i--) {
				modelModify.removeRow(i);
			}
			modifyExcelButton.setEnabled(true);
			return returnValue;
		} else {
			JOptionPane.showMessageDialog(null, "No records found.");
			return returnValue;
		}

	}

	/**
	 * Sets the up keyword column.
	 *
	 * @param table
	 *            the table
	 * @param keywordColumn
	 *            the keyword column
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public void setUpKeywordColumn(final JTable table, final TableColumn keywordColumn) {
		final JComboBox comboBox = new JComboBox();
		final List<String> eventLIst = new ArrayList<String>(Arrays.asList(RecorderConstants.EVENTS_LIST));
		eventLIst.add("GoToChildWindow");
		eventLIst.add("BackToParent");
		for (final String event : eventLIst) {
			if (!event.equals("Select")) {
				comboBox.addItem(event.toLowerCase());
			}
		}
		keywordColumn.setCellEditor(new DefaultCellEditor(comboBox));
		final DefaultTableCellRenderer renderer = new DefaultTableCellRenderer();
		renderer.setToolTipText("Click for combo box");
		keywordColumn.setCellRenderer(renderer);
	}

	/**
	 * Check alert.
	 *
	 * @return true, if successful
	 */
	public boolean checkAlert() {
		try {
			final WebDriverWait wait = new WebDriverWait(driver, 1);
			wait.until(ExpectedConditions.alertIsPresent());
			return true;
		} catch (final Exception e) {
			return false;
		}
	}

	/**
	 * Handle alert before.
	 */
	public void handleAlertBefore() {
		int eventCount = 0;
		Alert alert = null;
		String alertType = null;

		alert = driver.switchTo().alert();
		final String alertText = alert.getText();

		final Object[] options1 = { "Accept Alert", "Dismiss Alert" };
		final int result = JOptionPane.showOptionDialog(null, "Accept or Dismiss Alert", "Accept or Dismiss Alert",
			JOptionPane.YES_NO_OPTION, JOptionPane.PLAIN_MESSAGE, null, options1, null);
		if (result == JOptionPane.YES_OPTION) {
			alertType = "accept";
			if (alert != null) {
				alert.accept();
			}
		} else if (result == JOptionPane.NO_OPTION) {
			alertType = "dismiss";
			if (alert != null) {
				alert.dismiss();
			}
		}
		for (int i = 0; i < RecorderConstants.EVENTS_LIST.length; i++) {
			final String event = RecorderConstants.EVENTS_LIST[i].toString();
			if (event.equalsIgnoreCase("alert")) {
				eventCount = i;
				break;
			}
		}
		selectTagcombo.setSelectedIndex(eventCount);
		tagTxt.setText("alert");
		valueClickedText.setText(KeyConstants.MAVUNO_ALERT + "{" + alertText + "}#selectedValue[" + alertType + "]");
		driver.switchTo().defaultContent();
	}

	/**
	 * Recorder ui.
	 *
	 * @param isForRecording
	 *            the is for recording
	 */
	public void recorderUI(final boolean isForRecording) {
		try {
			for (final UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
				if ("Nimbus".equals(info.getName())) {
					UIManager.setLookAndFeel(info.getClassName());
					break;
				}
			}
		} catch (final ClassNotFoundException ex) {
			logger.error(ex.getMessage(), ex);
		} catch (final InstantiationException ex) {
			logger.error(ex.getMessage(), ex);
		} catch (final IllegalAccessException ex) {
			logger.error(ex.getMessage(), ex);
		} catch (final UnsupportedLookAndFeelException ex) {
			logger.error(ex.getMessage(), ex);
		}
		// </editor-fold>

		/* Create and display the form */
		java.awt.EventQueue.invokeLater(new Runnable() {
			@Override
			public void run() {
				final RecorderUI ui = new RecorderUI();
				ui.setVisible(true);
				if (isForRecording) {
					ui.mainTabPane.setEnabledAt(2, false);
					ui.mainTabPane.setEnabledAt(3, false);
					ui.mainTabPane.setEnabledAt(4, false);
					ui.browserDimensions.setEnabled(false);
					logger.info(DateUtility.getSystemInfo() + " : Test Case recording process started");
				} else {
					ui.mainTabPane.setEnabledAt(0, false);
					ui.mainTabPane.setEnabledAt(1, false);
					ui.mainTabPane.setEnabledAt(2, false);
					ui.mainTabPane.setEnabledAt(3, false);
					ui.mainTabPane.setSelectedIndex(4);
					ui.uploadTestCaseButton.setEnabled(false);
					ui.excelUploadButton.setEnabled(false);
					logger.info(DateUtility.getSystemInfo() + " : Test Case modification process started");
				}
			}
		});
	}
}
