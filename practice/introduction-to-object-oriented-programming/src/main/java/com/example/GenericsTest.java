package com.example;

public class GenericsTest {

    public static void main(String[] args) {

        Integer[] a = { 100, 22, 58, 41, 6, 50 };

        Character[] c = { 'v', 'g', 'a', 'c', 'x', 'd', 't' };

        String[] s = { "Virat", "Rohit", "Abhinay", "Chandu", "Sam", "Bharat", "Kalam" };

        System.out.print("Sorted Integer array :  ");
        sort_generics(a);

        System.out.print("Sorted Character array : ");
        sort_generics(c);

        System.out.print("Sorted String array : ");
        sort_generics(s);

    }

    public static <T extends Comparable<T>> void sort_generics(T[] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length - 1; j++) {
                if (arr[j].compareTo(arr[j + 1]) > 0) {
                    T temp = arr[j + 1];
                    arr[j + 1] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        for (T i : arr) {
            System.out.print(i + ", ");
        }
        System.out.println();
    }
}
