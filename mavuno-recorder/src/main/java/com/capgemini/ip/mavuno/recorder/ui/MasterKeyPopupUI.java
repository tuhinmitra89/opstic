package com.capgemini.ip.mavuno.recorder.ui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Properties;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import org.apache.commons.codec.binary.Base64;
import org.apache.log4j.Logger;

import com.capgemini.ip.mavuno.recorder.initiate.StartApplet;
import com.capgemini.ip.mavuno.recorder.utilities.RecorderConstants;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.utilities.DateUtility;

@SuppressWarnings("serial")
public class MasterKeyPopupUI extends javax.swing.JFrame {

	/** The Constant logger. */
	private static final Logger logger = Logger.getLogger("com.capgemini.ip.mavuno.recorder.ui.MasterKeyPopupUI");

	private JLabel authLabelFirst;
	private JLabel authlabelsecond;
	private JLabel keyLabel;
	private JTextField keyText;
	private JButton masterEnterButton;
	private JPanel masterPassPanel;

	public MasterKeyPopupUI() {
		initComponents();
	}

	private void initComponents() {

		masterPassPanel = new javax.swing.JPanel();
		authLabelFirst = new javax.swing.JLabel();
		keyLabel = new javax.swing.JLabel();
		keyText = new javax.swing.JTextField();
		masterEnterButton = new javax.swing.JButton();
		authlabelsecond = new javax.swing.JLabel();

		setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

		authLabelFirst.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		authLabelFirst.setText("Enter a valid product key to activate OPTIK's object recognition engine");

		keyLabel.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		keyLabel.setText("Key");

		keyText.setFont(new java.awt.Font("Trebuchet MS", 1, 10));
		masterEnterButton.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		masterEnterButton.setText("Enter");

		authlabelsecond.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		authlabelsecond.setText("Contact the OPTIK engineering team for assistance if you do not have a product key");

		final InputStream stream_logo = getClass().getResourceAsStream(RecorderConstants.ICON_IMG_PATH);
		ImageIcon img_logo = null;
		try {
			img_logo = new ImageIcon(ImageIO.read(stream_logo));
		} catch (final IOException e) {
			logger.error(e.getMessage(), e);
		}
		this.setTitle(KeyConstants.OPTIK_RECORDER_TITLE_WITH_VERSION);
		setResizable(false);
		setIconImage(img_logo.getImage());

		final javax.swing.GroupLayout masterPassPanelLayout = new javax.swing.GroupLayout(masterPassPanel);
		masterPassPanel.setLayout(masterPassPanelLayout);
		masterPassPanelLayout.setHorizontalGroup(masterPassPanelLayout.createParallelGroup(
			javax.swing.GroupLayout.Alignment.LEADING).addGroup(
			masterPassPanelLayout
				.createSequentialGroup()
				.addGap(28, 28, 28)
				.addGroup(
					masterPassPanelLayout
						.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
						.addGroup(
							masterPassPanelLayout
								.createSequentialGroup()
								.addComponent(keyLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 27,
									javax.swing.GroupLayout.PREFERRED_SIZE)
								.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED).addComponent(keyText))
						.addComponent(authLabelFirst, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE,
							Short.MAX_VALUE)
						.addComponent(authlabelsecond, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE,
							Short.MAX_VALUE)).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
				.addComponent(masterEnterButton).addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)));
		masterPassPanelLayout.setVerticalGroup(masterPassPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
			.addGroup(
				masterPassPanelLayout
					.createSequentialGroup()
					.addContainerGap()
					.addComponent(authLabelFirst, javax.swing.GroupLayout.PREFERRED_SIZE, 23,
						javax.swing.GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE,
						Short.MAX_VALUE)
					.addComponent(authlabelsecond, javax.swing.GroupLayout.PREFERRED_SIZE, 19,
						javax.swing.GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
					.addGroup(
						masterPassPanelLayout
							.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
							.addComponent(keyText, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE,
								javax.swing.GroupLayout.PREFERRED_SIZE)
							.addComponent(keyLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 24,
								javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(masterEnterButton)).addContainerGap()));

		final javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
		getContentPane().setLayout(layout);
		layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(
			masterPassPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE,
			javax.swing.GroupLayout.PREFERRED_SIZE));
		layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(masterPassPanel,
			javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE));

		this.masterEnterButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(final ActionEvent e) {
				boolean authirisedFlag = false;
				final String macAdd = DateUtility.getSystemMacInfo();
				if (keyText.getText() != null && keyText.getText().trim().length() > 0) {
					final Properties prop = new Properties();
					OutputStream output = null;
					try {
						output = new FileOutputStream("Logo.properties");
						prop.put("MasterKey", keyText.getText());
						prop.store(output, null);
						output.flush();
						final String actualKey = macAdd + RecorderConstants.seperationString;
						final String actualMacKey = new String(Base64.encodeBase64(actualKey.getBytes()));
						authirisedFlag = keyText.getText().equals(actualMacKey) ? true : false;
					} catch (final IOException io) {
						JOptionPane.showMessageDialog(null,
							"You are not authorised to use OPTIKRecorder. Please contact project administrator.");
						logger.error(DateUtility.getSystemInfo() + " : OPTIKRecorder launched in an unauthorised system");
						setVisible(false);
						dispose();
						new StartApplet().setVisible(true);
					} finally {
						if (output != null) {
							try {
								output.close();
							} catch (final IOException e1) {
								logger.error(DateUtility.getSystemInfo() + " : Exception occured while closing outputstream.");
							}
						}
					}
					if (authirisedFlag) {
						JOptionPane.showMessageDialog(null, "Authorisation successful!!!");
						setVisible(false);
						dispose();
						new StartApplet().setVisible(true);
					} else {
						JOptionPane.showMessageDialog(null,
							"You are not authorised to use OPTIKRecorder. Please contact project administrator.");
						logger.error(DateUtility.getSystemInfo() + " : OPTIKRecorder launched in an unauthorised system");
						setVisible(false);
						dispose();
						new StartApplet().setVisible(true);
					}
				} else {
					JOptionPane.showMessageDialog(null, "Please provide the authorisation key");
					logger.error(DateUtility.getSystemInfo() + " : Please provide the authorisation key");
				}
			}
		});

		pack();
	}

	/**
	 * @param args
	 *            the command line arguments
	 */
	public void masterKeyPopupUI() {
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
				new MasterKeyPopupUI().setVisible(true);
			}
		});
	}


}