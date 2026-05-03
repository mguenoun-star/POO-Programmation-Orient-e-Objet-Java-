public class Ex4 {
    public static void main(String[] args) {
        try {
            int i = Integer.parseInt(args[0]);
            int j = Integer.parseInt(args[1]);

            System.out.println("THE RESOULT IS :" +i/j);
        } catch (ArithmeticException e) {
            System.out.println("the j must be !=0");
        }catch(NumberFormatException e){
            System.out.println("the input  must be integer ");
        }
    }
}
