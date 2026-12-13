class Box<T> {
    private T value;

    public Box(T value) {
        this.value = value;
    }

    public void setValue(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }
}

public class GenericStorage {
    public static void main(String[] args) {
        Box<Integer> intBox = new Box<>(100);
        Box<String> strBox = new Box<>("Hello Generics");
        Box<Double> dblBox = new Box<>(99.95);

        System.out.println("Integer Box: " + intBox.getValue());
        System.out.println("String Box : " + strBox.getValue());
        System.out.println("Double Box : " + dblBox.getValue());

        intBox.setValue(250);
        System.out.println("Updated Integer Box: " + intBox.getValue());
    }
}
