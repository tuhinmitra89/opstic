package com.capgemini.ip.mavuno.recorder.ui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

import org.apache.log4j.Logger;

import com.capgemini.ip.mavuno.recorder.execution.ReferenceExecutionService;
import com.capgemini.ip.mavuno.recorder.utilities.RecorderConstants;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.utilities.DateUtility;

/**
 * The Class ValidateUI.
 */
@SuppressWarnings("serial")
public class ValidateUI extends javax.swing.JFrame {

	/** The Constant logger. */
	private static final Logger logger = Logger.getLogger("com.capgemini.ip.mavuno.recorder.ui.ValidateUI");

	/** The all tc. */
	private javax.swing.JCheckBox allTC;

	/** The excel button. */
	private javax.swing.JButton excelButton;

	/** The excel field. */
	private javax.swing.JTextField excelField;

	/** The excel label. */
	private javax.swing.JLabel excelLabel;

	/** The j panel1. */
	private javax.swing.JPanel jPanel1;

	/** The testcase label. */
	private javax.swing.JLabel testcaseLabel;

	/** The testcase names. */
	private javax.swing.JTextField testcaseNames;

	/** The validate button. */
	private javax.swing.JButton validateButton;

	/** The back button. */
	private javax.swing.JButton backButton;

	/** The j scroll pane2. */
	private javax.swing.JScrollPane jScrollPane2;

	/** The mavuno lable. */
	private javax.swing.JLabel mavunoLable;

	/** The capgemini logo lable. */
	private javax.swing.JLabel capgeminiLogoLable;

	/** The testing coe lable. */
	private javax.swing.JLabel testingCOELable;

	/** The console label. */
	private javax.swing.JLabel consoleLabel;

	/** The console pane. */
	private javax.swing.JTextPane consolePane;

	/** The clear console. */
	private javax.swing.JButton clearConsole;


	/** The testcases. */
	private String testcases = null;

	/** The excel p. */
	private String excelP = null;

	/** The flag. */
	private boolean flag = false;

	/** The img_logo. */
	ImageIcon img_logo = null;

	/** The optik_image. */
	ImageIcon optik_image = null;

	/** The capg img. */
	ImageIcon capgImg = null;

	/** The coe img. */
	ImageIcon coeImg = null;

	/**
	 * Instantiates a new validate ui.
	 */
	public ValidateUI() {
		initComponents();
	}

