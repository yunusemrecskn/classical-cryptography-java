public class Trifid {

	 String[][][] alphabet;

	Trifid() {
		alphabet = new String[][][] {
				{ { "A", "B", "C" }, { "D", "E", "F" }, { "G", "H", "I" } },
				{ { "J", "K", "L" }, { "M", "N", "O" }, { "P", "Q", "R" } },
				{ { "S", "T", "U" }, { "V", "W", "X" }, { "Y", "Z", " " } } };
	}

	/* Metot açýk mesaj harflerinin adres deðerlerini hesaplar. */
	public String[] findClearIndex(String[] cipherTextIndexArray) {
		String[] clearTextIndexArray = new String[cipherTextIndexArray.length];
		int k = 0;
		int rank = 0;

		for (int i = 0; i < cipherTextIndexArray.length; i++) {
			clearTextIndexArray[i] = "";
			for (int j = 0; j < 3; j++)
				clearTextIndexArray[i] += cipherTextIndexArray[(j * (cipherTextIndexArray.length / 3))
						+ k].charAt(rank);
			rank++;
			if (rank == 3) {
				rank = 0;
				k++;
			}
		}
		return clearTextIndexArray;

	}

	/* Metot þifreli mesaj harflerinin adres deðerlerini hesaplar. */
	public String[] findCipherIndex(String[] messageIndexArray) {
		String[] cipherTextIndexArray = new String[messageIndexArray.length];
		int k = 0;
		int count = 0;
		int rank = 0;
		for (int i = 0; i < messageIndexArray.length; i++) {
			cipherTextIndexArray[i] = "";
			for (int j = 0; j < 3; j++) {
				cipherTextIndexArray[i] += messageIndexArray[k + j]
						.charAt(rank);
				count += 1;
			}
			k += 3;

			if (count == messageIndexArray.length) {
				rank += 1;
				k = 0;
				count = 0;
			}
		}
		return cipherTextIndexArray;
	}

	/* Metot içerisine gelen harfin adres karþýlýðýný döndürür. */
	public String findIndex(String key) {
		String index = "";
		key = key.toUpperCase();
		for (int i = 0; i < alphabet[0].length; i++)
			for (int j = 0; j < alphabet[1].length; j++)
				for (int k = 0; k < alphabet[2].length; k++)
					if (alphabet[i][j][k].equals(key))
						index = i + "" + k + "" + j;
		return index;
	}

	/* Þifreleme metodu */
	public String Encryption(String message) {
		String[] messageIndexArray = new String[message.length()];

		/*
		 * Þifrelenecek mesajýn her bir harfinin alphabet tablosundaki adres
		 * deðeri elde edilir.
		 */
		System.out.print("Açýk Metnin Index Deðeri : ");
		for (int i = 0; i < message.length(); i++) {
			messageIndexArray[i] = findIndex(message.charAt(i) + "");
			System.out.print(messageIndexArray[i] + " ");
		}
		System.out.print("\n");

		/* Her harfin adres deðeri için þifreli harfin adres elde edilir. */
		String[] cipherTextIndexArray = findCipherIndex(messageIndexArray);

		String cipherText = "";
		/*
		 * Adres deðerlerinin harf karþýlýklarý bulunur ve þifreli mesaj
		 * elde edilir.
		 */
		System.out.print("\nÞifreli Metnin Index Deðeri : ");
		for (int i = 0; i < cipherTextIndexArray.length; i++) {
			System.out.print(cipherTextIndexArray[i] + " ");
			cipherText += findCharacter(cipherTextIndexArray[i]);
		}
		System.out.print("\n");
		return cipherText;
	}

	/* Þifre çözme metodu */
	public String Decryption(String cipherText) {
		String[] cipherTextIndexArray = new String[cipherText.length()];

		/*
		 * Þifreli mesajýn her bir harfinin alphabet tablosundaki adres
		 * deðeri elde edilir.
		 */
		for (int i = 0; i < cipherText.length(); i++)
			cipherTextIndexArray[i] = findIndex(cipherText.charAt(i) + "");
		

		/*
		 * Her þifreli harfin adres deðeri için çözülmüþ harfin adres
		 * deðeri elde edilir.
		 */
		String[] clearTextIndexArray = findClearIndex(cipherTextIndexArray);

		String clearText = "";
		/*
		 * Adres deðerlerinin harf karþýlýklarý bulunur ve açýk mesaj elde
		 * edilir.
		 */
		System.out.print("\nAçýk Metnin Index Deðeri : ");
		for (int i = 0; i < clearTextIndexArray.length; i++) {
			System.out.print(clearTextIndexArray[i] + " ");
			clearText += findCharacter(clearTextIndexArray[i]);
		}
		System.out.print("\n");
		return clearText;

	}

	/* Metot içerisine gelen adres deðerinin harf karþýlýðýný döndürür. */
	public String findCharacter(String index) {
		return alphabet[Integer.parseInt(index.charAt(0) + "")][Integer
				.parseInt(index.charAt(2) + "")][Integer.parseInt(index
				.charAt(1) + "")];
	}

}
