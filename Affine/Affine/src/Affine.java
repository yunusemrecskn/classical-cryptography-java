
public class Affine {

	private String alphabet="abcçdefgðhýijklmnoöpqrsþtuüvwxyz";
	private int c=alphabet.length();

	/*Þifreleme iþlemi için öncelikle þifrelenecek metnin karakter index deðerleri çýkartýlýr 
	 * ve bu deðerler basit bir fonksiyona sokulur, (a*x + b)
	 * Fonksiyondan çýkan deðerlerin alfabedeki harf sayýsýndan büyük olmamasý için mod iþlemine tabi tutulur.
	 * Çýkan index deðerlerin alfabedeki karakter karþýlýklarý þifreli metni oluþturur. */
	public String encrypt(int a,int b,String text)
	{
		int [] textIndex= new int[text.length()];
		for(int i=0; i<text.length(); i++){  
			int x=alphabet.indexOf(text.charAt(i));
			textIndex[i]=(a*x+b)%c;
		}	 
		return ConvertToText(textIndex);
	}

	/*Þifre çözme iþlemi için öncelikle þifreli metnin karakter index deðerleri çýkartýlýr ve bu deðerler basit
      bir fonksiyona sokulur, (ax * (x - b)). Burada ax deðeri þifreleme iþleminde kullanýlan a deðerinin mod iþlemine
      göre tersidir. Fonksiyondan çýkan deðerler 0'dan küçük ise, þifreleme metodunda mod iþleminde kullanýlan sayý deðeri
      bir diðer ifade ile alfabedeki harf sayýsý üzerine eklenir. Çýkan index deðerlerinin alfabedeki karakter karþýlýklarý
      açýk metni oluþturur.*/
	public String decrypt(int ax,int b,String ciphertext)
	{
		int [] textIndex= new int[ciphertext.length()];
		for(int i=0; i<ciphertext.length(); i++){  
			int x=alphabet.indexOf(ciphertext.charAt(i));
			textIndex[i]=(ax*(x-b))%c;
			if(textIndex[i]<0) textIndex[i]+=c;
		}	 
		return ConvertToText(textIndex);
	}
	
	/*Bu metot kendisine gelen index deðerinin karakter karþýlýklarýný bulup, birleþtirir ve çýkan sonucu döndürür. */
	public String ConvertToText(int [] textIndex)
	{   String text="";
	for(int i=0; i<textIndex.length; i++)
		text+=alphabet.charAt(textIndex[i]); 
	return text;
	}    
}
