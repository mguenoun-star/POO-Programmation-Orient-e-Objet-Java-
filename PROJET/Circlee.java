

public class  Circlee extends  Shapee {
 
public final double rayon;

     public  Circlee(double rayon){
        this.rayon=rayon;
     }
   @Override
    public double area() {
        return Math.PI * this.rayon * this.rayon;
    }

   @Override
    public double perimeter() {
        return 2 * Math.PI * this.rayon;
    }
    @Override
    public void draw(){
        System.out.println("dessin un circle ");
    }
    
    
}
