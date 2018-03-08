public class main {

	public static void main(String[] args) {

		AES aesObject = new AES();

		/* txt dosyasýnýn bulunduðu klasöre gider ve dosyayý okur. */
		String plainText = aesObject.readData("CryptoFiles/plainText.txt");
		System.out.println("Þifrelenecek Metin : " + plainText);

		/* Eðer key deðeri daha önce oluþturulmadýysa, üretir. */
		if (!aesObject.areKeysPresent())
			aesObject.generateAesKey();

		/*
		 * Dosyadan okunan metni þifreleme iþlemine sokar ve metnin þifreli
		 * halini hem cipherText.txt dosyasýna hem de ekrana yazdýrýr.
		 */
		String result = aesObject.encrypt("CryptoFiles/plainText.txt",
				"CryptoFiles/cipherText.txt");
		System.out.println(result);

		/*
		 * Þifreli mesajý deþifreleme iþlemine sokar ve çözülmüþ metni hem
		 * plainTextAgain.txt dosyasýna hem de ekrana yazdýrýr.
		 */
		result = aesObject.decrypt("CryptoFiles/cipherText.txt",
				"CryptoFiles/plainTextAgain.txt");
		System.out.println(result);

	}
}
