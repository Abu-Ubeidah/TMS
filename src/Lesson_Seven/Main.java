package Lesson_Seven;

public class Main {
    public static void main(String[] args) {
        PrintablePosition director = new Director();
        PrintablePosition worker = new Worker();
        PrintablePosition accountant = new Accountant();
        System.out.println("Задача 1: ");
        director.printPosition();
        worker.printPosition();
        accountant.printPosition();

        Figure[] figures = new Figure[5];
        figures[0] = new Triangle(3, 4, 5);
        figures[1] = new Rectangle(4, 6);
        figures[2] = new Circle(5);
        figures[3] = new Rectangle(2, 3);
        figures[4] = new Triangle(5, 5, 6);

        double totalPerimeter = 0;
        for (Figure figure : figures) {
            totalPerimeter += figure.getPerimeter();
        }

        System.out.println("\nЗадача 2: \nСумма периметров всех фигур: " + totalPerimeter);
    }
}
