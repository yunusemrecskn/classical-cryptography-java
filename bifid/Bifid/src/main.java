
public class main {

	public static void main(String[] args) {

		Bifid bifidObject=new Bifid();

		String plainText="Bifidsifreleme";
		plainText=plainText.toUpperCase();
		System.out.println("Metnin Açýk Hali : "+plainText);
		
		/*Açýk mesaj þifreleme metoduna gönderilir.*/
		String cipherText=bifidObject.Encryption(plainText);
		System.out.println("Þifrelenmiþ Hali : "+cipherText);
		
		/*Þifreli mesaj þifrele çözme metoduna gönderilir.*/
		String cleanText=bifidObject.Decryption(cipherText);
		System.out.println("Çözülmüþ Hali : "+cleanText);
	}
}
