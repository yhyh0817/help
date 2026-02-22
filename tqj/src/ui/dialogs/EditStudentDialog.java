package ui.dialogs;

import model.Student;
import utils.ValidationUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class EditStudentDialog extends JDialog {
    private boolean confirmed;
    private Student student;
    private JTextField idField;
    private JTextField nameField;
    private JComboBox<String> genderComboBox;
    private JTextField ageField;
    private JTextField classNameField;
    private JTextField majorField;
    private JTextField phoneField;
    private JTextField emailField;
    private JButton okButton;
    private JButton cancelButton;

    public EditStudentDialog(Student student) {
        this.student = student;
        setTitle("编辑学生");
        setModal(true);
        setSize(400, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        initComponents();
        loadStudentData();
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

        // 学号
        JLabel idLabel = new JLabel("学号:");
        idField = new JTextField(20);
        idField.setEditable(false); // 学号不可编辑
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(idLabel, gbc);
        gbc.gridx = 1;
        panel.add(idField, gbc);

        // 姓名
        JLabel nameLabel = new JLabel("姓名:");
        nameField = new JTextField(20);
        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(nameLabel, gbc);
        gbc.gridx = 1;
        panel.add(nameField, gbc);

        // 性别
        JLabel genderLabel = new JLabel("性别:");
        genderComboBox = new JComboBox<>(new String[]{"男", "女"});
        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(genderLabel, gbc);
        gbc.gridx = 1;
        panel.add(genderComboBox, gbc);

        // 年龄
        JLabel ageLabel = new JLabel("年龄:");
        ageField = new JTextField(20);
        gbc.gridx = 0;
        gbc.gridy = 3;
        panel.add(ageLabel, gbc);
        gbc.gridx = 1;
        panel.add(ageField, gbc);

        // 班级
        JLabel classNameLabel = new JLabel("班级:");
        classNameField = new JTextField(20);
        gbc.gridx = 0;
        gbc.gridy = 4;
        panel.add(classNameLabel, gbc);
        gbc.gridx = 1;
        panel.add(classNameField, gbc);

        // 专业
        JLabel majorLabel = new JLabel("专业:");
        majorField = new JTextField(20);
        gbc.gridx = 0;
        gbc.gridy = 5;
        panel.add(majorLabel, gbc);
        gbc.gridx = 1;
        panel.add(majorField, gbc);

        // 手机号
        JLabel phoneLabel = new JLabel("手机号:");
        phoneField = new JTextField(20);
        gbc.gridx = 0;
        gbc.gridy = 6;
        panel.add(phoneLabel, gbc);
        gbc.gridx = 1;
        panel.add(phoneField, gbc);

        // 邮箱
        JLabel emailLabel = new JLabel("邮箱:");
        emailField = new JTextField(20);
        gbc.gridx = 0;
        gbc.gridy = 7;
        panel.add(emailLabel, gbc);
        gbc.gridx = 1;
        panel.add(emailField, gbc);

        // 按钮
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        okButton = new JButton("确定");
        cancelButton = new JButton("取消");
        buttonPanel.add(okButton);
        buttonPanel.add(cancelButton);

        gbc.gridx = 0;
        gbc.gridy = 8;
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
                    updateStudent();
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

    private void loadStudentData() {
        idField.setText(student.getId());
        nameField.setText(student.getName());
        genderComboBox.setSelectedItem(student.getGender());
        ageField.setText(String.valueOf(student.getAge()));
        classNameField.setText(student.getClassName());
        majorField.setText(student.getMajor());
        phoneField.setText(student.getPhone());
        emailField.setText(student.getEmail());
    }

    private boolean validateInput() {
        // 验证姓名
        String name = nameField.getText().trim();
        if (!ValidationUtils.isValidName(name)) {
            JOptionPane.showMessageDialog(this, "姓名长度应为2-10个字符", "错误", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        // 验证年龄
        try {
            int age = Integer.parseInt(ageField.getText().trim());
            if (!ValidationUtils.isValidAge(age)) {
                JOptionPane.showMessageDialog(this, "年龄应在10-50之间", "错误", JOptionPane.ERROR_MESSAGE);
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "年龄应为数字", "错误", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        // 验证手机号
        String phone = phoneField.getText().trim();
        if (!ValidationUtils.isValidPhone(phone)) {
            JOptionPane.showMessageDialog(this, "手机号格式不正确", "错误", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        // 验证邮箱
        String email = emailField.getText().trim();
        if (!ValidationUtils.isValidEmail(email)) {
            JOptionPane.showMessageDialog(this, "邮箱格式不正确", "错误", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        return true;
    }

    private void updateStudent() {
        student.setName(nameField.getText().trim());
        student.setGender((String) genderComboBox.getSelectedItem());
        student.setAge(Integer.parseInt(ageField.getText().trim()));
        student.setClassName(classNameField.getText().trim());
        student.setMajor(majorField.getText().trim());
        student.setPhone(phoneField.getText().trim());
        student.setEmail(emailField.getText().trim());
    }

    public boolean isConfirmed() {
        return confirmed;
    }

    public Student getStudent() {
        return student;
    }
}
