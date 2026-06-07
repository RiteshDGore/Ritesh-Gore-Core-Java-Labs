package com.ritesh.lab3.ex5;

import java.util.Scanner;

public class Exercise5 {
	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter text (type END to stop):");

        StringBuilder text = new StringBuilder();
        int lineCount = 0;

        while (true) {
            String line = sc.nextLine();

            if (line.equalsIgnoreCase("END")) {
                break;
            }

            text.append(line).append("\n");
            lineCount++;
        }

        String content = text.toString();

        int charCount = content.length();

        String[] words = content.trim().split("\\s+");
        int wordCount = content.trim().isEmpty() ? 0 : words.length;

        System.out.println("Characters: " + charCount);
        System.out.println("Words: " + wordCount);
        System.out.println("Lines: " + lineCount);

        sc.close();
    }
}
