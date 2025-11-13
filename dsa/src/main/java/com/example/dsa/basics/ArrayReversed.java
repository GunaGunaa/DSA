package com.example.dsa.basics;

public class ArrayReversed {
    public static int[] reversed(int[] a) {
        int length = a.length;
        int[] result = new int[length];

        for (int i = 0; i < length; i++) {
            result[i] = a[length - 1 - i];
        }
        return result;
    }
}
