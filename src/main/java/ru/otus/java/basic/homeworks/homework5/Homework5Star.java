package ru.otus.java.basic.homeworks.homework5;

import java.util.Arrays;
//При выполнеии данного ДЗ ни одна ИИ не пострадала (не была использована)))
public class Homework5Star {
    static void main() {
        int[] arrA = new int[] {1, 2, 3};
        int[] arrB = new int[] {2, 2};
        int[] arrC = new int[] {1, 1, 1, 1, 1};
        System.out.println("Вызов 1-го метода из ДЗ");
        sumArrays(arrA, arrB, arrC);
        System.out.println("*************");

        int [] arr1 = new int[] {1, 1, 1, 1, 1, 5};
        int [] arr2 = new int[] {5, 3, 4, -2};
        int [] arr3 = new int[] {7, 2, 2, 2};
        int [] arr4 = new int[] {9, 4};
        System.out.println("Вызов 2-го метода из ДЗ");
        isPointInArr(arr1);
        isPointInArr(arr2);
        isPointInArr(arr3);
        isPointInArr(arr4);
        System.out.println("*************");

        int [] arr5 = new int[] {1, 2, 3, 4, 5};
        int [] arr6 = new int[] {23, 13, 9, 5, 1};
        System.out.println("Вызов 3-го метода из ДЗ");
        isOrderedArr(arr5, false);
        isOrderedArr(arr6, true);
        isOrderedArr(arr6, false);
        System.out.println("*************");

        int [] arr7 = new int[] {2, 5, -2, 4, -1, -8};
        reverseArr(arr7);
    }

    public static void sumArrays(int[] arrA, int[] arrB, int[] arrC) {
        //Эквивалент int maxLength = Math.Max(arrA, (Math.max(arrB, arrC)); но до этого допер уже после решения задачи, так что оставил так...
        int[] arrLengths = new int[] {arrA.length, arrB.length, arrC.length};
        Arrays.sort(arrLengths);
        int[] arrR = new int[arrLengths[arrLengths.length-1]];
        for (int i = 0; i < arrLengths[arrLengths.length-1]; i++) {
            if (arrA.length > i) {
                arrR[i] += arrA[i];
            }
            if (arrB.length > i) {
                arrR[i] += arrB[i];
            }
            if (arrC.length > i) {
                arrR[i] += arrC[i];
            }
        }
        System.out.println(Arrays.toString(arrR));
    }

    public static void isPointInArr(int [] arr) {
        int left = 0;
        int right = 0;
        for (int i = 0; i <= arr.length-1; i++) {
            left += arr[i];
            for (int j = i+1; j < arr.length; j++) {
                right += arr[j];
            }
            if (left == right) {
                System.out.println("Array has a point");
                break;
            }
            right = 0;
        }
        if (left!=right) System.out.println("Array hasn't a point");
    }

    public static void isOrderedArr(int[] arr, boolean desc) {
        if (desc){
            for (int i = 0; i < arr.length-1; i++) {
                if (arr[i] >= arr[i+1]) {
                    if (i == arr.length-2) {
                        System.out.println("Array is order in desc");
                    }
                } else {
                    System.out.println("Array isn't ordered");
                    break;
                }
            }
        } else {
            for (int i = 0; i < arr.length-1; i++) {
                if (arr[i] <= arr[i+1]) {
                    if (i == arr.length-2) {
                        System.out.println("Array is order in asc");
                    }
                } else {
                    System.out.println("Array isn't ordered");
                    break;
                }
            }
        }
    }

    public static void reverseArr(int [] arr) {
        int temp;
        for (int i = 0; i < arr.length/2; i++) {
            temp = arr[i];
            arr[i] = arr[arr.length-i-1];
            arr[arr.length-i-1] = temp;
        }
        System.out.println(Arrays.toString(arr));
    }
}
