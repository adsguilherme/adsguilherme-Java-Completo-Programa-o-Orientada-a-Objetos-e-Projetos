package secao15estruturatrycatch;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class ProgramBlocoFinally {

    public static void main(String[] args) {

        // Obtém o diretório da home do usuário Linux
        String homeDirectory = System.getProperty("user.home");

        // Cria o caminho completo para o arquivo no diretório da home
        String filePath = homeDirectory + File.separator + "blockfinally.txt";

       // File file = new File("C:\\temp\\in.txt"); // No Windows
        File file = new File(filePath);
        Scanner sc = null;
        try {
            sc = new Scanner(file);
            while (sc.hasNextLine()) {
                System.out.println(sc.nextLine());
            }
        }
        catch (IOException e) {
            System.out.println("Error opening file: " + e.getMessage());
        }
        finally {
            if (sc != null) {
                sc.close();
            }
            System.out.println();
            System.out.println("Bloco Finally executado!");
        }
    }
}
