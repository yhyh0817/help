package com.phonebook.view;

import com.phonebook.model.Contact;

import javax.swing.*;
import java.awt.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ContactDialog extends JDialog {
    private boolean confirmed;
    private Contact contact;
    private JTextField nameField;
    private JTextField phoneField;
    private JTextField emailField;
    private JTextField addressField;
    private JTextField birthdayField;
    private SimpleDateFormat sdf;

    public ContactDialog(Frame owner, String title) {
        super(owner, title, true);
        confirmed = false;
        contact = new Contact();
        sdf = new SimpleDateFormat("yyyy-MM-dd");
        initUI();
    }

    public ContactDialog(Frame owner, String title, Contact contact) {
        super(owner, title, true);
        confirmed = false;
        this.contact = contact;
        sdf = new SimpleDateFormat("yyyy-MM-dd");
        initUI();
        fillFields();
    }

    private void initUI() {
        setSize(400, 300);
        setLocationRelativeTo(getOwner());
        setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        // 姓名
        gbc.gridx = 0;
        gbc.gridy = 0;
        inputPanel.add(new JLabel("姓名:"), gbc);
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        nameField = new JTextField(20);
        inputPanel.add(nameField, gbc);

        // 电话
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.NONE;
        inputPanel.add(new JLabel("电话:"), gbc);
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        phoneField = new JTextField(20);
        inputPanel.add(phoneField, gbc);

        // 邮箱
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.NONE;
        inputPanel.add(new JLabel("邮箱:"), gbc);
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        emailField = new JTextField(20);
        inputPanel.add(emailField, gbc);

        // 地址
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.NONE;
        inputPanel.add(new JLabel("地址:"), gbc);
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        addressField = new JTextField(20);
        inputPanel.add(addressField, gbc);

        // 生日
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.NONE;
        inputPanel.add(new JLabel("生日:"), gbc);
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        birthdayField = new JTextField(20);
        birthdayField.setToolTipText("格式: yyyy-MM-dd");
        inputPanel.add(birthdayField, gbc);

        add(inputPanel, BorderLayout.CENTER);

        // 按钮面板
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton okButton = new JButton("确定");
        okButton.addActionListener(e -> confirm());
        JButton cancelButton = new JButton("取消");
        cancelButton.addActionListener(e -> dispose());
        buttonPanel.add(okButton);
        buttonPanel.add(cancelButton);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void fillFields() {
        nameField.setText(contact.getName());
        phoneField.setText(contact.getPhone());
        emailField.setText(contact.getEmail());
        addressField.setText(contact.getAddress());
        if (contact.getBirthday() != null) {
            birthdayField.setText(sdf.format(contact.getBirthday()));
        }
    }

    private void confirm() {
        if (nameField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "姓名不能为空");
            return;
        }
        if (phoneField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "电话不能为空");
            return;
        }

        contact.setName(nameField.getText().trim());
        contact.setPhone(phoneField.getText().trim());
        contact.setEmail(emailField.getText().trim());
        contact.setAddress(addressField.getText().trim());

        if (!birthdayField.getText().trim().isEmpty()) {
            try {
                Date birthday = sdf.parse(birthdayField.getText().trim());
                contact.setBirthday(birthday);
            } catch (ParseException e) {
                JOptionPane.showMessageDialog(this, "生日格式不正确，请使用 yyyy-MM-dd 格式");
                return;
            }
        } else {
            contact.setBirthday(null);
        }

        confirmed = true;
        dispose();
    }

    public boolean isConfirmed() {
        return confirmed;
    }

    public Contact getContact() {
        return contact;
    }
}