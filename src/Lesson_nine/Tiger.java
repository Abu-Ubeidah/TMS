package Lesson_nine;

public class Tiger extends Animal {
    @Override
    public void voice() {
        System.out.println("Тигр рычит: Р-р-р-р!");
    }

    @Override
    public void eat(String food) {
        if ("Meat".equalsIgnoreCase(food)) {
            System.out.println("Тигр с удовольствием ест мясо.");
        } else {
            System.out.println("Тигр недоволен и отказывается есть " + food + ".");
        }
    }
}
