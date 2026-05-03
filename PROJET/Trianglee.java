public class Trianglee extends Shapee {
    private final double base, hauteur, cote1, cote2;

    public Trianglee(double base, double hauteur, double cote1, double cote2) {
        this.base = base;
        this.hauteur = hauteur;
        this.cote1 = cote1;
        this.cote2 = cote2;
    }

    @Override
    public double area() { return (base * hauteur) / 2; }

    @Override
    public double perimeter() { return base + cote1 + cote2; }

    @Override
    public void draw() { System.out.println("Dessin d'un Triangle"); }
}