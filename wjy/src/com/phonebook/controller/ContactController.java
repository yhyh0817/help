package com.phonebook.controller;

import com.phonebook.model.Contact;
import com.phonebook.util.SimpleJsonUtil;

import java.util.ArrayList;
import java.util.List;

public class ContactController {
    private List<Contact> contacts;

    public ContactController() {
        contacts = SimpleJsonUtil.readContacts();
    }

    public List<Contact> getAllContacts() {
        return new ArrayList<>(contacts);
    }

    public Contact getContactById(int id) {
        for (Contact contact : contacts) {
            if (contact.getId() == id) {
                return contact;
            }
        }
        return null;
    }

    public void addContact(Contact contact) {
        contact.setId(SimpleJsonUtil.getNextId(contacts));
        contacts.add(contact);
        saveContacts();
    }

    public void updateContact(Contact contact) {
        for (int i = 0; i < contacts.size(); i++) {
            if (contacts.get(i).getId() == contact.getId()) {
                contacts.set(i, contact);
                saveContacts();
                return;
            }
        }
    }

    public void deleteContact(int id) {
        contacts.removeIf(contact -> contact.getId() == id);
        saveContacts();
    }

    public void deleteContacts(List<Integer> ids) {
        contacts.removeIf(contact -> ids.contains(contact.getId()));
        saveContacts();
    }

    public List<Contact> searchContacts(String keyword) {
        List<Contact> result = new ArrayList<>();
        keyword = keyword.toLowerCase();
        for (Contact contact : contacts) {
            if (contact.getName().toLowerCase().contains(keyword) ||
                    contact.getPhone().toLowerCase().contains(keyword) ||
                    contact.getEmail().toLowerCase().contains(keyword)) {
                result.add(contact);
            }
        }
        return result;
    }

    private void saveContacts() {
        SimpleJsonUtil.writeContacts(contacts);
    }

    public void exportToCsv(String filePath) {
        try (java.io.BufferedWriter writer = new java.io.BufferedWriter(new java.io.FileWriter(filePath))) {
            writer.write("ID,姓名,电话,邮箱,地址,生日\n");
            java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd");
            for (Contact contact : contacts) {
                writer.write(contact.getId() + ",");
                writer.write(contact.getName() + ",");
                writer.write(contact.getPhone() + ",");
                writer.write(contact.getEmail() + ",");
                writer.write(contact.getAddress() + ",");
                if (contact.getBirthday() != null) {
                    writer.write(sdf.format(contact.getBirthday()));
                }
                writer.write("\n");
            }
        } catch (java.io.IOException e) {
            e.printStackTrace();
        }
    }

    public void importFromCsv(String filePath) {
        try (java.io.BufferedReader reader = new java.io.BufferedReader(new java.io.FileReader(filePath))) {
            String line;
            reader.readLine(); // 跳过表头
            java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd");
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",", -1);
                if (parts.length >= 3) {
                    Contact contact = new Contact();
                    try {
                        contact.setId(Integer.parseInt(parts[0]));
                    } catch (NumberFormatException e) {
                        contact.setId(SimpleJsonUtil.getNextId(contacts));
                    }
                    contact.setName(parts[1]);
                    contact.setPhone(parts[2]);
                    if (parts.length >= 4) contact.setEmail(parts[3]);
                    if (parts.length >= 5) contact.setAddress(parts[4]);
                    if (parts.length >= 6 && !parts[5].isEmpty()) {
                        try {
                            contact.setBirthday(sdf.parse(parts[5]));
                        } catch (java.text.ParseException e) {
                            contact.setBirthday(null);
                        }
                    }
                    contacts.add(contact);
                }
            }
            saveContacts();
        } catch (java.io.IOException e) {
            e.printStackTrace();
        }
    }
}