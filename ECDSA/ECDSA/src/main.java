public class main {
	public static void main(String[] args) {
		
		  ECDSA ecdsaObject = new ECDSA();
		  ecdsaObject.generateKeypair();
		  
		  String message = "Eliptik Eðri DSA Ýmzalama Algoritmasý";
		  ecdsaObject.sign(message);
		  ecdsaObject.verify();
		  }
}