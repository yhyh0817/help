package ui.panels;

import model.Score;
import model.Student;
import model.Course;
import manager.ScoreManager;
import manager.StudentManager;
import manager.CourseManager;
import ui.dialogs.AddScoreDialog;
import ui.dialogs.EditScoreDialog;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.util.List;

public class ScorePanel extends JPanel {
    private ScoreManager scoreManager;
    private StudentManager studentManager;
    private CourseManager courseManager;
    private JTable scoreTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private JButton addButton;
    private JButton editButton;
    private JButton deleteButton;
    private JButton searchButton;
    private JButton refreshButton;
    private JButton statsButton;

    public ScorePanel() {
        initComponents();
        initData();
        loadScores();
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
        statsButton = new JButton("成绩统计");

        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(refreshButton);
        searchPanel.add(statsButton);

        add(searchPanel, BorderLayout.NORTH);

        // 创建表格面板
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));

        // 创建表格模型
        String[] columnNames = {"序号", "学生ID", "学生姓名", "课程ID", "课程名称", "成绩", "学期", "学年"};
        tableModel = new DefaultTableModel(columnNames, 0);
        scoreTable = new JTable(tableModel);
        scoreTable.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        JScrollPane scrollPane = new JScrollPane(scoreTable);
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        add(tablePanel, BorderLayout.CENTER);

        // 创建底部按钮面板
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        addButton = new JButton("添加成绩");
        editButton = new JButton("编辑成绩");
        deleteButton = new JButton("删除成绩");

        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);

        add(buttonPanel, BorderLayout.SOUTH);

        // 添加事件监听器
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addScore();
            }
        });

        editButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                editScore();
            }
        });

        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteScore();
            }
        });

        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                searchScores();
            }
        });

        refreshButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadScores();
            }
        });

        statsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showScoreStats();
            }
        });
    }

    private void initData() {
        scoreManager = new ScoreManager();
        studentManager = new StudentManager();
        courseManager = new CourseManager();
    }

    private void loadScores() {
        try {
            List<Score> scores = scoreManager.getAllScores();
            updateTable(scores);
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "加载成绩信息失败: " + e.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateTable(List<Score> scores) {
        tableModel.setRowCount(0);
        for (int i = 0; i < scores.size(); i++) {
            Score score = scores.get(i);
            String studentName = "未知";
            String courseName = "未知";
            
            // 获取学生姓名
            if (studentManager != null) {
                Student student = studentManager.findStudentById(score.getStudentId());
                if (student != null) {
                    studentName = student.getName();
                }
            }
            
            // 获取课程名称
            if (courseManager != null) {
                Course course = courseManager.findCourseById(score.getCourseId());
                if (course != null) {
                    courseName = course.getName();
                }
            }
            
            Object[] row = {
                    i + 1,
                    score.getStudentId(),
                    studentName,
                    score.getCourseId(),
                    courseName,
                    score.getScore(),
                    score.getSemester(),
                    score.getYear()
            };
            tableModel.addRow(row);
        }
    }

    private void addScore() {
        AddScoreDialog dialog = new AddScoreDialog();
        dialog.setVisible(true);
        if (dialog.isConfirmed()) {
            Score score = dialog.getScore();
            try {
                scoreManager.addScore(score);
                loadScores();
                JOptionPane.showMessageDialog(this, "添加成绩成功", "成功", JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "添加成绩失败: " + e.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void editScore() {
        int selectedRow = scoreTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "请选择要编辑的成绩", "提示", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // 注意：这里需要根据实际情况获取成绩ID
        // 由于表格中没有直接显示成绩ID，我们需要通过其他方式获取
        // 这里简化处理，仅作为示例
        JOptionPane.showMessageDialog(this, "编辑功能需要根据实际情况实现", "提示", JOptionPane.INFORMATION_MESSAGE);
    }

    private void deleteScore() {
        int selectedRow = scoreTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "请选择要删除的成绩", "提示", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "确定要删除该成绩吗？", "确认", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            // 注意：这里需要根据实际情况获取成绩ID
            // 由于表格中没有直接显示成绩ID，我们需要通过其他方式获取
            // 这里简化处理，仅作为示例
            JOptionPane.showMessageDialog(this, "删除功能需要根据实际情况实现", "提示", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void searchScores() {
        String keyword = searchField.getText().trim();
        if (keyword.isEmpty()) {
            loadScores();
            return;
        }

        // 这里简化处理，仅作为示例
        List<Score> scores = scoreManager.getAllScores();
        updateTable(scores);
    }

    private void showScoreStats() {
        // 这里简化处理，仅作为示例
        JOptionPane.showMessageDialog(this, "成绩统计功能需要根据实际情况实现", "提示", JOptionPane.INFORMATION_MESSAGE);
    }
}
