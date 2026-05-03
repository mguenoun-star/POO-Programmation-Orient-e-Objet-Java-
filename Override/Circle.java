

public class Circle extends Shape {

    protected final double  rayon ;

    public Circle(String color , double rayon){

        super(color);
        this.rayon=rayon;
    }

    @Override

    public  double calculateAire(){
        return Math.PI * rayon * rayon;
    }

    @Override
    public double calculatePerimetre() {
        return 2 * Math.PI * rayon;
    }

    @Override
    public void affiche(){
        super.affiche();
    }
    
}
