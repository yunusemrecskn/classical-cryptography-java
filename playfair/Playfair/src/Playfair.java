
public class Playfair {

	/* 8x4'lük alfabe matrisi oluþturuldu. */
	private static char[][] alphabetMatrix = { {'P','L','A','Y'},{'F','I','R','S'},{'E','B','C','Ç'},{'D','G','Ð','H'},
		{'Ý','J','K','M'},{'N','O','Ö','Q'},{'Þ','T','U','Ü'},{'V','W','X','Z'}};
	private static int rowCount =alphabetMatrix.length;
	private static int columnCount=alphabetMatrix[0].length;
	String [][] plainTextMatrix=new String[2][2];

	/* Bu metot içerisine aldýðý harf deðerinin matris'deki satýr ve sütun karþýlýklarýný döndürür. */
	private int[] findIndex(char value)
	{
		int[] index=new int[2];
		for(int i=0; i<rowCount; i++)
			for (int j=0; j<columnCount;j++)
				if(alphabetMatrix[i][j]==value){
					index[0]=i; index[1]=j;}
		return index;
	}

	/*Bu metot þifrelenecek mesajý ikili bloklar halinde þifreleme fonksiyonuna gönderir 
	 * ve þifreleme iþleminin ardýndan þifrelenmiþ mesajý ana programa geri döndürür.
	 */
	public String encryptedData(String data) 
	{
		String cipherText="";		
		while (data.length()!=0)
		{
			cipherText+=encrypt(data.substring(0,2));
			data=data.substring(2);
		}		
		return cipherText;
	}

	/*Bu metot þifrelenmiþ mesajý ikili bloklar halinde þifre çözme fonksiyonuna gönderir 
	 * ve þifre çözme iþleminin ardýndan çözülmüþ mesajý ana programa geri döndürür.
	 */
	public String decryptedData(String data) 
	{
		String plainText="";		
		while (data.length()!=0)
		{
			plainText+=decrypt(data.substring(0,2));
			data=data.substring(2);
		}		
		return plainText;
	}

	/*Þifreleme iþlemi gerçekleþtirilir. */
	private String encrypt(String block)
	{
		char firstCipherValue;
		char secondCipherValue;

		int[] firstValue= findIndex(block.charAt(0));
		int[] secondValue= findIndex(block.charAt(1));

		/*Ýkili bloklardaki elemanlar ayný satýrda bulunuyorlarsa elemanlarýn birer birim saðýndaki deðerler
		 * þifreli veri olarak alýnýr. */
		if(firstValue[0]==secondValue[0])
		{
			firstCipherValue=alphabetMatrix[firstValue[0]][(firstValue[1]+1)%columnCount];
			secondCipherValue=alphabetMatrix[secondValue[0]][(secondValue[1]+1)%columnCount];
		}

		/*Ýkili bloklardaki elemanlar ayný sütunda bulunuyorlarsa elemanlarýn birer birim altýndaki deðerler
		 * þifreli veri olarak alýnýr. */
		else if(firstValue[1]==secondValue[1])
		{
			firstCipherValue=alphabetMatrix[(firstValue[0]+1)%rowCount][firstValue[1]];
			secondCipherValue=alphabetMatrix[(secondValue[0]+1)%rowCount][secondValue[1]];
		}

		/* Hem satýr hem de sütun deðerler eþit deðilse, bir dikdörtgen oluþturulur ve 
		 * karþý kesisim noktalarý alýnarak þifreli veri elde edilir.*/
		else
		{
			firstCipherValue=alphabetMatrix[firstValue[0]][secondValue[1]];
			secondCipherValue=alphabetMatrix[secondValue[0]][firstValue[1]];
		}
		return String.valueOf(firstCipherValue)+String.valueOf(secondCipherValue);
	}

	/*Deþifreleme iþlemi gerçekleþtirilir. */
	private String decrypt(String block)
	{
		char firstCipherValue;
		char secondCipherValue;

		int[] firstValue= findIndex(block.charAt(0));
		int[] secondValue= findIndex(block.charAt(1));

		/*Ýkili bloklardaki elemanlar ayný satýrda bulunuyorlarsa þifreli yapýyý çözmek için
		 * elemanlarýn birer birim solundaki deðerler açýk veri olarak alýnýr. */
		if(firstValue[0]==secondValue[0])
		{
			firstCipherValue=alphabetMatrix[firstValue[0]][(firstValue[1]+columnCount-1)%columnCount];
			secondCipherValue=alphabetMatrix[secondValue[0]][(secondValue[1]+columnCount-1)%columnCount];
		}

		/*Ýkili bloklardaki elemanlar ayný sütunda bulunuyorlarsa þifreli yapýyý çözmek için
		 * elemanlarýn birer birim üstündeki deðerler açýk veri olarak alýnýr. */
		else if(firstValue[1]==secondValue[1])
		{
			firstCipherValue=alphabetMatrix[(firstValue[0]+rowCount-1)%rowCount][firstValue[1]];
			secondCipherValue=alphabetMatrix[(secondValue[0]+rowCount-1)%rowCount][secondValue[1]];
		}

		/* Hem satýr hem de sütun deðerler eþit deðilse, bir dikdörtgen oluþturulur ve 
		 * karþý kesisim noktalarý alýnarak açýk veri elde edilir.*/
		else
		{
			firstCipherValue=alphabetMatrix[firstValue[0]][secondValue[1]];
			secondCipherValue=alphabetMatrix[secondValue[0]][firstValue[1]];
		}
		return String.valueOf(firstCipherValue)+String.valueOf(secondCipherValue);
	}
}
