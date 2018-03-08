public class main {

	public static void main(String[] args) {

		Caesar caesarObject=new Caesar();

		String plainText="sezar algoritmasý örneði";
		plainText=plainText.toLowerCase();
		System.out.println("Metnin Açýk Hali : "+plainText);

		/* Þifreleme metodu içerisine iki deðer alýr.
		 * Birincisi þifrelenecek metin deðeri, ikincisi kaydýrma miktarý. */
		
		String cipherText=caesarObject.encryption(plainText,7);
		System.out.println("Þifrelenmiþ Hali : "+cipherText);

			
		String decipherText=caesarObject.encryption(cipherText,22);
		System.out.println("DeÞifre Edilmiþ Hali : "+decipherText);

		/*Þifre çözme metodu içerisine þifreli metni alýr.
		 * Metot, deþifre edilmiþ metin ihtimallerini String dizisi olarak döndürür.
		 * Çünkü deþifre iþleminde þifreli metnin kaç basamak kaydýrýldýðý bilinmez. */

		String [] plainTexts=caesarObject.decryption(cipherText);	
		
		/*Dizi içindeki deþifre metinlerden sadece bir tanesi çözümdür.*/
		System.out.println("Deþifre Edilmiþ Metin Ýhtimalleri");	
		System.out.println("---------------------------------");
		for(int i=0; i<plainTexts.length; i++)
			System.out.println(plainTexts[i]);
	}
}
