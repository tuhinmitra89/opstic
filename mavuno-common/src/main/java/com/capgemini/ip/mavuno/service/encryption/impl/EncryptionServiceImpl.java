package com.capgemini.ip.mavuno.service.encryption.impl;


import org.apache.commons.codec.binary.Hex;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.encrypt.Encryptors;
import org.springframework.security.crypto.encrypt.TextEncryptor;

import com.capgemini.ip.mavuno.service.encryption.EncryptionService;

/**
 * The Class EncryptionServiceImpl.
 */
public class EncryptionServiceImpl implements EncryptionService {

    /** The Constant logger. */
    private static final Logger logger = Logger.getLogger(EncryptionServiceImpl.class);

    /** The b crypt password encoder. */
    @Autowired
    BCryptPasswordEncoder bCryptPasswordEncoder;

    /*
     * (non-Javadoc)
     * 
     * @see
     * com.capgemini.ip.mavuno.service.encryption.EncryptionService#encode(
     * java.lang.String)
     */
    @Override
    public String encode(final String stringtoEncode) {
        return this.bCryptPasswordEncoder.encode(stringtoEncode);
    }

    /*
     * (non-Javadoc)
     * 
     * @see
     * com.capgemini.ip.mavuno.service.encryption.EncryptionService#matches
     * (java.lang.String, java.lang.String)
     */
    @Override
    public boolean matches(final String toBeValidate, final String encodedString) {
        return this.bCryptPasswordEncoder.matches(toBeValidate, encodedString);
    }

    /*
     * (non-Javadoc)
     * 
     * @see
     * com.capgemini.ip.mavuno.service.encryption.EncryptionService#encrypt
     * (java.lang.String, java.lang.String)
     */
    @Override
    public String encrypt(final String userId, final String textToBeEncrypt) {
        String salt = Hex.encodeHexString(userId.getBytes());
        TextEncryptor textEncryptor = Encryptors.text(userId, salt);
        String encryptedText = textEncryptor.encrypt(textToBeEncrypt);
        return encryptedText;
    }

    /*
     * (non-Javadoc)
     * 
     * @see
     * com.capgemini.ip.mavuno.service.encryption.EncryptionService#decrypt
     * (java.lang.String, java.lang.String)
     */
    @Override
    public String decrypt(final String userId, final String textToDecrypt) {
        String decryptedText = "";
        try {
            String salt = Hex.encodeHexString(userId.getBytes());
            TextEncryptor textEncryptor = Encryptors.text(userId, salt);
            decryptedText = textEncryptor.decrypt(textToDecrypt);
        } catch (Exception e) {
            logger.error("Exception Occured for text " + textToDecrypt + " and User ID " + userId);
            logger.error(e.getMessage(), e);
        }
        return decryptedText;
    }
}
