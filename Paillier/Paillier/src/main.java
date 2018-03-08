import java.math.BigInteger;

public class main {
	public static void main(String[] str) {

		/* Açýk mesajlar */
		String text1 = "h";
		String text2 = "b";
		String text1Ascii = (int) text1.charAt(0) + "";
		String text2Ascii = (int) text2.charAt(0) + "";
		BigInteger plainText1 = new BigInteger(text1Ascii);
		BigInteger plainText2 = new BigInteger(text2Ascii);
		System.out.println("Açýk Mesaj 1 :" + plainText1.toString());
		System.out.println("Açýk Mesaj 2 :" + plainText2.toString() + "\n");

		Paillier paillierObject = new Paillier();
		paillierObject.KeyGeneration();

		/* Þifreleme iþlemi */
		BigInteger cipherText1 = paillierObject.Encryption(plainText1);
		BigInteger cipherText2 = paillierObject.Encryption(plainText2);
		System.out.println("Mesaj 1'in Þifrelenmiþ Hali: "
				+ cipherText1.toString());
		System.out.println("Mesaj 2'in Þifrelenmiþ Hali: "
				+ cipherText2.toString() + "\n");

		/* Þifre çözme iþlemi */
		BigInteger deCipherText1 = paillierObject.Decryption(cipherText1);
		BigInteger deCipherText2 = paillierObject.Decryption(cipherText2);
		System.out.println("Mesaj 1'in Çözülmüþ Ascii Hali: "
				+ deCipherText1.toString());
		System.out.println("Mesaj 2'in Çözülmüþ Ascii Hali: "
				+ deCipherText2.toString() + "\n");

		/* Homomorfik Özellikler */
		BigInteger sumPlainTexts = plainText1.add(plainText2).mod(
				paillierObject.n);
		System.out.println("Açýk Mesajlarýn Toplamý : "
				+ sumPlainTexts.toString());
		BigInteger sumCipherTexts = paillierObject.HomomorfikSum(cipherText1,
				cipherText2);
		System.out.println("Þifreli Mesajlarýn Toplamý : "
				+ sumCipherTexts.toString() + "\n");

		BigInteger productPlainTexts = plainText1.multiply(plainText2).mod(
				paillierObject.n);
		System.out.println("Açýk Mesajlarýn Çarpýmý : "
				+ productPlainTexts.toString());
		BigInteger productCipherTexts = paillierObject.HomomorfikProduct(
				cipherText1, plainText2);
		System.out.println("Þifreli Mesajlarýn Çarpýmý : "
				+ productCipherTexts.toString() + "\n");

		System.out.println("Mesaj 1'in Çözülmüþ Hali: "
				+ Character.toString((char) Integer.parseInt(deCipherText1
						.toString())));
		System.out.println("Mesaj 2'in Çözülmüþ Hali: "
				+ Character.toString((char) Integer.parseInt(deCipherText2
						.toString())) + "\n");

	}
}