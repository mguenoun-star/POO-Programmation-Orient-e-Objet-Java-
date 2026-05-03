public class Triangle extends Shapee {
    
     protected  final double hauteur;
     protected  final double basse;
     protected  final double a;
     protected  final double b;

     public  Triangle(String color , double  hauteur , double basse , double a , double  b){

        super(color);
        this.hauteur=hauteur;
        this.basse=basse;
        this.a=a;
        this.b=b;
     }

     @Override

    public  double calculateAire(){
        return hauteur*basse/2 ;
    }

     @Override
    public  double calculatePerimetre(){
        return a+b+basse;
    }

     @Override
    public void affiche(){
        super.affiche();
    }
    
}
