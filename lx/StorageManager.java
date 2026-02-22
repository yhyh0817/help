import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class StorageManager {
    private static final String FILE_NAME = "contacts.json";

    public List<Contact> loadContacts() {
        List<Contact> contacts = new ArrayList<>();
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return contacts;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            StringBuilder jsonContent = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                jsonContent.append(line);
            }

            SimpleJSON.JSONArray jsonArray = SimpleJSON.parseJSONArray(jsonContent.toString());
            for (int i = 0; i < jsonArray.length(); i++) {
                SimpleJSON.JSONObject jsonObject = jsonArray.getJSONObject(i);
                Contact contact = new Contact();
                contact.setName(jsonObject.getString("name"));
                contact.setPhone(jsonObject.getString("phone"));
                contact.setEmail(jsonObject.getString("email"));
                contact.setAddress(jsonObject.getString("address"));
                contacts.add(contact);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return contacts;
    }

    public void saveContacts(List<Contact> contacts) {
        SimpleJSON.JSONArray jsonArray = new SimpleJSON.JSONArray();

        for (Contact contact : contacts) {
            SimpleJSON.JSONObject jsonObject = new SimpleJSON.JSONObject();
            jsonObject.put("name", contact.getName());
            jsonObject.put("phone", contact.getPhone());
            jsonObject.put("email", contact.getEmail());
            jsonObject.put("address", contact.getAddress());
            jsonArray.put(jsonObject);
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            writer.write(jsonArray.toString());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}