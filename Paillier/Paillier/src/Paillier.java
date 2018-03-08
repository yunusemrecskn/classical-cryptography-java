import java.math.BigInteger;
import java.security.SecureRandom;

public class Paillier {

	/* p, q, lambda ve g deðiþkenleri tanýmlanýr. */
	private BigInteger p, q, lambda, g;
	/* n ve nsquare deðiþkenleri tanýmlanýr. */
	public BigInteger n, nsquare;
	SecureRandom sc;

	public void KeyGeneration() {
		sc = new SecureRandom();
		/* p ve q asal sayýlarý üretilir. */
		p = BigInteger.probablePrime(32, sc);
		q = BigInteger.probablePrime(32, sc);

		n = p.multiply(q);
		nsquare = n.multiply(n);

		g = new BigInteger("2");
		/*
		 * lambda Ekok(p-1,q-1) olarak hesaplanýr. Formül :
		 * lambda=(p-1)*(q-1)/gcd(p-1, q-1)
		 */
		lambda = p
				.subtract(BigInteger.ONE)
				.multiply(q.subtract(BigInteger.ONE))
				.divide(p.subtract(BigInteger.ONE).gcd(
						q.subtract(BigInteger.ONE)));
	}

	/* Þifreleme iþlemi. Formül : c=g^m.r^n mod n^2 */
	public BigInteger Encryption(BigInteger m) {
		sc = new SecureRandom();
		BigInteger r = new BigInteger(32, sc);
		BigInteger c = g.modPow(m, nsquare).multiply(r.modPow(n, nsquare))
				.mod(nsquare);
		return c;
	}

	/*
	 * Þifre çözme iþlemi. Formül : üzere m=L(c^lambda mod n^2 ).u mod n öyle ki
	 * u = (L(g^lambda mod n^2))^(-1) mod n olmalýdýr.
	 */
	public BigInteger Decryption(BigInteger c) {
		BigInteger u = g.modPow(lambda, nsquare).subtract(BigInteger.ONE)
				.divide(n).modInverse(n);
		BigInteger m = c.modPow(lambda, nsquare).subtract(BigInteger.ONE)
				.divide(n).multiply(u).mod(n);
		return m;
	}

	/* Homomorfik toplama iþlemi */
	public BigInteger HomomorfikSum(BigInteger cipherText1,
			BigInteger cipherText2) {
		/*
		 * Homomorphic Özellikler -> D(E(m1)*E(m2) mod n^2) = (m1 + m2) mod n
		 * olmalý
		 */
		BigInteger sumCipherTexts = cipherText1.multiply(cipherText2).mod(
				nsquare);
		BigInteger sumDecipherTexts = Decryption(sumCipherTexts);
		return sumDecipherTexts;
	}

	/* Homomorfik çarpma iþlemi */
	public BigInteger HomomorfikProduct(BigInteger cipherText1,
			BigInteger plainText2) {

		/* Homomorphic Özellikler -> D(E(m1)^m2 mod n^2) = (m1*m2) mod n olmalý */
		BigInteger productCipherTexts = cipherText1.modPow(plainText2, nsquare);
		BigInteger productDecipherTexts = Decryption(productCipherTexts);
		return productDecipherTexts;
	}
}
