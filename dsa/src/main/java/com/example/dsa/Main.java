package com.example.dsa;

import com.example.dsa.array.ArrayEasy;

public class Main {
    public static void main(String[] args) {
        int[] a = {1,2,3,4,5};
//        int[] arrayReversed = ArrayReversed.reversed(a);
        new ArrayEasy().moveZeroes(new int[] {1,1,0,0,1,5,0});
//        int[] twoSum = TwoSum.betterTwoSum(new int[]{2,7,6,7}, 9);
//        System.out.println( new ArrayEasy().moveZeroes(new int[] {1,1,2,3,1,5,1}););
    }
}
