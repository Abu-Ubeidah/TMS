import java.util.Scanner;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        task4();




    }
    public static void task1() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите число: ");
        int a = sc.nextInt();
        if (a % 2 == 0) {
            System.out.println("Число четное");
        } else {
            System.out.println("Число нечетное");
        }
    }
    public static void task2(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите температуру: ");
        int t = sc.nextInt();
        if (t < -60 || t > 60) {
            System.out.println("Ошибка! Вы ввели некорректную температуру.");
        } else if (t > -5){
            System.out.println("Warm");
        } else if (-5 >= t && t > -20){
            System.out.println("Normal");
        } else if (-20 >= t){
            System.out.println("Cold");
        }
    }



    public static void task3(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите число: ");
        int a = sc.nextInt();
        if (a >= 10 || a <= 20) System.out.println("Квадрат вашего числа: " + a * a);
    }
    public static void task4(){
        int seven = 0;
        while(seven < 98){
            seven +=7;
            System.out.print(seven + " ");

        }
    }


}
