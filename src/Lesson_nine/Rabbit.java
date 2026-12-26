package Lesson_nine;

public class Rabbit extends Animal {
    @Override
    public void voice() {
        System.out.println("Кролик тихо фыркает.");
    }

    @Override
    public void eat(String food) {
        if ("Grass".equalsIgnoreCase(food)) {
            System.out.println("Кролик любит есть травку.");
        } else {
            System.out.println("Кролик недоволен, он не ест " + food + ".");
        }
    }
}

