package com.phonebook.util;

import com.phonebook.model.Contact;

import java.io.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class SimpleJsonUtil {
    private static final String FILE_PATH = "contacts.json";
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd");

    public static List<Contact> readContacts() {
        List<Contact> contacts = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line);
            }
            String json = sb.toString();
            if (json.startsWith("[") && json.endsWith("]")) {
                json = json.substring(1, json.length() - 1);
                String[] contactJsons = json.split("\\}", -1);
                for (String contactJson : contactJsons) {
                    if (contactJson.trim().isEmpty()) continue;
                    contactJson = contactJson.trim() + "}";
                    Contact contact = parseContact(contactJson);
                    if (contact != null) {
                        contacts.add(contact);
                    }
                }
            }
        } catch (IOException e) {
            // 文件不存在或读取失败，返回空列表
        }
        return contacts;
    }

    private static Contact parseContact(String json) {
        Contact contact = new Contact();
        json = json.substring(1, json.length() - 1);
        String[] pairs = json.split(",", -1);
        for (String pair : pairs) {
            pair = pair.trim();
            if (pair.isEmpty()) continue;
            int colonIndex = pair.indexOf(":");
            if (colonIndex == -1) continue;
            String key = pair.substring(0, colonIndex).trim().replaceAll("\"", "");
            String value = pair.substring(colonIndex + 1).trim().replaceAll("\"", "");
            switch (key) {
                case "id":
                    try {
                        contact.setId(Integer.parseInt(value));
                    } catch (NumberFormatException e) {
                        contact.setId(0);
                    }
                    break;
                case "name":
                    contact.setName(value);
                    break;
                case "phone":
                    contact.setPhone(value);
                    break;
                case "email":
                    contact.setEmail(value);
                    break;
                case "address":
                    contact.setAddress(value);
                    break;
                case "birthday":
                    if (!value.isEmpty()) {
                        try {
                            Date birthday = DATE_FORMAT.parse(value);
                            contact.setBirthday(birthday);
                        } catch (ParseException e) {
                            contact.setBirthday(null);
                        }
                    }
                    break;
            }
        }
        return contact;
    }

    public static void writeContacts(List<Contact> contacts) {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < contacts.size(); i++) {
            Contact contact = contacts.get(i);
            sb.append("{");
            sb.append("\"id\":").append(contact.getId()).append(",");
            sb.append("\"name\":\"").append(escapeJson(contact.getName())).append("\",");
            sb.append("\"phone\":\"").append(escapeJson(contact.getPhone())).append("\",");
            sb.append("\"email\":\"").append(escapeJson(contact.getEmail())).append("\",");
            sb.append("\"address\":\"").append(escapeJson(contact.getAddress())).append("\"");
            if (contact.getBirthday() != null) {
                sb.append(",\"birthday\":\"").append(DATE_FORMAT.format(contact.getBirthday())).append("\"");
            }
            sb.append("}");
            if (i < contacts.size() - 1) {
                sb.append(",");
            }
        }
        sb.append("]");
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
            writer.write(sb.toString());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static String escapeJson(String s) {
        if (s == null) return "";
        StringBuilder sb = new StringBuilder();
        for (char c : s.toCharArray()) {
            switch (c) {
                case '\\':
                    sb.append("\\\\");
                    break;
                case '\"':
                    sb.append("\\\"");
                    break;
                case '\b':
                    sb.append("\\b");
                    break;
                case '\f':
                    sb.append("\\f");
                    break;
                case '\n':
                    sb.append("\\n");
                    break;
                case '\r':
                    sb.append("\\r");
                    break;
                case '\t':
                    sb.append("\\t");
                    break;
                default:
                    sb.append(c);
                    break;
            }
        }
        return sb.toString();
    }

    public static int getNextId(List<Contact> contacts) {
        int maxId = 0;
        for (Contact contact : contacts) {
            if (contact.getId() > maxId) {
                maxId = contact.getId();
            }
        }
        return maxId + 1;
    }
}