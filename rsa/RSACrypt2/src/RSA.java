import java.math.BigInteger;
import java.security.SecureRandom;

public class RSA {
	private final static BigInteger one = new BigInteger("1");
	private final static SecureRandom random = new SecureRandom();
	public final static int Key = 128;
	private BigInteger privateKey;
	private BigInteger publicKey;
	private BigInteger mod;

	public String KeyGeneration() {
		BigInteger p = BigInteger.probablePrime(Key, random);
		BigInteger q = BigInteger.probablePrime(Key, random);
		BigInteger phi = (p.subtract(one)).multiply(q.subtract(one));
		mod = p.multiply(q);
		/* pratik olarak kullanýlabilecek public key deðeri = 2^16 + 1 */
		publicKey = new BigInteger("65537");
		privateKey = publicKey.modInverse(phi);
		String keys = "Public Key: " + publicKey + "\nPrivate Key: "
				+ privateKey + "\nMod: " + mod;
		return keys;
	}

	/* Þifreleme fonksiyonu */
	BigInteger Encryption(BigInteger message) {
		return message.modPow(publicKey, mod);
	}

	/* Þifre çözme fonksiyonu */
	BigInteger Decryption(BigInteger encrypted) {
		return encrypted.modPow(privateKey, mod);
	}
}
