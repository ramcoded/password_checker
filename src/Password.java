import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class Password {
    private final String raw;
    private final String encrypted;

    //Constructor
    public Password(String raw) {
        this.raw = raw;
        this.encrypted = encrypt(raw);
    }

    //Getters
    public String getRaw() {
        return raw;
    }

    public String getEncrypted() {
        return encrypted;
    }

    //Encryption with SHA-256
    private String encrypt(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(input.getBytes());
            StringBuilder hex = new StringBuilder();
            for (byte b : hash) {
                hex.append(String.format("%02x", b));
            }
            return hex.toString();
        } catch (NoSuchAlgorithmException e) {
            return "Encryption failed";
        }
    }

    public int length() {
        return raw.length();
    }

    public boolean hasUppercase() {
        return raw.matches(".*[A-Z].*");
    }

    public boolean hasLowercase() {
        return raw.matches(".*[a-z].*");
    }

    public boolean hasDigit() {
        return raw.matches(".*\\d.*");
    }

    public boolean hasSymbol() {
        return raw.matches(".*[^a-zA-Z0-9].*");
    }

    public int getCharsetSize() {
        int size = 0;
        if (hasLowercase()) size += 26;
        if (hasUppercase()) size += 26;
        if (hasDigit()) size += 10;
        if (hasSymbol()) size += 32;
        return size;
    }
}
