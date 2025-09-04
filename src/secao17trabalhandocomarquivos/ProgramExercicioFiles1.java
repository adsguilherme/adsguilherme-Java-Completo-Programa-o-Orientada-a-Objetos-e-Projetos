package secao17trabalhandocomarquivos;

import secao17trabalhandocomarquivos.entities.Product;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class ProgramExercicioFiles1 {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        List<Product> list = new ArrayList<>();

        System.out.print("Enter file path: ");
        String sourceFileStr = sc.nextLine();

        File sourceFile = new File(sourceFileStr);
        String sourceFolderStr = sourceFile.getParent();

        boolean success = new File(sourceFileStr + "//out").mkdir();
        System.out.println("Folder created : " + success);

        String targetFileStr = sourceFolderStr + "//out//summary.csv";

        try (BufferedReader br = new BufferedReader(new FileReader(sourceFileStr))) {

            String itemCSV = br.readLine();
            while (itemCSV != null) {
                String[] filds = itemCSV.split(",");
                String name = filds[0];
                double price = Double.parseDouble(filds[1]);
                int quantity = Integer.parseInt(filds[2]);
                //System.out.println(itemCSV);

                list.add(new Product(name, price, quantity));

                itemCSV = br.readLine();
            }

            try (BufferedWriter bw = new BufferedWriter(new FileWriter(targetFileStr))) {
                for (Product item : list) {
                    bw.write(item.getName() + "," + String.format("%.2f",item.total()));
                    bw.newLine();
                }

                System.out.println(targetFileStr + " CREATED");
            }
            catch (IOException e) {
                System.out.println("Error writing file '" + targetFileStr + "': " + e.getMessage());
            }
        }
        catch (IOException e) {
            System.out.println("Error reading file '" + sourceFileStr + "': " + e.getMessage());
        }  finally {
            sc.close();
        }
    }
}
