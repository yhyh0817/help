import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class StudentGUI extends JFrame {
    private List<Student> students;
    private DataManager dataManager;
    private JTable studentTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;

    public StudentGUI(List<Student> students, DataManager dataManager) {
        this.students = students;
        this.dataManager = dataManager;
        initUI();
    }

    private void initUI() {
        setTitle("学生管理系统");
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());

        JPanel topPanel = new JPanel(new FlowLayout());
        JButton addButton = new JButton("添加学生");
        JButton editButton = new JButton("修改学生");
        JButton deleteButton = new JButton("删除学生");
        JButton refreshButton = new JButton("刷新列表");

        searchField = new JTextField(20);
        JButton searchButton = new JButton("搜索");

        topPanel.add(addButton);
        topPanel.add(editButton);
        topPanel.add(deleteButton);
        topPanel.add(refreshButton);
        topPanel.add(new JLabel("搜索:"));
        topPanel.add(searchField);
        topPanel.add(searchButton);

        String[] columnNames = {"ID", "姓名", "年龄", "性别", "班级"};
        tableModel = new DefaultTableModel(columnNames, 0);
        studentTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(studentTable);

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        add(mainPanel);

        loadStudentsToTable();

        addButton.addActionListener(e -> showAddStudentDialog());
        editButton.addActionListener(e -> showEditStudentDialog());
        deleteButton.addActionListener(e -> deleteStudent());
        refreshButton.addActionListener(e -> refreshTable());
        searchButton.addActionListener(e -> searchStudents());

        searchField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    searchStudents();
                }
            }
        });
    }

    private void loadStudentsToTable() {
        tableModel.setRowCount(0);
        for (Student student : students) {
            Object[] row = {
                student.getId(),
                student.getName(),
                student.getAge(),
                student.getGender(),
                student.getClassName()
            };
            tableModel.addRow(row);
        }
    }

    private void showAddStudentDialog() {
        JDialog dialog = new JDialog(this, "添加学生", true);
        dialog.setSize(400, 300);
        dialog.setLocationRelativeTo(this);

        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField ageField = new JTextField();
        JComboBox<String> genderComboBox = new JComboBox<>(new String[]{"男", "女"});
        JTextField classNameField = new JTextField();

        panel.add(new JLabel("ID:"));
        panel.add(idField);
        panel.add(new JLabel("姓名:"));
        panel.add(nameField);
        panel.add(new JLabel("年龄:"));
        panel.add(ageField);
        panel.add(new JLabel("性别:"));
        panel.add(genderComboBox);
        panel.add(new JLabel("班级:"));
        panel.add(classNameField);

        JButton saveButton = new JButton("保存");
        JButton cancelButton = new JButton("取消");

        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);

        dialog.add(panel, BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);

        saveButton.addActionListener(e -> {
            try {
                String id = idField.getText().trim();
                String name = nameField.getText().trim();
                int age = Integer.parseInt(ageField.getText().trim());
                String gender = (String) genderComboBox.getSelectedItem();
                String className = classNameField.getText().trim();

                if (id.isEmpty() || name.isEmpty() || className.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "请填写所有必填字段", "错误", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                for (Student student : students) {
                    if (student.getId().equals(id)) {
                        JOptionPane.showMessageDialog(dialog, "ID已存在", "错误", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                }

                Student newStudent = new Student(id, name, age, gender, className);
                students.add(newStudent);
                dataManager.saveStudents(students);
                loadStudentsToTable();
                dialog.dispose();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "年龄必须是数字", "错误", JOptionPane.ERROR_MESSAGE);
            }
        });

        cancelButton.addActionListener(e -> dialog.dispose());

        dialog.setVisible(true);
    }

    private void showEditStudentDialog() {
        int selectedRow = studentTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "请选择要修改的学生", "提示", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        String id = (String) tableModel.getValueAt(selectedRow, 0);
        final Student studentToEdit;
        Student temp = null;
        for (Student student : students) {
            if (student.getId().equals(id)) {
                temp = student;
                break;
            }
        }
        studentToEdit = temp;

        if (studentToEdit == null) return;

        JDialog dialog = new JDialog(this, "修改学生", true);
        dialog.setSize(400, 300);
        dialog.setLocationRelativeTo(this);

        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JTextField idField = new JTextField(studentToEdit.getId());
        idField.setEditable(false);
        JTextField nameField = new JTextField(studentToEdit.getName());
        JTextField ageField = new JTextField(String.valueOf(studentToEdit.getAge()));
        JComboBox<String> genderComboBox = new JComboBox<>(new String[]{"男", "女"});
        genderComboBox.setSelectedItem(studentToEdit.getGender());
        JTextField classNameField = new JTextField(studentToEdit.getClassName());

        panel.add(new JLabel("ID:"));
        panel.add(idField);
        panel.add(new JLabel("姓名:"));
        panel.add(nameField);
        panel.add(new JLabel("年龄:"));
        panel.add(ageField);
        panel.add(new JLabel("性别:"));
        panel.add(genderComboBox);
        panel.add(new JLabel("班级:"));
        panel.add(classNameField);

        JButton saveButton = new JButton("保存");
        JButton cancelButton = new JButton("取消");

        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);

        dialog.add(panel, BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);

        saveButton.addActionListener(e -> {
            try {
                String name = nameField.getText().trim();
                int age = Integer.parseInt(ageField.getText().trim());
                String gender = (String) genderComboBox.getSelectedItem();
                String className = classNameField.getText().trim();

                if (name.isEmpty() || className.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "请填写所有必填字段", "错误", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                studentToEdit.setName(name);
                studentToEdit.setAge(age);
                studentToEdit.setGender(gender);
                studentToEdit.setClassName(className);

                dataManager.saveStudents(students);
                loadStudentsToTable();
                dialog.dispose();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "年龄必须是数字", "错误", JOptionPane.ERROR_MESSAGE);
            }
        });

        cancelButton.addActionListener(e -> dialog.dispose());

        dialog.setVisible(true);
    }

    private void deleteStudent() {
        int selectedRow = studentTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "请选择要删除的学生", "提示", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "确定要删除这个学生吗？", "确认删除", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) return;

        String id = (String) tableModel.getValueAt(selectedRow, 0);
        students.removeIf(student -> student.getId().equals(id));
        dataManager.saveStudents(students);
        loadStudentsToTable();
    }

    private void refreshTable() {
        searchField.setText("");
        loadStudentsToTable();
    }

    private void searchStudents() {
        String keyword = searchField.getText().trim().toLowerCase();
        tableModel.setRowCount(0);
        for (Student student : students) {
            if (student.getId().toLowerCase().contains(keyword) ||
                student.getName().toLowerCase().contains(keyword) ||
                student.getClassName().toLowerCase().contains(keyword)) {
                Object[] row = {
                    student.getId(),
                    student.getName(),
                    student.getAge(),
                    student.getGender(),
                    student.getClassName()
                };
                tableModel.addRow(row);
            }
        }
    }
}