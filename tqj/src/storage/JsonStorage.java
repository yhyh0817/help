package storage;

import model.Student;
import model.Course;
import model.Score;
import model.User;

import java.io.*;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

public class JsonStorage {
    private static final String DATA_DIR = "data";

    static {
        // 创建数据目录
        File dir = new File(DATA_DIR);
        if (!dir.exists()) {
            dir.mkdir();
        }
    }

    // 保存学生数据
    public static void saveStudents(List<Student> students) throws IOException {
        saveData(students, DATA_DIR + "/students.json");
    }

    // 读取学生数据
    public static List<Student> loadStudents() throws IOException, ClassNotFoundException {
        return (List<Student>) loadData(DATA_DIR + "/students.json", Student.class);
    }

    // 保存课程数据
    public static void saveCourses(List<Course> courses) throws IOException {
        saveData(courses, DATA_DIR + "/courses.json");
    }

    // 读取课程数据
    public static List<Course> loadCourses() throws IOException, ClassNotFoundException {
        return (List<Course>) loadData(DATA_DIR + "/courses.json", Course.class);
    }

    // 保存成绩数据
    public static void saveScores(List<Score> scores) throws IOException {
        saveData(scores, DATA_DIR + "/scores.json");
    }

    // 读取成绩数据
    public static List<Score> loadScores() throws IOException, ClassNotFoundException {
        return (List<Score>) loadData(DATA_DIR + "/scores.json", Score.class);
    }

    // 保存用户数据
    public static void saveUsers(List<User> users) throws IOException {
        saveData(users, DATA_DIR + "/users.json");
    }

    // 读取用户数据
    public static List<User> loadUsers() throws IOException, ClassNotFoundException {
        return (List<User>) loadData(DATA_DIR + "/users.json", User.class);
    }

    // 通用保存数据方法
    private static void saveData(List<?> list, String filePath) throws IOException {
        File file = new File(filePath);
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            writer.write("[");
            for (int i = 0; i < list.size(); i++) {
                if (i > 0) {
                    writer.write(",");
                }
                writer.write(objectToJson(list.get(i)));
            }
            writer.write("]");
        }
    }

    // 通用加载数据方法
    private static List<?> loadData(String filePath, Class<?> clazz) throws IOException, ClassNotFoundException {
        File file = new File(filePath);
        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line);
            }
            return jsonToList(sb.toString(), clazz);
        }
    }

    // 对象转JSON
    private static String objectToJson(Object obj) throws IOException {
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        Field[] fields = obj.getClass().getDeclaredFields();
        for (int i = 0; i < fields.length; i++) {
            Field field = fields[i];
            field.setAccessible(true);
            try {
                if (i > 0) {
                    sb.append(",");
                }
                sb.append('"').append(field.getName()).append('"').append(":");
                Object value = field.get(obj);
                if (value instanceof String) {
                    sb.append('"').append(value).append('"');
                } else {
                    sb.append(value);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        sb.append("}");
        return sb.toString();
    }

    // JSON转对象列表
    private static List<?> jsonToList(String json, Class<?> clazz) throws ClassNotFoundException, IOException {
        List<Object> list = new ArrayList<>();
        // 简单的JSON解析，仅适用于本系统
        json = json.trim();
        if (json.startsWith("[") && json.endsWith("]")) {
            json = json.substring(1, json.length() - 1);
            if (!json.isEmpty()) {
                // 处理不同的分隔符情况
                String[] objects = json.split("},\\s*");
                for (int i = 0; i < objects.length; i++) {
                    String objStr = objects[i].trim();
                    if (!objStr.startsWith("{")) {
                        objStr = "{" + objStr;
                    }
                    if (!objStr.endsWith("}")) {
                        objStr = objStr + "}";
                    }
                    Object obj = jsonToObject(objStr, clazz);
                    if (obj != null) {
                        list.add(obj);
                    }
                }
            }
        }
        return list;
    }

    // JSON转对象
    private static Object jsonToObject(String json, Class<?> clazz) throws ClassNotFoundException, IOException {
        try {
            Object obj = clazz.newInstance();
            json = json.trim();
            if (json.startsWith("{") && json.endsWith("}")) {
                json = json.substring(1, json.length() - 1);
                String[] pairs = json.split(",\s*");
                for (String pair : pairs) {
                    String[] keyValue = pair.split(":\s*");
                    if (keyValue.length == 2) {
                        String key = keyValue[0].trim().replaceAll("^\"|\"$", "");
                        String value = keyValue[1].trim();
                        
                        Field field = clazz.getDeclaredField(key);
                        field.setAccessible(true);
                        
                        if (value.startsWith("\"")) {
                            value = value.replaceAll("^\"|\"$", "");
                            field.set(obj, value);
                        } else if (value.equals("true") || value.equals("false")) {
                            field.set(obj, Boolean.parseBoolean(value));
                        } else if (value.contains(".")) {
                            field.set(obj, Double.parseDouble(value));
                        } else {
                            field.set(obj, Integer.parseInt(value));
                        }
                    }
                }
            }
            return obj;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // 初始化默认数据
    public static void initDefaultData() throws IOException {
        // 检查是否已有数据
        File usersFile = new File(DATA_DIR + "/users.json");
        if (!usersFile.exists()) {
            // 创建默认管理员用户
            List<User> users = new ArrayList<>();
            users.add(new User("admin", "123456", "管理员", "admin"));
            saveUsers(users);
        }

        // 其他默认数据可以在这里添加
    }
}
