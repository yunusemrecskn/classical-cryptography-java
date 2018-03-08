public class main {

	public static void main(String[] args) {

		DES desObject = new DES();

		/* Eðer key deðeri daha önce oluþturulmadýysa, üretir. */
		if (!desObject.areKeysPresent())
			desObject.generateDesKey();

		/* txt dosyasýnýn bulunduðu klasöre gider ve dosyayý okur. */
		String plainText = desObject.readData("CryptoFiles/plainText.txt");
		System.out.println("Þifrelenecek Metin : " + plainText);

		/*
		 * Dosyadan okunan metni þifreleme iþlemine sokar ve metnin þifreli
		 * halini hem cipherText.txt dosyasýna hem de ekrana yazdýrýr.
		 */
		String result = desObject.encrypt("CryptoFiles/plainText.txt",
				"CryptoFiles/cipherText.txt");
		System.out.println(result);

		/*
		 * Þifreli mesajý deþifreleme iþlemine sokar ve çözülmüþ metni hem
		 * plainTextAgain.txt dosyasýna hem de ekrana yazdýrýr.
		 */
		result = desObject.decrypt("CryptoFiles/cipherText.txt",
				"CryptoFiles/plainTextAgain.txt");
		System.out.println(result);
	}
}
