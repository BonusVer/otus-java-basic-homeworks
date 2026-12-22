package ru.otus.java.basic.homeworks.homework5;

import java.util.Arrays;

public class Homework5 {
    static void main(String[] args) {

        System.out.println("Вызов 1-го метода из ДЗ");
        printRepeatStr(2, "Java is the best!");
        System.out.println("*************");

        System.out.println("Вызов 2-го метода из ДЗ");
        printSumMoreFive(new int[] {1, 9, 4, 6, 5, 8});
        System.out.println("*************");

        System.out.println("Вызов 3-го метода из ДЗ");
        int[] array = new int[10];
        System.out.println("Array before filling: " + Arrays.toString(array));
        fillArr(8, array);
        System.out.println("*************");

        System.out.println("Вызов 4-го метода из ДЗ (используем массив из предыдущего вызова)");
        System.out.println("Array before increasing: " + Arrays.toString(array));
        increaseArray(2, array);
        System.out.println("*************");

        System.out.println("Вызов 5-го метода из ДЗ");
        int[] arrayA = new int[] {10, 2, 3, 9};
        int[] arrayB = new int[] {1, 2, 3, 4};
        int[] arrayC = new int[] {18, 4, 6, 7};
        whichHalfMore(arrayA);
        whichHalfMore(arrayB);
        whichHalfMore(arrayC);
    }

    public static void  printRepeatStr(int n, String str) {
        for (int i = 0; i < n; i++) {
            System.out.println(str);
        }
    }

    public static void printSumMoreFive(int[] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 5) {
                sum += arr[i];
            }
        }
        System.out.println("Sum more five: " + sum);
    }

    public static void fillArr(int a, int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            arr[i] = a;
        }
        System.out.println("Array after filling: " + Arrays.toString(arr));
    }

    public static void increaseArray(int a, int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            arr[i] += a;
        }
        System.out.println("Array after increasing: " + Arrays.toString(arr));
    }

    public static void whichHalfMore(int[] arr) {
        int sumLeft = 0;
        int sumRight = 0;
        for (int i = 0; i < arr.length/2; i++) {
            sumLeft += arr[i];
        }
        for (int i = arr.length/2; i < arr.length; i++) {
            sumRight += arr[i];
        }
        if (sumLeft > sumRight) {
            System.out.println("Sum left side is more (" + sumLeft + " > " + sumRight + ")");
        } else if (sumLeft < sumRight) {
            System.out.println("Sum right side is more (" + sumLeft + " < " + sumRight + ")");
        } else {
            System.out.println("Sum both sides is equivalent (" + sumLeft + " == " + sumRight + ")");
        }
    }

}
