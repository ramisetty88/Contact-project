package model;

import java.util.*;

public class ContactModel {
    public static class Contact {
        private String name;
        private String phone;
        private String email;
        private String address;

        public Contact(String name, String phone, String email, String address) {
            this.name = name;
            this.phone = phone;
            this.email = email;
            this.address = address;
        }

        // Getters & Setters
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public String getPhone() { return phone; }
        public void setPhone(String phone) { this.phone = phone; }

        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }

        public String getAddress() { return address; }
        public void setAddress(String address) { this.address = address; }

        @Override
        public String toString() {
            return "Contact{" +
                    "Name='" + name + '\'' +
                    ", Phone='" + phone + '\'' +
                    ", Email='" + email + '\'' +
                    ", Address='" + address + '\'' +
                    '}';
        }
    }
    private List<Contact> contacts = new ArrayList<>();

    // CRUD
    public void addContact(Contact contact) {
        contacts.add(contact);
    }

    public void updateContact(int index, Contact contact) {
        if (index >= 0 && index < contacts.size()) {
            contacts.set(index, contact);
        }
    }

    public void deleteContact(int index) {
        if (index >= 0 && index < contacts.size()) {
            contacts.remove(index);
        }
    }

    public List<Contact> getContacts() {
        return contacts;
    }

    // Search
    public List<Contact> search(String keyword) {
        List<Contact> result = new ArrayList<>();
        for (Contact c : contacts) {
            if (c.getName().equalsIgnoreCase(keyword) ||
                c.getPhone().equals(keyword) ||
                c.getEmail().equalsIgnoreCase(keyword)) {
                result.add(c);
            }
        }
        return result;
    }

    // Sort
    public void sortBy(String criteria) {
        switch (criteria.toLowerCase()) {
            case "name":
                contacts.sort(Comparator.comparing(Contact::getName));
                break;
            case "phone":
                contacts.sort(Comparator.comparing(Contact::getPhone));
                break;
            case "email":
                contacts.sort(Comparator.comparing(Contact::getEmail));
                break;
        }
    }
}