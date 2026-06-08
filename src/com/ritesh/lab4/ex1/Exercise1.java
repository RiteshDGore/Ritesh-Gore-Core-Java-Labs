package com.ritesh.lab4.ex1;


public class Exercise1 {

    public static void main(String[] args) {

        Person smith = new Person("Smith");
        Person kathy = new Person("Kathy");

        SavingsAccount smithAcc =
                new SavingsAccount(smith, 2000);

        SavingsAccount kathyAcc =
                new SavingsAccount(kathy, 3000);

        // Deposit 2000 to Smith
        smithAcc.deposit(2000);

        // Withdraw 2000 from Kathy
        kathyAcc.withdraw(2000);

        System.out.println("Smith Account Details");
        System.out.println("Account Number : "
                + smithAcc.getAccNum());
        System.out.println("Balance : "
                + smithAcc.getBalance());

        System.out.println();

        System.out.println("Kathy Account Details");
        System.out.println("Account Number : "
                + kathyAcc.getAccNum());
        System.out.println("Balance : "
                + kathyAcc.getBalance());

    }
}