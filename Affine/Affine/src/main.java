
public class main {
	public static void main(String[] args) {
		String text="javaprogramlamadili";
		System.out.print("Metnin Açýk Hali :"+text+"\n");

		int a=7,b=3, ax=23;

		Affine affineObject=new Affine();
		/*Þifreleme metodu sonucunda þifreli mesaj ekranda listelenir.*/
		String cipherText= affineObject.encrypt(a, b,text);
		System.out.print("Metnin Þifreli Hali :"+cipherText+"\n");

		/*Þifre çözme metodu sonucunda þifreli mesaj ekranda listelenir.*/
		String cleanText= affineObject.decrypt(ax, b,cipherText);
		System.out.print("Metnin Çözülmüþ Hali :"+cleanText);	
	}
}
