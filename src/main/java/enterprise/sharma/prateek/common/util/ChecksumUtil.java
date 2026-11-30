package enterprise.sharma.prateek.common.util;

import java.security.MessageDigest;

import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

@Component
public class ChecksumUtil {

	public String calculate(MultipartFile file) {

		try {

			MessageDigest digest = MessageDigest.getInstance("SHA-256");

			byte[] hash = digest.digest(file.getBytes());

			StringBuilder result = new StringBuilder();

			for (byte b : hash) {

				result.append(String.format("%02x", b));

			}

			return result.toString();

		} catch (Exception ex) {

			throw new IllegalStateException("Unable to calculate file checksum", ex);

		}

	}

}
