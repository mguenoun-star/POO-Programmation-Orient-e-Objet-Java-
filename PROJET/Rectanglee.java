
    public class Rectanglee extends Shapee {
    private final double largeur, hauteur;

    public Rectanglee(double largeur, double hauteur) {
        this.largeur = largeur;
        this.hauteur = hauteur;
    }

    @Override
    public double area() { return largeur * hauteur; }

    @Override
    public double perimeter() { return 2 * (largeur + hauteur); }

    @Override
    public void draw(){ System.out.println("Dessin d'un Rectangle"); }
}

