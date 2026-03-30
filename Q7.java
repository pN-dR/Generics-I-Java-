import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class Q7 {
    public static void main(String[] args) {
        List<Integer> list = List.of(1,2,3);
        Predicate<Integer> predicate = n -> n > 1;
        List<Integer> filtered = filter(list,predicate);
        System.out.println(filtered);
    }

    public static <T> List<T> filter(List<T> list, Predicate<T> condition){
        List<T> result = new ArrayList<>();
        for (int i = 0; i<list.size(); i++){
            if (condition.test(list.get(i))){
                result.add(list.get(i));
            }
        }
        return result;
    }

}
