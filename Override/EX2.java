public class EX2 {
    public static void main(String[] args) {
         Point P = new Point(2,4); 

      // le polymorphisem 
      
      Point pc = new Pointcol(6, 0, "red");
    
      
   pc.displayInfo();

      P.displayInfo(P);
      pc.displayInfo(pc);
    }
}
