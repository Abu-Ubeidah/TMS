package Lesson_Seven;

public interface PrintablePosition {
    void printPosition();
}

class Director implements PrintablePosition {
    @Override
    public void printPosition() {
        System.out.println("Должность: Директор");
    }
}

class Worker implements PrintablePosition {
    @Override
    public void printPosition() {
        System.out.println("Должность: Рабочий");
    }
}

class Accountant implements PrintablePosition {
    @Override
    public void printPosition() {
        System.out.println("Должность: Бухгалтер");
    }
}

