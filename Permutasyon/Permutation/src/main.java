
public class main {

	static String plainText="permutasyon þifreleme algoritmasý";
	static String encryptionkey="7436251";
	static String decryptionKey="7532641";
	public static void main(String[] args) {

		/*Þifrelenecek mesajýn harf sayýsý, anahtar deðerinin sayýsýnýn katý olmalýdýr.
		 * Bu nedenle en yakýn kat deðeri için mesajýn sonuna "}" karakteri eklenir.
		 * Mesaj içindeki boþluk karakteri yerine ise "{" karakteri kullanýlýr.
		 * Karakter deðerleri isteðe baðlý olarak deðiþebilir. Dikkat edilmesi
		 * gereken konu metin içinde seçilen karakterlerin geçmemesi, çakýþma 
		 * olmamasýdýr.
		 */

		System.out.print("Metnin Açýk Hali : "+plainText+"\n");	
		plainText=plainText.replaceAll("\\s+", "{");
		int mod=(encryptionkey.length()-(plainText.length() % encryptionkey.length()))%encryptionkey.length();
		while(mod!=0){plainText+="}"; mod-=1;}

		Permutation permutationObject = new Permutation();

		/*Þifreli metin elde edilir ve ekrana yazdýrýlýr. */
		String encryptedText=permutationObject.encryptedData(plainText, encryptionkey);
		System.out.print("Metnin Þifrelenmiþ Hali :"+encryptedText+"\n");

		/* Þifreli mesaj ile çözme anahtarý þifreleme fonksiyonuna yeniden sokulduðunda,
		 * mesaj elemanlarý asýl yerlerine yerleþecek ve mesaj anlamlý hale gelecektir.
		 * Açýk metin bu þekilde elde edilir ve ekrana yazdýrýlýr. */
		String decryptedText=permutationObject.encryptedData(encryptedText, decryptionKey);
		decryptedText=decryptedText.replace("{", " ");
		decryptedText=decryptedText.replace("}", "");
		System.out.print("Þifreli Metnin Çözülmüþ Hali :"+decryptedText);
	}
}
