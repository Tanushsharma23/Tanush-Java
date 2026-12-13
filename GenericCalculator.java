class Calculator<T extends Number> {
    private T num1;
    private T num2;

    public Calculator(T num1, T num2) {
        this.num1 = num1;
        this.num2 = num2;
    }

    public void performOperations() {
        double a = num1.doubleValue();
        double b = num2.doubleValue();

        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + (a * b));

        if (b == 0) {
            System.out.println("Division: Error! Cannot divide by zero.");
        } else {
            System.out.println("Division: " + (a / b));
        }
    }
}

public class GenericCalculator {
    public static void main(String[] args) {
        System.out.println("--- Integer Operations ---");
        Calculator<Integer> intCalc = new Calculator<>(20, 4);
        intCalc.performOperations();

        System.out.println("\n--- Double Operations (Division by Zero Check) ---");
        Calculator<Double> doubleCalc = new Calculator<>(15.5, 0.0);
        doubleCalc.performOperations();
    }
}
