
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class EX6{

    public static void main(String[] args) {
        BufferedReader reader = null;

        try {
            System.out.println(" Attempting To open the file...");
            File file = new File("TP6/TEXT.txt");
            
    reader = new BufferedReader(new FileReader(file));

      String line;
            System.out.println("File content:");
            
     while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            
            System.err.println("An error occurred: " + e.getMessage());
            
        } finally {
            
            System.out.println("Executing finally block...");
            try {
                if (reader != null) {
                    reader.close();
                    System.out.println("File reader closed successfully.");
                }
            } catch (IOException ex) {
                System.err.println("Error while closing the reader: " + ex.getMessage());
            }
        }
        
        System.out.println("Program execution continues...");
    }
}