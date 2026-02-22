package manager;

import model.Student;
import storage.JsonStorage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class StudentManager {
    private List<Student> students;

    public StudentManager() {
        try {
            students = JsonStorage.loadStudents();
        } catch (Exception e) {
            e.printStackTrace();
            students = new ArrayList<>();
        }
    }

    // 添加学生
    public void addStudent(Student student) throws IOException {
        students.add(student);
        saveData();
    }

    // 更新学生信息
    public void updateStudent(Student student) throws IOException {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId().equals(student.getId())) {
                students.set(i, student);
                saveData();
                return;
            }
        }
    }

    // 删除学生
    public void deleteStudent(String id) throws IOException {
        students.removeIf(student -> student.getId().equals(id));
        saveData();
    }

    // 根据ID查找学生
    public Student findStudentById(String id) {
        return students.stream()
                .filter(student -> student.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    // 根据姓名查找学生
    public List<Student> findStudentsByName(String name) {
        return students.stream()
                .filter(student -> student.getName().contains(name))
                .collect(Collectors.toList());
    }

    // 根据班级查找学生
    public List<Student> findStudentsByClass(String className) {
        return students.stream()
                .filter(student -> student.getClassName().equals(className))
                .collect(Collectors.toList());
    }

    // 根据专业查找学生
    public List<Student> findStudentsByMajor(String major) {
        return students.stream()
                .filter(student -> student.getMajor().equals(major))
                .collect(Collectors.toList());
    }

    // 获取所有学生
    public List<Student> getAllStudents() {
        return students;
    }

    // 保存数据
    private void saveData() throws IOException {
        JsonStorage.saveStudents(students);
    }

    // 获取所有班级
    public List<String> getAllClasses() {
        return students.stream()
                .map(Student::getClassName)
                .distinct()
                .collect(Collectors.toList());
    }

    // 获取所有专业
    public List<String> getAllMajors() {
        return students.stream()
                .map(Student::getMajor)
                .distinct()
                .collect(Collectors.toList());
    }
}
