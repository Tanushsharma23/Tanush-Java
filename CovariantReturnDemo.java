class Animal {
    Animal reproduce() {
        return new Animal();
    }

    void sound() {
        System.out.println("Generic animal sound");
    }

    // Overloaded method using different parameter types
    void feed(String food) {
        System.out.println("Feeding food: " + food);
    }

    void feed(String food, int grams) {
        System.out.println("Feeding " + grams + "g of " + food);
    }
}

class Dog extends Animal {
    @Override
    Dog reproduce() {
        return new Dog();
    }

    @Override
    void sound() {
        System.out.println("Woof!");
    }
}

public class CovariantReturnDemo {
    public static void main(String[] args) {
        Animal animalRef = new Dog();
        Animal offspringAsAnimal = animalRef.reproduce(); // Valid: Dog is an Animal
        offspringAsAnimal.sound();

        Dog dogRef = new Dog();
        Dog puppy = dogRef.reproduce(); // No cast needed thanks to covariant return type!
        puppy.sound();

        dogRef.feed("Kibble");
        dogRef.feed("Kibble", 250);
    }
}
