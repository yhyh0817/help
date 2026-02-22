import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class DataManager {
    private static final String FILE_PATH = "students.json";

    public List<Student> loadStudents() {
        List<Student> students = new ArrayList<>();
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            return students;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            StringBuilder json = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                json.append(line);
            }

            String jsonStr = json.toString();
            if (jsonStr.isEmpty() || jsonStr.equals("[]")) {
                return students;
            }

            jsonStr = jsonStr.substring(1, jsonStr.length() - 1);
            
            int start = 0;
            while (start < jsonStr.length()) {
                int end = findStudentEnd(jsonStr, start);
                if (end == -1) break;
                
                String studentJson = jsonStr.substring(start, end);
                Student student = parseStudent(studentJson);
                if (student != null) {
                    students.add(student);
                }
                
                start = end + 1;
                while (start < jsonStr.length() && (jsonStr.charAt(start) == ',' || jsonStr.charAt(start) == ' ')) {
                    start++;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return students;
    }
    
    private int findStudentEnd(String json, int start) {
        int braceCount = 0;
        boolean inQuotes = false;
        char quoteChar = '"';
        
        for (int i = start; i < json.length(); i++) {
            char c = json.charAt(i);
            
            if (c == '\\' && inQuotes) {
                i++;
                continue;
            }
            
            if (c == quoteChar) {
                inQuotes = !inQuotes;
            } else if (!inQuotes) {
                if (c == '{') {
                    braceCount++;
                } else if (c == '}') {
                    braceCount--;
                    if (braceCount == 0) {
                        return i + 1;
                    }
                }
            }
        }
        return -1;
    }
    
    private Student parseStudent(String studentJson) {
        try {
            String id = extractField(studentJson, "id");
            String name = extractField(studentJson, "name");
            String ageStr = extractField(studentJson, "age");
            int age = Integer.parseInt(ageStr);
            String gender = extractField(studentJson, "gender");
            String className = extractField(studentJson, "className");
            
            return new Student(id, name, age, gender, className);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    private String extractField(String json, String fieldName) {
        String searchStr = "\"" + fieldName + "\":";
        int startIndex = json.indexOf(searchStr);
        if (startIndex == -1) return "";
        
        startIndex += searchStr.length();
        
        if (json.charAt(startIndex) == '"') {
            startIndex++;
            int endIndex = json.indexOf('"', startIndex);
            while (endIndex > startIndex && json.charAt(endIndex - 1) == '\\') {
                endIndex = json.indexOf('"', endIndex + 1);
            }
            return json.substring(startIndex, endIndex);
        } else {
            int endIndex = json.indexOf(',', startIndex);
            if (endIndex == -1) {
                endIndex = json.indexOf('}', startIndex);
            }
            return json.substring(startIndex, endIndex).trim();
        }
    }

    public void saveStudents(List<Student> students) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
            writer.write("[");
            for (int i = 0; i < students.size(); i++) {
                Student student = students.get(i);
                writer.write("{");
                writer.write("\"id\":\"" + student.getId() + "\",");
                writer.write("\"name\":\"" + student.getName() + "\",");
                writer.write("\"age\":" + student.getAge() + ",");
                writer.write("\"gender\":\"" + student.getGender() + "\",");
                writer.write("\"className\":\"" + student.getClassName() + "\"");
                writer.write("}");
                if (i < students.size() - 1) {
                    writer.write(",");
                }
            }
            writer.write("]");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}