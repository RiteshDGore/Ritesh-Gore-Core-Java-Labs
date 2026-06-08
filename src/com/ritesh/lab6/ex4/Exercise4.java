package com.ritesh.lab6.ex4;

import java.util.HashMap;

public class Exercise4 {

    public static HashMap<Integer, String> getStudents(HashMap<Integer, Integer> students) {

        HashMap<Integer, String> medalList = new HashMap<>();

        for (Integer regNo : students.keySet()) {

            int marks = students.get(regNo);

            if (marks >= 90) {
                medalList.put(regNo, "Gold");
            } 
            else if (marks >= 80) {
                medalList.put(regNo, "Silver");
            } 
            else if (marks >= 70) {
                medalList.put(regNo, "Bronze");
            }
        }

        return medalList;
    }

    public static void main(String[] args) {

        HashMap<Integer, Integer> students = new HashMap<>();

        students.put(101, 95);
        students.put(102, 85);
        students.put(103, 75);
        students.put(104, 65);
        students.put(105, 92);

        HashMap<Integer, String> result = getStudents(students);

        System.out.println("Medal Winners:");
        System.out.println(result);
    }
}