package org.example;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");


        String initialString = "This will reverse after computation!!!";

        for (int i = 0; i < initialString.length(); i++) {

            System.out.print(initialString.charAt(initialString.length() - 1 - i));


        }
    }
}