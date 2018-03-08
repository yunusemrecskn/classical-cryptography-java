package base64;

import org.apache.commons.codec.binary.Base64;

public class main {

	public static void main(String[] args) {

		String plainText="Base64";
		System.out.println("Metnin Açýk Hali: "+plainText);
		
		Base64Class Base64ClassObj=new Base64Class();
		
		String cipherText= Base64ClassObj.encryption(plainText);
		System.out.println("Metnin Þifreli Hali: " + cipherText);
		String plainTextAgain = Base64ClassObj.decryption(cipherText);
		System.out.println("Metnin Çözülmüþ Hali: " + plainTextAgain);		
	}
}
