package ui.panels;

import model.User;
import manager.UserManager;
import ui.dialogs.ChangePasswordDialog;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.util.List;

public class UserPanel extends JPanel {
    private String currentUser;
    private UserManager userManager;
    private JTable userTable;
    private DefaultTableModel tableModel;
    private JButton changePasswordButton;
    private JButton refreshButton;

    public UserPanel(String username) {
        this.currentUser = username;
        initComponents();
        initData();
        loadUsers();
    }

    private void initComponents() {
        setLayout(new BorderLayout());

        // 创建顶部按钮面板
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        changePasswordButton = new JButton("修改密码");
        refreshButton = new JButton("刷新");

        buttonPanel.add(changePasswordButton);
        buttonPanel.add(refreshButton);

        add(buttonPanel, BorderLayout.NORTH);

        // 创建表格面板
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));

        // 创建表格模型
        String[] columnNames = {"用户名", "姓名", "角色"};
        tableModel = new DefaultTableModel(columnNames, 0);
        userTable = new JTable(tableModel);
        userTable.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        JScrollPane scrollPane = new JScrollPane(userTable);
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        add(tablePanel, BorderLayout.CENTER);

        // 添加事件监听器
        changePasswordButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                changePassword();
            }
        });

        refreshButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadUsers();
            }
        });
    }

    private void initData() {
        userManager = new UserManager();
    }

    private void loadUsers() {
        try {
            List<User> users = userManager.getAllUsers();
            updateTable(users);
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "加载用户信息失败: " + e.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateTable(List<User> users) {
        tableModel.setRowCount(0);
        for (User user : users) {
            Object[] row = {
                    user.getUsername(),
                    user.getName(),
                    user.getRole()
            };
            tableModel.addRow(row);
        }
    }

    private void changePassword() {
        ChangePasswordDialog dialog = new ChangePasswordDialog(currentUser);
        dialog.setVisible(true);
        if (dialog.isConfirmed()) {
            String oldPassword = dialog.getOldPassword();
            String newPassword = dialog.getNewPassword();
            try {
                boolean success = userManager.changePassword(currentUser, oldPassword, newPassword);
                if (success) {
                    JOptionPane.showMessageDialog(this, "密码修改成功", "成功", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, "密码修改失败，原密码错误", "错误", JOptionPane.ERROR_MESSAGE);
                }
            } catch (IOException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "密码修改失败: " + e.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
