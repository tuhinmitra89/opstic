package com.capgemini.ip.mavuno.service.encryption;
/**
 * The Interface EncryptionService.
 */
public interface EncryptionService {

	/**
	 * Encode.
	 *
	 * @param stringtoEncode the stringto encode
	 * @return the string
	 */
	public String encode(String stringtoEncode);	
	
	/**
	 * Matches.
	 *
	 * @param toBeValidate the to be validate
	 * @param encodedString the encoded string
	 * @return true, if successful
	 */
	public boolean matches(String toBeValidate, String encodedString );
	
	/**
	 * Encrypt.
	 *
	 * @param userId the user id
	 * @param textToBeEncrypt the text to be encrypt
	 * @return the string
	 */
	public String encrypt(String userId, String textToBeEncrypt);
	
	/**
	 * Decrypt.
	 *
	 * @param userId the user id
	 * @param textToDecrypt the text to decrypt
	 * @return the string
	 */
	public String decrypt(String userId, String textToDecrypt);
}
