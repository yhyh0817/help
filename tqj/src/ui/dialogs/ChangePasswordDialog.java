package ui.dialogs;

import utils.ValidationUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ChangePasswordDialog extends JDialog {
    private boolean confirmed;
    private String username;
    private JPasswordField oldPasswordField;
    private JPasswordField newPasswordField;
    private JPasswordField confirmPasswordField;
    private JButton okButton;
    private JButton cancelButton;

    public ChangePasswordDialog(String username) {
        this.username = username;
        setTitle("修改密码");
        setModal(true);
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        initComponents();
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

        // 用户名
        JLabel usernameLabel = new JLabel("用户名:");
        JLabel usernameValueLabel = new JLabel(username);
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(usernameLabel, gbc);
        gbc.gridx = 1;
        panel.add(usernameValueLabel, gbc);

        // 旧密码
        JLabel oldPasswordLabel = new JLabel("旧密码:");
        oldPasswordField = new JPasswordField(20);
        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(oldPasswordLabel, gbc);
        gbc.gridx = 1;
        panel.add(oldPasswordField, gbc);

        // 新密码
        JLabel newPasswordLabel = new JLabel("新密码:");
        newPasswordField = new JPasswordField(20);
        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(newPasswordLabel, gbc);
        gbc.gridx = 1;
        panel.add(newPasswordField, gbc);

        // 确认新密码
        JLabel confirmPasswordLabel = new JLabel("确认新密码:");
        confirmPasswordField = new JPasswordField(20);
        gbc.gridx = 0;
        gbc.gridy = 3;
        panel.add(confirmPasswordLabel, gbc);
        gbc.gridx = 1;
        panel.add(confirmPasswordField, gbc);

        // 按钮
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        okButton = new JButton("确定");
        cancelButton = new JButton("取消");
        buttonPanel.add(okButton);
        buttonPanel.add(cancelButton);

        gbc.gridx = 0;
        gbc.gridy = 4;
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

    private boolean validateInput() {
        // 验证旧密码
        String oldPassword = new String(oldPasswordField.getPassword());
        if (oldPassword.isEmpty()) {
            JOptionPane.showMessageDialog(this, "旧密码不能为空", "错误", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        // 验证新密码
        String newPassword = new String(newPasswordField.getPassword());
        if (!ValidationUtils.isValidPassword(newPassword)) {
            JOptionPane.showMessageDialog(this, "新密码长度应为6-20个字符", "错误", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        // 验证确认新密码
        String confirmPassword = new String(confirmPasswordField.getPassword());
        if (!newPassword.equals(confirmPassword)) {
            JOptionPane.showMessageDialog(this, "两次输入的密码不一致", "错误", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        return true;
    }

    public boolean isConfirmed() {
        return confirmed;
    }

    public String getOldPassword() {
        return new String(oldPasswordField.getPassword());
    }

    public String getNewPassword() {
        return new String(newPasswordField.getPassword());
    }
}
