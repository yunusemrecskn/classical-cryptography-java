public class Caesar {

	/* Þifreleme iþleminde kullanýlan alfabe */
	String alphabet = "abcçdefgðhýijklmnoöprsþtuüvyz";

	/* Metot içerisine þifrelenecek metni ve kaydýrma miktarýný alýr. */
	public String encryption(String plainText, int shift) {

		String cipherText = "";

		for (int i = 0; i < plainText.length(); i++) {
			/*
			 * Eðer þifrelenecek metnin sonuna gelindiyse aþaðýdaki if döngüsüne
			 * girer.
			 */
			if (plainText.charAt(i) == ' ') {
				cipherText += " ";
				continue;
			}
			/*
			 * Eðer metin karakterinin index deðeri < (alfabe sayýsý-shift-1)
			 * ise yani ilgili karakterin index deðerinin üzerine kaydýrma
			 * deðerini (shift) eklediðimizde hala alfabede içerisinde olan bir
			 * harfin index deðerini elde edebiliyorsak, yeni harf deðeri, eski
			 * harfin index deðeri üzerine kaydýrma miktarý eklenerek elde
			 * edilir.
			 */
			if (alphabet.indexOf(plainText.charAt(i)) <= alphabet.length()
					- shift - 1)

				cipherText += alphabet.charAt(alphabet.indexOf(plainText
						.charAt(i)) + shift);

			/*
			 * Aksi takdirde, ilgili karakterin index deðeri + kaydýrma deðeri
			 * > alfabe sayýsý ise ilgili karakterin yerine geçen yeni deðeri
			 * bulmak için alfabenin baþýna dönmek gerekir.
			 */
			else
				cipherText += alphabet.charAt(alphabet.indexOf(plainText
						.charAt(i)) + shift - alphabet.length());
		}
		return cipherText;
	}

	public String[] decryption(String cipherText) {
		String[] decryptions = new String[alphabet.length()];
		for (int i = 0; i <= alphabet.length() - 1; i++) {
			String plainText = "";
			for (int j = 0; j < cipherText.length(); j++) {
				/*
				 * Eðer þifreli metnin sonuna gelindiyse aþaðýdaki if döngüsüne
				 * girer.
				 */
				if (cipherText.charAt(j) == ' ') {
					plainText += " ";
					continue;
				}
				/*
				 * Eðer þifreli metnin ilgili karakterinin index deðeri i
				 * deðerinden küçükse orjinal metin karakteri olma ihtimali olan
				 * karakter, index deðerinden i deðeri çýkartýlýp üzerine
				 * alfabedeki harf sayýsý eklenerek elde edilir.
				 */
				if (alphabet.indexOf(cipherText.charAt(j)) < i)
					plainText += alphabet.charAt(alphabet.indexOf(cipherText
							.charAt(j)) - i + alphabet.length());

				/*
				 * Aksi takdirde, yani þifreli metnin index deðeri i deðerinden
				 * büyükse orjinal metin karakteri olma ihtimali olan karakter,
				 * index deðerinden i deðeri çýkarýlarak elde edilir.
				 */
				else
					plainText += alphabet.charAt(alphabet.indexOf(cipherText
							.charAt(j)) - i);
			}
			decryptions[i] = plainText;
		}
		return decryptions;
	}
}
