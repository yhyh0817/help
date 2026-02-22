package ui.dialogs;

import model.Course;
import utils.ValidationUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class EditCourseDialog extends JDialog {
    private boolean confirmed;
    private Course course;
    private JTextField idField;
    private JTextField nameField;
    private JTextField creditsField;
    private JTextField hoursField;
    private JTextField teacherField;
    private JTextArea descriptionArea;
    private JButton okButton;
    private JButton cancelButton;

    public EditCourseDialog(Course course) {
        this.course = course;
        setTitle("编辑课程");
        setModal(true);
        setSize(400, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        initComponents();
        loadCourseData();
        confirmed = false;
    }

    private void initComponents() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        // 课程号
        JLabel idLabel = new JLabel("课程号:");
        idField = new JTextField(20);
        idField.setEditable(false); // 课程号不可编辑
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(idLabel, gbc);
        gbc.gridx = 1;
        panel.add(idField, gbc);

        // 课程名称
        JLabel nameLabel = new JLabel("课程名称:");
        nameField = new JTextField(20);
        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(nameLabel, gbc);
        gbc.gridx = 1;
        panel.add(nameField, gbc);

        // 学分
        JLabel creditsLabel = new JLabel("学分:");
        creditsField = new JTextField(20);
        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(creditsLabel, gbc);
        gbc.gridx = 1;
        panel.add(creditsField, gbc);

        // 学时
        JLabel hoursLabel = new JLabel("学时:");
        hoursField = new JTextField(20);
        gbc.gridx = 0;
        gbc.gridy = 3;
        panel.add(hoursLabel, gbc);
        gbc.gridx = 1;
        panel.add(hoursField, gbc);

        // 任课教师
        JLabel teacherLabel = new JLabel("任课教师:");
        teacherField = new JTextField(20);
        gbc.gridx = 0;
        gbc.gridy = 4;
        panel.add(teacherLabel, gbc);
        gbc.gridx = 1;
        panel.add(teacherField, gbc);

        // 课程描述
        JLabel descriptionLabel = new JLabel("课程描述:");
        descriptionArea = new JTextArea(4, 20);
        descriptionArea.setLineWrap(true);
        JScrollPane scrollPane = new JScrollPane(descriptionArea);
        gbc.gridx = 0;
        gbc.gridy = 5;
        panel.add(descriptionLabel, gbc);
        gbc.gridx = 1;
        panel.add(scrollPane, gbc);

        // 按钮
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        okButton = new JButton("确定");
        cancelButton = new JButton("取消");
        buttonPanel.add(okButton);
        buttonPanel.add(cancelButton);

        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(buttonPanel, gbc);

        add(panel);

        // 添加事件监听器
        okButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (validateInput()) {
                    confirmed = true;
                    updateCourse();
                    dispose();
                }
            }
        });

        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                confirmed = false;
                dispose();
            }
        });
    }

    private void loadCourseData() {
        idField.setText(course.getId());
        nameField.setText(course.getName());
        creditsField.setText(String.valueOf(course.getCredits()));
        hoursField.setText(String.valueOf(course.getHours()));
        teacherField.setText(course.getTeacher());
        descriptionArea.setText(course.getDescription());
    }

    private boolean validateInput() {
        // 验证课程名称
        String name = nameField.getText().trim();
        if (name.isEmpty() || name.length() > 50) {
            JOptionPane.showMessageDialog(this, "课程名称不能为空且长度不能超过50个字符", "错误", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        // 验证学分
        try {
            int credits = Integer.parseInt(creditsField.getText().trim());
            if (credits < 1 || credits > 10) {
                JOptionPane.showMessageDialog(this, "学分应在1-10之间", "错误", JOptionPane.ERROR_MESSAGE);
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "学分为数字", "错误", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        // 验证学时
        try {
            int hours = Integer.parseInt(hoursField.getText().trim());
            if (hours < 1) {
                JOptionPane.showMessageDialog(this, "学时必须大于0", "错误", JOptionPane.ERROR_MESSAGE);
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "学时为数字", "错误", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        // 验证教师
        String teacher = teacherField.getText().trim();
        if (teacher.isEmpty() || teacher.length() > 20) {
            JOptionPane.showMessageDialog(this, "教师姓名不能为空且长度不能超过20个字符", "错误", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        return true;
    }

    private void updateCourse() {
        course.setName(nameField.getText().trim());
        course.setCredits(Integer.parseInt(creditsField.getText().trim()));
        course.setHours(Integer.parseInt(hoursField.getText().trim()));
        course.setTeacher(teacherField.getText().trim());
        course.setDescription(descriptionArea.getText().trim());
    }

    public boolean isConfirmed() {
        return confirmed;
    }

    public Course getCourse() {
        return course;
    }
}
