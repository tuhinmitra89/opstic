package com.capgemini.ip.mavuno.recorder.ui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import jxl.Sheet;
import jxl.Workbook;

import org.apache.log4j.Logger;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;

import com.capgemini.ip.mavuno.recorder.utilities.RecorderConstants;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.utilities.DateUtility;

@SuppressWarnings("serial")
public class DataKeywordEnterUI extends javax.swing.JFrame {

	private static final Logger logger = Logger.getLogger("com.capgemini.ip.mavuno.recorder.ui.DataKeywordEnterUI");

	private JButton testDataKey;
	private JLabel testDataLabel;
	private JPanel testDataPanel;
	private JTextField testDataText;

	public DataKeywordEnterUI() {
		initComponents();
	}


	private void initComponents() {

		testDataPanel = new JPanel();
		testDataLabel = new JLabel();
		testDataText = new JTextField();
		testDataKey = new JButton();

		setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

		testDataLabel.setFont(new java.awt.Font("Trebuchet MS", 1, 11));
		testDataLabel.setForeground(new java.awt.Color(0, 0, 255));
		testDataLabel.setText("Test Data Reference Keyword");

		testDataKey.setText("Add");
		testDataKey.setFont(new java.awt.Font("Trebuchet MS", 1, 10));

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


		final javax.swing.GroupLayout testDataPanelLayout = new javax.swing.GroupLayout(testDataPanel);
		testDataPanel.setLayout(testDataPanelLayout);
		testDataPanelLayout
			.setHorizontalGroup(testDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
				.addGroup(
					testDataPanelLayout
						.createSequentialGroup()
						.addContainerGap()
						.addComponent(testDataLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 182,
							javax.swing.GroupLayout.PREFERRED_SIZE)
						.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
						.addComponent(testDataText, javax.swing.GroupLayout.PREFERRED_SIZE, 340,
							javax.swing.GroupLayout.PREFERRED_SIZE)
						.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
						.addComponent(testDataKey, javax.swing.GroupLayout.DEFAULT_SIZE, 100, Short.MAX_VALUE).addContainerGap()));
		testDataPanelLayout.setVerticalGroup(testDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
			.addGroup(
				testDataPanelLayout
					.createSequentialGroup()
					.addGap(17, 17, 17)
					.addGroup(
						testDataPanelLayout
							.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
							.addComponent(testDataLabel)
							.addComponent(testDataText, javax.swing.GroupLayout.PREFERRED_SIZE,
								javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
							.addComponent(testDataKey)).addContainerGap(31, Short.MAX_VALUE)));

		final javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
		getContentPane().setLayout(layout);
		layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(
			layout
				.createSequentialGroup()
				.addContainerGap()
				.addComponent(testDataPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE,
					Short.MAX_VALUE).addContainerGap()));
		layout
			.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(
				layout
					.createSequentialGroup()
					.addContainerGap()
					.addComponent(testDataPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE,
						javax.swing.GroupLayout.PREFERRED_SIZE)
					.addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)));

		this.testDataKey.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(final ActionEvent e) {

				Workbook workBook = null;
				HSSFWorkbook workbook2 = null;
				HSSFSheet sheet2 = null;
				Row row = null;
				Cell cell = null;
				try {
					final FileInputStream filein = new FileInputStream("TestDataReference.xls");
					workBook = Workbook.getWorkbook(filein);
					final Sheet sheet = workBook.getSheet("TestDataKey");
					int existingRows = 0;
					for (int rowCount = 0; rowCount < sheet.getRows(); rowCount++) {
						final String dataKeyReference = sheet.getCell(0, rowCount).getContents();
						if (dataKeyReference == null || dataKeyReference.trim().length() <= 0 || dataKeyReference.trim().equals("")) {
							break;
						} else {
							existingRows++;
						}
					}
					workBook.close();
					filein.close();

					final FileInputStream file = new FileInputStream(new File("TestDataReference.xls"));
					if (file != null) {
						workbook2 = new HSSFWorkbook(file);
					}
					sheet2 = workbook2.getSheet("TestDataKey");
					final String testDataKeyReference = testDataText.getText().trim();
					if (testDataKeyReference != null && testDataKeyReference.length() > 0) {
						row = sheet2.createRow(existingRows);
						cell = row.createCell(0);
						cell.setCellValue(testDataKeyReference);
						try {
							file.close();
						} catch (final IOException ex) {
							logger.error(ex.getMessage(), ex);
						}
						try {
							final FileOutputStream out = new FileOutputStream(new File("TestDataReference.xls"));
							workbook2.write(out);
							out.close();
							JOptionPane.showMessageDialog(null, "Test data reference keyword successfully added.");
						} catch (final IOException ex) {
							logger.error(ex.getMessage(), ex);
							logger.error(DateUtility.getSystemInfo() + " : Test data reference keyword addition failed");
							JOptionPane.showMessageDialog(null, "Test data reference keyword addition failed.");
						}
					} else {
						logger.error(DateUtility.getSystemInfo() + " : Please provide a test data reference keyword");
						JOptionPane.showMessageDialog(null, "Please provide a test data reference keyword.");
					}
				} catch (final Exception ex) {
					logger.error(ex.getMessage(), ex);
					logger.error(DateUtility.getSystemInfo() + " : Test data reference keyword addition failed");
					JOptionPane.showMessageDialog(null, "Test data reference keyword addition failed.");
				} finally {
					testDataText.setText("");
				}
			}
		});


		pack();
	}

	public void dataKeywordEnterUI() {
		try {
			for (final javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
				if ("Nimbus".equals(info.getName())) {
					javax.swing.UIManager.setLookAndFeel(info.getClassName());
					break;
				}
			}
		} catch (final ClassNotFoundException ex) {
			java.util.logging.Logger.getLogger(DataKeywordEnterUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
		} catch (final InstantiationException ex) {
			java.util.logging.Logger.getLogger(DataKeywordEnterUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
		} catch (final IllegalAccessException ex) {
			java.util.logging.Logger.getLogger(DataKeywordEnterUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
		} catch (final javax.swing.UnsupportedLookAndFeelException ex) {
			java.util.logging.Logger.getLogger(DataKeywordEnterUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
		}
		// </editor-fold>

		/* Create and display the form */
		java.awt.EventQueue.invokeLater(new Runnable() {
			@Override
			public void run() {
				new DataKeywordEnterUI().setVisible(true);
			}
		});
	}

}
