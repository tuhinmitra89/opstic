package com.capgemini.ip.mavuno.recorder.initiate;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Properties;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import org.apache.commons.codec.binary.Base64;
import org.apache.log4j.Logger;

import com.capgemini.ip.mavuno.recorder.ui.DataKeywordEnterUI;
import com.capgemini.ip.mavuno.recorder.ui.GenerateTestUI;
import com.capgemini.ip.mavuno.recorder.ui.MasterKeyPopupUI;
import com.capgemini.ip.mavuno.recorder.ui.RecorderUI;
import com.capgemini.ip.mavuno.recorder.ui.ValidateUI;
import com.capgemini.ip.mavuno.recorder.utilities.RecorderConstants;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.utilities.DateUtility;

/**
 * The Class StartApplet.
 */
@SuppressWarnings("serial")
public class StartApplet extends javax.swing.JFrame {

	/** The Constant logger. */
	private static final Logger logger = Logger.getLogger("com.capgemini.ip.mavuno.recorder.initiate.StartApplet");

	/** The button panel. */
	private JPanel buttonPanel;

	/** The header label. */
	private JLabel headerLabel;

	/** The j dialog1. */
	private JDialog jDialog1;

	/** The recorder button. */
	private JButton recorderButton;

	/** The validate button. */
	private JButton validateButton;

	/** The j panel1. */
	private javax.swing.JPanel jPanel1;

	/** The generate test button. */
	private JButton generateTestButton;

	/** The modify excel button. */
	private JButton modifyExcelButton;

	/** The generate test case button. */
	private JButton generateTestCaseButton;

	/** The capgemini logo lable. */
	private JLabel capgeminiLogoLable;

	/** The testing coe lable. */
	private JLabel testingCOELable;

	/** The img_logo. */
	ImageIcon img_logo = null;

	/** The optik_image. */
	ImageIcon optik_image = null;

	/** The capg img. */
	ImageIcon capgImg = null;

	/** The coe img. */
	ImageIcon coeImg = null;

	/**
	 * Instantiates a new start applet.
	 */
	public StartApplet() {
		initComponents();
	}

