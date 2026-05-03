public class Rectangle extends Shape {

    final double largeur ;
    final double longeur ;

    public Rectangle(String color , double largeur , double longeur){
        super(color);
        this.longeur=longeur;
        this.largeur=largeur;
    }

    @Override

    public  double calculateAire(){
        return longeur*largeur ;
    }
  
    @Override
    public  double calculatePerimetre(){
        return 2 * (longeur+largeur) ;
    }
    
     @Override
    public void affiche(){
        super.affiche();
    }
    
}
