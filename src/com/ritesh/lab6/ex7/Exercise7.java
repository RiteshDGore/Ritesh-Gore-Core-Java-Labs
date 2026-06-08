package com.ritesh.lab6.ex7;

import java.util.ArrayList;
import java.util.Collections;

public class Exercise7 {

    public static int[] getSorted(int[] arr) {

        ArrayList<Integer> list = new ArrayList<>();

        for (int num : arr) {

            String str = String.valueOf(num);

            String reversed = new StringBuilder(str).reverse().toString();

            list.add(Integer.parseInt(reversed));
        }

        Collections.sort(list);

        int[] result = new int[list.size()];

        for (int i = 0; i < list.size(); i++) {
            result[i] = list.get(i);
        }

        return result;
    }

    public static void main(String[] args) {

        int[] arr = {12, 45, 87, 21};

        int[] sortedArray = getSorted(arr);

        System.out.println("Sorted Reversed Numbers:");

        for (int num : sortedArray) {
            System.out.print(num + " ");
        }
    }
}