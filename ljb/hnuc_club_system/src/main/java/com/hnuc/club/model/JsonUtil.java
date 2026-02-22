package com.hnuc.club.model;

import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class JsonUtil {

    public static <T> String toJson(T obj) {
        if (obj == null) {
            return "null";
        }

        if (obj instanceof String) {
            return "\"" + escapeString((String) obj) + "\"";
        }

        if (obj instanceof Number) {
            return obj.toString();
        }

        if (obj instanceof Boolean) {
            return obj.toString();
        }

        if (obj instanceof List) {
            return listToJson((List<?>) obj);
        }

        if (obj instanceof Map) {
            return mapToJson((Map<?, ?>) obj);
        }

        if (obj instanceof Club) {
            return clubToJson((Club) obj);
        }

        if (obj instanceof Member) {
            return memberToJson((Member) obj);
        }

        if (obj instanceof Activity) {
            return activityToJson((Activity) obj);
        }

        return "null";
    }

    private static String listToJson(List<?> list) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < list.size(); i++) {
            if (i > 0) {
                sb.append(",");
            }
            sb.append(toJson(list.get(i)));
        }
        sb.append("]");
        return sb.toString();
    }

    private static String mapToJson(Map<?, ?> map) {
        StringBuilder sb = new StringBuilder("{");
        int i = 0;
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            if (i > 0) {
                sb.append(",");
            }
            sb.append("\"").append(entry.getKey()).append("\":").append(toJson(entry.getValue()));
            i++;
        }
        sb.append("}");
        return sb.toString();
    }

    private static String clubToJson(Club club) {
        Map<String, Object> map = new HashMap<>();
        map.put("id", club.getId());
        map.put("name", club.getName());
        map.put("description", club.getDescription());
        map.put("president", club.getPresident());
        map.put("contact", club.getContact());
        map.put("memberCount", club.getMemberCount());
        map.put("memberIds", club.getMemberIds());
        map.put("activityIds", club.getActivityIds());
        map.put("isActive", club.isActive());
        map.put("createTime", club.getCreateTime());
        map.put("category", club.getCategory());
        return mapToJson(map);
    }

    private static String memberToJson(Member member) {
        Map<String, Object> map = new HashMap<>();
        map.put("id", member.getId());
        map.put("name", member.getName());
        map.put("studentId", member.getStudentId());
        map.put("gender", member.getGender());
        map.put("department", member.getDepartment());
        map.put("major", member.getMajor());
        map.put("grade", member.getGrade());
        map.put("contact", member.getContact());
        map.put("clubIds", member.getClubIds());
        map.put("activityIds", member.getActivityIds());
        map.put("isActive", member.isActive());
        map.put("joinTime", member.getJoinTime());
        return mapToJson(map);
    }

    private static String activityToJson(Activity activity) {
        Map<String, Object> map = new HashMap<>();
        map.put("id", activity.getId());
        map.put("clubId", activity.getClubId());
        map.put("name", activity.getName());
        map.put("description", activity.getDescription());
        map.put("organizer", activity.getOrganizer());
        map.put("startTime", activity.getStartTime());
        map.put("endTime", activity.getEndTime());
        map.put("location", activity.getLocation());
        map.put("participantCount", activity.getParticipantCount());
        map.put("participantIds", activity.getParticipantIds());
        map.put("status", activity.getStatus());
        map.put("createTime", activity.getCreateTime());
        map.put("category", activity.getCategory());
        return mapToJson(map);
    }

    public static Map<String, Object> parseJson(String json) {
        json = json.trim();
        if (json.startsWith("{") && json.endsWith("}")) {
            return parseObject(json.substring(1, json.length() - 1));
        }
        return new HashMap<>();
    }

    private static Map<String, Object> parseObject(String content) {
        Map<String, Object> map = new HashMap<>();
        int i = 0;
        while (i < content.length()) {
            int keyStart = findNextNonWhitespace(content, i);
            if (keyStart == -1) break;
            if (content.charAt(keyStart) != '"') break;
            int keyEnd = findNextUnescapedQuote(content, keyStart + 1);
            if (keyEnd == -1) break;
            String key = content.substring(keyStart + 1, keyEnd);
            i = keyEnd + 1;

            int colonIndex = findNextNonWhitespace(content, i);
            if (colonIndex == -1 || content.charAt(colonIndex) != ':') break;
            i = colonIndex + 1;

            int valueStart = findNextNonWhitespace(content, i);
            if (valueStart == -1) break;
            Object value;
            if (content.charAt(valueStart) == '"') {
                int valueEnd = findNextUnescapedQuote(content, valueStart + 1);
                if (valueEnd == -1) break;
                value = content.substring(valueStart + 1, valueEnd);
                i = valueEnd + 1;
            } else if (content.charAt(valueStart) == '[') {
                int arrayEnd = findMatchingBracket(content, valueStart, '[', ']');
                if (arrayEnd == -1) break;
                value = parseArray(content.substring(valueStart + 1, arrayEnd));
                i = arrayEnd + 1;
            } else if (content.charAt(valueStart) == '{') {
                int objectEnd = findMatchingBracket(content, valueStart, '{', '}');
                if (objectEnd == -1) break;
                value = parseObject(content.substring(valueStart + 1, objectEnd));
                i = objectEnd + 1;
            } else if (content.startsWith("true", valueStart)) {
                value = true;
                i = valueStart + 4;
            } else if (content.startsWith("false", valueStart)) {
                value = false;
                i = valueStart + 5;
            } else if (content.startsWith("null", valueStart)) {
                value = null;
                i = valueStart + 4;
            } else {
                int valueEnd = findNextValueEnd(content, valueStart);
                if (valueEnd == -1) break;
                String numStr = content.substring(valueStart, valueEnd);
                try {
                    value = Integer.parseInt(numStr);
                } catch (NumberFormatException e) {
                    try {
                        value = Double.parseDouble(numStr);
                    } catch (NumberFormatException ex) {
                        value = numStr;
                    }
                }
                i = valueEnd;
            }

            map.put(key, value);

            int commaIndex = findNextNonWhitespace(content, i);
            if (commaIndex == -1) break;
            if (content.charAt(commaIndex) != ',') break;
            i = commaIndex + 1;
        }
        return map;
    }

    private static List<Object> parseArray(String content) {
        List<Object> list = new ArrayList<>();
        int i = 0;
        while (i < content.length()) {
            int valueStart = findNextNonWhitespace(content, i);
            if (valueStart == -1) break;
            Object value;
            if (content.charAt(valueStart) == '"') {
                int valueEnd = findNextUnescapedQuote(content, valueStart + 1);
                if (valueEnd == -1) break;
                value = content.substring(valueStart + 1, valueEnd);
                i = valueEnd + 1;
            } else if (content.charAt(valueStart) == '[') {
                int arrayEnd = findMatchingBracket(content, valueStart, '[', ']');
                if (arrayEnd == -1) break;
                value = parseArray(content.substring(valueStart + 1, arrayEnd));
                i = arrayEnd + 1;
            } else if (content.charAt(valueStart) == '{') {
                int objectEnd = findMatchingBracket(content, valueStart, '{', '}');
                if (objectEnd == -1) break;
                value = parseObject(content.substring(valueStart + 1, objectEnd));
                i = objectEnd + 1;
            } else if (content.startsWith("true", valueStart)) {
                value = true;
                i = valueStart + 4;
            } else if (content.startsWith("false", valueStart)) {
                value = false;
                i = valueStart + 5;
            } else if (content.startsWith("null", valueStart)) {
                value = null;
                i = valueStart + 4;
            } else {
                int valueEnd = findNextValueEnd(content, valueStart);
                if (valueEnd == -1) break;
                String numStr = content.substring(valueStart, valueEnd);
                try {
                    value = Integer.parseInt(numStr);
                } catch (NumberFormatException e) {
                    try {
                        value = Double.parseDouble(numStr);
                    } catch (NumberFormatException ex) {
                        value = numStr;
                    }
                }
                i = valueEnd;
            }

            list.add(value);

            int commaIndex = findNextNonWhitespace(content, i);
            if (commaIndex == -1) break;
            if (content.charAt(commaIndex) != ',') break;
            i = commaIndex + 1;
        }
        return list;
    }

    private static int findNextNonWhitespace(String s, int start) {
        for (int i = start; i < s.length(); i++) {
            if (!Character.isWhitespace(s.charAt(i))) {
                return i;
            }
        }
        return -1;
    }

    private static int findNextUnescapedQuote(String s, int start) {
        for (int i = start; i < s.length(); i++) {
            if (s.charAt(i) == '"' && s.charAt(i - 1) != '\\') {
                return i;
            }
        }
        return -1;
    }

    private static int findMatchingBracket(String s, int start, char open, char close) {
        int count = 1;
        for (int i = start + 1; i < s.length(); i++) {
            if (s.charAt(i) == open) {
                count++;
            } else if (s.charAt(i) == close) {
                count--;
                if (count == 0) {
                    return i;
                }
            }
        }
        return -1;
    }

    private static int findNextValueEnd(String s, int start) {
        for (int i = start; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == ',' || c == '}' || c == ']' || Character.isWhitespace(c)) {
                return i;
            }
        }
        return s.length();
    }

    private static String escapeString(String s) {
        StringBuilder sb = new StringBuilder();
        for (char c : s.toCharArray()) {
            switch (c) {
                case '"':
                    sb.append("\\\"");
                    break;
                case '\\':
                    sb.append("\\\\");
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
                    if (c < 32) {
                        sb.append(String.format("\\u%04x", (int) c));
                    } else {
                        sb.append(c);
                    }
            }
        }
        return sb.toString();
    }

    public static void saveToFile(String filePath, Object data) {
        try (Writer writer = new FileWriter(filePath)) {
            writer.write(toJson(data));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static String readFromFile(String filePath) {
        StringBuilder sb = new StringBuilder();
        try (Reader reader = new FileReader(filePath)) {
            int c;
            while ((c = reader.read()) != -1) {
                sb.append((char) c);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return sb.toString();
    }

    public static Club mapToClub(Map<String, Object> map) {
        Club club = new Club();
        club.setId((String) map.get("id"));
        club.setName((String) map.get("name"));
        club.setDescription((String) map.get("description"));
        club.setPresident((String) map.get("president"));
        club.setContact((String) map.get("contact"));
        club.setMemberCount((Integer) map.get("memberCount"));
        club.setMemberIds((List<String>) map.get("memberIds"));
        club.setActivityIds((List<String>) map.get("activityIds"));
        club.setActive((Boolean) map.get("isActive"));
        club.setCreateTime((String) map.get("createTime"));
        club.setCategory((String) map.get("category"));
        return club;
    }

    public static Member mapToMember(Map<String, Object> map) {
        Member member = new Member();
        member.setId((String) map.get("id"));
        member.setName((String) map.get("name"));
        member.setStudentId((String) map.get("studentId"));
        member.setGender((String) map.get("gender"));
        member.setDepartment((String) map.get("department"));
        member.setMajor((String) map.get("major"));
        member.setGrade((String) map.get("grade"));
        member.setContact((String) map.get("contact"));
        member.setClubIds((List<String>) map.get("clubIds"));
        member.setActivityIds((List<String>) map.get("activityIds"));
        member.setActive((Boolean) map.get("isActive"));
        member.setJoinTime((String) map.get("joinTime"));
        return member;
    }

    public static Activity mapToActivity(Map<String, Object> map) {
        Activity activity = new Activity();
        activity.setId((String) map.get("id"));
        activity.setClubId((String) map.get("clubId"));
        activity.setName((String) map.get("name"));
        activity.setDescription((String) map.get("description"));
        activity.setOrganizer((String) map.get("organizer"));
        activity.setStartTime((String) map.get("startTime"));
        activity.setEndTime((String) map.get("endTime"));
        activity.setLocation((String) map.get("location"));
        activity.setParticipantCount((Integer) map.get("participantCount"));
        activity.setParticipantIds((List<String>) map.get("participantIds"));
        activity.setStatus((String) map.get("status"));
        activity.setCreateTime((String) map.get("createTime"));
        activity.setCategory((String) map.get("category"));
        return activity;
    }
}