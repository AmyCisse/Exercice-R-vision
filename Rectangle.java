public class Rectangle {

    public PointR2 ext1;
    public PointR2 ext2;

    // (b) Rectangle réduit à un point (origine)
    public Rectangle() {
        this.ext1 = new PointR2(0,0);
        this.ext2 = new PointR2(0,0);
    }

    // (a) Rectangle défini par deux coins
    public Rectangle(PointR2 p, PointR2 q) {
        this.ext1 = p;
        this.ext2 = q;
    }

    // (c) Rectangle défini par un coin inférieur gauche, longueur et hauteur
    public Rectangle(PointR2 cig, double l, double h) {
        this.ext1 = cig;
        this.ext2 = new PointR2(cig.x + l, cig.y + h);
    }

    // (d) Longueur = différence en x
    public double longueur() {
        return Math.abs(ext2.x - ext1.x);
    }

    // (e) Hauteur = différence en y
    public double hauteur() {
        return Math.abs(ext2.y - ext1.y);
    }

    // (f) Périmètre
    public double perimetre() {
        return 2 * (longueur() + hauteur());
    }

    // (g) Surface
    public double surface() {
        return longueur() * hauteur();
    }

    // (h) Test si un point est à l'intérieur
    public boolean contient(PointR2 p) {
        double xmin = Math.min(ext1.x, ext2.x);
        double xmax = Math.max(ext1.x, ext2.x);
        double ymin = Math.min(ext1.y, ext2.y);
        double ymax = Math.max(ext1.y, ext2.y);

        return p.x >= xmin && p.x <= xmax && p.y >= ymin && p.y <= ymax;
    }

    // (i) Symétrie par rapport à la diagonale y=x
    public Rectangle symetrique() {
        PointR2 p1 = new PointR2(ext1.y, ext1.x);
        PointR2 p2 = new PointR2(ext2.y, ext2.x);
        return new Rectangle(p1, p2);
    }

    // Optionnel : pour affichage
    public String toString() {
        return "Rectangle[" + ext1 + " , " + ext2 + "]";
    }
}

