import java.util.*;

public class Q6 {
    public static void main(String[] args) {
        List<Double> src = List.of(1.0,2.0,3.0);
        List<Number> dest = new ArrayList<>();
        copy(src, dest);
        System.out.println(dest);
    }

    public static void copy(List<? extends Number> src, List<? super Number> dest){
        for (Number n : src){
            dest.add(n);
        }
    }

}
