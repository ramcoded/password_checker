import java.util.ArrayList;

public class PasswordStorage {
    private final ArrayList<String> encryptedPasswords = new ArrayList<>();

    public void add(String encrypted) {
        encryptedPasswords.add(encrypted);
    }

    public ArrayList<String> getAll() {
        return encryptedPasswords;
    }
}
