package com.addressbook;

public class AddressBookMain {

    public static void main(String[] args) {

        System.out.println("Welcome to Address Book Program");

        Contact contact = new Contact(
                "Arpit",
                "Gupta",
                "Bhopal",
                "Bhopal",
                "MP",
                "462022",
                "7000289922",
                "arpitgp2003@gmail.com"
        );

        contact.displayContact();
    }
}