public class main {

	public static void main(String[] args) {

		Vernam vernamObject= new Vernam();	

		/*Açýk metni ekranda görüntületiyoruz.*/
		String clearText="vernam";
		System.out.print("Þifrelenecek Metin : " +clearText);
		System.out.print("\n");

		/*Açýk metnin binary halini elde edip, ekranda listeliyoruz.*/
		String clearTextBinary=vernamObject.convertToBinary(clearText);	
		System.out.print("Þifrelenecek Metin (Binary) : " +clearTextBinary);
		System.out.print("\n\n");

		/*Anahtar deðerini ekranda görüntületiyoruz.*/
		String key ="deneme";
		System.out.print("Þifreleme Anahtarý : " +key);
		System.out.print("\n");

		/*Anahtar deðerinin binary halini elde edip, ekranda listeliyoruz.*/
		String keyBinary=vernamObject.convertToBinary(key);	
		System.out.print("Þifreleme Anahtarý (Binary) : " +keyBinary);
		System.out.print("\n\n");

		/*Açýk metnin ve anahtar deðerinin binary deðerlerini Xor iþlemine tabi tutuyoruz.*/
		String xorResult=vernamObject.Xor(clearTextBinary, keyBinary);
		System.out.print("Þifreli Metin (Binary) : " +xorResult);
		System.out.print("\n\n");


		/*Açýk metni elde etmek için þifreli metni, anahtar deðeriyle yeniden Xor iþlemine tabi tutuyoruz.*/
		String clearTextBinaryAgain=vernamObject.Xor(xorResult, keyBinary);
		System.out.print("Açýk Metin (Binary) : " +clearTextBinaryAgain);
		System.out.print("\n\n");

		/*Açýk metnin binary halini karakter haline çeviriyoruz.*/
		String clearTextCharacterAgain=vernamObject.convertToCharacter(clearTextBinaryAgain);
		System.out.print("Açýk Metin : " +clearTextCharacterAgain);
		System.out.print("\n\n");

	}
}
