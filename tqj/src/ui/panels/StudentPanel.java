package ui.panels;

import model.Student;
import manager.StudentManager;
import ui.dialogs.AddStudentDialog;
import ui.dialogs.EditStudentDialog;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.util.List;

public class StudentPanel extends JPanel {
    private StudentManager studentManager;
    private JTable studentTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private JButton addButton;
    private JButton editButton;
    private JButton deleteButton;
    private JButton searchButton;
    private JButton refreshButton;

    public StudentPanel() {
        initComponents();
        initData();
        loadStudents();
    }

    private void initComponents() {
        setLayout(new BorderLayout());

        // 创建顶部搜索面板
        JPanel searchPanel = new JPanel();
        searchPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        searchPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel searchLabel = new JLabel("搜索:");
        searchField = new JTextField(20);
        searchButton = new JButton("搜索");
        refreshButton = new JButton("刷新");

        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(refreshButton);

        add(searchPanel, BorderLayout.NORTH);

        // 创建表格面板
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));

        // 创建表格模型
        String[] columnNames = {"学号", "姓名", "性别", "年龄", "班级", "专业", "手机号", "邮箱"};
        tableModel = new DefaultTableModel(columnNames, 0);
        studentTable = new JTable(tableModel);
        studentTable.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        JScrollPane scrollPane = new JScrollPane(studentTable);
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        add(tablePanel, BorderLayout.CENTER);

        // 创建底部按钮面板
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        addButton = new JButton("添加学生");
        editButton = new JButton("编辑学生");
        deleteButton = new JButton("删除学生");

        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);

        add(buttonPanel, BorderLayout.SOUTH);

        // 添加事件监听器
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addStudent();
            }
        });

        editButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                editStudent();
            }
        });

        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteStudent();
            }
        });

        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                searchStudents();
            }
        });

        refreshButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadStudents();
            }
        });
    }

    private void initData() {
        studentManager = new StudentManager();
    }

    private void loadStudents() {
        try {
            List<Student> students = studentManager.getAllStudents();
            updateTable(students);
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "加载学生信息失败: " + e.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateTable(List<Student> students) {
        tableModel.setRowCount(0);
        for (Student student : students) {
            Object[] row = {
                    student.getId(),
                    student.getName(),
                    student.getGender(),
                    student.getAge(),
                    student.getClassName(),
                    student.getMajor(),
                    student.getPhone(),
                    student.getEmail()
            };
            tableModel.addRow(row);
        }
    }

    private void addStudent() {
        AddStudentDialog dialog = new AddStudentDialog();
        dialog.setVisible(true);
        if (dialog.isConfirmed()) {
            Student student = dialog.getStudent();
            try {
                studentManager.addStudent(student);
                loadStudents();
                JOptionPane.showMessageDialog(this, "添加学生成功", "成功", JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "添加学生失败: " + e.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void editStudent() {
        int selectedRow = studentTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "请选择要编辑的学生", "提示", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String studentId = (String) tableModel.getValueAt(selectedRow, 0);
        Student student = studentManager.findStudentById(studentId);
        if (student == null) {
            JOptionPane.showMessageDialog(this, "学生信息不存在", "错误", JOptionPane.ERROR_MESSAGE);
            return;
        }

        EditStudentDialog dialog = new EditStudentDialog(student);
        dialog.setVisible(true);
        if (dialog.isConfirmed()) {
            Student updatedStudent = dialog.getStudent();
            try {
                studentManager.updateStudent(updatedStudent);
                loadStudents();
                JOptionPane.showMessageDialog(this, "编辑学生成功", "成功", JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "编辑学生失败: " + e.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void deleteStudent() {
        int selectedRow = studentTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "请选择要删除的学生", "提示", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "确定要删除该学生吗？", "确认", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            String studentId = (String) tableModel.getValueAt(selectedRow, 0);
            try {
                studentManager.deleteStudent(studentId);
                loadStudents();
                JOptionPane.showMessageDialog(this, "删除学生成功", "成功", JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "删除学生失败: " + e.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void searchStudents() {
        String keyword = searchField.getText().trim();
        if (keyword.isEmpty()) {
            loadStudents();
            return;
        }

        List<Student> students = studentManager.findStudentsByName(keyword);
        updateTable(students);
    }
}
