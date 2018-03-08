public class main {

	static String plainText="SALDIRIYAHAZIROL";

	public static void main(String[] args) {

		/*Eðer þifrelenecek mesaj uzunluðu çift bir sayý deðil ise, metnin sonuna "X" harfi eklenir. */
		if(plainText.length()%2!=0) plainText+="X";
		plainText=plainText.toUpperCase();
		plainText=plainText.trim();
		System.out.print("Metnin Açýk Hali : "+plainText+"\n");	

		Playfair PlayfairObject=new Playfair();
		/*Þifreli metin elde edilir ve ekrana yazdýrýlýr. */
		String encryptedText=PlayfairObject.encryptedData(plainText);
		System.out.print("Metnin Þifrelenmiþ Hali :"+encryptedText+"\n");

		/*Þifresi çözülmüþ metin elde edilir ve ekrana yazdýrýlýr. */
		String decryptedText=PlayfairObject.decryptedData(encryptedText);
		System.out.print("Þifreli Metnin Çözülmüþ Hali :"+decryptedText);
	}
}
