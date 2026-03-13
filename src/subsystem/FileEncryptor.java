package subsystem;

public class FileEncryptor {

    private static final int KEY = 3;

    public String encrypt(String text) {
        StringBuilder result = new StringBuilder();

        for (char c : text.toCharArray()) {
            result.append((char) (c + KEY));
        }

        return result.toString();
    }

    public String decrypt(String text) {
        StringBuilder result = new StringBuilder();

        for (char c : text.toCharArray()) {
            result.append((char) (c - KEY));
        }

        return result.toString();
    }
}
