public class B {

    public static int nbB = 0;
    public String n;

    public B(String n){
        this.n = n;
        nbB++;
    }

    public String toString(){
        return "[" + n + "]";
    }

    public static void nbCons(){
        System.out.println("nb type B :" + nbB);
    }
}

