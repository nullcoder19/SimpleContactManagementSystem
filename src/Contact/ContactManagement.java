package Contact;

import java.util.ArrayList;
import java.util.Scanner;

class Contact {
    private String name;
    private String phone;
    private String email;

    public Contact(String name, String phone, String email) {
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void displayContact() {
        System.out.println("Name: " + name);
        System.out.println("Phone: " + phone);
        System.out.println("Email: " + email);
        System.out.println("---------------------");
    }
}

public class ContactManagement {
    private static ArrayList<Contact> contacts = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n--- Contact Management System ---");
            System.out.println("1. Add Contact");
            System.out.println("2. View Contacts");
            System.out.println("3. Update Contact");
            System.out.println("4. Delete Contact");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    addContact();
                    break;
                case 2:
                    viewContacts();
                    break;
                case 3:
                    updateContact();
                    break;
                case 4:
                    deleteContact();
                    break;
                case 5:
                    System.out.println("Exiting program...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 5);
    }

    // CREATE
    private static void addContact() {
        System.out.print("Enter name: ");
        String name = scanner.nextLine();

        System.out.print("Enter phone number: ");
        String phone = scanner.nextLine();

        System.out.print("Enter email: ");
        String email = scanner.nextLine();

        contacts.add(new Contact(name, phone, email));
        System.out.println("Contact added successfully!");
    }

    // READ
    private static void viewContacts() {
        if (contacts.isEmpty()) {
            System.out.println("No contacts available.");
            return;
        }

        for (int i = 0; i < contacts.size(); i++) {
            System.out.println("Contact ID: " + i);
            contacts.get(i).displayContact();
        }
    }

    // UPDATE
    private static void updateContact() {
        viewContacts();
        if (contacts.isEmpty()) return;

        System.out.print("Enter Contact ID to update: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        if (id >= 0 && id < contacts.size()) {
            System.out.print("Enter new name: ");
            contacts.get(id).setName(scanner.nextLine());

            System.out.print("Enter new phone: ");
            contacts.get(id).setPhone(scanner.nextLine());

            System.out.print("Enter new email: ");
            contacts.get(id).setEmail(scanner.nextLine());

            System.out.println("Contact updated successfully!");
        } else {
            System.out.println("Invalid Contact ID!");
        }
    }

    // DELETE
    private static void deleteContact() {
        viewContacts();
        if (contacts.isEmpty()) return;

        System.out.print("Enter Contact ID to delete: ");
        int id = scanner.nextInt();

        if (id >= 0 && id < contacts.size()) {
            contacts.remove(id);
            System.out.println("Contact deleted successfully!");
        } else {
            System.out.println("Invalid Contact ID!");
        }
    }
}