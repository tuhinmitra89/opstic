package com.capgemini.ip.mavuno.recorder.ui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

import org.apache.log4j.Logger;
import org.json.JSONException;

import com.capgemini.ip.mavuno.recorder.execution.bean.MiniRecorderBean;
import com.capgemini.ip.mavuno.recorder.utilities.ExcelReader;
import com.capgemini.ip.mavuno.recorder.utilities.InsertField;
import com.capgemini.ip.mavuno.recorder.utilities.RecorderConstants;
import com.capgemini.ip.mavuno.recorder.utilities.StartExecution;
import com.capgemini.ip.mavuno.recorder.utilities.StopExecution;
import com.capgemini.ip.mavuno.utilities.DateUtility;


/**
 * The Class MiniRecorderUI.
 *
 * @author tumitra
 */
@SuppressWarnings("serial")
public class MiniRecorderUI extends javax.swing.JFrame {

	/** The failure cb. */
	// Variables declaration - do not modify
	private JCheckBox failureCheckCb;

	/** The ui cb. */
	private JCheckBox compareUICb;

	/** The indicator button. */
	private JButton indicatorButton;

	/** The j panel1. */
	private JPanel jPanel1;

	/** The maximize button. */
	private JButton maximizeButton;

	/** The min panel. */
	private JPanel minPanel;

	/** The record button. */
	private JButton recordButton;

	/** The screen shot cb. */
	private JCheckBox screenShotCb;

	/** The start recording button. */
	private JButton startRecordingButton;

	/** The stop recording button. */
	private JButton stopRecordingButton;

	/** The close button. */
	private JButton closeButton;

	/** The sr. */
	private StartExecution sr;

	/** The executor. */
	private ExecutorService executor;

	/** The is recording. */
	private boolean isRecording = false;

	/** The wait time. */
	private String waitTime;

	/** The sep1. */
	private JLabel sep1;

	/** The sep2. */
	private JLabel sep2;

	/** The comments combo. */
	@SuppressWarnings("rawtypes")
	private JComboBox commentsCombo;

	/** The wait text. */
	private JTextField waitText;

	/** The comments text. */
	private JTextField commentsText;

	/** The comment text. */
	private String commentText;

	/** The auto check box. */
	private JCheckBox autoCheckBox;


	// End of variables declaration

	/** The Constant logger. */
	private static final Logger logger = Logger.getLogger(MiniRecorderUI.class);

	/**
	 * Creates new form SmallRec.
	 *
	 * @param miniRecorderBean
	 *            the mini recorder bean
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 */
	public MiniRecorderUI(final MiniRecorderBean miniRecorderBean) throws IOException {

		initComponents(miniRecorderBean);
	}

	/**
	 * Instantiates a new mini recorder ui.
	 */
	public MiniRecorderUI() {

	}

