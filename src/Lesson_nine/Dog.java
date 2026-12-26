package Lesson_nine;

public class Dog extends Animal {
    @Override
    public void voice() {
        System.out.println("Собака гавкает: Гав-гав!");
    }

    @Override
    public void eat(String food) {
        if ("Meat".equalsIgnoreCase(food)) {
            System.out.println("Собака с удовольствием ест мясо.");
        } else {
            System.out.println("Собака недовольна, она не хочет есть " + food + ".");
        }
    }
}

