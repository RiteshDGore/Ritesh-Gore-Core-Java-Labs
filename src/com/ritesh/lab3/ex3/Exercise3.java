package com.ritesh.lab3.ex3;

public class Exercise3 {

    public static String alterString(String str) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (Character.isLetter(ch) && !isVowel(ch)) {
                result.append((char) (ch + 1));
            } else {
                result.append(ch);
            }
        }

        return result.toString();
    }

    public static boolean isVowel(char ch) {
        ch = Character.toLowerCase(ch);
        return ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u';
    }

    public static void main(String[] args) {
        String str = "I am Ritesh Gore";

        System.out.println("Original String: " + str);
        System.out.println("Modified String: " + alterString(str));
    }
}