	/**
	 * Inits the components.
	 */
	private void initComponents() {

		this.jDialog1 = new JDialog();
		this.jPanel1 = new JPanel();
		this.headerLabel = new JLabel();
		this.buttonPanel = new JPanel();
		this.recorderButton = new JButton();
		this.validateButton = new JButton();
		this.generateTestButton = new JButton();
		this.modifyExcelButton = new JButton();
		this.generateTestCaseButton = new JButton();
		this.capgeminiLogoLable = new JLabel();
		this.testingCOELable = new JLabel();

		final javax.swing.GroupLayout jDialog1Layout = new javax.swing.GroupLayout(jDialog1.getContentPane());
		jDialog1.getContentPane().setLayout(jDialog1Layout);
		jDialog1Layout.setHorizontalGroup(jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGap(0,
			400, Short.MAX_VALUE));
		jDialog1Layout.setVerticalGroup(jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGap(0,
			300, Short.MAX_VALUE));

		setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

		final InputStream stream_logo = getClass().getResourceAsStream(RecorderConstants.ICON_IMG_PATH);
		final InputStream optik_logo = getClass().getResourceAsStream(RecorderConstants.LOGO_IMG_PATH);
		final InputStream streamCpg = getClass().getResourceAsStream(RecorderConstants.CAPG_LOGO_LABLE);
		final InputStream streamCOE = getClass().getResourceAsStream(RecorderConstants.TCOE_LOGO);

		try {
			img_logo = new ImageIcon(ImageIO.read(stream_logo));
			optik_image = new ImageIcon(ImageIO.read(optik_logo));
			capgImg = new ImageIcon(ImageIO.read(streamCpg));
			coeImg = new ImageIcon(ImageIO.read(streamCOE));
		} catch (final IOException e) {
			logger.error(DateUtility.getSystemInfo() + " : " + e.getMessage());
		}
		setSize(668, 600);
		this.setTitle(KeyConstants.OPTIK_RECORDER_TITLE_WITH_VERSION);
		setResizable(false);
		setIconImage(img_logo.getImage());

		headerLabel.setIcon(optik_image);
		capgeminiLogoLable.setIcon(capgImg);
		testingCOELable.setIcon(coeImg);


		this.buttonPanel.setBackground(new java.awt.Color(153, 204, 255));
		this.buttonPanel.setBorder(javax.swing.BorderFactory.createMatteBorder(3, 3, 3, 3, new java.awt.Color(102, 102, 255)));

		this.recorderButton.setText("Start Recording");
		recorderButton.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		this.recorderButton.setMaximumSize(new java.awt.Dimension(121, 23));
		this.recorderButton.setMinimumSize(new java.awt.Dimension(121, 23));
		jPanel1.setBackground(new java.awt.Color(248, 248, 255));

		this.validateButton.setText("Validate Recording");
		validateButton.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		generateTestButton.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		generateTestButton.setText("Add Test Data Reference");
		generateTestCaseButton.setVisible(false);
		generateTestCaseButton.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		generateTestCaseButton.setText("Generate Test Case");
		modifyExcelButton.setText("Modify Test Suite");
		modifyExcelButton.setFont(new java.awt.Font("Trebuchet MS", 1, 11));


		final javax.swing.GroupLayout buttonPanelLayout = new javax.swing.GroupLayout(buttonPanel);
		buttonPanel.setLayout(buttonPanelLayout);
		buttonPanelLayout.setHorizontalGroup(buttonPanelLayout
			.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
			.addGroup(
				buttonPanelLayout
				.createSequentialGroup()
				.addContainerGap()
				.addGroup(
					buttonPanelLayout
					.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
					.addGroup(
						buttonPanelLayout
						.createSequentialGroup()
						.addComponent(recorderButton, javax.swing.GroupLayout.PREFERRED_SIZE, 161,
							javax.swing.GroupLayout.PREFERRED_SIZE).addGap(18, 18, 18)
							.addComponent(validateButton, javax.swing.GroupLayout.DEFAULT_SIZE, 149, Short.MAX_VALUE))
							.addGroup(
								buttonPanelLayout
								.createSequentialGroup()
								.addComponent(generateTestButton)
								.addGap(18, 18, 18)
								.addComponent(modifyExcelButton, javax.swing.GroupLayout.DEFAULT_SIZE,
									javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))).addContainerGap())
									.addGroup(
										buttonPanelLayout
										.createSequentialGroup()
										.addGap(96, 96, 96)
										.addComponent(generateTestCaseButton, javax.swing.GroupLayout.PREFERRED_SIZE, 152,
											javax.swing.GroupLayout.PREFERRED_SIZE)
											.addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)));
		buttonPanelLayout.setVerticalGroup(buttonPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
			.addGroup(
				javax.swing.GroupLayout.Alignment.TRAILING,
				buttonPanelLayout
				.createSequentialGroup()
				.addContainerGap()
				.addGroup(
					buttonPanelLayout
					.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
					.addComponent(recorderButton, javax.swing.GroupLayout.PREFERRED_SIZE,
						javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
						.addComponent(validateButton))
						.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
						.addGroup(
							buttonPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
							.addComponent(generateTestButton).addComponent(modifyExcelButton))
							.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED).addComponent(generateTestCaseButton)
							.addContainerGap(16, Short.MAX_VALUE)));

