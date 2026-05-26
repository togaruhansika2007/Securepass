package encryption;

import java.util.Base64;

public class EncryptionUtil {

    // ENCRYPT
    public static String encrypt(String data) {
        return Base64.getEncoder().encodeToString(data.getBytes());
    }

    // DECRYPT
    public static String decrypt(String data) {
        return new String(Base64.getDecoder().decode(data));
    }
}