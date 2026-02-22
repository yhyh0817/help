package ui.panels;

import model.Course;
import manager.CourseManager;
import ui.dialogs.AddCourseDialog;
import ui.dialogs.EditCourseDialog;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.util.List;

public class CoursePanel extends JPanel {
    private CourseManager courseManager;
    private JTable courseTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private JButton addButton;
    private JButton editButton;
    private JButton deleteButton;
    private JButton searchButton;
    private JButton refreshButton;

    public CoursePanel() {
        initComponents();
        initData();
        loadCourses();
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
        String[] columnNames = {"课程号", "课程名称", "学分", "学时", "任课教师", "课程描述"};
        tableModel = new DefaultTableModel(columnNames, 0);
        courseTable = new JTable(tableModel);
        courseTable.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        JScrollPane scrollPane = new JScrollPane(courseTable);
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        add(tablePanel, BorderLayout.CENTER);

        // 创建底部按钮面板
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        addButton = new JButton("添加课程");
        editButton = new JButton("编辑课程");
        deleteButton = new JButton("删除课程");

        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);

        add(buttonPanel, BorderLayout.SOUTH);

        // 添加事件监听器
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addCourse();
            }
        });

        editButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                editCourse();
            }
        });

        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteCourse();
            }
        });

        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                searchCourses();
            }
        });

        refreshButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadCourses();
            }
        });
    }

    private void initData() {
        courseManager = new CourseManager();
    }

    private void loadCourses() {
        try {
            List<Course> courses = courseManager.getAllCourses();
            updateTable(courses);
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "加载课程信息失败: " + e.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateTable(List<Course> courses) {
        tableModel.setRowCount(0);
        for (Course course : courses) {
            Object[] row = {
                    course.getId(),
                    course.getName(),
                    course.getCredits(),
                    course.getHours(),
                    course.getTeacher(),
                    course.getDescription()
            };
            tableModel.addRow(row);
        }
    }

    private void addCourse() {
        AddCourseDialog dialog = new AddCourseDialog();
        dialog.setVisible(true);
        if (dialog.isConfirmed()) {
            Course course = dialog.getCourse();
            try {
                courseManager.addCourse(course);
                loadCourses();
                JOptionPane.showMessageDialog(this, "添加课程成功", "成功", JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "添加课程失败: " + e.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void editCourse() {
        int selectedRow = courseTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "请选择要编辑的课程", "提示", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String courseId = (String) tableModel.getValueAt(selectedRow, 0);
        Course course = courseManager.findCourseById(courseId);
        if (course == null) {
            JOptionPane.showMessageDialog(this, "课程信息不存在", "错误", JOptionPane.ERROR_MESSAGE);
            return;
        }

        EditCourseDialog dialog = new EditCourseDialog(course);
        dialog.setVisible(true);
        if (dialog.isConfirmed()) {
            Course updatedCourse = dialog.getCourse();
            try {
                courseManager.updateCourse(updatedCourse);
                loadCourses();
                JOptionPane.showMessageDialog(this, "编辑课程成功", "成功", JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "编辑课程失败: " + e.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void deleteCourse() {
        int selectedRow = courseTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "请选择要删除的课程", "提示", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "确定要删除该课程吗？", "确认", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            String courseId = (String) tableModel.getValueAt(selectedRow, 0);
            try {
                courseManager.deleteCourse(courseId);
                loadCourses();
                JOptionPane.showMessageDialog(this, "删除课程成功", "成功", JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "删除课程失败: " + e.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void searchCourses() {
        String keyword = searchField.getText().trim();
        if (keyword.isEmpty()) {
            loadCourses();
            return;
        }

        List<Course> courses = courseManager.findCoursesByName(keyword);
        updateTable(courses);
    }
}
