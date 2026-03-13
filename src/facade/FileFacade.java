package facade;

import subsystem.FileReader;
import subsystem.FileWriter;
import subsystem.FileEncryptor;

public class FileFacade {

    private static FileFacade instance;

    private FileReader reader;
    private FileWriter writer;
    private FileEncryptor encryptor;

    private FileFacade() {
        reader = new FileReader();
        writer = new FileWriter();
        encryptor = new FileEncryptor();
    }

    public static FileFacade getInstance() {
        if (instance == null) {
            instance = new FileFacade();
        }
        return instance;
    }

    public void writeEncrypted(String filePath, String content) {
        String encrypted = encryptor.encrypt(content);
        writer.write(filePath, encrypted);
    }

    public String readEncrypted(String filePath) {
        return reader.read(filePath);
    }

    public String readDecrypted(String filePath) {
        String encrypted = reader.read(filePath);
        return encryptor.decrypt(encrypted);
    }
}