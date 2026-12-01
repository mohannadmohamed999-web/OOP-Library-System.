package org.example;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Library library = new Library();

        boolean running = true;

        while (running) {

            System.out.println("\n===== Library Lending System =====");
            System.out.println("1. Add Item");
            System.out.println("2. Add Member");
            System.out.println("3. Borrow Item");
            System.out.println("4. Return Item");
            System.out.println("5. List Catalog");
            System.out.println("6. Report");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            try {
                int choice = Integer.parseInt(input.nextLine());

                switch (choice) {

                    case 1:
                        System.out.println("Choose item type:");
                        System.out.println("1. Book");
                        System.out.println("2. Magazine");
                        System.out.println("3. DVD");

                        int type = Integer.parseInt(input.nextLine());

                        System.out.print("Enter title: ");
                        String title = input.nextLine();

                        if (type == 1) {

                            System.out.print("Enter author: ");
                            String author = input.nextLine();

                            System.out.print("Enter pages: ");
                            int pages = Integer.parseInt(input.nextLine());

                            Book book = new Book(title, author, pages);
                            library.addItem(book);

                            System.out.println("Book added: " + book.getId());

                        } else if (type == 2) {

                            System.out.print("Enter issue number: ");
                            int issue = Integer.parseInt(input.nextLine());

                            Magazine magazine = new Magazine(title, issue);
                            library.addItem(magazine);

                            System.out.println("Magazine added: " + magazine.getId());

                        } else if (type == 3) {

                            System.out.print("Enter runtime minutes: ");
                            int runtime = Integer.parseInt(input.nextLine());

                            DVD dvd = new DVD(title, runtime);
                            library.addItem(dvd);

                            System.out.println("DVD added: " + dvd.getId());

                        } else {
                            System.out.println("Invalid item type");
                        }
                        break;

                    case 2:
                        System.out.print("Enter member ID: ");
                        String memberId = input.nextLine();

                        System.out.print("Enter member name: ");
                        String name = input.nextLine();

                        System.out.print("Enter maximum allowed items: ");
                        int maxAllowed = Integer.parseInt(input.nextLine());

                        Member member = new Member(memberId, name, maxAllowed);
                        library.addMember(member);

                        System.out.println("Member added successfully");
                        break;

                    case 3:
                        System.out.print("Enter member ID: ");
                        String borrowMemberId = input.nextLine();

                        System.out.print("Enter item ID: ");
                        String borrowItemId = input.nextLine();

                        try {
                            library.borrowItem(borrowMemberId, borrowItemId);
                        } catch (LibraryException e) {
                            System.out.println("Could not borrow: " + e.getMessage());
                        }
                        break;

                    case 4:
                        System.out.print("Enter member ID: ");
                        String returnMemberId = input.nextLine();

                        System.out.print("Enter item ID: ");
                        String returnItemId = input.nextLine();

                        try {
                            library.returnItem(returnMemberId, returnItemId);
                        } catch (LibraryException e) {
                            System.out.println("Could not return: " + e.getMessage());
                        }
                        break;

                    case 5:
                        library.listCatalog();
                        break;

                    case 6:
                        library.printReport();
                        break;

                    case 7:
                        running = false;
                        System.out.println("Goodbye!");
                        break;

                    default:
                        System.out.println("Invalid choice. Try again.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        input.close();
    }
}
