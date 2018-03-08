import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Random;

public class ElGamal {

	BigInteger secretKey;
	Random sc;
	int charLength[];

	/*
	 * Taraflardan biri tarafından belirlenip diğer tarafla da paylaşılan
	 * değişkenler.
	 */
	public String[] values() {
		sc = new SecureRandom();
		/*
		 * Her bir taraf yanlızca gizli anahtar(secretKey) değerini gizli
		 * tutmalıdır.
		 */
		secretKey = new BigInteger("12345678901234567890");

		/*
		 * Daha büyük bir mod değeri için daha büyük bir q değeri üretilebilir;
		 * 128,256..
		 */
		BigInteger q = BigInteger.probablePrime(32, sc);

		BigInteger alfa = new BigInteger("2");
		BigInteger beta = alfa.modPow(secretKey, q);
		return new String[] { q + "", alfa + "", beta + "" };
	}

	/* Şifreleme fonksiyonu içerisine şifrelenecek metni (ascii halini) ve
	 * karşı tarafın açık parametrelerini alır. */

	public String encryption(String plainText, String[] publicValues) {
		BigInteger q = new BigInteger(publicValues[0]);
		BigInteger alfa = new BigInteger(publicValues[1]);
		BigInteger beta = new BigInteger(publicValues[2]);

		BigInteger X = new BigInteger(plainText);
		BigInteger k = new BigInteger(32, sc);

		BigInteger y2 = X.multiply(beta.modPow(k, q)).mod(q);
		BigInteger y1 = alfa.modPow(k, q);
		return "(" + y1 + "," + y2 + ")";
	}

	/*
	 * Şifre çözme fonksiyonu her bir karakterin şifreli kapalı yazı halini ve
	 * önceden belirlenmiş olan mod değerini alır. Çözülmüş mesajın ascii halini
	 * döndürür.
	 */
	public String decryption(String cipherText, String qValue) {
		BigInteger q = new BigInteger(qValue);
		String y1String = cipherText.substring(1, cipherText.indexOf(","));
		BigInteger y1 = new BigInteger(y1String);

		String y2String = cipherText.substring(cipherText.indexOf(",") + 1,
				cipherText.indexOf(")"));
		BigInteger y2 = new BigInteger(y2String);

		BigInteger crmodq = y1.modPow(secretKey, q);
		BigInteger d = crmodq.modInverse(q);
		BigInteger asciiMessage = d.multiply(y2).mod(q);
		return asciiMessage + "";
	}

}
