package com.ritesh.lab9.ex2;

public class Exercise2 {

    public static boolean validateUserName(String userName) {

        if (!userName.endsWith("_job")) {
            return false;
        }

        String prefix = userName.substring(0, userName.length() - 4);

        return prefix.length() >= 8;
    }

    public static void main(String[] args) {

        System.out.println(validateUserName("abcdefgh_job"));      
        System.out.println(validateUserName("riteshgore_job"));   
        System.out.println(validateUserName("ritesh_job"));        
        System.out.println(validateUserName("abc_job"));           
        System.out.println(validateUserName("abcdefgh"));         
    }
}