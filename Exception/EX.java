
public class EX{
public static void main(String[] args) {
 
   try {
      int i = Integer.parseInt(args[0]);
      int j = Integer.parseInt(args[1]);
      System.out.println(" the result is "+ i/j);
   }catch(Exception e ){
   System.out.println(e);
   }

   

//   int number = 10;
//   System.out.println("the number is " +number);
}
}