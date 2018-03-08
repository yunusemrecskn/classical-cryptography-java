package base64;

import org.apache.commons.codec.binary.Base64;
public class Base64Class {

	/* Þifreleme fonksiyonu */
	String encryption(String plainText) 
	{		
		byte[] encodedBytes = Base64.encodeBase64(plainText.getBytes());
		return new String(encodedBytes);
	}
	
	/* Þifre çözme fonksiyonu */
	String decryption(String cipherText) 
	{		
		byte[] decodedBytes = Base64.decodeBase64(cipherText.getBytes());
		return new String(decodedBytes);
	}
}
