public class InverseArgs {
    public static void main(String[] args){

        // Affiche les arguments dans l'ordre inverse
        for(int i=args.length-1; i>=0; i--) {
            System.out.println(args[i]);
        }

        System.out.println("12345678");

        // Affiche les arguments eux-mêmes inversés
        for(int i=args.length-1; i>=0; i--) {
            String s = args[i];
            String rev = new StringBuilder(s).reverse().toString();
            System.out.println(rev);
        }
    }
}

