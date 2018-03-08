
public class main {

	static String alphabet="abcçdefgðhýijklmnoöpqrsþtuüvwxyz";
	static int alphabetLength= alphabet.length();
	static int clearTextIndex[];
	public static void main(String[] args) {

		String plainText="þifrelemealgoritmasý";
		String key="vigenere"; 

		Vigenere vigenereObject=new Vigenere();
		System.out.print("Metnin Açýk Hali : "+plainText+"\n");	

		/* Þifrelenecek metnin index deðeri elde edilir.*/
		int[] plainTextIndex=vigenereObject.convertTextToIndex(plainText);

		/* Þifrelenecek metnin uzunluðuna göre anahtar kelimenin index deðeri elde edilir.*/
		int[] keyIndex=vigenereObject.generateKeyIndex(key,plainText.length());

		/* Þifreli metnin index deðeri elde edilir.*/
		int[] encryptedTextIndex =vigenereObject.encrypt(plainTextIndex, keyIndex);

		/* Þifreli metin elde edilir.*/
		String encryptedText=vigenereObject.dencryptedText(encryptedTextIndex);

		System.out.print("Metnin Þifrelenmiþ Hali :"+encryptedText+"\n");

		/* Þifreli metnin index deðeri elde edilir.*/
		int[] encryptedTextIndexAgain=vigenereObject.convertTextToIndex(encryptedText);

		/* Þifresi çözülmüþ metnin index deðeri elde edilir.*/
		int[] decryptedTextIndex=vigenereObject.decrypt(encryptedTextIndexAgain, keyIndex);

		/* Þifresi çözülmüþ metin elde edilir.*/
		String decryptedText=vigenereObject.dencryptedText(decryptedTextIndex);

		System.out.print("Þifreli Metnin Çözülmüþ Hali :"+decryptedText);	
	}
}
