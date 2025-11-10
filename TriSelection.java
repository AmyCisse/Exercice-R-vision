public class TriSelection {

    public static int positionMin(int[] t, int start){
        int pos = start;
        for(int i=start+1; i<t.length; i++){
            if(t[i] < t[pos]) pos = i;
        }
        return pos;
    }

    public static void triSelection(int[] t){
        for(int i=0; i<t.length; i++){
            int p = positionMin(t, i);
            int tmp = t[i];
            t[i] = t[p];
            t[p] = tmp;
        }
    }

    public static void affiche(int[] t){
        for(int x : t) System.out.print(x+" ");
        System.out.println();
    }

    public static void main(String[] args){
        int[] t = {5,2,9,1,7};
        triSelection(t);
        affiche(t);
    }
}

