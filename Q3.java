public class Q3 {
    public static void main(String[] args) {
        Integer[] arr = {1,2,3};
        printArray(arr);
    }

    public static <T> void printArray(T[] array){
        for (int i=0; i<array.length; i++){
            System.out.println(array[i]);
        }
    }
}

