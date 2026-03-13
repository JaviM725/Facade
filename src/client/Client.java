package client;

import facade.FileFacade;

public class Client {

    public static void main(String[] args) {

        String filePath = "test.txt";
        String originalContent = "¡Hola, patrón Facade en Java!";

        FileFacade facade = FileFacade.getInstance();

        // Escribir archivo cifrado
        facade.writeEncrypted(filePath, originalContent);

        // Mostrar contenido cifrado
        String encrypted = facade.readEncrypted(filePath);
        System.out.println("Contenido cifrado: " + encrypted);

        // Mostrar contenido descifrado
        String decrypted = facade.readDecrypted(filePath);
        System.out.println("Contenido descifrado: " + decrypted);
    }
}