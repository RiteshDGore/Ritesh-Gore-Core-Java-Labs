package com.ritesh.lab6.ex3;

import java.util.HashMap;

public class Exercise3 {

    public static HashMap<Integer, Integer> getSquares(int[] numbers) {

        HashMap<Integer, Integer> squareMap = new HashMap<>();

        for (int num : numbers) {
            squareMap.put(num, num * num);
        }

        return squareMap;
    }

    public static void main(String[] args) {

        int[] numbers = {2, 3, 4, 5, 6};

        HashMap<Integer, Integer> result = getSquares(numbers);

        System.out.println("Number and its Square:");
        System.out.println(result);
    }
}