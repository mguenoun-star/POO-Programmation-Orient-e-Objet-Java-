import java.util.*;
public class Ex3 {
    public static void main(String[] args) {
        
     Set<Integer> setEntiers =  new HashSet<>(Arrays.asList(10, 20, 30, 10, 20));
        
 TreeSet<String> setChaines = new TreeSet<>(Arrays.asList("apple", "banana", "cherry", "apple", "banana"));

  setEntiers.add(20); 
        setChaines.add("banana");

        //dans les deux exempel presedante on va pas ajoute le 20 et banana cas elle serons repetei (set)

        
    setEntiers.remove(10);
    
        setChaines.remove("cherry");

        System.out.println("--- Parcours du HashSet d'entiers ---");

        Iterator<Integer> itEntiers = setEntiers.iterator();
        while (itEntiers.hasNext()) {
     System.out.println(itEntiers.next());
        }

 System.out.println("\n--- Parcours du TreeSet de chaînes ---");
    Iterator<String> itChaines = setChaines.iterator();
        while (itChaines.hasNext()) {
            System.out.println(itChaines.next());
        }

        
System.out.println("\n--- Comparaison HashSet vs TreeSet ---");
        
    Set<String> hashSetExemple = new HashSet<>(Arrays.asList("Zebra", "Apple", "Mango"));
        System.out.println("Contenu HashSet (ordre imprévisible) : " + hashSetExemple);

TreeSet<String> treeSetExemple = new TreeSet<>(Arrays.asList("Zebra", "Apple", "Mango"));
    System.out.println("Contenu TreeSet (ordre trié) : " + treeSetExemple);

    System.out.println("Premier élément (TreeSet) : " + treeSetExemple.first());
        System.out.println("Dernier élément (TreeSet) : " + treeSetExemple.last());
    }
}