	/**
	 * Inits the components.
	 */
	private void initComponents() {
		this.jPanel1 = new javax.swing.JPanel();

		this.excelLabel = new javax.swing.JLabel();
		this.excelField = new javax.swing.JTextField();
		this.excelButton = new javax.swing.JButton();
		this.testcaseLabel = new javax.swing.JLabel();
		this.testcaseNames = new javax.swing.JTextField();
		this.allTC = new javax.swing.JCheckBox();
		this.validateButton = new javax.swing.JButton();
		this.backButton = new javax.swing.JButton();
		this.jScrollPane2 = new javax.swing.JScrollPane();
		this.consolePane = new javax.swing.JTextPane();
		this.mavunoLable = new javax.swing.JLabel();
		this.capgeminiLogoLable = new javax.swing.JLabel();
		this.testingCOELable = new javax.swing.JLabel();
		this.consoleLabel = new javax.swing.JLabel();
		this.clearConsole = new javax.swing.JButton();

		setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

		final InputStream stream_logo = getClass().getResourceAsStream(RecorderConstants.ICON_IMG_PATH);
		final InputStream streamCpg = getClass().getResourceAsStream(RecorderConstants.CAPG_LOGO_LABLE);
		final InputStream streamCOE = getClass().getResourceAsStream(RecorderConstants.TCOE_LOGO);
		final InputStream streamLogo = getClass().getResourceAsStream(RecorderConstants.LOGO_IMG_PATH);

		try {
			img_logo = new ImageIcon(ImageIO.read(stream_logo));
			optik_image = new ImageIcon(ImageIO.read(streamLogo));
			capgImg = new ImageIcon(ImageIO.read(streamCpg));
			coeImg = new ImageIcon(ImageIO.read(streamCOE));
		} catch (final IOException e) {
			logger.error(DateUtility.getSystemInfo() + " : " + e.getMessage());
		}
		setSize(668, 600);
		this.setTitle(KeyConstants.OPTIK_RECORDER_TITLE_WITH_VERSION);
		setResizable(false);
		setIconImage(img_logo.getImage());


		mavunoLable.setIcon(optik_image);
		capgeminiLogoLable.setIcon(capgImg);
		testingCOELable.setIcon(coeImg);

		this.excelLabel.setText("Upload Test Suite");
		excelLabel.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		excelLabel.setForeground(new java.awt.Color(0, 0, 255));

		this.excelButton.setText("Browse");
		excelButton.setFont(new java.awt.Font("Trebuchet MS", 1, 10));

		this.testcaseLabel.setText("Test Case Name");
		testcaseLabel.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		testcaseLabel.setForeground(new java.awt.Color(0, 0, 255));

		this.allTC.setText("All");
		allTC.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		allTC.setForeground(new java.awt.Color(0, 0, 255));

		this.validateButton.setText("Validate");
		validateButton.setFont(new java.awt.Font("Trebuchet MS", 1, 10));

		this.backButton.setText("Back");
		backButton.setFont(new java.awt.Font("Trebuchet MS", 1, 10));

		consoleLabel.setText("Console");
		consoleLabel.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		consoleLabel.setForeground(new java.awt.Color(0, 0, 255));

		clearConsole.setText("Clear");
		clearConsole.setFont(new java.awt.Font("Trebuchet MS", 1, 10));

		jScrollPane2.setViewportView(consolePane);

		jPanel1.setBackground(new java.awt.Color(248, 248, 255));

		final javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
		jPanel1.setLayout(jPanel1Layout);
		jPanel1Layout.setHorizontalGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(
			jPanel1Layout
			.createSequentialGroup()
			.addGroup(
				jPanel1Layout
				.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
				.addGroup(jPanel1Layout.createSequentialGroup().addContainerGap().addComponent(jScrollPane2))
				.addGroup(
					jPanel1Layout
					.createSequentialGroup()
					.addGroup(
						jPanel1Layout
						.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
						.addGroup(
							jPanel1Layout
							.createSequentialGroup()
							.addGap(38, 38, 38)
							.addGroup(
								jPanel1Layout
								.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
								.addComponent(testcaseLabel, javax.swing.GroupLayout.DEFAULT_SIZE,
									javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
									.addComponent(excelLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 98,
										Short.MAX_VALUE)))
										.addGroup(
											jPanel1Layout
											.createSequentialGroup()
											.addContainerGap()
											.addComponent(consoleLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 54,
												javax.swing.GroupLayout.PREFERRED_SIZE)))
												.addGap(10, 10, 10)
												.addGroup(
													jPanel1Layout
													.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
													.addGroup(
														jPanel1Layout
														.createSequentialGroup()
														.addComponent(validateButton, javax.swing.GroupLayout.PREFERRED_SIZE, 154,
															javax.swing.GroupLayout.PREFERRED_SIZE)
															.addGap(27, 27, 27)
															.addComponent(backButton, javax.swing.GroupLayout.PREFERRED_SIZE, 154,
																javax.swing.GroupLayout.PREFERRED_SIZE))
																.addGroup(
																	jPanel1Layout
																	.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
																	.addComponent(testcaseNames, javax.swing.GroupLayout.Alignment.LEADING,
																		javax.swing.GroupLayout.DEFAULT_SIZE, 335, Short.MAX_VALUE)
																		.addComponent(excelField, javax.swing.GroupLayout.Alignment.LEADING)))
																		.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
																		.addGroup(
																			jPanel1Layout
																			.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
																			.addGroup(
																				jPanel1Layout
																				.createSequentialGroup()
																				.addComponent(allTC, javax.swing.GroupLayout.PREFERRED_SIZE, 45,
																					javax.swing.GroupLayout.PREFERRED_SIZE).addGap(36, 81, Short.MAX_VALUE))
																					.addGroup(
																						jPanel1Layout.createSequentialGroup().addGap(0, 0, Short.MAX_VALUE)
																						.addComponent(clearConsole))
																						.addGroup(
																							javax.swing.GroupLayout.Alignment.TRAILING,
																							jPanel1Layout
																							.createSequentialGroup()
																							.addGap(4, 4, 4)
																							.addComponent(excelButton, javax.swing.GroupLayout.DEFAULT_SIZE,
																								javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
																								.addGroup(
																									javax.swing.GroupLayout.Alignment.TRAILING,
																									jPanel1Layout
																									.createSequentialGroup()
																									.addGap(29, 29, 29)
																									.addComponent(capgeminiLogoLable, javax.swing.GroupLayout.PREFERRED_SIZE, 136,
																										javax.swing.GroupLayout.PREFERRED_SIZE)
																										.addGap(118, 118, 118)
																										.addComponent(mavunoLable, javax.swing.GroupLayout.PREFERRED_SIZE, 82,
																											javax.swing.GroupLayout.PREFERRED_SIZE)
																											.addGap(122, 122, 122)
																											.addComponent(testingCOELable, javax.swing.GroupLayout.DEFAULT_SIZE,
																												javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))).addContainerGap()));
		jPanel1Layout.setVerticalGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(
			jPanel1Layout
			.createSequentialGroup()
			.addContainerGap()
			.addGroup(
				jPanel1Layout
				.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
				.addComponent(mavunoLable, javax.swing.GroupLayout.DEFAULT_SIZE, 50, Short.MAX_VALUE)
				.addComponent(testingCOELable, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE,
					Short.MAX_VALUE)
					.addComponent(capgeminiLogoLable, javax.swing.GroupLayout.DEFAULT_SIZE,
						javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
						.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
						.addGroup(
							jPanel1Layout
							.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
							.addComponent(excelLabel)
							.addComponent(excelField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE,
								javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(excelButton))
								.addGap(11, 11, 11)
								.addGroup(
									jPanel1Layout
									.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
									.addComponent(testcaseNames, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE,
										javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(allTC).addComponent(testcaseLabel))
										.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
										.addGroup(
											jPanel1Layout
											.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
											.addGroup(jPanel1Layout.createSequentialGroup().addComponent(clearConsole).addGap(268, 268, 268))
											.addGroup(
												jPanel1Layout
												.createSequentialGroup()
												.addGroup(
													jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
													.addComponent(validateButton).addComponent(backButton))
													.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 7, Short.MAX_VALUE)
													.addComponent(consoleLabel)
													.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
													.addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 248,
														javax.swing.GroupLayout.PREFERRED_SIZE).addContainerGap()))));

		final javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
		getContentPane().setLayout(layout);
		layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
			.addGroup(
				javax.swing.GroupLayout.Alignment.TRAILING,
				layout
				.createSequentialGroup()
				.addGap(0, 0, 0)
				.addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE,
					Short.MAX_VALUE)));
		layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(jPanel1,
			javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE));


		this.excelButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(final ActionEvent e) {
				final JFileChooser fileDialog = new JFileChooser();
				fileDialog.setFileSelectionMode(JFileChooser.FILES_AND_DIRECTORIES);
				fileDialog.showOpenDialog(null);
				final File file = fileDialog.getSelectedFile();
				String filePath = null;
				try {
					filePath = file.getAbsolutePath();
				} catch (final Exception ex) {
					logger.error(DateUtility.getSystemInfo() + " : File not Found");
					logger.error(ex.getMessage(), ex);

				}
				ValidateUI.this.excelField.setText(filePath);
				ValidateUI.this.excelP = filePath;
			}

		});


		this.allTC.addItemListener(new ItemListener() {
			@Override
			public void itemStateChanged(final ItemEvent e) {

				if (e.getStateChange() == 1) {
					ValidateUI.this.testcaseNames.setText(null);
					ValidateUI.this.testcaseNames.setEnabled(false);
					ValidateUI.this.flag = true;

				} else {
					ValidateUI.this.testcaseNames.setEnabled(true);
				}
			}
		});

		this.clearConsole.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(final ActionEvent e) {
				consolePane.setText(null);
			}

		});


		this.validateButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(final ActionEvent e) {

				ValidateUI.this.excelP = ValidateUI.this.excelField.getText();
				ValidateUI.this.testcases = ValidateUI.this.testcaseNames.getText();
				final ReferenceExecutionService refS = new ReferenceExecutionService();
				if (ValidateUI.this.excelP != null && ValidateUI.this.excelP.length() > 0) {
					try {
						if (ValidateUI.this.testcases != null && ValidateUI.this.testcases.length() > 0) {

							refS.referenceExecution(ValidateUI.this.excelP, ValidateUI.this.testcases, null, null, consolePane);

						} else {
							if (ValidateUI.this.flag) {
								refS.referenceExecution(ValidateUI.this.excelP, null, null, null, consolePane);
							} else {
								logger.error(DateUtility.getSystemInfo() + " : Please provide test cases");
								JOptionPane.showMessageDialog(null, "Please provide test cases");
							}

						}

					} catch (final Exception e1) {
						logger.error(e1.getMessage(), e1);
					}
				} else {
					logger.error(DateUtility.getSystemInfo() + " : Please provide excel path");
					JOptionPane.showMessageDialog(null, "Please provide excel path");
				}

			}
		});

		this.backButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(final ActionEvent e) {
				ValidateUI.this.dispose();
				ValidateUI.this.setVisible(false);

			}

		});

		pack();
	}

	/**
	 * Validate ui.
	 */
	public void validateUI() {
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
		logger.info(DateUtility.getSystemInfo() + " : Test Case validation process started");
		/* Create and display the form */
		java.awt.EventQueue.invokeLater(new Runnable() {
			@Override
			public void run() {
				new ValidateUI().setVisible(true);
			}
		});
	}

}
