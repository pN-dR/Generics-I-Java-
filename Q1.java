public class Q1 {
    public static void main(String[] args) {
        Integer[] intArr = {10, 20, 30};
        System.out.println(getFirst(intArr));

        String[] strArr = {"apple", "banana"};
        System.out.println(getFirst(strArr));
    }

    public static <T> T getFirst(T[] arr) {
        return arr[0];
    }
}