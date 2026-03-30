public class Q5 {
    public static void main(String[] args) {
        Pair<String, Integer> toswap = new Pair<>("One", 1);
        Pair<Integer,String> swapped = toswap.swap();
        System.out.println(swapped.getKey());
        System.out.println(swapped.getValue());

    }

}

class Pair<K,V>{
    private K key;
    private V value;

    public Pair(K key, V value){
        this.key = key;
        this.value= value;
    }
    public K getKey(){
        return key;
    }
    public V getValue(){
        return value;
    }

    public Pair<V,K> swap(){
        return new Pair<>(value,key);
    }
}