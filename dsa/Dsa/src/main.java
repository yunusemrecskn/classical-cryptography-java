public class main {
	public static void main(String[] args) {

		Dsa dsaObject = new Dsa();
		dsaObject.generateKeypair();

		String message = "Dsa Þifreleme Algoritmasý";
//		dsaObject.sign(message);
		dsaObject.verify();
	}

}