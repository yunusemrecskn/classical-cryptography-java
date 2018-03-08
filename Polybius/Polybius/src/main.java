public class main {

	public static void main(String[] args) {
		String plainText = "polybius algoritmasý ile metin þifreleme örneði";
		System.out.println("Metnin Açýk Hali : " + plainText);

		Polybius polybiusObject = new Polybius();
		String result = polybiusObject.encryption(plainText);
		System.out.println("Metnin Þifrelenmiþ Hali : " + result);

		result = polybiusObject.decryption(result);
		System.out.println("Metnin Çözülmüþ Hali : " + result);
	}
}
