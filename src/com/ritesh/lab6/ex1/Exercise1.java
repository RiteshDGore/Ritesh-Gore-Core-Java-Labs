package com.ritesh.lab6.ex1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

public class Exercise1 {

    public static List<String> getValues(HashMap<Integer, String> map) {

        List<String> valuesList = new ArrayList<>(map.values());

        Collections.sort(valuesList);

        return valuesList;
    }

    public static void main(String[] args) {

        HashMap<Integer, String> map = new HashMap<>();

        map.put(101, "Ritesh");
        map.put(102, "Aman");
        map.put(103, "Karan");
        map.put(104, "Bhavesh");

        List<String> sortedValues = getValues(map);

        System.out.println("Sorted Values:");
        System.out.println(sortedValues);
    }
}