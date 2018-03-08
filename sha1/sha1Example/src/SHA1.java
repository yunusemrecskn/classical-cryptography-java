import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class SHA1 {

	public String hash(String textToHash) {
		String digestText = null;
		try {
			/* SHA-1 özetleme algoritmasýnýn kullanacaðýný belirttik. */
			MessageDigest md = MessageDigest.getInstance("SHA-1");
			byte[] bytes = md.digest(textToHash.getBytes());

			StringBuilder sb = new StringBuilder();
			for (int i = 0; i < bytes.length; i++)
				sb.append(Integer.toString((bytes[i] & 0xff) + 0x100, 16)
						.substring(1));

			digestText = sb.toString();
		} catch (NoSuchAlgorithmException e) {
			e.printStackTrace();
		}
		return digestText;
	}
}
