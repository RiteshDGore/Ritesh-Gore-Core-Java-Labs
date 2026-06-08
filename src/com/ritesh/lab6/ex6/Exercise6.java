package com.ritesh.lab6.ex6;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Exercise6 {

    public static List<Integer> votersList(Map<Integer, LocalDate> personMap) {

        List<Integer> voterIds = new ArrayList<>();

        for (Map.Entry<Integer, LocalDate> entry : personMap.entrySet()) {

            int age = Period.between(entry.getValue(), LocalDate.now()).getYears();

            if (age > 18) {
                voterIds.add(entry.getKey());
            }
        }

        return voterIds;
    }

    public static void main(String[] args) {

        Map<Integer, LocalDate> personMap = new HashMap<>();

        personMap.put(101, LocalDate.of(2000, 5, 15));
        personMap.put(102, LocalDate.of(2010, 8, 20));
        personMap.put(103, LocalDate.of(1998, 12, 10));
        personMap.put(104, LocalDate.of(2008, 1, 25));

        List<Integer> voters = votersList(personMap);

        System.out.println("Eligible Voters: " + voters);
    }
}