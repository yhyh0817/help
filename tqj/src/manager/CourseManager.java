package manager;

import model.Course;
import storage.JsonStorage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class CourseManager {
    private List<Course> courses;

    public CourseManager() {
        try {
            courses = JsonStorage.loadCourses();
        } catch (Exception e) {
            e.printStackTrace();
            courses = new ArrayList<>();
        }
    }

    // 添加课程
    public void addCourse(Course course) throws IOException {
        courses.add(course);
        saveData();
    }

    // 更新课程信息
    public void updateCourse(Course course) throws IOException {
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).getId().equals(course.getId())) {
                courses.set(i, course);
                saveData();
                return;
            }
        }
    }

    // 删除课程
    public void deleteCourse(String id) throws IOException {
        courses.removeIf(course -> course.getId().equals(id));
        saveData();
    }

    // 根据ID查找课程
    public Course findCourseById(String id) {
        return courses.stream()
                .filter(course -> course.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    // 根据名称查找课程
    public List<Course> findCoursesByName(String name) {
        return courses.stream()
                .filter(course -> course.getName().contains(name))
                .collect(Collectors.toList());
    }

    // 根据教师查找课程
    public List<Course> findCoursesByTeacher(String teacher) {
        return courses.stream()
                .filter(course -> course.getTeacher().contains(teacher))
                .collect(Collectors.toList());
    }

    // 获取所有课程
    public List<Course> getAllCourses() {
        return courses;
    }

    // 保存数据
    private void saveData() throws IOException {
        JsonStorage.saveCourses(courses);
    }

    // 获取所有教师
    public List<String> getAllTeachers() {
        return courses.stream()
                .map(Course::getTeacher)
                .distinct()
                .collect(Collectors.toList());
    }
}
