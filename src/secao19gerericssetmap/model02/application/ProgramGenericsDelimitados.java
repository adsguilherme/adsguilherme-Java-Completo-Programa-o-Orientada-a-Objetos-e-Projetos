package secao19gerericssetmap.model02.application;

import secao19gerericssetmap.model02.entities.Product;
import secao19gerericssetmap.model02.services.CalculationService;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ProgramGenericsDelimitados {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);

        List<Product> list = new ArrayList<>();

        // Obtém o diretório da home do usuário Linux
        String homeDirectory = System.getProperty("user.home");

        // Cria o caminho completo para o arquivo no diretório da home
        String filePath = homeDirectory + File.separator + "numberList.txt";

        // File file = new File("C:\\temp\\in.txt"); // No Windows
        File file = new File(filePath);

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {

            String line = br.readLine();
            while (line != null) {
                String[] fields = line.split(",");
                list.add(new Product(fields[0], Double.parseDouble(fields[1])));
                line = br.readLine();
            }

            Product x = CalculationService.max(list);
            System.out.print("Most expensive: ");
            System.out.println(x);

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
