package utils;

import java.util.regex.Pattern;

public class ValidationUtils {
    // 验证学号
    public static boolean isValidStudentId(String studentId) {
        return Pattern.matches("^\\d{8,12}$", studentId);
    }

    // 验证姓名
    public static boolean isValidName(String name) {
        return name != null && name.length() >= 2 && name.length() <= 10;
    }

    // 验证性别
    public static boolean isValidGender(String gender) {
        return "男".equals(gender) || "女".equals(gender);
    }

    // 验证年龄
    public static boolean isValidAge(int age) {
        return age >= 10 && age <= 50;
    }

    // 验证手机号
    public static boolean isValidPhone(String phone) {
        return Pattern.matches("^1[3-9]\\d{9}$", phone);
    }

    // 验证邮箱
    public static boolean isValidEmail(String email) {
        return Pattern.matches("^[a-zA-Z0-9_]+@[a-zA-Z0-9]+\\.[a-zA-Z]{2,}$", email);
    }

    // 验证课程号
    public static boolean isValidCourseId(String courseId) {
        return Pattern.matches("^[A-Za-z0-9]{4,10}$", courseId);
    }

    // 验证分数
    public static boolean isValidScore(double score) {
        return score >= 0 && score <= 100;
    }

    // 验证用户名
    public static boolean isValidUsername(String username) {
        return Pattern.matches("^[a-zA-Z0-9_]{3,20}$", username);
    }

    // 验证密码
    public static boolean isValidPassword(String password) {
        return password != null && password.length() >= 6 && password.length() <= 20;
    }
}
