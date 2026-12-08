class A {
    void show(Object x) {
        System.out.println("A-Object");
    }
}

class B extends A {
    @Override
    void show(Object x) {
        System.out.println("B-Object");
    }

    void show(String x) {
        System.out.println("B-String");
    }
}

public class OverloadVsOverrideDemo {
    public static void main(String[] args) {
        A a = new B();

        String s = "Hello";
        Object obj = "World";

        a.show(s);        
        a.show(obj);      
        a.show(null);     
        B b = new B();
        b.show(s);        
        b.show(obj);     
        b.show(null);     
    }
}
