import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;

public class EmployeeManagementSystem extends JFrame {
    private JTabbedPane tabbedPane;
    private EmployeeForm employeeForm;
    private EmployeeList employeeList;
    private EmployeeDataManager dataManager;
    
    public EmployeeManagementSystem() {
        setTitle("员工管理系统");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        dataManager = new EmployeeDataManager();
        employeeForm = new EmployeeForm(this, dataManager);
        employeeList = new EmployeeList(this, dataManager);
        
        tabbedPane = new JTabbedPane();
        tabbedPane.addTab("员工列表", employeeList);
        tabbedPane.addTab("添加/编辑员工", employeeForm);
        
        add(tabbedPane);
    }
    
    public void refreshEmployeeList() {
        employeeList.refreshList();
    }
    
    public void editEmployee(int index, Employee employee) {
        tabbedPane.setSelectedIndex(1);
        employeeForm.editEmployee(index, employee);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            EmployeeManagementSystem system = new EmployeeManagementSystem();
            system.setVisible(true);
        });
    }
}