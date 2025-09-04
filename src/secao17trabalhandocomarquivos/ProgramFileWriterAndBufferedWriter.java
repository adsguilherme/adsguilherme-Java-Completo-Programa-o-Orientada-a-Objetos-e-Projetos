package secao17trabalhandocomarquivos;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class ProgramFileWriterAndBufferedWriter {

    public static void main(String[] args) {

        // Esse array { "Good morning", "Good afternoon", "Good night" } será gravado em nosso arquivo
        String[] lines = new String[] { "Good morning", "Good afternoon", "Good night" };

        String homeDirectory = System.getProperty("user.home");
        String filePath = homeDirectory + File.separator + "createfile.txt";

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath, true))) { // passando o parâmetro true o arquivo não é recriado, mas o conteúdo do objeto é adicionado ao arquivo caso executado apartir da segunda vez.
            for (String line : lines) {
                bw.write(line);
                bw.newLine(); // fazendo a quebra de linha no arquivo
            }
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }
}
