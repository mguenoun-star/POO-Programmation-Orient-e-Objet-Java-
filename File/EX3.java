 import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

public class EX3 {

public static void main(String[] args) {
        
       
    try (FileInputStream fis = new FileInputStream("input.txt");
            FileOutputStream fos = new FileOutputStream("destinat.txt")) {

// on va recuper le canal apartir de flux 

         FileChannel inChannel = fis.getChannel();
     FileChannel outChannel = fos.getChannel();

// Buffer de 1024 octets 

            ByteBuffer buffer = ByteBuffer.allocate(1024);

  // Lire depuis le canal d'entrée vers le buffer

            while (inChannel.read(buffer) != -1) {
                
// Préparer le buffer pour l'écriture (basculer en mode lecture du buffer)

                buffer.flip();
                
 // Écrire le contenu du buffer dans le canal de sortie

                outChannel.write(buffer);
                
 // Vider le buffer pour la prochaine lecture

                buffer.clear();
            }

            System.out.println("Fichier copié avec succès via Java.nio !");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

