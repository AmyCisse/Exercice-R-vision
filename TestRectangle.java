public class TestRectangle {
    public static void main(String[] args) {

        PointR2 p1 = new PointR2(1,2);
        PointR2 p2 = new PointR2(4,7);

        Rectangle r = new Rectangle(p1,p2);

        System.out.println(r.longueur());   // 3
        System.out.println(r.hauteur());    // 5
        System.out.println(r.perimetre());  // 16
        System.out.println(r.surface());    // 15

        System.out.println(r.contient(new PointR2(2,3))); // true
        System.out.println(r.contient(new PointR2(10,10))); // false

        System.out.println(r.symetrique());
    }
}

