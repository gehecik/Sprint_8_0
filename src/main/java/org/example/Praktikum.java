package org.example;

public class Praktikum {


    public static void main(String[] args) {
        String validName = "Name Surname";

        Account account = new Account(validName);
        System.out.println(account.checkNameToEmboss());
    }
}
