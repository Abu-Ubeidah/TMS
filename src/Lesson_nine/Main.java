package Lesson_nine;

public class Main {
    public static void main(String[] args) {
        Animal dog = new Dog();
        Animal tiger = new Tiger();
        Animal rabbit = new Rabbit();

        dog.voice();
        dog.eat("Meat");
        dog.eat("Grass");

        tiger.voice();
        tiger.eat("Meat");
        tiger.eat("Apple");

        rabbit.voice();
        rabbit.eat("Grass");
        rabbit.eat("Meat");
    }
}

