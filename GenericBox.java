class Box<T> {
    private T value;

    public void setValue(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }
}

public class GenericBox {
    public static void main(String[] args) {
        Box<Integer> intBox = new Box<>();
        intBox.setValue(42);

        Box<String> strBox = new Box<>();
        strBox.setValue("Hello Java Generics");

        Box<Double> doubleBox = new Box<>();
        doubleBox.setValue(99.95);

        System.out.println("Integer Box: " + intBox.getValue());
        System.out.println("String Box: " + strBox.getValue());
        System.out.println("Double Box: " + doubleBox.getValue());
    }
}
