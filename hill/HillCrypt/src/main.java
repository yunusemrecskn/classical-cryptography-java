public class main {

	public static void main(String[] args) {

		String text = "hillþifrelemealgoritmasý";
		int[][] key = { { 1, 2, 3 }, { 0, 1, 4 }, { 5, 6, 0 } };
		int[][] keyInverse = { { 8, 18, 5 }, { 20, 17, 28 }, { 27, 4, 1 } };

		Hill hillObject=new Hill();
		System.out.print("Metnin Açýk Hali : " + text + "\n");
		/*
		 * Þifrelenecek metnin alfabe tablosunda karþýlýk gelen index deðerleri
		 * hesaplanýr.
		 */
		int[][] textIndex = hillObject.convertTextToIndex(text, key.length);
		/*
		 * Index deðerleri key deðerleri ile matris çarpýmýný iþlemine sokulur.
		 * Bu iþlem sonucunda matris deðerlerinin alfabe sayýsýna göre modlarý
		 * alýnýr.
		 */
		int[][] encryptedMessageIndex = hillObject.Mod(hillObject.dencrypt(textIndex, key));

		/*
		 * Matris deðerlerinin alfabe tablosundaki karakter karþýlýklarý þifreli
		 * metni oluþturur.
		 */
		String encryptedMessage = hillObject.dencryptedMessage(encryptedMessageIndex);
		System.out.print("Metnin Þifrelenmiþ Hali :" + encryptedMessage + "\n");

		/*
		 * Þifreli metnin alfabe tablosunda karþýlýk gelen index deðerleri
		 * hesaplanýr.
		 */
		int[][] deTextIndex = hillObject.convertTextToIndex(encryptedMessage,
				keyInverse.length);

		/*
		 * Index deðerleri key deðerlerinin tersi ile matris çarpýmýný iþlemine
		 * sokulur.Bu iþlem sonucunda matris deðerlerinin alfabe sayýsýna göre
		 * modlarý alýnýr.
		 */
		int[][] decryptedMessageIndex = hillObject.Mod(hillObject.dencrypt(deTextIndex,
				keyInverse));

		/*
		 * Matris deðerlerinin alfabe tablosundaki karakter karþýlýklarý açýk
		 * metni oluþturur.
		 */
		String decryptedMessage = hillObject.dencryptedMessage(decryptedMessageIndex);
		System.out.print("Metnin Çözülmüþ Hali :" + decryptedMessage);
	}

}
