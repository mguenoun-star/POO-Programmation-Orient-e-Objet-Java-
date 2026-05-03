import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class EX2 {

 interface FileProcessor {
    void process();
}
    
    public static void main(String[] args) {
           FileProcessor processor = new FileProcessor() {
            
            @Override
        
     
            public void process() {
                
                try (FileReader reader = new FileReader("input.txt");
                     FileWriter writer = new FileWriter("output.txt")) {
                    
                    int cha;
       //on va laire char par char         
                    while ((cha = reader.read()) != -1) {
                        writer.write(cha);
                    }
                    
                    System.out.println("Copie terminée avec succès via la classe anonyme !");
                    
                } catch (IOException e) {
                    System.err.println("Erreur lors de la manipulation des fichiers : " + e.getMessage());
                }
            }
        };

        
        processor.process();
    }
}

