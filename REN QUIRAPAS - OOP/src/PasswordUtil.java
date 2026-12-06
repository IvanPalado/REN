import java.security.SecureRandom;
import java.security.MessageDigest;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class PasswordUtil {

    private static byte[] hash(
            String password, byte[] salt) {

        PBEKeySpec spec = new PBEKeySpec(
                password.toCharArray(),
                salt,
                600000,
                256
        );

        try {
            SecretKeyFactory factory =
                    SecretKeyFactory.getInstance(
                            "PBKDF2WithHmacSHA256");

            return factory.generateSecret(spec)
                    .getEncoded();

        } catch (Exception ex) {
            throw new IllegalStateException(ex);

        } finally {
            spec.clearPassword();
        }
    }

    public static String hashPassword(String password) {

        byte[] salt = new byte[16];

        new SecureRandom().nextBytes(salt);

        byte[] hashedPassword = hash(password, salt);

        return Base64.getEncoder().encodeToString(salt)
                + ":"
                + Base64.getEncoder()
                        .encodeToString(hashedPassword);
    }

    public static boolean verifyPassword(
            String password, String storedPassword) {

        try {
            String[] parts = storedPassword.split(":");

            byte[] salt =
                    Base64.getDecoder().decode(parts[0]);

            byte[] expectedHash =
                    Base64.getDecoder().decode(parts[1]);

            byte[] actualHash = hash(password, salt);

            return MessageDigest.isEqual(
                    expectedHash, actualHash);

        } catch (RuntimeException ex) {
            return false;
        }
    }
}