package secao18interfaces3.application;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ProgramInterfaceComparable {

    public static void main(String[] args) {
        List<String> list = new ArrayList<>();

        // Obtém o diretório da home do usuário Linux
        String homeDirectory = System.getProperty("user.home");

        // Cria o caminho completo para o arquivo no diretório da home
        String filePath = homeDirectory + File.separator + "interfaceComparable.txt";

        // File file = new File("C:\\temp\\in.txt"); // No Windows
        File file = new File(filePath);

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String name = br.readLine();
            while (name != null) {
                list.add(name);
                name = br.readLine();
            }
            Collections.sort(list);
            for (String s : list) {
                System.out.println(s);
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
