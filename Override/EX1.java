

public class EX1 {
    public static void main(String[] args) {
      Point P = new Point(2,4); 

      // le polymorphisem 
      
      Point pc = new Pointcol(0, 0, "red");
    

      P.displayInfo();
      pc.displayInfo();

    }
}
