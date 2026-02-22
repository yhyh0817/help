package utils;

import model.Student;
import model.Score;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class ExportUtils {
    // 导出学生信息为CSV
    public static void exportStudentsToCsv(List<Student> students, String filePath) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            // 写入表头
            writer.write("学号,姓名,性别,年龄,班级,专业,手机号,邮箱");
            writer.newLine();
            
            // 写入数据
            for (Student student : students) {
                writer.write(student.getId() + ","
                        + student.getName() + ","
                        + student.getGender() + ","
                        + student.getAge() + ","
                        + student.getClassName() + ","
                        + student.getMajor() + ","
                        + student.getPhone() + ","
                        + student.getEmail());
                writer.newLine();
            }
        }
    }

    // 导出成绩信息为CSV
    public static void exportScoresToCsv(List<Score> scores, String filePath, String studentName, String courseName) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            // 写入表头
            writer.write("序号,学生姓名,课程名称,成绩,学期,学年");
            writer.newLine();
            
            // 写入数据
            for (int i = 0; i < scores.size(); i++) {
                Score score = scores.get(i);
                writer.write((i + 1) + ","
                        + studentName + ","
                        + courseName + ","
                        + score.getScore() + ","
                        + score.getSemester() + ","
                        + score.getYear());
                writer.newLine();
            }
        }
    }

    // 导出课程成绩统计为CSV
    public static void exportCourseScoreStatsToCsv(String courseName, double average, double max, double min, List<Score> scores, String filePath) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            // 写入统计信息
            writer.write("课程名称,平均分,最高分,最低分");
            writer.newLine();
            writer.write(courseName + "," + average + "," + max + "," + min);
            writer.newLine();
            writer.newLine();
            
            // 写入详细成绩
            writer.write("序号,学生ID,成绩,学期,学年");
            writer.newLine();
            
            for (int i = 0; i < scores.size(); i++) {
                Score score = scores.get(i);
                writer.write((i + 1) + ","
                        + score.getStudentId() + ","
                        + score.getScore() + ","
                        + score.getSemester() + ","
                        + score.getYear());
                writer.newLine();
            }
        }
    }
}
