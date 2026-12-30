package ru.otus.java.basic.homeworks.homework7;

public class Homework7 {
    static void main() {
        int[][] arr2d = {
                {22, 1, 2, 3, 4},
                {5, 6, 7, 8, 9},
                {18, -1, -2, -3, -4},
                {-5, -6, -7, -8, -9},
                {-9, -5, 22, 2, 9}
        };

        int[][] arr2d2 = {
                {22, 1, 2, 3, 4},
                {5, 6, 7, 8, 9},
                {18, -1, -2, -3, -4},
                {-5, -6, -7, -8, -9},
                {-9, -5, 22, 2, 9}
        };
        int[][] arr2d3 = {
                {22, 1, 2, 3, 4}
        };
        int[][] arr2d4 = {
                {1, 3, 5, 7},
                {4, 5, 4, 2},
                {6, 7, 5, 1},
                {1, 2, 3, 4},
                {3, 5, 6, 8}
        };

        System.out.println("Выполнение задания №1");
        System.out.println("Сумма подожительных элементов = " +
                sumOfPositiveElements(arr2d));
        System.out.println("###");
        System.out.println("Выполнение задания №2");
        drawRect(5);
        System.out.println("###");
        System.out.println("Выполнение задания №3");
        diagonalToZero(arr2d4);
        System.out.println("###");
        System.out.println("Выполнение задания №4");
        System.out.println("Максимальный элемент в массиве = " + findMax(arr2d));
        System.out.println("###");
        System.out.println("Выполнение задания №5");
        System.out.println("Сумма 2-й строки массива = " + sumSecondRaw(arr2d2));
        //Поведение метода при отсутствующей второй строке
        System.out.println("Вывод метода = " + sumSecondRaw(arr2d3));
    }


    public static int sumOfPositiveElements(int[][] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {

            for (int j = 0; j < arr[i].length; j++) {
                if (arr[i][j] > 0) {
                    sum += arr[i][j];
                }
            }
        }
        return sum;
    }

    public static void drawRect(int size) {
        char[][] arr = new char[size][size];
        /*
        //Можно использовать более короткий статический метод из касса Arrays
        for (int i = 0; i < arr.length; i++) {
            Arrays.fill(arr[i], '*');
        }
        */
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                arr[i][j] = '*';
            }
        }
        for (int y = 0; y < arr.length; y++) {
            for (int x = 0; x < arr[y].length; x++) {
                System.out.print(arr[y][x] + "  ");
            }
            System.out.println();
        }
    }

    public static void diagonalToZero(int[][] arr) {
        for (int i = 0; i < arr.length; i++) {
            if (i < arr[i].length) {
            arr[i][i] = 0;
            }
           // arr[i][arr.length - 1 - i] = 0;

        }
        for (int y = 0; y < arr.length; y++) {
            for (int x = 0; x < arr[y].length; x++) {
                    System.out.print("%3d".formatted(arr[y][x]));
                }
            System.out.println();
        }
    }

    public static int findMax (int[][] arr) {
        int max = Integer.MIN_VALUE;
        int maxInRow = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (maxInRow < arr[i][j]) {
                    maxInRow = arr[i][j];
                }
            }
            max = Math.max(max, maxInRow);
        }
        return max;
    }

    public static int sumSecondRaw(int[][] arr) {
        if (arr.length < 2) {
            return -1;
        }
        int sum = 0;
        for (int i = 0; i < arr[1].length; i++) {

            sum += arr[1][i];
        }
        return sum;
    }
}
