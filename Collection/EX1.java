import java.util.Arrays;

public class EX1 {

   public void parcourir(int tab[]){
    for (int i = 0; i < tab.length; i++) {
      System.out.print(tab[i] +"");  
    }
    System.out.println("");
   }

    public static int[] tabcopy(int tab[]) {
       int[] copy = new int[tab.length];
       System.arraycopy(tab, 0, copy, 0, tab.length);
        
       return copy;
       
    }

    public static int[] trier(int tab[]) {
        Arrays.sort(tab);
        return tab;
    }

    public static void recherche(int tab[], int x) {
        int val = Arrays.binarySearch(tab, x);
        if (val >= 0) {
            System.out.println("The value " + x + " exists at index: " + val);
        } else {
            System.out.println("The value " + x + " DOES NOT EXIST.");
        }
    }

    public static void main(String[] args) {
        int tab[] = new int[10];

        for (int i = 0; i < 10; i++) {
            tab[i] = (int) (Math.random() * 100);
        }

        System.out.println("Original:");
        parcourir(tab);

        int[] copy = tabcopy(tab);
        System.out.println("the copy :");
        parcourir(copy);
        trier(tab);
        System.out.println("Sorted:");
        parcourir(tab);

            recherche(tab, 23);

          System.out.println(  Arrays.toString(tab));
        
    }
}