import java.util.ArrayList;

public class WrapperAndAutoboxing {
    public static void main(String[] args) {
       
        int primitiveInt = 25;
        
        Integer boxedInt = primitiveInt;
        int unboxedInt = boxedInt;

        System.out.println("Primitive int : " + primitiveInt);
        System.out.println("Boxed Integer : " + boxedInt);
        System.out.println("Unboxed int   : " + unboxedInt);

        
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);

        
        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        double average = (double) sum / numbers.size();

        System.out.println("List elements : " + numbers);
        System.out.println("Sum           : " + sum);
        System.out.println("Average       : " + average);

     
        int parsedInt = Integer.parseInt("1234");
        double parsedDouble = Double.parseDouble("45.67");
        String intAsString = Integer.toString(789);

        System.out.println("Integer.parseInt(\"1234\")     : " + parsedInt);
        System.out.println("Double.parseDouble(\"45.67\")  : " + parsedDouble);
        System.out.println("Integer.toString(789)          : \"" + intAsString + "\"");
    }
}