		final javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
		jPanel1.setLayout(jPanel1Layout);
		jPanel1Layout.setHorizontalGroup(jPanel1Layout
			.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
			.addGroup(
				jPanel1Layout
				.createSequentialGroup()
				.addContainerGap(25, Short.MAX_VALUE)
				.addComponent(buttonPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE,
					javax.swing.GroupLayout.PREFERRED_SIZE).addContainerGap(25, Short.MAX_VALUE))
					.addGroup(
						javax.swing.GroupLayout.Alignment.TRAILING,
						jPanel1Layout
						.createSequentialGroup()
						.addGap(19, 19, 19)
						.addComponent(capgeminiLogoLable, javax.swing.GroupLayout.PREFERRED_SIZE, 107,
							javax.swing.GroupLayout.PREFERRED_SIZE)
							.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE,
								Short.MAX_VALUE)
								.addComponent(headerLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE)
								.addGap(46, 46, 46)
								.addComponent(testingCOELable, javax.swing.GroupLayout.PREFERRED_SIZE, 86,
									javax.swing.GroupLayout.PREFERRED_SIZE).addContainerGap()));
		jPanel1Layout.setVerticalGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(
			jPanel1Layout
			.createSequentialGroup()
			.addGap(6, 6, 6)
			.addGroup(
				jPanel1Layout
				.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
				.addComponent(headerLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE,
					Short.MAX_VALUE)
					.addComponent(testingCOELable, javax.swing.GroupLayout.DEFAULT_SIZE, 41, Short.MAX_VALUE)
					.addComponent(capgeminiLogoLable, javax.swing.GroupLayout.DEFAULT_SIZE,
						javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
						.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
						.addComponent(buttonPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE,
							Short.MAX_VALUE).addContainerGap()));

		final javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
		getContentPane().setLayout(layout);
		layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(jPanel1,
			javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE));
		layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(jPanel1,
			javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE));


		this.recorderButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(final ActionEvent e) {
				//if (recorderValidation()) {
					//setRecorderInstalationTimeStamp();
					//if (!isRecorderExpired()) {
						setState(ICONIFIED);
						final RecorderUI ui = new RecorderUI();
						ui.recorderUI(true);
					//}
				//} else {
					//setVisible(false);
					//dispose();
					//final MasterKeyPopupUI mui = new MasterKeyPopupUI();
					//mui.masterKeyPopupUI();
				//}
			}
		});


		this.generateTestCaseButton.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(final ActionEvent e) {/*
				if (recorderValidation()) {
					setRecorderInstalationTimeStamp();
					if (!isRecorderExpired()) {
						setState(ICONIFIED);
						final GenerateTestUI ui = new GenerateTestUI();
						ui.generateTestUI();
					}
				} else {
					setVisible(false);
					dispose();
					final MasterKeyPopupUI mui = new MasterKeyPopupUI();
					mui.masterKeyPopupUI();
				}
			*/
				
				setState(ICONIFIED);
				final GenerateTestUI ui = new GenerateTestUI();
				ui.generateTestUI();
				}
		});


		this.generateTestButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(final ActionEvent e) {/*
				if (recorderValidation()) {
					setRecorderInstalationTimeStamp();
					if (!isRecorderExpired()) {
						setState(ICONIFIED);
						final DataKeywordEnterUI dui = new DataKeywordEnterUI();
						dui.dataKeywordEnterUI();
					}
				} else {
					setVisible(false);
					dispose();
					final MasterKeyPopupUI mui = new MasterKeyPopupUI();
					mui.masterKeyPopupUI();
				}
			*/
				setState(ICONIFIED);
				final DataKeywordEnterUI dui = new DataKeywordEnterUI();
				dui.dataKeywordEnterUI();
				}
		});

		this.validateButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(final ActionEvent e) {/*
				if (recorderValidation()) {
					setRecorderInstalationTimeStamp();
					if (!isRecorderExpired()) {
						setState(ICONIFIED);
						final ValidateUI vui = new ValidateUI();
						vui.validateUI();
					}
				} else {
					setVisible(false);
					dispose();
					final MasterKeyPopupUI mui = new MasterKeyPopupUI();
					mui.masterKeyPopupUI();
				}
			*/
				setState(ICONIFIED);
				final ValidateUI vui = new ValidateUI();
				vui.validateUI();
				}
		});

		this.modifyExcelButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(final ActionEvent e) {/*
				if (recorderValidation()) {
					setRecorderInstalationTimeStamp();
					if (!isRecorderExpired()) {
						setState(ICONIFIED);
						final RecorderUI ui = new RecorderUI();
						ui.recorderUI(false);
					}
				} else {
					setVisible(false);
					dispose();
					final MasterKeyPopupUI mui = new MasterKeyPopupUI();
					mui.masterKeyPopupUI();
				}
			*/
				
				setState(ICONIFIED);
				final RecorderUI ui = new RecorderUI();
				ui.recorderUI(false);
				}
		});
		pack();
	}

	/**
	 * Recorder validation.
	 *
	 * @return true, if successful
	 * @throws IOException
	 */
	private boolean recorderValidation() {
		boolean authirisedFlag = false;
		final List<String> macLIst = Arrays.asList(RecorderConstants.MAC_LIST);
		final String macAdd = DateUtility.getSystemMacInfo();
		logger.info(DateUtility.getSystemInfo() + " : " + macAdd);
		for (final String mac : macLIst) {
			if (mac.equals(macAdd)) {
				authirisedFlag = true;
				break;
			}
		}
		if (new File("./Logo.properties").isFile() && !authirisedFlag) {
			final Properties prop = new Properties();
			InputStream input = null;
			try {
				input = new FileInputStream("Logo.properties");
				prop.load(input);
				final String macKey = prop.getProperty("MasterKey");
				final String actualKey = macAdd + RecorderConstants.seperationString;
				final String actualMacKey = new String(Base64.encodeBase64(actualKey.getBytes()));
				authirisedFlag = macKey.equals(actualMacKey) ? true : false;
			} catch (final Exception e) {
				logger.error(DateUtility.getSystemInfo() + " : MasterKey authentication failed");
			} finally {
				try {
					input.close();
				} catch (final IOException e) {
					logger.error(DateUtility.getSystemInfo() + " : MasterKey authentication failed");
				}
			}
		}
		return authirisedFlag;
	}

	/**
	 * Checks if is recorder expired.
	 *
	 * @return true, if is recorder expired
	 */
	public boolean isRecorderExpired() {
		if (!RecorderConstants.isRecorderExpirationFeatureNeeded) {
			return false;
		} else {
			boolean isRecorderExpired = false;
			final String instalationTime = getInstalationTime();
			if (instalationTime != null && instalationTime.length() > 0) {
				try {
					final Date currentDate = new java.util.Date();
					final Timestamp currentTimestamp = new Timestamp(currentDate.getTime());
					final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
					final String decodedInstalationTime = new String(Base64.decodeBase64(instalationTime));
					final Date parsedDate = dateFormat.parse(decodedInstalationTime.split(RecorderConstants.seperationString)[0]);
					final Timestamp instalationTimestamp = new java.sql.Timestamp(parsedDate.getTime());
					final long diffNano = currentTimestamp.getTime() - instalationTimestamp.getTime();
					final int diffDays = (int) (diffNano / (1000 * 60 * 60 * 24));
					if (diffDays > 15) {
						isRecorderExpired = true;
						JOptionPane.showMessageDialog(null, "Trial period has expired. Please contact the OPTIK engineering team");
						logger.error(DateUtility.getSystemInfo()
							+ " : Trial period has expired. Please contact the OPTIK engineering team");
					}
				} catch (final ParseException e) {
					logger.error(DateUtility.getSystemInfo() + " : Recorder Expiration process failed");
				}
			}
			return isRecorderExpired;
		}
	}

	/**
	 * Gets the instalation time.
	 *
	 * @return the instalation time
	 */
	public String getInstalationTime() {
		String instalationTime = "";
		if (new File("./Flash.properties").isFile()) {
			final Properties prop = new Properties();
			InputStream input = null;
			try {
				input = new FileInputStream("Flash.properties");
				prop.load(input);
				instalationTime = prop.getProperty("ExpirationKey");
			} catch (final Exception e) {
				logger.error(DateUtility.getSystemInfo() + " : Recorder Expiration process failed");
			} finally {
				try {
					input.close();
				} catch (final IOException e) {
					logger.error(DateUtility.getSystemInfo() + " : Recorder Expiration process failed");
				}
			}
		}
		return instalationTime;
	}

	/**
	 * Sets the recorder instalation time stamp.
	 */
	public void setRecorderInstalationTimeStamp() {
		final String instalationTime = getInstalationTime();
		if (instalationTime == null || instalationTime.length() == 0) {
			final Properties prop = new Properties();
			OutputStream output = null;
			try {
				final Date currentDate = new java.util.Date();
				final Timestamp currentTimestamp = new Timestamp(currentDate.getTime());
				output = new FileOutputStream("Flash.properties");
				prop.put("ExpirationKey",
					new String(Base64.encodeBase64((currentTimestamp.toString() + RecorderConstants.seperationString).getBytes())));
				prop.store(output, null);
				output.flush();
			} catch (final IOException io) {
				logger.error(DateUtility.getSystemInfo() + " : Recorder Expiration process failed");
			} finally {
				if (output != null) {
					try {
						output.close();
					} catch (final IOException e1) {
						logger.error(DateUtility.getSystemInfo() + " : Exception occured while closing outputstream.");
					}
				}
			}
		}
	}

	/**
	 * The main method.
	 *
	 * @param args
	 *            the arguments
	 */
	public static void main(final String args[]) {

		try {
			for (final javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
				if ("Nimbus".equals(info.getName())) {
					javax.swing.UIManager.setLookAndFeel(info.getClassName());
					break;
				}
			}
		} catch (final ClassNotFoundException ex) {
			logger.error(ex.getMessage(), ex);
		} catch (final InstantiationException ex) {
			logger.error(ex.getMessage(), ex);
		} catch (final IllegalAccessException ex) {
			logger.error(ex.getMessage(), ex);
		} catch (final javax.swing.UnsupportedLookAndFeelException ex) {
			logger.error(ex.getMessage(), ex);
		}
		logger.info(DateUtility.getSystemInfo() + " : OPTIKRecorder initialized");
		java.awt.EventQueue.invokeLater(new Runnable() {
			@Override
			public void run() {
				new StartApplet().setVisible(true);
			}
		});

	}
}
