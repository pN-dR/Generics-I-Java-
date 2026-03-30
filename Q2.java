public class Q2 {
    public static void main(String[] args) {
        Box<Integer> intBox = new Box<>(10);
        System.out.println(intBox.getDimensions());
        intBox.setDimensions(20);
        System.out.println(intBox.getDimensions());

        Box<String> strBox = new Box<>("Hello");
        System.out.println(strBox.getDimensions());
    }
}

class Box<T> {
    private T dimensions;

    public Box(T dimensions) {
        this.dimensions = dimensions;
    }

    public T getDimensions() {
        return dimensions;
    }

    public void setDimensions(T dimensions) {
        this.dimensions = dimensions;
    }
}