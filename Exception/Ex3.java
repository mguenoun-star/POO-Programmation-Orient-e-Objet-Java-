 
public class Ex3 {
    public static void main(String[] args) {

      try {
       int i=Integer.parseInt(args[0]);
       if(i<0){
        throw new PersonalEx("the number is negative ");
       }
      } catch (PersonalEx e){
        System.out.println( e.getMessage());
      }  
    }
}
