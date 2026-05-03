import java.lang.reflect.Array;
import java.util.*;

public class Ex2 {
    public static void main(String[] args) {

   List <String>  liste = new  ArrayList<>(Arrays.asList("MASTIN " , "ALI" ,"MOH"));
    //meme si il des element qui se repete et nrml parceque en utilise en utilise une liste 

        Set <Integer> ensemble = new HashSet<>(Arrays.asList(10, 20, 30, 10, 20));

        // dans se cas on va repete les valeur mais  il serons pas ajoute a le set(mais il,va pas genire un errors de compalition )
        
        Map<String, Integer> map = new HashMap<>();

        // sert a regroupe  la valuer avec sa clé

        map.put("apple", 1); // map.put('la clé ' , 'la valeur')
        map.put("banana", 2);
        map.put("cherry", 3);
    

    liste.add("ALICE "); 
    // on va ajoute alice a la liste des noms dans la dernieres position 

    liste.add(3, "rayan");
     // on va ajoute rayan a la liste des noms dans la 2 position  
    // on va pas ecrase la valeur qui existe deja on va faire un decalage a la droite  

    ensemble.add(30); 
    // Ne fera rien car 30 existe déjà  (set)

        map.put("date", 4);
        
 System.out.println("--- Parcours de la liste---");
     // on va parcoure la liste un par un  

        for (String fruit : liste) {   //for each loop 
            System.out.println(fruit);
        }

        System.out.println("\n--- Parcours de l'ensemble (itérateur) ---");

        Iterator<Integer> it = ensemble.iterator(); // le parcours de ensemple par iterator 
        while (it.hasNext()) { 
            //on countine le parcour jusqua ou on trouve que c est le derniere dans la liste 
            System.out.println(it.next());
        }

        System.out.println("\n--- Parcours de la map (for-each sur entrySet) ---");
        
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
        
        Collections.sort(liste);
        System.out.println("\n Liste triée : " + liste);
        
        
        int somme = 0;
        for (int val : ensemble) {
            somme += val;
        }
        System.out.println("Somme de l'ensemble : " + somme);
        
        if (map.containsKey("cherry")) {
            System.out.println("La map contient 'cherry' avec la valeur : " + map.get("cherry"));
        } else {
            System.out.println("La clé 'cherry' n'existe pas.");
        }
    }
}