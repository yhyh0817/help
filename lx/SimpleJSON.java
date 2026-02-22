import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SimpleJSON {
    public static class JSONObject {
        private Map<String, Object> map = new HashMap<>();

        public void put(String key, String value) {
            map.put(key, value);
        }

        public String getString(String key) {
            return (String) map.get(key);
        }

        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("{");
            int i = 0;
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                if (i > 0) sb.append(", ");
                sb.append('"').append(entry.getKey()).append('"');
                sb.append(": ");
                if (entry.getValue() instanceof String) {
                    sb.append('"').append(entry.getValue()).append('"');
                } else {
                    sb.append(entry.getValue());
                }
                i++;
            }
            sb.append("}");
            return sb.toString();
        }
    }

    public static class JSONArray {
        private List<Object> list = new ArrayList<>();

        public void put(Object value) {
            list.add(value);
        }

        public int length() {
            return list.size();
        }

        public JSONObject getJSONObject(int index) {
            return (JSONObject) list.get(index);
        }

        public String toString(int indent) {
            StringBuilder sb = new StringBuilder();
            sb.append("[");
            for (int i = 0; i < list.size(); i++) {
                if (i > 0) sb.append(",");
                sb.append("\n");
                for (int j = 0; j < indent; j++) sb.append(" ");
                sb.append(list.get(i).toString());
            }
            sb.append("\n");
            for (int j = 0; j < indent - 2; j++) sb.append(" ");
            sb.append("]");
            return sb.toString();
        }

        @Override
        public String toString() {
            return toString(2);
        }
    }

    public static JSONArray parseJSONArray(String json) {
        JSONArray array = new JSONArray();
        // 简单的解析逻辑，仅处理基本格式
        json = json.trim();
        if (json.startsWith("[") && json.endsWith("]")) {
            json = json.substring(1, json.length() - 1).trim();
            if (!json.isEmpty()) {
                String[] elements = json.split("},\s*");
                for (int i = 0; i < elements.length; i++) {
                    String element = elements[i];
                    if (!element.startsWith("{")) {
                        element = "{" + element;
                    }
                    if (!element.endsWith("}")) {
                        element = element + "}";
                    }
                    array.put(parseJSONObject(element));
                }
            }
        }
        return array;
    }

    public static JSONObject parseJSONObject(String json) {
        JSONObject obj = new JSONObject();
        // 简单的解析逻辑，仅处理基本格式
        json = json.trim();
        if (json.startsWith("{") && json.endsWith("}")) {
            json = json.substring(1, json.length() - 1).trim();
            if (!json.isEmpty()) {
                String[] pairs = json.split(",\s*");
                for (String pair : pairs) {
                    String[] keyValue = pair.split(":\s*");
                    if (keyValue.length == 2) {
                        String key = keyValue[0].trim().replaceAll("^\"|\"$", "");
                        String value = keyValue[1].trim().replaceAll("^\"|\"$", "");
                        obj.put(key, value);
                    }
                }
            }
        }
        return obj;
    }
}