public class Polybius {
	
	/* w,q,x de dahil olmak üzere 32 harf olduðu için 2 boyutlu 8 x 4 lük alfabe
	 * dizisi oluþturuldu.
	 */
	private char[][] matrix = {
			{ 'a', 'b', 'c', 'ç', 'd', 'e', 'f', 'g' },
			{ 'ð', 'h', 'ý', 'i', 'j', 'k', 'l', 'm' },
			{ 'n', 'o', 'ö', 'p', 'r', 's', 'þ', 't' },
			{ 'u', 'ü', 'v', 'y', 'z', 'q', 'w', 'x' } };

	/* Þifreleme metodu */
	public String encryption(String input) {
		String res = "";
		input = input.toLowerCase();
		/*
		 * Aþaðýdaki döngü ile metnin her karakterine karþýlýk gelen satýr ve
		 * sütun deðerleri elde edilir.
		 */
		for (int i = 0; i < input.length(); i++)
			res += turnPolybius(input.charAt(i));
		return res;
	}

	/* Þifre çözme metodu */
	public  String decryption(String input) {
		String res = "";

		input = input.toLowerCase();
		String[] tab = input.split(" ");
		/*
		 * Aþaðýdaki döngü içerisine gelen input deðerine (input deðeri,
		 * karakter deðerinin satýr ve sütun deðerlerinin birleþimidir) karþýlýk
		 * gelen karakteri elde etmeyi saðlar.
		 */
		for (int i = 0; i < tab.length; i++) {
			if (i != 0)
				res += " ";
			for (int j = 0; j < tab[i].length(); j += 2)
				res += unturnPolybius(tab[i].substring(j, j + 2));
		}
		return res;
	}

	private char unturnPolybius(String input) {
		/*
		 * Ýçerisine gelen satýr ve sütun deðerlerine karþýlýk gelen karakteri
		 * bulur.Bu karakteri return eder.
		 */
		if (input.equals(""))
			return ' ';
		else
			return matrix[Integer.parseInt(input.substring(0, 1)) - 1][Integer
					.parseInt(input.substring(1, 2)) - 1];
	}

	private String turnPolybius(char c) {
		/*
		 * Ýçerisine gelen karaktere karþýlýk gelen satýr ve sütun deðerlerini
		 * bulur.Bu deðerleri birleþtirip return eder.
		 */
		String num = "";
		for (int i = 0; i < matrix.length; i++) {
			for (int j = 0; j < matrix[0].length; j++) {
				if (c == matrix[i][j]) {
					num = String.valueOf(i + 1) + String.valueOf(j + 1);
					break;
				} else if (c == ' ')
					num = String.valueOf(c);
			}
		}
		return num;
	}
}