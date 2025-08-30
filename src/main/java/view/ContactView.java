package view;

import model.ContactModel.Contact;
import java.util.List;

public class ContactView {
    public void displayContacts(List<Contact> contacts) {
        if (contacts.isEmpty()) {
            System.out.println("No contacts found.");
        } else {
            for (int i = 0; i < contacts.size(); i++) {
                System.out.println(i + ": " + contacts.get(i));
            }
        }
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}