package com.capgemini.ip.mavuno.recorder.ui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;

import org.apache.log4j.Logger;

import com.capgemini.ip.mavuno.recorder.utilities.CreateUnitTestCase;
import com.capgemini.ip.mavuno.recorder.utilities.RecorderConstants;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;

public class GenerateTestUI extends javax.swing.JFrame {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	private static final Logger logger = Logger.getLogger(GenerateTestUI.class);

	private javax.swing.JButton backButton;
	private javax.swing.JLabel excelLabel;
	private javax.swing.JTextField excelPath;
	private javax.swing.JButton genButton;
	private javax.swing.JLabel testCaseLabel;
	private javax.swing.JButton locationButton;
	private javax.swing.JLabel locationLabel;
	private javax.swing.JTextField locationPath;
	private javax.swing.JTextField testCaseName;
	private javax.swing.JButton uploadButton;

	public GenerateTestUI() {
		initComponents();
	}

	private void initComponents() {

		excelLabel = new javax.swing.JLabel();
		excelPath = new javax.swing.JTextField();
		uploadButton = new javax.swing.JButton();
		testCaseLabel = new javax.swing.JLabel();
		testCaseName = new javax.swing.JTextField();
		locationLabel = new javax.swing.JLabel();
		locationPath = new javax.swing.JTextField();
		locationButton = new javax.swing.JButton();
		genButton = new javax.swing.JButton();
		backButton = new javax.swing.JButton();

		setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
		final InputStream stream_logo = getClass().getResourceAsStream(RecorderConstants.ICON_IMG_PATH);
		ImageIcon img_logo = null;
		try {
			img_logo = new ImageIcon(ImageIO.read(stream_logo));
		} catch (final IOException e) {
			logger.error(e.getMessage(), e);
		}
		setSize(668, 600);
		this.setTitle(KeyConstants.OPTIK_RECORDER_TITLE_WITH_VERSION);
		setResizable(false);
		setIconImage(img_logo.getImage());
		setBackground(new java.awt.Color(255, 255, 255));
		excelLabel.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		excelLabel.setText("Excel");
		uploadButton.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		uploadButton.setText("Browse");
		testCaseLabel.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		testCaseLabel.setText("Test Case");
		locationLabel.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		locationLabel.setText("Location");
		locationButton.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		locationButton.setText("Browse");
		genButton.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		genButton.setText("Generate");
		backButton.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		backButton.setText("Back");

		final javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
		getContentPane().setLayout(layout);
		layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(
			layout
				.createSequentialGroup()
				.addGap(4, 4, 4)
				.addGroup(
					layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(excelLabel)
						.addComponent(testCaseLabel).addComponent(locationLabel))
				.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
				.addGroup(
					layout
						.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
						.addGroup(
							layout
								.createSequentialGroup()
								.addComponent(genButton)
								.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
								.addComponent(backButton, javax.swing.GroupLayout.PREFERRED_SIZE, 75,
									javax.swing.GroupLayout.PREFERRED_SIZE))
						.addComponent(excelPath, javax.swing.GroupLayout.PREFERRED_SIZE, 158,
							javax.swing.GroupLayout.PREFERRED_SIZE)
						.addComponent(testCaseName, javax.swing.GroupLayout.PREFERRED_SIZE, 158,
							javax.swing.GroupLayout.PREFERRED_SIZE)
						.addComponent(locationPath, javax.swing.GroupLayout.PREFERRED_SIZE, 158,
							javax.swing.GroupLayout.PREFERRED_SIZE))
				.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE,
					Short.MAX_VALUE)
				.addGroup(
					layout
						.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
						.addComponent(locationButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE,
							Short.MAX_VALUE)
						.addComponent(uploadButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE,
							Short.MAX_VALUE)).addContainerGap()));
		layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(
			layout
				.createSequentialGroup()
				.addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
				.addGroup(
					layout
						.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
						.addComponent(excelLabel)
						.addComponent(excelPath, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE,
							javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(uploadButton))
				.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
				.addGroup(
					layout
						.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
						.addComponent(testCaseLabel)
						.addComponent(testCaseName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE,
							javax.swing.GroupLayout.PREFERRED_SIZE))
				.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
				.addGroup(
					layout
						.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
						.addComponent(locationLabel)
						.addComponent(locationPath, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE,
							javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(locationButton))
				.addGap(18, 18, 18)
				.addGroup(
					layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(genButton)
						.addComponent(backButton))));

		this.uploadButton.addActionListener(new ActionListener() {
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
					logger.debug("Showing message:File not Found");
					logger.error(ex.getMessage(), ex);

				}
				GenerateTestUI.this.excelPath.setText(filePath);
			}

		});

		this.locationButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(final ActionEvent e) {
				final JFileChooser fileDialog = new JFileChooser();
				fileDialog.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
				fileDialog.showOpenDialog(null);
				final File file = fileDialog.getSelectedFile();
				String filePath = null;
				try {
					filePath = file.getAbsolutePath();
				} catch (final Exception ex) {
					logger.debug("Showing message:File not Found");
					logger.error(ex.getMessage(), ex);

				}
				GenerateTestUI.this.locationPath.setText(filePath);
			}

		});

		this.genButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(final ActionEvent e) {
				final CreateUnitTestCase createUnitTestCase = new CreateUnitTestCase();
				createUnitTestCase.generateTest(excelPath.getText(), testCaseName.getText(), locationPath.getText());
			}

		});

		this.backButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(final ActionEvent e) {
				GenerateTestUI.this.dispose();
				GenerateTestUI.this.setVisible(false);

			}

		});

		pack();
	}

	public void generateTestUI() {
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
		/* Create and display the form */
		java.awt.EventQueue.invokeLater(new Runnable() {
			@Override
			public void run() {
				new GenerateTestUI().setVisible(true);
			}
		});
	}
}
