package controller;

import model.ContactModel;
import model.ContactModel.Contact;
import view.ContactView;

import java.util.Scanner;

public class ContactController {
    private ContactModel model;
    private ContactView view;
    private Scanner scanner = new Scanner(System.in);

    public ContactController(ContactModel model, ContactView view) {
        this.model = model;
        this.view = view;
    }

    public void start() {
        boolean running = true;
        while (running) {
            System.out.println("\n1. Add Contact\n2. Edit Contact\n3. Delete Contact\n4. Search Contact\n5. Sort Contacts\n6. Show All\n0. Exit");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1: addContact(); break;
                case 2: editContact(); break;
                case 3: deleteContact(); break;
                case 4: searchContact(); break;
                case 5: sortContacts(); break;
                case 6: view.displayContacts(model.getContacts()); break;
                case 0: running = false; break;
                default: view.displayMessage("Invalid choice!");
            }
        }
    }

    private void addContact() {
        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Phone: ");
        String phone = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Address: ");
        String address = scanner.nextLine();
        model.addContact(new Contact(name, phone, email, address));
        view.displayMessage("Contact added.");
    }

    private void editContact() {
        view.displayContacts(model.getContacts());
        System.out.print("Enter index to edit: ");
        int index = scanner.nextInt();
        scanner.nextLine();
        System.out.print("New Name: ");
        String name = scanner.nextLine();
        System.out.print("New Phone: ");
        String phone = scanner.nextLine();
        System.out.print("New Email: ");
        String email = scanner.nextLine();
        System.out.print("New Address: ");
        String address = scanner.nextLine();
        model.updateContact(index, new Contact(name, phone, email, address));
        view.displayMessage("Contact updated.");
    }

    private void deleteContact() {
        view.displayContacts(model.getContacts());
        System.out.print("Enter index to delete: ");
        int index = scanner.nextInt();
        model.deleteContact(index);
        view.displayMessage("Contact deleted.");
    }

    private void searchContact() {
        System.out.print("Enter keyword (name/phone/email): ");
        String keyword = scanner.nextLine();
        view.displayContacts(model.search(keyword));
    }
    private void sortContacts() {
        System.out.print("Sort by (name/phone/email): ");
        String criteria = scanner.nextLine();
        model.sortBy(criteria);
        view.displayMessage("Contacts sorted by " + criteria);
    }
}