package secao18interfaces3.application;

import secao18interfaces3.entities.EmployeeInterfaceComparable2;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ProgramInterfaceComparable2 {

    public static void main(String[] args) {
        List<EmployeeInterfaceComparable2> list = new ArrayList<>();

        // Obtém o diretório da home do usuário Linux
        String homeDirectory = System.getProperty("user.home");

        // Cria o caminho completo para o arquivo no diretório da home
        String filePath = homeDirectory + File.separator + "interfaceComparable2.txt";

        // File file = new File("C:\\temp\\in.txt"); // No Windows
        File file = new File(filePath);

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String employeeCsv = br.readLine();
            while (employeeCsv != null) {
                String[] fields = employeeCsv.split(",");
                list.add(new EmployeeInterfaceComparable2(fields[0], Double.parseDouble(fields[1])));
                employeeCsv = br.readLine();
            }
            Collections.sort(list);
            for (EmployeeInterfaceComparable2 emp : list) {
                System.out.println(emp.getName() + ", " + emp.getSalary());
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
