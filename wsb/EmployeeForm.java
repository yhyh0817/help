import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class EmployeeForm extends JPanel {
    private EmployeeManagementSystem system;
    private EmployeeDataManager dataManager;
    private JTextField idField;
    private JTextField nameField;
    private JTextField ageField;
    private JTextField departmentField;
    private JTextField salaryField;
    private JButton saveButton;
    private JButton clearButton;
    private int editingIndex = -1;
    
    public EmployeeForm(EmployeeManagementSystem system, EmployeeDataManager dataManager) {
        this.system = system;
        this.dataManager = dataManager;
        initComponents();
    }
    
    private void initComponents() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;
        
        // ID
        gbc.gridx = 0;
        gbc.gridy = 0;
        add(new JLabel("员工ID:"), gbc);
        
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        idField = new JTextField(20);
        add(idField, gbc);
        
        // 姓名
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        add(new JLabel("姓名:"), gbc);
        
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        nameField = new JTextField(20);
        add(nameField, gbc);
        
        // 年龄
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        add(new JLabel("年龄:"), gbc);
        
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        ageField = new JTextField(20);
        add(ageField, gbc);
        
        // 部门
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        add(new JLabel("部门:"), gbc);
        
        gbc.gridx = 1;
        gbc.gridy = 3;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        departmentField = new JTextField(20);
        add(departmentField, gbc);
        
        // 薪资
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        add(new JLabel("薪资:"), gbc);
        
        gbc.gridx = 1;
        gbc.gridy = 4;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        salaryField = new JTextField(20);
        add(salaryField, gbc);
        
        // 按钮
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        gbc.anchor = GridBagConstraints.CENTER;
        JPanel buttonPanel = new JPanel();
        saveButton = new JButton("保存");
        clearButton = new JButton("清空");
        buttonPanel.add(saveButton);
        buttonPanel.add(clearButton);
        add(buttonPanel, gbc);
        
        // 事件监听
        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveEmployee();
            }
        });
        
        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearForm();
            }
        });
    }
    
    public void editEmployee(int index, Employee employee) {
        editingIndex = index;
        idField.setText(employee.getId());
        nameField.setText(employee.getName());
        ageField.setText(String.valueOf(employee.getAge()));
        departmentField.setText(employee.getDepartment());
        salaryField.setText(String.valueOf(employee.getSalary()));
    }
    
    private void saveEmployee() {
        try {
            String id = idField.getText();
            String name = nameField.getText();
            int age = Integer.parseInt(ageField.getText());
            String department = departmentField.getText();
            double salary = Double.parseDouble(salaryField.getText());
            
            Employee employee = new Employee(id, name, age, department, salary);
            
            if (editingIndex >= 0) {
                dataManager.updateEmployee(editingIndex, employee);
                JOptionPane.showMessageDialog(this, "员工信息更新成功！");
            } else {
                dataManager.addEmployee(employee);
                JOptionPane.showMessageDialog(this, "员工添加成功！");
            }
            
            clearForm();
            system.refreshEmployeeList();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "请输入正确的数字格式！", "错误", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "保存失败：" + ex.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void clearForm() {
        editingIndex = -1;
        idField.setText("");
        nameField.setText("");
        ageField.setText("");
        departmentField.setText("");
        salaryField.setText("");
    }
}