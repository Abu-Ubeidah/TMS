import java.util.Random;
import java.util.Scanner;

public class Homework {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Выберите задание: ");

        int choice = sc.nextInt();
        switch (choice) {
            case 1 -> task1();
            case 2 -> task2();
        }
    }

    public static void task1() {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int[][] numbers = new int[3][3];

        System.out.println("Исходный массив:");
        for (int i = 0; i < numbers.length; i++) {
            for (int j = 0; j < numbers[i].length; j++) {
                numbers[i][j] = random.nextInt(1, 10);
                System.out.print(numbers[i][j] + " ");
            }
            System.out.println();
        }

        System.out.print("Введите число для прибавления: ");
        int add = sc.nextInt();

        int sum = 0;
        System.out.println("Обновлённый массив:");
        for (int i = 0; i < numbers.length; i++) {
            for (int j = 0; j < numbers[i].length; j++) {
                numbers[i][j] += add;
                sum += numbers[i][j];
                System.out.print(numbers[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("Сумма всех элементов:");
        System.out.println(sum);
    }

    public static void task2() {
        String[][] board = new String[8][8];

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if ((i + j) % 2 == 0) {
                    board[i][j] = "W";
                } else {
                    board[i][j] = "B";
                }
                System.out.print(board[i][j] + " ");
            }

            
            System.out.println();
        }








    }
}
