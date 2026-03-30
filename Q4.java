public class Q4 {
    public static void main (String args[]){
        int a=5;
        int b=10;
        int c=-15;
        System.out.println(max(a,b,c));
    }

    public static <T extends Comparable<T>> T max(T a, T b, T c) {
        if (a.compareTo(b) > 0 && a.compareTo(c) > 0) {
            return a;
        } else if (b.compareTo(a) > 0 && b.compareTo(c) > 0) {
            return b;
        } else {
            return c;
        }
    }

}


