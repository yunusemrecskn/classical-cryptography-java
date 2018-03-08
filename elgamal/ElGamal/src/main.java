public class main {

	public static void main(String[] args) throws Exception {

		ElGamal elGamalObject = new ElGamal();

		/*
		 * Taraflardan biri gizli anahtar(secretKey) haricindeki deðerleri diðer taraf ile
		 * paylaþýr.
		 */
		String publicValues[] = elGamalObject.values();
		System.out.println("Ahmet'in Büþrayla Paylaþtýðý Açýk Parametreler : q = "
				+ publicValues[0] + "\nalfa = " + publicValues[1] + " beta = "
				+ publicValues[2] + "\n");

		String plainText = "elgamal";
		/*
		 * Þifrelenecek mesaj karakterleri büyük harf yapýlýr.Çünkü büyük
		 * harfler, küçük harflere göre daha küçük ascii deðerlerine sahiptir.
		 */
		plainText = plainText.toUpperCase();
		System.out.println("Büþra'nýn Açýk Mesajý : " + plainText);

		String[] cipherText = new String[plainText.length()];
		String cipherTextt = "";
		String[] asciiText = new String[plainText.length()];
		String asciiTextt = "";
		for (int i = 0; i < plainText.length(); i++) {
			/* Þifrelenecek mesaj karakterleri ascii kodlarýna çevrilir. */
			asciiText[i] = (int) plainText.charAt(i) + "";
			asciiTextt += asciiText[i];
			/* Mesajýn ascii hali þifreleme fonksiyonuna gönderilir. */
			cipherText[i] = elGamalObject
					.encryption(asciiText[i], publicValues);
			cipherTextt += "\n" + cipherText[i];
		}

		System.out.println("Büþra'nýn Açýk Mesajýnýn Ascii Hali : "
				+ asciiTextt + "\n");
		System.out.println("Büþra'nýn Gönderdiði Kapalý Yazý: " + cipherTextt
				+ "\n");

		String[] decipherAsciiText = new String[cipherText.length];
		String decipherAsciiTextt = "";

		String decipherTextt = "";
		for (int i = 0; i < cipherText.length; i++) {
			/*
			 * Mesajýn her karakterinin þifreli (kapalý yazi) hali þifre çözme
			 * fonksiyonuna gönderilir.
			 */
			decipherAsciiText[i] = elGamalObject.decryption(cipherText[i],
					publicValues[0]);
			decipherAsciiTextt += decipherAsciiText[i];

			/* Ascii deðerler karakterlere dönüþtürülür. */
			decipherTextt += Character.toString((char) Integer
					.parseInt(decipherAsciiText[i]));
		}

		System.out.println("Ahmet'in Gizli Anahtarý Kullanarak Okuduðu Mesaj: "
				+ decipherAsciiTextt);
		System.out.println("Mesajýn Açýk Hali : " + decipherTextt);
	}
}
