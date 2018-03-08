import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.InvalidKeyException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.SignatureException;

public class Dsa {
	/* Gizli anahtar */
	public static final String PRIVATE_KEY_FILE = "CryptoFiles/private.key";
	/* Açýk anahtar */
	public static final String PUBLIC_KEY_FILE = "CryptoFiles/public.key";
	public static final String sign = "CryptoFiles/sign.txt";
	private static final int KEYSIZE = 512;

	/* Gizli ve açýk anahtar üretme metodu. */
	public void generateKeypair() {
		try {
			KeyPairGenerator pair = KeyPairGenerator.getInstance("DSA");
			SecureRandom random = new SecureRandom();
			pair.initialize(KEYSIZE, random);
			KeyPair keyPair = pair.generateKeyPair();

			/* Açýk anahtar yaratýlýr ve public.key dosyasýna kaydedilir. */
			File file = createFile(PUBLIC_KEY_FILE);
			ObjectOutputStream out = new ObjectOutputStream(
					new FileOutputStream(file));
			out.writeObject(keyPair.getPublic());
			out.close();

			/* Gizli anahtar yaratýlýr ve private.key dosyasýna kaydedilir. */
			file = createFile(PRIVATE_KEY_FILE);
			out = new ObjectOutputStream(new FileOutputStream(file));
			out.writeObject(keyPair.getPrivate());
			out.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/* Dosya yaratma metotu */
	public File createFile(String fileName) {
		File file = new File(fileName);
		try {
			if (file.getParentFile() != null) {

				file.getParentFile().mkdirs();
				file.createNewFile();
			}
		} catch (IOException e) {

			e.printStackTrace();
		}
		return file;
	}

	/* Bu metot içerisine gelen mesajý imzalama iþlemini gerçekleþtirir. */
	public void sign(String message) {
		try {
			/* Dosyadan gizli anahtar okunur. */
			ObjectInputStream readPrivateKey = new ObjectInputStream(
					new FileInputStream(PRIVATE_KEY_FILE));
			PrivateKey privatekey = (PrivateKey) readPrivateKey.readObject();
			readPrivateKey.close();

			Signature signatureObject = Signature.getInstance("DSA");
			/* Ýmzalama iþleminin gizli anahtarla yapýlacaðý belirtilir. */
			signatureObject.initSign(privatekey);

			byte[] byteMessage = message.getBytes();
			signatureObject.update(byteMessage);
			byte[] signature = signatureObject.sign();

			/*
			 * imza verisi, imzalanan mesaj ile birlikte
			 * sign.txt dosyasýna kaydedilir.
			 */
			DataOutputStream out = new DataOutputStream(new FileOutputStream(
					sign));
			int signatureLength = signature.length;
			out.writeInt(signatureLength);
			out.write(signature, 0, signatureLength);
			out.write(byteMessage, 0, byteMessage.length);
			out.close();
		} catch (IOException | SignatureException | NoSuchAlgorithmException | ClassNotFoundException
				| InvalidKeyException e) {
			e.printStackTrace();
		} 

	}

	/* Bu metot imza doðrulama iþlemini gerçekleþtirir. */
	public void verify() {

		try {
			/* Dosyadan açýk anahtar okunur. */
			ObjectInputStream readPubicKey = new ObjectInputStream(
					new FileInputStream(PUBLIC_KEY_FILE));
			PublicKey publickey = (PublicKey) readPubicKey.readObject();
			readPubicKey.close();

			Signature verifyObject = Signature.getInstance("DSA");
			/* Doðrulama iþleminin açýk anahtarla yapýlacaðý belirtilir. */
			verifyObject.initVerify(publickey);

			/* sign.txt dosyasýndan imza verisi ve mesaj okunur. */
			File sigFile = new File(sign);
			DataInputStream in = new DataInputStream(new FileInputStream(
					sigFile));
			int signatureLength = in.readInt();
			byte[] signature = new byte[signatureLength];
			in.read(signature, 0, signatureLength);

			int length = (int) sigFile.length() - signatureLength - 4;
			byte[] bytemessage = new byte[length];
			in.read(bytemessage, 0, length);
			in.close();
			/* Ýmza doðrulama ve kontrol iþlemi gerçekleþtirilir. */
			verifyObject.update(bytemessage);
			if (!verifyObject.verify(signature))
				System.out.print("Ýmza Doðrulanmadý.");
			else
				System.out.println("Ýmza Doðrulandý.");
		} catch (IOException | SignatureException | NoSuchAlgorithmException | ClassNotFoundException
				| InvalidKeyException e) {
			e.printStackTrace();
		}
	}

} /* Dsa class */