import java.util.List;

public class StudentManagementSystem {
    public static void main(String[] args) {
        DataManager dataManager = new DataManager();
        List<Student> students = dataManager.loadStudents();
        
        StudentGUI gui = new StudentGUI(students, dataManager);
        gui.setVisible(true);
    }
}