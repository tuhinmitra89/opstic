package com.capgemini.ip.mavuno.utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import org.apache.log4j.Logger;

/**
 * The Class ResultDownloader.
 */
public class ResultDownloader {

	/** The logger. */
	private final Logger logger = Logger.getLogger(ResultDownloader.class);

	/** The file list. */
	private final List<String> fileList;

	// private static final String OUTPUT_ZIP_FILE = "D:\\Results.zip";
	// private static final String SOURCE_FOLDER =
	// "D:\\Mavuno\\Uploads\\admin"; // SourceFolder path

	/**
	 * Instantiates a new result downloader.
	 */
	public ResultDownloader() {
		fileList = new ArrayList<String>();
	}

	/**
	 * Zip it.
	 *
	 * @param zipFile
	 *            the zip file
	 * @param SOURCE_FOLDER
	 *            the source folder
	 */
	public void zipIt(final String zipFile, final String SOURCE_FOLDER) {
		final byte[] buffer = new byte[1024];
		String source = "";
		FileOutputStream fos = null;
		ZipOutputStream zos = null;
		try {
			try {
				source = SOURCE_FOLDER.substring(SOURCE_FOLDER.lastIndexOf("\\") + 1, SOURCE_FOLDER.length());
			} catch (final Exception e) {
				source = SOURCE_FOLDER;
				this.logger.error(e);
			}
			fos = new FileOutputStream(zipFile);
			zos = new ZipOutputStream(fos);

			this.logger.info("Output to Zip : " + zipFile);
			FileInputStream in = null;
			for (final String file : this.fileList) {
				this.logger.info("Zip Entry : " + source + File.separator + file);
				final ZipEntry ze = new ZipEntry(source + File.separator + file);
				zos.putNextEntry(ze);
				try {
					final String fileInputPath = SOURCE_FOLDER + File.separator + file;
					this.logger.info("File Input Stream : " + fileInputPath);
					in = new FileInputStream(fileInputPath);
					int len;
					while ((len = in.read(buffer)) > 0) {
						zos.write(buffer, 0, len);
					}
				} finally {
					if (in != null) {
						in.close();
					}
				}
			}

			zos.closeEntry();
			this.logger.info("Folder successfully compressed");

		} catch (final IOException ex) {
			this.logger.error(ex);
		} finally {
			try {
				if (zos != null) {
					zos.close();
				}
				if (fos != null) {
					fos.close();
				}
			} catch (final IOException e) {
				this.logger.error(e);
			}
		}
	}

	/**
	 * Generate file list.
	 *
	 * @param node
	 *            the node
	 * @param SOURCE_FOLDER
	 *            the source folder
	 */
	public void generateFileList(final File node, final String SOURCE_FOLDER) {
		if (node != null) {
			// add file only
			if (node.isFile()) {
				final String s = generateZipEntry(node.toString(), SOURCE_FOLDER);
				fileList.add(s);

			}
		}

		if (node.isDirectory()) {
			final String[] subNote = node.list();
			for (final String filename : subNote) {
				generateFileList(new File(node, filename), SOURCE_FOLDER);
			}
		}
	}

	/**
	 * Generate zip entry.
	 *
	 * @param file
	 *            the file
	 * @param SOURCE_FOLDER
	 *            the source folder
	 * @return the string
	 */
	private String generateZipEntry(final String file, final String SOURCE_FOLDER) {
		return file.substring(SOURCE_FOLDER.length() + 1, file.length());
	}
}
