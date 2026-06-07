package com.ritesh.lab3.ex7;
import java.time.LocalDate;
import java.time.Period;

public class Exercise7 {

    public static void calculateDuration(LocalDate inputDate) {

        LocalDate currentDate = LocalDate.now();

        Period duration = Period.between(inputDate, currentDate);

        System.out.println("Years  : " + duration.getYears());
        System.out.println("Months : " + duration.getMonths());
        System.out.println("Days   : " + duration.getDays());
    }

    public static void main(String[] args) {

        LocalDate inputDate = LocalDate.of(2022, 5, 15);

        calculateDuration(inputDate);
    }
}