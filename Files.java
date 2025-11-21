import java.io.BufferedWriter;
import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;

public class Files {

    private final String BASE_PATH = "C:\\archivos\\";

    
    public String[] fileToStringArray(String filename) {
        try (BufferedReader reader = new BufferedReader(new FileReader(BASE_PATH + filename))) {
            return reader.lines().toArray(String[]::new);
        } catch (IOException e) {
            System.out.println("Error al leer archivo: " + e.getMessage());
            return new String[0];
        }
    }

    
    public void writeStringArrayToFile(String filename, String[] array) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(BASE_PATH + filename))) {
            for (String s : array) {
                writer.write(s);
                writer.newLine();
            }
            System.out.println("");
        } catch (IOException e) {
            System.out.println("Error al escribir archivo: " + e.getMessage());
        }
    }
}