	/**
	 * Inits the components.
	 *
	 * @param miniRecorderBean
	 *            the mini recorder bean
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 */
	@SuppressWarnings({ "unchecked", "rawtypes" })
	private void initComponents(final MiniRecorderBean miniRecorderBean) throws IOException {


		minPanel = new JPanel();
		jPanel1 = new JPanel();
		recordButton = new JButton();
		stopRecordingButton = new JButton();
		startRecordingButton = new JButton();
		maximizeButton = new JButton();
		screenShotCb = new JCheckBox();
		failureCheckCb = new JCheckBox();
		compareUICb = new JCheckBox();
		indicatorButton = new JButton();
		closeButton = new JButton();
		sep1 = new JLabel();
		sep2 = new JLabel();
		commentsCombo = new JComboBox();
		waitText = new JTextField();
		commentsText = new JTextField();
		autoCheckBox = new JCheckBox();


		commentsText.setToolTipText("Enter custom test data reference");
		recordButton.setToolTipText("Click to record element");
		stopRecordingButton.setToolTipText("Click to pause recording");
		startRecordingButton.setToolTipText("Click to start recording");
		maximizeButton.setToolTipText("Open megarecorder");
		screenShotCb.setToolTipText("Click to capture screenshot");
		failureCheckCb.setToolTipText("Click to enable failure check");
		compareUICb.setToolTipText("Click to compare ui");
		indicatorButton.setToolTipText("Element capture indicator");
		closeButton.setToolTipText("Close minirecorder");
		commentsCombo.setToolTipText("Select test data reference");
		waitText.setToolTipText("Enter wait time");
		autoCheckBox.setToolTipText("Auto recording");

		final InputStream startRec = getClass().getResourceAsStream(RecorderConstants.MINIREC_START);
		final InputStream stopRec = getClass().getResourceAsStream(RecorderConstants.MINIREC_STOP);
		final InputStream recording = getClass().getResourceAsStream(RecorderConstants.RECORDMIC);
		final InputStream maximize = getClass().getResourceAsStream(RecorderConstants.MAXIMIZE);
		final InputStream minimize = getClass().getResourceAsStream(RecorderConstants.MINIMIZE);
		final InputStream screenShotChecked = getClass().getResourceAsStream(RecorderConstants.CAMERA_CHECK);
		final InputStream screenShotUnChecked = getClass().getResourceAsStream(RecorderConstants.CAMERA_UNCHECK);
		final InputStream uiGreen = getClass().getResourceAsStream(RecorderConstants.UICHECKED);
		final InputStream uiRed = getClass().getResourceAsStream(RecorderConstants.UIUNCHECKED);
		final InputStream failureChecked = getClass().getResourceAsStream(RecorderConstants.BUTTON_CHECK);
		final InputStream failureUnchecked = getClass().getResourceAsStream(RecorderConstants.BUTTON_UNCHECK);


		final Dimension dimension = Toolkit.getDefaultToolkit().getScreenSize();
		setLocation((int) (dimension.getWidth() - 380), (int) (dimension.getHeight() - 110));
		setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
		setUndecorated(true);
		setAlwaysOnTop(true);
		miniRecorderBean.getMiniRecorderButton().setEnabled(false);

		minPanel.setBackground(new Color(255, 255, 255));
		jPanel1.setBackground(new Color(228, 228, 228));
		jPanel1.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED,
			new java.awt.Color(0, 0, 0), new java.awt.Color(0, 0, 0), new java.awt.Color(0, 0, 0), new java.awt.Color(0, 0, 0)));

		recordButton.setBackground(new java.awt.Color(255, 255, 255));
		recordButton.setForeground(new java.awt.Color(255, 255, 255));
		recordButton.setIcon(new ImageIcon(ImageIO.read(recording)));
		recordButton.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
		recordButton.setContentAreaFilled(false);
		recordButton.setFocusPainted(false);
		recordButton.setEnabled(false);
		recordButton.addActionListener(new java.awt.event.ActionListener() {
			@Override
			public void actionPerformed(final java.awt.event.ActionEvent evt) {
				recordButtonActionPerformed(evt, miniRecorderBean);
			}
		});

		stopRecordingButton.setIcon(new ImageIcon(ImageIO.read(stopRec)));
		stopRecordingButton.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 255)));
		stopRecordingButton.setBorderPainted(false);
		stopRecordingButton.setContentAreaFilled(false);
		stopRecordingButton.setFocusPainted(false);
		stopRecordingButton.setEnabled(false);
		stopRecordingButton.addActionListener(new java.awt.event.ActionListener() {
			@Override
			public void actionPerformed(final java.awt.event.ActionEvent evt) {
				stopRecordingButtonActionPerformed(evt, miniRecorderBean);
			}
		});

		startRecordingButton.setIcon(new ImageIcon(ImageIO.read(startRec)));
		startRecordingButton.setBorderPainted(false);
		startRecordingButton.setContentAreaFilled(false);
		startRecordingButton.setFocusPainted(false);
		startRecordingButton.addActionListener(new java.awt.event.ActionListener() {
			@Override
			public void actionPerformed(final java.awt.event.ActionEvent evt) {
				try {
					if (autoCheckBox.isSelected()) {
						startAutoRecordingButtonActionPerformed(evt, miniRecorderBean);
					} else {
						startRecordingButtonActionPerformed(evt, miniRecorderBean);
					}
				} catch (final JSONException e) {
					logger.error(e.getMessage());
				}
			}
		});

		maximizeButton.setBackground(new java.awt.Color(204, 204, 204));
		maximizeButton.setIcon(new ImageIcon(ImageIO.read(maximize)));
		maximizeButton.setBorder(null);
		maximizeButton.setContentAreaFilled(false);
		maximizeButton.setFocusPainted(false);
		maximizeButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(final ActionEvent evt) {
				maximizeButtonActionPerformed(evt, miniRecorderBean);
			}
		});

		screenShotCb.setBackground(new java.awt.Color(228, 228, 228));
		screenShotCb.setFont(new java.awt.Font("Trebuchet MS", 1, 9));
		screenShotCb.setForeground(new java.awt.Color(0, 51, 204));
		screenShotCb.setToolTipText("Take ScreenShot");
		if (miniRecorderBean.getScreenShotCheckBox().isSelected()) {
			screenShotCb.setSelected(true);
			screenShotCb.setIcon(new ImageIcon(ImageIO.read(screenShotChecked)));
		} else {
			screenShotCb.setSelected(false);
			screenShotCb.setIcon(new ImageIcon(ImageIO.read(screenShotUnChecked)));
		}
		screenShotCb.setPreferredSize(new java.awt.Dimension(50, 23));
		screenShotCb.addActionListener(new java.awt.event.ActionListener() {
			@Override
			public void actionPerformed(final java.awt.event.ActionEvent evt) {
				if (screenShotCb.isSelected()) {
					try {
						InputStream screenShotGreen = getClass().getResourceAsStream(RecorderConstants.CAMERA_CHECK);
						screenShotCb.setIcon(new ImageIcon(ImageIO.read(screenShotGreen)));
						screenShotGreen = null;
					} catch (final IOException e) {
						logger.error(e.getMessage());
					}
				} else {
					try {
						InputStream screenShotRed = getClass().getResourceAsStream(RecorderConstants.CAMERA_UNCHECK);
						screenShotCb.setIcon(new ImageIcon(ImageIO.read(screenShotRed)));
						screenShotRed = null;
					} catch (final IOException e) {
						logger.error(e.getMessage());
					}
				}
			}
		});

		compareUICb.setBackground(new java.awt.Color(228, 228, 228));
		compareUICb.setFont(new java.awt.Font("Trebuchet MS", 1, 9));
		compareUICb.setForeground(new java.awt.Color(0, 51, 204));
		compareUICb.setToolTipText("Compare UI");
		if (miniRecorderBean.getUiCheckBox().isSelected()) {
			compareUICb.setSelected(true);
			compareUICb.setIcon(new ImageIcon(ImageIO.read(uiGreen)));
		} else {
			compareUICb.setSelected(false);
			compareUICb.setIcon(new ImageIcon(ImageIO.read(uiRed)));
		}
		compareUICb.addActionListener(new java.awt.event.ActionListener() {
			@Override
			public void actionPerformed(final java.awt.event.ActionEvent evt) {
				if (compareUICb.isSelected()) {
					try {
						InputStream uiGreen = getClass().getResourceAsStream(RecorderConstants.UICHECKED);
						compareUICb.setIcon(new ImageIcon(ImageIO.read(uiGreen)));
						uiGreen = null;
					} catch (final IOException e) {
						logger.error(e.getMessage());
					}
				} else {
					try {
						InputStream uiRed = getClass().getResourceAsStream(RecorderConstants.UIUNCHECKED);
						compareUICb.setIcon(new ImageIcon(ImageIO.read(uiRed)));
						uiRed = null;
					} catch (final IOException e) {
						logger.error(e.getMessage());
					}
				}
			}
		});

		failureCheckCb.setBackground(new java.awt.Color(228, 228, 228));
		failureCheckCb.setFont(new java.awt.Font("Trebuchet MS", 1, 9));
		failureCheckCb.setForeground(new java.awt.Color(0, 51, 204));
		if (miniRecorderBean.getFailureCheckBox().isSelected()) {
			failureCheckCb.setSelected(true);
			failureCheckCb.setIcon(new ImageIcon(ImageIO.read(failureChecked)));
		} else {
			failureCheckCb.setSelected(false);
			failureCheckCb.setIcon(new ImageIcon(ImageIO.read(failureUnchecked)));
		}
		failureCheckCb.setPreferredSize(new java.awt.Dimension(50, 23));
		failureCheckCb.setToolTipText("Failure Check");
		failureCheckCb.addActionListener(new java.awt.event.ActionListener() {
			@Override
			public void actionPerformed(final java.awt.event.ActionEvent evt) {
				if (failureCheckCb.isSelected()) {
					try {
						InputStream failureGreen = getClass().getResourceAsStream(RecorderConstants.BUTTON_CHECK);
						failureCheckCb.setIcon(new ImageIcon(ImageIO.read(failureGreen)));
						failureGreen = null;
					} catch (final IOException e) {
						logger.error(e.getMessage());
					}
				} else {
					try {
						InputStream failureRed = getClass().getResourceAsStream(RecorderConstants.BUTTON_UNCHECK);
						failureCheckCb.setIcon(new ImageIcon(ImageIO.read(failureRed)));
						failureRed = null;
					} catch (final IOException e) {
						logger.error(e.getMessage());
					}
				}
			}
		});


		closeButton.setIcon(new ImageIcon(ImageIO.read(minimize)));
		closeButton.setBorder(null);
		closeButton.setContentAreaFilled(false);
		closeButton.addActionListener(new java.awt.event.ActionListener() {
			@Override
			public void actionPerformed(final java.awt.event.ActionEvent evt) {
				if (!autoCheckBox.isSelected()) {
					closeButtonActionPerformed(evt, miniRecorderBean);
				} else {
					JOptionPane.showMessageDialog(null, "Please stop auto recording to go to Mega Recorder");
				}
			}
		});

		sep1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(153, 153, 153)));

		sep2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(153, 153, 153)));

		commentsCombo.setFont(new java.awt.Font("Trebuchet MS", 1, 10));
		final ExcelReader excelReader = new ExcelReader();
		commentsCombo.setModel(new javax.swing.DefaultComboBoxModel(excelReader.readTestDataReferenceKey()));
		commentsCombo.setFocusable(true);

		commentsText.setFont(new java.awt.Font("Trebuchet MS", 0, 11));


		final javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
		jPanel1.setLayout(jPanel1Layout);
		jPanel1Layout.setHorizontalGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(
			javax.swing.GroupLayout.Alignment.TRAILING,
			jPanel1Layout
			.createSequentialGroup()
			.addContainerGap()
			.addGroup(
				jPanel1Layout
				.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
				.addGroup(
					jPanel1Layout
					.createSequentialGroup()
					.addComponent(startRecordingButton, javax.swing.GroupLayout.PREFERRED_SIZE, 24,
						javax.swing.GroupLayout.PREFERRED_SIZE)
						.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
						.addComponent(recordButton, javax.swing.GroupLayout.PREFERRED_SIZE, 22,
							javax.swing.GroupLayout.PREFERRED_SIZE)
							.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
							.addComponent(stopRecordingButton, javax.swing.GroupLayout.PREFERRED_SIZE, 20,
								javax.swing.GroupLayout.PREFERRED_SIZE)
								.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
								.addComponent(sep2, javax.swing.GroupLayout.PREFERRED_SIZE, 2,
									javax.swing.GroupLayout.PREFERRED_SIZE)
									.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
									.addComponent(indicatorButton)
									.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED,
										javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
										.addComponent(waitText, javax.swing.GroupLayout.PREFERRED_SIZE, 38,
											javax.swing.GroupLayout.PREFERRED_SIZE))
											.addComponent(commentsCombo, javax.swing.GroupLayout.PREFERRED_SIZE, 178,
												javax.swing.GroupLayout.PREFERRED_SIZE))
												.addGroup(
													jPanel1Layout
													.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
													.addGroup(
														jPanel1Layout
														.createSequentialGroup()
														.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
														.addComponent(sep1)
														.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
														.addComponent(autoCheckBox, javax.swing.GroupLayout.PREFERRED_SIZE, 19,
															javax.swing.GroupLayout.PREFERRED_SIZE)
															.addGap(8, 8, 8)
															.addComponent(screenShotCb, javax.swing.GroupLayout.PREFERRED_SIZE, 19,
																javax.swing.GroupLayout.PREFERRED_SIZE)
																.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 8, Short.MAX_VALUE)
																.addComponent(failureCheckCb, javax.swing.GroupLayout.PREFERRED_SIZE, 19,
																	javax.swing.GroupLayout.PREFERRED_SIZE)
																	.addGap(6, 6, 6)
																	.addComponent(compareUICb, javax.swing.GroupLayout.PREFERRED_SIZE, 19,
																		javax.swing.GroupLayout.PREFERRED_SIZE)
																		.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
																		.addComponent(maximizeButton, javax.swing.GroupLayout.PREFERRED_SIZE, 19,
																			javax.swing.GroupLayout.PREFERRED_SIZE)
																			.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
																			.addComponent(closeButton, javax.swing.GroupLayout.PREFERRED_SIZE, 19,
																				javax.swing.GroupLayout.PREFERRED_SIZE))
																				.addGroup(jPanel1Layout.createSequentialGroup().addGap(20, 20, 20).addComponent(commentsText)))
																				.addGap(22, 22, 22)));
		jPanel1Layout
		.setVerticalGroup(jPanel1Layout
			.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
			.addGroup(
				jPanel1Layout
				.createSequentialGroup()
				.addGroup(
					jPanel1Layout
					.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
					.addGroup(
						jPanel1Layout
						.createSequentialGroup()
						.addGroup(
							jPanel1Layout
							.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
							.addComponent(indicatorButton, javax.swing.GroupLayout.DEFAULT_SIZE,
								javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
								.addGroup(
									jPanel1Layout
									.createSequentialGroup()
									.addGroup(
										jPanel1Layout
										.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
										.addComponent(waitText, javax.swing.GroupLayout.PREFERRED_SIZE, 22,
											javax.swing.GroupLayout.PREFERRED_SIZE)
											.addGroup(
												jPanel1Layout
												.createParallelGroup(
													javax.swing.GroupLayout.Alignment.TRAILING)
													.addGroup(
														jPanel1Layout
														.createParallelGroup(
															javax.swing.GroupLayout.Alignment.LEADING)
															.addComponent(startRecordingButton,
																javax.swing.GroupLayout.PREFERRED_SIZE, 22,
																javax.swing.GroupLayout.PREFERRED_SIZE)
																.addGroup(
																	jPanel1Layout
																	.createParallelGroup(
																		javax.swing.GroupLayout.Alignment.LEADING,
																		false)
																		.addComponent(
																			recordButton,
																			javax.swing.GroupLayout.Alignment.TRAILING,
																			javax.swing.GroupLayout.DEFAULT_SIZE,
																			22, Short.MAX_VALUE)
																			.addComponent(
																				stopRecordingButton,
																				javax.swing.GroupLayout.Alignment.TRAILING,
																				javax.swing.GroupLayout.DEFAULT_SIZE,
																				22, Short.MAX_VALUE)
																				.addComponent(sep2,
																					javax.swing.GroupLayout.DEFAULT_SIZE,
																					javax.swing.GroupLayout.DEFAULT_SIZE,
																					Short.MAX_VALUE)))
																					.addComponent(closeButton,
																						javax.swing.GroupLayout.PREFERRED_SIZE, 22,
																						javax.swing.GroupLayout.PREFERRED_SIZE))
																						.addComponent(autoCheckBox, javax.swing.GroupLayout.PREFERRED_SIZE,
																							22, javax.swing.GroupLayout.PREFERRED_SIZE)
																							.addComponent(screenShotCb, javax.swing.GroupLayout.PREFERRED_SIZE,
																								22, javax.swing.GroupLayout.PREFERRED_SIZE)
																								.addComponent(failureCheckCb,
																									javax.swing.GroupLayout.PREFERRED_SIZE, 22,
																									javax.swing.GroupLayout.PREFERRED_SIZE)
																									.addComponent(compareUICb, javax.swing.GroupLayout.PREFERRED_SIZE,
																										22, javax.swing.GroupLayout.PREFERRED_SIZE)
																										.addComponent(maximizeButton,
																											javax.swing.GroupLayout.PREFERRED_SIZE, 22,
																											javax.swing.GroupLayout.PREFERRED_SIZE))
																											.addGap(0, 0, Short.MAX_VALUE)))
																											.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
																											.addGroup(
																												jPanel1Layout
																												.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
																												.addComponent(commentsCombo, javax.swing.GroupLayout.PREFERRED_SIZE,
																													javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
																													.addComponent(commentsText, javax.swing.GroupLayout.PREFERRED_SIZE,
																														javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
																														.addGroup(
																															jPanel1Layout
																															.createSequentialGroup()
																															.addComponent(sep1, javax.swing.GroupLayout.PREFERRED_SIZE, 22,
																																javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 0, Short.MAX_VALUE)))
																																.addContainerGap()));

		final javax.swing.GroupLayout minPanelLayout = new javax.swing.GroupLayout(minPanel);
		minPanel.setLayout(minPanelLayout);
		minPanelLayout.setHorizontalGroup(minPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
			.addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE));
		minPanelLayout.setVerticalGroup(minPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(
			jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE));

		final javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
		getContentPane().setLayout(layout);
		layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(minPanel,
			javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE,
			Short.MAX_VALUE));
		layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(minPanel,
			javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE));


		commentsCombo.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(final ActionEvent e) {
				commentText = (String) ((JComboBox) e.getSource()).getSelectedItem();
				if (commentText.equalsIgnoreCase("select")) {
					commentsText.setText("");
					commentsText.setEnabled(false);
				} else if (commentText.equalsIgnoreCase("custom reference")) {
					commentsText.setText("");
					commentsText.setEnabled(true);
				} else {
					commentsText.setText(commentText);
					commentsText.setEnabled(false);
				}
			}
		});

		autoCheckBox.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(final ActionEvent e) {
				final boolean isSelected = ((JCheckBox) e.getSource()).isSelected();
				if (!isRecording) {
					if (isSelected) {
						recordButton.setEnabled(false);
						waitText.setEnabled(false);
						screenShotCb.setEnabled(false);
						failureCheckCb.setEnabled(false);
						compareUICb.setEnabled(false);
						commentsCombo.setEnabled(false);
					} else {
						recordButton.setEnabled(true);
						waitText.setEnabled(true);
						screenShotCb.setEnabled(true);
						failureCheckCb.setEnabled(true);
						compareUICb.setEnabled(true);
						commentsCombo.setEnabled(true);
					}
				} else {
					autoCheckBox.setSelected(!isSelected);
					logger.error(DateUtility.getSystemInfo() + " : Please stop the recording on parent window.");
					JOptionPane.showMessageDialog(null, "Please stop the recording on parent window.");
				}

			}
		});


		pack();
	}

	/**
	 * Maximize button action performed.
	 *
	 * @param evt
	 *            the evt
	 * @param miniRecorderBean
	 *            the mini recorder bean
	 */
	private void maximizeButtonActionPerformed(final ActionEvent evt, final MiniRecorderBean miniRecorderBean) {
		miniRecorderBean.getRecFrame().setExtendedState(NORMAL);
	}

	/**
	 * Record button action performed.
	 *
	 * @param evt
	 *            the evt
	 * @param miniRecorderBean
	 *            the mini recorder bean
	 */
	private void recordButtonActionPerformed(final ActionEvent evt, final MiniRecorderBean miniRecorderBean) {
		String tableWaitTime;
		String tableXpath;
		boolean uiCheck = false;
		boolean screenShotCheck = false;
		boolean failureCheck = false;

		waitTime = miniRecorderBean.getWaitTime();

		if (waitText.getText() != null && waitText.getText().trim().length() > 0) {
			waitTime = waitText.getText().trim();
			tableWaitTime = waitTime;
		} else if (waitTime == null || waitTime == "Auto") {
			waitTime = "0";
			tableWaitTime = waitTime;
		} else {
			tableWaitTime = waitTime;
		}

		if (miniRecorderBean.getJsCheckBox().isSelected()) {
			tableXpath = miniRecorderBean.getJsTextArea().getText();
		} else {
			tableXpath = miniRecorderBean.getXpathTxt().getText();
		}

		if (compareUICb.isSelected()) {
			uiCheck = true;
		}

		if (screenShotCb.isSelected()) {
			screenShotCheck = true;
		}
		if (failureCheckCb.isSelected()) {
			failureCheck = true;
		}

		if (miniRecorderBean.getSelectTagcombo().getSelectedItem().equals("Checkbox") && !autoCheckBox.isSelected()) {
			checkboxTagHandler(miniRecorderBean);
		}

		RecorderUI recorderUI = new RecorderUI();
		recorderUI.setUpKeywordColumn(miniRecorderBean.getRecordingTable(), miniRecorderBean.getRecordingTable().getColumnModel()
			.getColumn(0));
		recorderUI = null;
		if (!((String) miniRecorderBean.getSelectTagcombo().getSelectedItem()).equalsIgnoreCase("select")) {
			miniRecorderBean.getModel().addRow(
				new Object[] {
					((String) miniRecorderBean.getSelectTagcombo().getSelectedItem()).toLowerCase(),
					miniRecorderBean.getIdTxt().getText(),
					miniRecorderBean.getNameTxt().getText(),
					tableXpath,
					miniRecorderBean.getValueClickedText().getText(),
					tableWaitTime,
					miniRecorderBean.getStepdescriptionText().getText(),
					uiCheck,
					screenShotCheck,
					failureCheck,
					miniRecorderBean.getObjectKeyText().getText(),
					commentsText.getText() != null && commentsText.getText().trim().length() > 0 ? commentsText.getText().trim()
						: miniRecorderBean.getCommentsInputText().getText() });
		}

		miniRecorderBean.getSelectTagcombo().setSelectedIndex(0);
		miniRecorderBean.getWaitComboBox().setSelectedIndex(0);
		miniRecorderBean.getJsTextArea().setText(null);
		miniRecorderBean.getStepdescriptionText().setText(null);
		miniRecorderBean.getJsCheckBox().setSelected(false);
		miniRecorderBean.getScreenShotCheckBox().setSelected(true);
		miniRecorderBean.getIdTxt().setText(null);
		miniRecorderBean.getNameTxt().setText(null);
		miniRecorderBean.getXpathTxt().setText(null);
		miniRecorderBean.getValueClickedText().setText(null);
		miniRecorderBean.getCommentsInputText().setText(null);
		miniRecorderBean.getTagTxt().setText(null);
		indicatorButton.setBackground(new Color(255, 0, 0));
		miniRecorderBean.getObjectKeyText().setText(null);
		commentsText.setText("");
		commentsText.setEnabled(false);
		commentsCombo.setSelectedIndex(0);
		waitText.setText("");
	}

	/**
	 * Start recording button action performed.
	 *
	 * @param evt
	 *            the evt
	 * @param miniRecorderBean
	 *            the mini recorder bean
	 * @throws JSONException
	 *             the JSON exception
	 */
	private void startRecordingButtonActionPerformed(final ActionEvent evt, final MiniRecorderBean miniRecorderBean)
		throws JSONException {

		recordButton.setEnabled(true);
		stopRecordingButton.setEnabled(true);
		startRecordingButton.setEnabled(false);
		if (miniRecorderBean.getPathTxt().getText() != null && miniRecorderBean.getPathTxt().getText().trim().length() > 0) {
			if (miniRecorderBean.getDriver() != null) {
				sr = new StartExecution(miniRecorderBean.getDriver(), miniRecorderBean.getIdTxt(), miniRecorderBean.getNameTxt(),
					miniRecorderBean.getXpathTxt(), miniRecorderBean.getValueClickedText(), miniRecorderBean.getTagTxt(),
					miniRecorderBean.getChildCount(), miniRecorderBean.getSelectTagcombo(), indicatorButton,
					miniRecorderBean.getCommentsInputText(), miniRecorderBean.getObjectKeyText(), false);
				executor = Executors.newSingleThreadExecutor();
				executor.execute(sr);
				isRecording = true;
			}
		} else {
			logger.error(DateUtility.getSystemInfo() + " : Excel file not selected.");
			JOptionPane.showMessageDialog(null, "Excel file not selected");
		}
		InsertField.insertHighlighter(miniRecorderBean.getDriver());
		logger.info(DateUtility.getSystemInfo() + " : Recording ended.");

	}

	/**
	 * Start auto recording button action performed.
	 *
	 * @param evt
	 *            the evt
	 * @param miniRecorderBean
	 *            the mini recorder bean
	 * @throws JSONException
	 *             the JSON exception
	 */
	private void startAutoRecordingButtonActionPerformed(final ActionEvent evt, final MiniRecorderBean miniRecorderBean)
		throws JSONException {

		recordButton.setEnabled(false);
		stopRecordingButton.setEnabled(true);
		startRecordingButton.setEnabled(false);
		String tableWaitTime;
		boolean uiCheck = false;
		boolean screenShotCheck = false;
		boolean failureCheck = false;

		waitTime = miniRecorderBean.getWaitTime();

		if (waitText.getText() != null && waitText.getText().trim().length() > 0) {
			waitTime = waitText.getText().trim();
			tableWaitTime = waitTime;
		} else if (waitTime == null || waitTime == "Auto") {
			waitTime = "0";
			tableWaitTime = waitTime;
		} else {
			tableWaitTime = waitTime;
		}

		if (compareUICb.isSelected()) {
			uiCheck = true;
		}

		if (screenShotCb.isSelected()) {
			screenShotCheck = true;
		}
		if (failureCheckCb.isSelected()) {
			failureCheck = true;
		}
		if (miniRecorderBean.getPathTxt().getText() != null && miniRecorderBean.getPathTxt().getText().trim().length() > 0) {
			if (miniRecorderBean.getDriver() != null) {
				sr = new StartExecution(miniRecorderBean.getDriver(), miniRecorderBean.getIdTxt(), miniRecorderBean.getNameTxt(),
					miniRecorderBean.getXpathTxt(), miniRecorderBean.getValueClickedText(), miniRecorderBean.getTagTxt(),
					miniRecorderBean.getChildCount(), miniRecorderBean.getSelectTagcombo(), indicatorButton,
					miniRecorderBean.getCommentsInputText(), miniRecorderBean.getObjectKeyText(), miniRecorderBean.getModel(),
					tableWaitTime, uiCheck, screenShotCheck, failureCheck, autoCheckBox.isSelected(),
					miniRecorderBean.getRecordingTable());
				executor = Executors.newSingleThreadExecutor();
				executor.execute(sr);
				isRecording = true;
			}
		} else {
			logger.error(DateUtility.getSystemInfo() + " : Excel file not selected.");
			JOptionPane.showMessageDialog(null, "Excel file not selected");
		}
		InsertField.insertHighlighter(miniRecorderBean.getDriver());
		logger.info(DateUtility.getSystemInfo() + " : Recording ended.");

	}

	/**
	 * Stop recording button action performed.
	 *
	 * @param evt
	 *            the evt
	 * @param miniRecorderBean
	 *            the mini recorder bean
	 */
	private void stopRecordingButtonActionPerformed(final ActionEvent evt, final MiniRecorderBean miniRecorderBean) {

		try {
			if (executor != null && !executor.isTerminated() && !executor.isShutdown()) {
				StartExecution.loop = false;
				executor.shutdownNow();
				/*
				 * if (indiExecutor != null && !indiExecutor.isTerminated() &&
				 * !indiExecutor.isShutdown()) { indiExecutor.shutdownNow(); }
				 */
				miniRecorderBean.getIdTxt().setText(null);
				miniRecorderBean.getNameTxt().setText(null);
				miniRecorderBean.getXpathTxt().setText(null);
				miniRecorderBean.getValueClickedText().setText(null);
				miniRecorderBean.getTagTxt().setText(null);
				miniRecorderBean.getSelectTagcombo().setSelectedIndex(0);
				miniRecorderBean.getWaitComboBox().setSelectedIndex(0);
				miniRecorderBean.getJsCheckBox().setSelected(false);
				miniRecorderBean.getJsTextArea().setText(null);
				miniRecorderBean.getStepdescriptionText().setText(null);
				miniRecorderBean.getObjectKeyText().setText(null);
			}
			StopExecution.removeScript(miniRecorderBean.getDriver());
			isRecording = false;
			startRecordingButton.setEnabled(true);
			stopRecordingButton.setEnabled(false);
			recordButton.setEnabled(false);
			indicatorButton.setBackground(new Color(224, 224, 224));
			commentsText.setEnabled(false);
			commentsCombo.setSelectedIndex(0);
			waitText.setText("");

		} catch (final Exception exp) {
			logger.error(DateUtility.getSystemInfo() + " : Recording not running.");
			logger.error(exp.getMessage(), exp);
			JOptionPane.showMessageDialog(null, "Recording not running");
		}
		logger.info(DateUtility.getSystemInfo() + " : Recording resumed.");


	}

	/**
	 * Checkbox tag handler.
	 *
	 * @param miniRecorderBean
	 *            the mini recorder bean
	 */
	private void checkboxTagHandler(final MiniRecorderBean miniRecorderBean) {
		final Object[] options1 = { "Check", "Uncheck", "Toggle" };
		String stepDescription = "";
		final int result = JOptionPane
			.showOptionDialog(null, "Action to be performed on checkbox", "Action to be performed on checkbox",
				JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE, null, options1, null);
		String data = miniRecorderBean.getValueClickedText().getText();
		if (result == JOptionPane.YES_OPTION) {
			data = "check";
			stepDescription = "Check Checkbox ";
		} else if (result == JOptionPane.NO_OPTION) {
			data = "uncheck";
			stepDescription = "Uncheck Checkbox ";
		} else if (result == JOptionPane.CANCEL_OPTION) {
			data = "toggle";
			stepDescription = "Toggle Checkbox ";
		}
		miniRecorderBean.getStepdescriptionText().setText(stepDescription);
		miniRecorderBean.getValueClickedText().setText(data);
	}

	/**
	 * Close button action performed.
	 *
	 * @param evt
	 *            the evt
	 * @param miniRecorderBean
	 *            the mini recorder bean
	 */
	private void closeButtonActionPerformed(final ActionEvent evt, final MiniRecorderBean miniRecorderBean) {
		if (!isRecording) {
			miniRecorderBean.getMiniRecorderButton().setEnabled(true);
			miniRecorderBean.getNavigationButton().setEnabled(true);
			miniRecorderBean.getStartSpy().setEnabled(true);
			miniRecorderBean.getParentBrowser().setEnabled(true);
			miniRecorderBean.getAddEle().setEnabled(true);
			miniRecorderBean.getChildBrowser().setEnabled(true);
			miniRecorderBean.getCloseBrowserRI().setEnabled(true);
			miniRecorderBean.getRecordingDetailsCloseBrowserButton().setEnabled(true);
			indicatorButton.setBackground(new Color(255, 0, 0));
			dispose();
			setVisible(false);
			miniRecorderBean.getRecFrame().setExtendedState(NORMAL);
			RecorderUI.miniRecorderFlag = false;
		} else {
			JOptionPane.showMessageDialog(null, "Please pause the recording.");
		}

	}

	/**
	 * Mini recorder ui.
	 *
	 * @param miniRecorderBean
	 *            the mini recorder bean
	 * @return the j button
	 */
	public JButton miniRecorderUI(final MiniRecorderBean miniRecorderBean) {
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
		}
		// </editor-fold>

		/* Create and display the form */
		logger.info(DateUtility.getSystemInfo() + " : Mini Recorder window initialized");
		java.awt.EventQueue.invokeLater(new Runnable() {
			@Override
			public void run() {
				try {
					final MiniRecorderUI miniRecorderUI = new MiniRecorderUI(miniRecorderBean);
					miniRecorderUI.setVisible(true);
					miniRecorderUI.commentsText.setEnabled(false);
				} catch (final IOException e) {
					logger.error(e.getMessage());
				}
			}
		});


		return indicatorButton;
	}


}
