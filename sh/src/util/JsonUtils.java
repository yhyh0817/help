package util;

import java.io.*;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class JsonUtils {

    // 将对象序列化为 JSON 字符串
    public static String toJson(Object obj) {
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        Field[] fields = obj.getClass().getDeclaredFields();
        for (int i = 0; i < fields.length; i++) {
            fields[i].setAccessible(true);
            try {
                String name = fields[i].getName();
                Object value = fields[i].get(obj);
                sb.append('"').append(name).append('"').append(":");
                if (value instanceof String) {
                    sb.append('"').append(value).append('"');
                } else if (value instanceof Number) {
                    sb.append(value);
                } else if (value instanceof Boolean) {
                    sb.append(value);
                } else if (value instanceof Date) {
                    sb.append('"').append(((Date) value).getTime()).append('"');
                } else {
                    sb.append('"').append(value).append('"');
                }
                if (i < fields.length - 1) {
                    sb.append(",");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        sb.append("}");
        return sb.toString();
    }

    // 将对象列表序列化为 JSON 字符串
    public static <T> String toJsonList(List<T> list) {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < list.size(); i++) {
            sb.append(toJson(list.get(i)));
            if (i < list.size() - 1) {
                sb.append(",");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    // 将 JSON 字符串反序列化为对象
    public static <T> T fromJson(String json, Class<T> clazz) {
        try {
            T obj = clazz.newInstance();
            json = json.substring(1, json.length() - 1); // 移除 {} 括号
            String[] pairs = json.split(",");
            for (String pair : pairs) {
                String[] keyValue = pair.split(":");
                String key = keyValue[0].trim().replaceAll("\"", "");
                String value = keyValue[1].trim().replaceAll("\"", "");
                Field field = clazz.getDeclaredField(key);
                field.setAccessible(true);
                if (field.getType() == String.class) {
                    field.set(obj, value);
                } else if (field.getType() == int.class || field.getType() == Integer.class) {
                    field.set(obj, Integer.parseInt(value));
                } else if (field.getType() == double.class || field.getType() == Double.class) {
                    field.set(obj, Double.parseDouble(value));
                } else if (field.getType() == boolean.class || field.getType() == Boolean.class) {
                    field.set(obj, Boolean.parseBoolean(value));
                } else if (field.getType() == Date.class) {
                    field.set(obj, new Date(Long.parseLong(value)));
                }
            }
            return obj;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // 将 JSON 字符串反序列化为对象列表
    public static <T> List<T> fromJsonList(String json, Class<T> clazz) {
        List<T> list = new ArrayList<>();
        try {
            json = json.substring(1, json.length() - 1); // 移除 [] 括号
            if (json.isEmpty()) {
                return list;
            }
            String[] objects = json.split("},\s*{" );
            for (int i = 0; i < objects.length; i++) {
                if (i > 0) {
                    objects[i] = "{" + objects[i];
                }
                if (i < objects.length - 1) {
                    objects[i] = objects[i] + "}";
                }
                T obj = fromJson(objects[i], clazz);
                if (obj != null) {
                    list.add(obj);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // 从文件读取 JSON 数据
    public static String readJsonFromFile(String filePath) {
        StringBuilder sb = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                sb.append(line);
            }
        } catch (Exception e) {
            // 文件不存在时返回 null，不打印异常
            return null;
        }
        return sb.toString();
    }

    // 将 JSON 数据写入文件
    public static void writeJsonToFile(String json, String filePath) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            bw.write(json);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
