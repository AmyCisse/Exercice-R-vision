public class PointR2 {

    public double x;
    public double y;

    // (a) Constructeur qui crée le point (0,0)
    public PointR2() {
        this.x = 0;
        this.y = 0;
    }

    // (b) Constructeur qui crée le point (a,b)
    public PointR2(double a, double b) {
        this.x = a;
        this.y = b;
    }

    // (c) Distance euclidienne entre this et p
    public double distance(PointR2 p) {
        double dx = this.x - p.x;
        double dy = this.y - p.y;
        return Math.sqrt(dx*dx + dy*dy);
    }

    // (d) Test d’égalité
    public boolean equals(Object o) {
        if (!(o instanceof PointR2)) return false;
        PointR2 p = (PointR2) o;
        return this.x == p.x && this.y == p.y;
    }

    // (e) Représentation en texte
    public String toString() {
        return "(" + x + "," + y + ")";
    }
    public static void main(String[] args) {
        PointR2 p1 = new PointR2(2, 3);
        PointR2 p2 = new PointR2(5, 7);
        System.out.println("Point 1 : " + p1);
        System.out.println("Point 2 : " + p2);
        System.out.println("Distance entre p1 et p2 : " + p1.distance(p2));
        System.out.println("p1 == p2 ? " + p1.equals(p2));
}
}


