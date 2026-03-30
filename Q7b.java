import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
public class Q7b {
    public static void main(String[] args) {
        List<String> lister = List.of("A","B","C");
        Predicate<String> predicate = n -> n.compareTo("C") > 0;
        List<String> filtered = filterByCondition(lister, predicate);
        System.out.println(filtered);
    }
    public static <T> List<T> filterByCondition(List<T> list, Predicate<T> condition){
        List<T> result = new ArrayList<>();
        for (int k = 0; k < list.size(); k++){
            if (condition.test(list.get(k))){
                result.add(list.get(k));
            }
        }
        return result;
    }

}
