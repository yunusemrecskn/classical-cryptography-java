public class Vernam {

	/*Bu metot içerisine aldýðý text deðerini binary (0-1 sayý dizisi) formatýna çevirir.*/
	public String convertToBinary(String text)
	{   
		String result="";
		byte[] textByte = text.getBytes();

		for (byte b : textByte)
			result+=Integer.toBinaryString(b)+ " ";	 
		return result;
	}

	/*Bu metot içerisine aldýðý iki binary sayý dizisini Xor iþlemine tabi tutar.*/
	public String Xor(String TextBinary, String KeyBinary) 
	{
		/*Kendisine gelen String türündeki deðerleri boþluk karakterine göre parçalayýp, karþýlýklý Xor iþlemine
		  tabi tutar. */
		StringBuilder sb = new StringBuilder();
		do {			 
			String    clearTextPart=TextBinary.substring(0,TextBinary.indexOf(" "));
			String    keyPart=KeyBinary.substring(0,KeyBinary.indexOf(" "));

			/* Xor iþleminin yapýldýðý döngü */
			for(int j=0; j<clearTextPart.length(); j++)
				sb.append(clearTextPart.charAt(j) ^ keyPart.charAt(j));

			sb.append(" ");

			TextBinary=TextBinary.substring(TextBinary.indexOf(" ")+1);
			KeyBinary=KeyBinary.substring(KeyBinary.indexOf(" ")+1);
		}
		while(TextBinary.trim().length()!=0);
		return sb.toString();
	}


	/*Bu metot içerisine gelen binary diziyi karakter haline çevirir.*/
	public String convertToCharacter(String binaryFormat) 	
	{      StringBuilder sb = new StringBuilder();
	do {			 
		String    resultCharacter=binaryFormat.substring(0,binaryFormat.indexOf(" "));
		int charCode = Integer.parseInt(resultCharacter, 2);
		sb.append(new Character((char)charCode).toString());
		binaryFormat=binaryFormat.substring(binaryFormat.indexOf(" ")+1);
	}
	while(binaryFormat.trim().length()!=0);
	return sb.toString();
	}
}
