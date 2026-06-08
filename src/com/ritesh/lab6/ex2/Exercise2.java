package com.ritesh.lab6.ex2;

import java.util.HashMap;

public class Exercise2 {

    public static HashMap<Character, Integer> countChars(char[] arr) {

        HashMap<Character, Integer> countMap = new HashMap<>();

        for (char ch : arr) {
            if (countMap.containsKey(ch)) {
                countMap.put(ch, countMap.get(ch) + 1);
            } else {
                countMap.put(ch, 1);
            }
        }

        return countMap;
    }

    public static void main(String[] args) {

        char[] chars = {'a', 'b', 'c', 'a', 'b', 'a'};

        HashMap<Character, Integer> result = countChars(chars);

        System.out.println("Character Counts:");
        System.out.println(result);
    }
}