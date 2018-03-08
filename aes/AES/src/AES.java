import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.NoSuchAlgorithmException;

import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

public class AES {

	public static SecretKey aesKey = null;

	/* Algoritma türü */
	public static final String ALGORITHM = "AES";
	/* Anahtar */
	public static final String KEY_FILE = "CryptoFiles/secret.key";

	/* Dosya yaratma metodu */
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

	/*
	 * Ýçerisine aldýðý adres deðerindeki dosyayý okur. Dosyanýn içindekileri
	 * String tipinde döndürür.
	 */
	public String readData(String fileAddress) {
		StringBuilder out = new StringBuilder();
		InputStream in;
		try {
			in = new FileInputStream(fileAddress);
			BufferedReader reader = new BufferedReader(
					new InputStreamReader(in));
			String line;

			while ((line = reader.readLine()) != null) {
				out.append(line);
			}
			reader.close();

		} catch (IOException e) {
			e.printStackTrace();
		}
		return out.toString();
	}

	/* "Anahtarlar mevcut mu?" kontrolü */
	public boolean areKeysPresent() {

		File desKey = new File(KEY_FILE);
		if (desKey.exists()) {
			return true;
		}
		return false;
	}

	/* Anahtar deðerlerini üretme metodu */
	public void generateAesKey() {
		File file;
		KeyGenerator keygenerator;
		try {
			keygenerator = KeyGenerator.getInstance(ALGORITHM);
			keygenerator.init(128);
			aesKey = keygenerator.generateKey();
			file = createFile(KEY_FILE);
			/* Secret Key'i dosyaya kaydeder. */
			ObjectOutputStream secretKeyOS = new ObjectOutputStream(
					new FileOutputStream(file));
			secretKeyOS.writeObject(aesKey);
			secretKeyOS.close();

		} catch (NoSuchAlgorithmException | IOException e) {
			e.printStackTrace();
		}
	}

	/* Þifreleme metodu. */
	public String encrypt(String plainTextAddress, String cipherTextAddress) {
		/*
		 * Metot, þifrelenecek mesajýn ve þifreleme iþlemi sonucu saklanacak
		 * þifreli mesajýn adres deðerlerini alýr.
		 */

		try {
			ObjectInputStream inputStream = new ObjectInputStream(
					new FileInputStream(KEY_FILE));
			final SecretKey aesKey = (SecretKey) inputStream.readObject();
			inputStream.close();

			Cipher aesCipher = Cipher.getInstance(ALGORITHM);
			/* Oluþturulan anahtar þifreleme modunda baþlatýlýr. */
			aesCipher.init(Cipher.ENCRYPT_MODE, aesKey);

			FileInputStream fis = new FileInputStream(plainTextAddress);
			FileOutputStream fos = new FileOutputStream(cipherTextAddress);
			CipherOutputStream cos = new CipherOutputStream(fos, aesCipher);

			byte[] block = new byte[32];
			int i;

			/*
			 * While döngüsüyle þifrelenecek metin, byte byte okunur ve þifreli
			 * hale getirilir. Þifreli hale getirilen metin hedef dosyaya
			 * kaydedilir. Bu iþlem þifrelenecek metin boyutuna göre deðiþiklik
			 * gösterir. Okunan metnin sonuna gelindiðinde while döngüsü sona
			 * erer.
			 */

			while ((i = fis.read(block)) != -1) {
				cos.write(block, 0, i);
			}
			cos.close();
			fis.close();
			fos.close();

			String cipherText = readData(cipherTextAddress);

			return "Þifreleme Ýþlemi Tamamlandý." + "\n" + "Þifreli Metin : "
					+ cipherText;
		} catch (Exception e) {
			e.printStackTrace();
			return "Þifreleme Ýþlemi Sýrasýnda Beklenmedik Bir Hata Oluþtu.";
		}
	}

	/* Deþifreleme metodu. */
	public String decrypt(String ciphertextAddress, String plainTextAgainAddress) {
		/*
		 * Metot, içerisine þifresi çözülecek metnin adresini ve deþifreleme
		 * iþlemi sonrasý saklanacak metnin adres deðerini alýr.
		 */

		try {
			ObjectInputStream inputStream = new ObjectInputStream(
					new FileInputStream(KEY_FILE));
			final SecretKey aesKey = (SecretKey) inputStream.readObject();
			inputStream.close();

			Cipher aesCipher = Cipher.getInstance(ALGORITHM);
			/* Oluþturulan anahtar þifre çözme modunda baþlatýlýr. */
			aesCipher.init(Cipher.DECRYPT_MODE, aesKey);

			FileInputStream fis = new FileInputStream(ciphertextAddress);
			FileOutputStream fos = new FileOutputStream(plainTextAgainAddress);

			CipherInputStream cis = new CipherInputStream(fis, aesCipher);
			byte[] block = new byte[32];
			int i;
			/*
			 * Buradaki while döngüsünde encrypt metodunun tersi uygulanýr.
			 * Þifreli metni içeren dosya byte byte okunur, deþifreleme iþlemi
			 * yapýlarak, çözülen metin hedef dosyaya kaydedilir. Þifreli metnin
			 * boyutuna göre while döngüsü devam eder. Þifreli metni içeren
			 * dosya tamamiyle okunduktan ve þifreli metin çözüldükten sonra
			 * while döngüsü sona erer.
			 */

			while ((i = cis.read(block)) != -1) {
				fos.write(block, 0, i);
			}
			fos.close();
			cis.close();
			fis.close();

			String plainTextAgain = readData(plainTextAgainAddress);
			return "Þifre Çözme Ýþlemi Tamamlandý" + "\n" + "Çözülen Metin : "
					+ plainTextAgain;

		} catch (Exception ex) {

			ex.printStackTrace();
			return "Þifre Çözme Ýþlemi Sýrasýnda Beklenmedik Bir Hata Oluþtu.";
		}
	}
}
