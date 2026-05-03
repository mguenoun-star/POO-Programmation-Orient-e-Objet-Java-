
public class EX3 {
    public static void main(String[] args) {
        
        Shape circle = new Circle("red" , 5);
        Shape rectangle = new  Rectangle("blue" , 4 , 8);
        Shape triangle = new  Triangle("green" , 4 ,7 ,8 , 9);

        circle.affiche();
        rectangle.affiche();
        triangle.affiche();
    }
}
