package ru.otus.java.basic.homeworks.homework3;

import java.util.Scanner;

public class Homework3 {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Для выхода нажмите 6");
        // В теле цикла удобнее использвать case, но мы его еще не изучили.
        while (true) {

            System.out.println("Введите номер метода: ");
            int result = scanner.nextInt();
            if (result == 1) {
                greetings();
            }
            if (result == 2) {
                int a = (int) (Math.random() * 19) - 9;
                int b = (int) (Math.random() * 19) - 9;
                int c = (int) (Math.random() * 19) - 9;
                checkSign(a, b, c);
            }
            if (result == 3) {
                selectColor();
            }
            if (result == 4) {
                compareNumbers();
            }
            if (result == 5) {
                int initValue = (int) (Math.random() * 10);
                int delta = (int) (Math.random() * 10);
                int i = (int) (Math.random() * 2);
                boolean increment = true;
                if (i == 1) {
                    increment = false;
                }
                addOrSubtractAndPrint(initValue, delta, increment);
            }
            if (result == 6) {
                break;
            }
        }
    }

    public static void greetings() {
        System.out.println("Hello\nWorld\nfrom\nJava");
    }

    public static void checkSign(int a, int b, int c) {
        int sum = a + b + c;
        if (sum >= 0) {
            System.out.println("Сумма положительная");
        } else {
            System.out.println("Сумма отрицательная");
        }
    }

    public static void selectColor() {
        // В данном методе уместнее использовать оператор else-if, но считаем, что мы его пока не изучили)
        /*
        if (data <= 10) {
            System.out.println("Красный");
        } else if (data <= 20) {
            System.out.println("Желтый");
        } else {
            System.out.println("Зеленый");
        }
        */
        int data = 42;
        if (data <= 10) {
            System.out.println("Красный");
        }
        if (data > 10 && data <=20) {
            System.out.println("Желтый");
        }
        if (data > 20) {
            System.out.println("Зеленый");
        }
    }

    public static void compareNumbers() {
        int a = 2;
        int b = 3;
        if(a >= b) {
            System.out.println("a >= b");
        } else {
            System.out.println("a < b");
        }
    }

    public static void addOrSubtractAndPrint(int iniValue, int delta, boolean increment) {
        if (increment) {
            System.out.println(iniValue + delta);
        } else {
            System.out.println(iniValue - delta);
        }
    }
}
