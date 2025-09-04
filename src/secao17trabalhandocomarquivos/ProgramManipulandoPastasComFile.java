package secao17trabalhandocomarquivos;

import java.io.File;
import java.util.Scanner;

public class ProgramManipulandoPastasComFile {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a folder path: ");
        String strPath = sc.nextLine();

        System.out.println();

        File path = new File(strPath);

        // Listando pastas/diretórios
        File[] folders = path.listFiles(File::isDirectory);
        System.out.println("# FOLDERS #");
        for (File folder : folders) {
            System.out.println(folder);
        }

        System.out.println();

        // Listando arquivos
        File[] files = path.listFiles(File::isFile);
        System.out.println("# FILES #");
        for (File file : files) {
            System.out.println(file);
        }

        // Criando uma subpasta
        boolean success = new File(strPath + "//subdir").mkdir(); // subdir é o nome da subpasta criada
        System.out.println();
        System.out.println("Dirctory created successfully: " + success);

        sc.close();
    }
}
