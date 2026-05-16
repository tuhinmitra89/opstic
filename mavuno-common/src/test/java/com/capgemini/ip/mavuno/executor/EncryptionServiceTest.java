package com.capgemini.ip.mavuno.executor;

import java.sql.Timestamp;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Ignore;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.service.encryption.EncryptionService;
import com.capgemini.ip.mavuno.utilities.DateUtility;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(locations = {"/eventHandlerBeans.xml"})
@Ignore
public class EncryptionServiceTest {

    @Autowired
    EncryptionService encryptionService;

    String userId = "";
    String timeStamp = "";
    String textToBeEncrypt = "";

    @Before
    public void setUp() throws Exception {

        userId = "hamore";
        timeStamp = DateUtility.getCurrentDBTimeStamp().toString();
        textToBeEncrypt = userId + timeStamp;

    }

    @After
    public void tearDown() throws Exception {
        // Do Nothing.
    }

    @Test
    public void EncryptPassword() throws Exception {
        final BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder(10);
        final String password = "Test@1234";
    }

    @Test
    public void EncryptText() throws Exception {
        try {

            final String encryptedText = encryptionService.encrypt(userId, textToBeEncrypt);

            final String decryptedText = encryptionService.decrypt(userId, encryptedText);
            Assert.assertEquals(textToBeEncrypt, decryptedText);
            final String datetime = decryptedText.replace(userId, "");
            final Timestamp currentDateTime = DateUtility.getCurrentDBTimeStamp();

            final long diffInSeconds = DateUtility.getDiffInSeconds(currentDateTime, DateUtility.getTimeStamp(datetime));

            Assert.assertTrue(KeyConstants.RESETPASSWORD_EXPIRY_TIMEINSECONDS > diffInSeconds);

        } catch (final Exception e) {
            e.printStackTrace();
        }
    }
}
