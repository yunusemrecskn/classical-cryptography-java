public class Hill {

	private String alphabet = "abcçdefgðhýijklmnoöpqrsþtuüvwxyz";

	/*
	 * Matris iþlemleri sonucu elde edilen deðerler alfabenin harf sayýsý ile
	 * mod alma iþlemine tabi tutulur. Bunun nedeni sayý deðerlerinin alfabedeki
	 * bir harf'in index deðerine karþýlýk gelmesini saðlamaktýr.
	 */
	public int[][] Mod(int[][] dencryptedMessageIndex) {
		for (int i = 0; i < dencryptedMessageIndex.length; i++)
			for (int j = 0; j < dencryptedMessageIndex[0].length; j++)
				dencryptedMessageIndex[i][j] = dencryptedMessageIndex[i][j]
						% alphabet.length();
		return dencryptedMessageIndex;
	}

	/*
	 * dencryptedMessage() metodu hem þifreleme hem de þifre çözme iþlemi için
	 * kullanýlýr. Ýçerisine gelen index deðerlerini alfabe tablosunda karþýlýk
	 * gelen karakter deðerlerine dönüþtürerek þifreli/þifresiz metni elde eder.
	 */
	public String dencryptedMessage(int[][] dencryptedMessageIndex) {
		String text = "";
		for (int i = 0; i < dencryptedMessageIndex[0].length; i++)
			for (int j = 0; j < dencryptedMessageIndex.length; j++)
				text = text + alphabet.charAt(dencryptedMessageIndex[j][i]);
		return text;
	}

	/*
	 * convertTextToIndex() metodu hem þifreleme hem de þifre çözme iþlemi için
	 * kullanýlýr. Ýçerisine gelen metnin karakter index karþýlýklarýný alfabe
	 * içerisinde bulur.
	 */
	public int[][] convertTextToIndex(String text, int keyLength) {
		int[][] textIndex = new int[keyLength][text.length() / keyLength];

		for (int i = 0; i < textIndex[0].length; i++)
			for (int j = 0; j < textIndex.length; j++) {
				textIndex[j][i] = alphabet.indexOf(text.charAt(0));
				text = text.substring(1);
			}
		return textIndex;
	}

	/*
	 * dencrypt() metodu adýndan da anlaþýlacaðý gibi hem þifreleme hem de þifre
	 * çözme iþlemlerinde kullanýlýr. Amacý þifreleme iþlemi için key deðer
	 * matrisi ile metnin index matrisini, þifre çözme iþlem için ise key
	 * matrisinin tersi ile þifreli metnin index matrisini çarpma iþlemine tabi
	 * tutmaktýr.
	 */
	public int[][] dencrypt(int[][] textIndex, int[][] key) {
		int sum;
		int[][] dencryptedMessageIndex = new int[textIndex.length][textIndex[0].length];

		for (int j = 0; j < dencryptedMessageIndex[0].length; j++)
			for (int i = 0; i < dencryptedMessageIndex.length; i++) {
				sum = 0;
				for (int k = 0; k < key.length; k++) {
					sum += key[i][k] * textIndex[k][j];
				}
				dencryptedMessageIndex[i][j] = sum;
			}
		return dencryptedMessageIndex;
	}

}
