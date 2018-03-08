
public class main {

	public static void main(String[] args) {
	
		Trifid trifidObject=new Trifid();

		String plainText="trýfýd";
		plainText=plainText.toUpperCase();
		System.out.println("Metnin Açýk Hali : "+plainText);
		
		/*Açýk mesaj þifreleme metoduna gönderilir.*/
		String cipherText=trifidObject.Encryption(plainText);
		System.out.println("Þifrelenmiþ Hali : "+cipherText);
		
		/*Þifreli mesaj þifrele çözme metoduna gönderilir.*/
		String cleanText=trifidObject.Decryption(cipherText);
		System.out.println("Çözülmüþ Hali : "+cleanText);
	}
	
}
