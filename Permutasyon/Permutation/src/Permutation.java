
public class Permutation {

	/*Þifrelenecek mesaj bloklara ayrýlýr ve þifreleme metoduna gönderilir.*/
	public String encryptedData(String data,String key)
	{ 	
		String encryptedText="";
		while(data.length()!=0)
		{   
			String block = null;
			block=data.substring(0,key.length());
			data=data.substring(key.length());
			encryptedText+=encrypt(block, key);
		}
		return encryptedText;
	}

	/*Anahtar deðerinin sýralamasýna göre þifreli yeni blok deðerleri elde edilir.*/
	private  String encrypt(String data, String key)
	{
		int keyValue = 0;
		String cipherText = "";
		for(int i=0; i<data.length(); i++)
		{
			keyValue=Integer.parseInt(String.valueOf(key.charAt(i)));
			cipherText+=data.charAt(keyValue-1);		
		}
		return cipherText;
	}
}
