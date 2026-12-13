import java.util.Scanner;

public class homework4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Выберие задание: ");

        int choice = sc.nextInt();
        switch(choice){
            case 1 -> task1();
            case 2 -> task2();
            case 3 -> task3();
            case 4 -> task4();
            case 5 -> task5();
            case 6 -> task6();
        }
    }
    public static void task1() {
        int[] numbers = {10, 20, 30, 40, 50};


        System.out.println("Прямой порядок:");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }

        System.out.println();

        System.out.println("Обратный порядок:");
        for (int i = numbers.length - 1; i >= 0; i--) {
            System.out.print(numbers[i] + " ");
        }
    }

    public static void task2() {
        int[] numbers = {10, 20, 30, 40, 50};

        int min = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] < min) {
                min = numbers[i];
            }
        }
        System.out.println("Минимальный элемент:");
        System.out.println(min);

        System.out.println();

        int max = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }
        System.out.println("Максимальный элемент:");
        System.out.println(max);
    }


    public static void task3() {
        int[] numbers = {10, 20, 30, 40, 50};

        int minIndex = 0;
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] < numbers[minIndex]) {
                minIndex = i;
            }
        }
        System.out.println("Индекс минимального элемента:");
        System.out.println(minIndex);

        System.out.println();

        int maxIndex = 0;
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > numbers[maxIndex]) {
                maxIndex = i;
            }
        }
        System.out.println("Индекс максимального элемента:");
        System.out.println(maxIndex);
    }


    public static void task4() {
        int[] numbers = {10, 0, 30, 0, 50};

        int zeroCount = 0;
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == 0) {
                zeroCount++;
            }
        }

        if (zeroCount == 0) {
            System.out.println("Нулевых элементов нет");
        } else {
            System.out.println("Количество нулевых элементов:");
            System.out.println(zeroCount);
        }
    }


    public static void task5() {
        int[] numbers = {10, 20, 30, 40, 50};

        for (int i = 0; i < numbers.length / 2; i++) {
            int temp = numbers[i];
            numbers[i] = numbers[numbers.length - 1 - i];
            numbers[numbers.length - 1 - i] = temp;
        }

        System.out.println("Массив после перестановки:");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }
        System.out.println();
    }


    public static void task6() {
        int[] numbers = {10, 20, 30, 40, 50};

        boolean isIncreasing = true;
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] <= numbers[i - 1]) {
                isIncreasing = false;
                break;
            }
        }

        if (isIncreasing) {
            System.out.println("Массив является возрастающей последовательностью");
        } else {
            System.out.println("Массив не является возрастающей последовательностью");
        }
    }



}
