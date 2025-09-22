package com.example;

public class Main {
    public static void main(String[] args) {
        String pwd = PasswordGenerator.generatePassword(12);
        System.out.println("Generated password: " + pwd);
    }
}
