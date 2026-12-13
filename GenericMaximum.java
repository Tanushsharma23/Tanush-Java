public class GenericMaximum {

    public static <T extends Comparable<T>> T findMaximum(T a, T b, T c) {
        T max = a;
        if (b.compareTo(max) > 0) {
            max = b;
        }
        if (c.compareTo(max) > 0) {
            max = c;
        }
        return max;
    }

    public static void main(String[] args) {
        System.out.println("Max Integer: " + findMaximum(15, 42, 27));
        System.out.println("Max Double : " + findMaximum(12.5, 8.9, 19.3));
        System.out.println("Max String : " + findMaximum("Apple", "Mango", "Banana"));
    }
}
