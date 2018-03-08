public class main {

	public static void main(String[] args) {

		String plainText = "SHA-1 Örneði";
		System.out.println("Metnin Açýk Hali :" + plainText);

		SHA1 sha1Object = new SHA1();
		String cipherText = sha1Object.hash(plainText);
		System.out.println("Metnin SHA-1 Ýle Çýkarýlmýþ Özeti : " + cipherText);
	}
}
