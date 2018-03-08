public class Vigenere {

	private String alphabet = "abcçdefgðhýijklmnoöpqrsþtuüvwxyz";
	private int alphabetLength = alphabet.length();

	/* Þifrelenecek metnin index deðerinin elde edildiði metottur. */
	public int[] convertTextToIndex(String text) {
		int plainTextIndex[] = new int[text.length()];
		for (int i = 0; i < text.length(); i++)
			plainTextIndex[i] = alphabet.indexOf(text.charAt(i));
		return plainTextIndex;
	}

	/*
	 * Anahtar kelimenin index deðerinin elde edildiði metottur.Anahtar
	 * kelimenin uzunluðu, þifrelenecek metin deðerinin anahtar deðerinden kýsa
	 * yada uzun olma durumuna göre hesaplanýr.
	 */
	public int[] generateKeyIndex(String key, int textLength) {
		int j = 0;
		int keyIndex[] = new int[textLength];
		for (int i = 0; i < textLength; i++) {
			if (i % key.length() == 0)
				j = 0;
			keyIndex[i] = alphabet.indexOf(key.charAt(j));
			j += 1;
		}

		return keyIndex;

	}

	/*
	 * Þifrelenecek metnin ve anahtar kelimenin index deðerleri toplanýr.
	 * Toplama iþlemi sýrasýnda elde edilen sonuçlarýn alfabe sayýsýndan büyük
	 * olma ihtimaline karþý mod alma iþlemi uygulanýr.
	 */
	public int[] encrypt(int[] textIndex, int[] keyIndex) {
		int[] cipherTextIndex = new int[textIndex.length];
		for (int i = 0; i < textIndex.length; i++)
			cipherTextIndex[i] = (textIndex[i] + keyIndex[i]) % alphabetLength;
		return cipherTextIndex;
	}

	/*
	 * Þifreli veya þifresi çözülmüþ index deðerlerinden þifreli / þifresi
	 * çözülmüþ metni elde etmeye yarayan metottur.
	 */
	public String dencryptedText(int denTextIndex[]) {
		String text = "";
		for (int i = 0; i < denTextIndex.length; i++)
			text += alphabet.charAt(denTextIndex[i]);
		return text;
	}

	/*
	 * Þifreli metnin index deðerinden anahtar kelimenin index deðerini
	 * çýkartýr.Çýkarma iþlemi sonucunda elde edilen sonuçlar arasýnda 0'dan
	 * küçük olan deðerlerin üzerine mod alma iþlemindekullanýlan sayý deðeri
	 * eklenir.
	 */
	public int[] decrypt(int[] textIndex, int[] keyIndex) {
		int[] decryptedTextIndex = new int[textIndex.length];
		for (int i = 0; i < textIndex.length; i++) {
			decryptedTextIndex[i] = (textIndex[i] - keyIndex[i]);
			if (decryptedTextIndex[i] < 0)
				decryptedTextIndex[i] += alphabetLength;
		}
		return decryptedTextIndex;
	}
}
