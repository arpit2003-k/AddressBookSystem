package com.addressbook;

import java.util.Scanner;

public class AddressBookMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        AddressBookSystem system = new AddressBookSystem();

        while(true) {

            System.out.println("\n1. Add AddressBook");
            System.out.println("2. Display AddressBooks");
            System.out.println("3. add contact in AddressBook");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {

                case 1:

                    System.out.println("Enter AddressBook Name:");

                    String name = sc.nextLine();

                    AddressBook addressBook = new AddressBook();

                    system.addAddressBook(name, addressBook);

                    break;

                case 2:

                    system.displayAddressBooks();

                    break;
                case 3:
                	 System.out.println("Enter AddressBook Name:");

                     name = sc.nextLine();

                    AddressBook book=system.getAddressBook(name);
                    System.out.println("Enter First Name: ");
                    String firstName=sc.nextLine();
                    System.out.println("Enter Last Name: ");
                    String lasttName=sc.nextLine();
                    System.out.println("Enter Address: " );
                    String address=sc.nextLine();
                    System.out.println("Enter City: " );
                    String city=sc.nextLine();
                    System.out.println("Enter State: ");
                    String state=sc.nextLine();
                    System.out.println("Enter Zip: ");
                    String zip=sc.nextLine();
                    System.out.println("Enter Phone Number: ");
                    String phoneNumber=sc.nextLine();
                    System.out.println("Enter Email: ");
                    String email=sc.nextLine();
               
   
                    book.addContact(new Contact(firstName,lasttName,address,city,state,zip,phoneNumber,phoneNumber));

                    break;

                case 4:

                    System.out.println("Exiting...");

                    return;

                default:

                    System.out.println("Invalid choice");
            }
        }
    }
}