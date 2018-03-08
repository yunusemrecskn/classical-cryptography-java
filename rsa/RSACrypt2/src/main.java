import java.math.BigInteger;

public class main {

	public static void main(String[] args) {

		RSA rsaObject = new RSA();
		String keys = rsaObject.KeyGeneration();
	//	System.out.println(keys);

		String plainText = "Rsa";
		System.out.println("Mesajýn Açýk Hali : " + plainText);

		String[] cipherText = new String[plainText.length()];
		String cipherTextt = "";
		String[] asciiText = new String[plainText.length()];
		String asciiTextt = "";
		for (int i = 0; i < plainText.length(); i++) {
			/* Þifrelenecek mesaj karakterleri ascii kodlarýna çevrilir. */
			asciiText[i] = (int) plainText.charAt(i) + "";
			asciiTextt += asciiText[i];
			/* Mesajýn ascii hali þifreleme fonksiyonuna gönderilir. */
			cipherText[i] = rsaObject.Encryption(new BigInteger(asciiText[i]))
					.toString();
			cipherTextt += "\n" + cipherText[i];
		}

		System.out.println("Açýk Mesajýn Ascii Hali : " + asciiTextt + "\n");
		System.out.println("Mesajýn Þifrelenmiþ Hali : " + cipherTextt + "\n");

		String[] decipherAsciiText = new String[cipherText.length];
		String decipherAsciiTextt = "";

		String decipherTextt = "";
		for (int i = 0; i < cipherText.length; i++) {
			/*
			 * Mesajýn her karakterinin þifreli hali þifre çözme fonksiyonuna
			 * gönderilir.
			 */
			decipherAsciiText[i] = rsaObject.Decryption(
					new BigInteger(cipherText[i])).toString();
			decipherAsciiTextt += decipherAsciiText[i];

			/* Ascii deðerler karakterlere dönüþtürülür. */
			decipherTextt += Character.toString((char) Integer
					.parseInt(decipherAsciiText[i]));
		}

		System.out.println("Mesajýn Deþifre Edilmiþ Hali : "
				+ decipherAsciiTextt);
		System.out.println("Mesajýn Açýk Hali : " + decipherTextt);

	}

}
