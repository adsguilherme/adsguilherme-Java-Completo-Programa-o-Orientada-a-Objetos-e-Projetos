package secao17trabalhandocomarquivos;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class ProgramBlocoTryWithResources {

    public static void main(String[] args) {

        String homeDirectory = System.getProperty("user.home");
        String filePath = homeDirectory + File.separator + "blockfinally.txt";

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line = br.readLine();

            while (line != null) {
                System.out.println(line);
                line = br.readLine();
            }
        }
        catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
