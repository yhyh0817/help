package view;

import controller.CustomerController;
import model.Customer;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class CustomerPanel extends JPanel {
    private JTextField idField, nameField, phoneField, balanceField;
    private JButton addBtn, updateBtn, deleteBtn, refreshBtn;
    private JTable table;
    private DefaultTableModel model;
    private CustomerController customerController;

    public CustomerPanel() {
        customerController = new CustomerController();
        setLayout(new BorderLayout());

        // 表单区域
        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        formPanel.add(new JLabel("客户ID:"));
        idField = new JTextField();
        formPanel.add(idField);

        formPanel.add(new JLabel("客户姓名:"));
        nameField = new JTextField();
        formPanel.add(nameField);

        formPanel.add(new JLabel("联系电话:"));
        phoneField = new JTextField();
        formPanel.add(phoneField);

        formPanel.add(new JLabel("账户余额:"));
        balanceField = new JTextField();
        formPanel.add(balanceField);

        // 按钮区域
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        addBtn = new JButton("添加");
        updateBtn = new JButton("修改");
        deleteBtn = new JButton("删除");
        refreshBtn = new JButton("刷新");

        btnPanel.add(addBtn);
        btnPanel.add(updateBtn);
        btnPanel.add(deleteBtn);
        btnPanel.add(refreshBtn);

        // 表格区域
        String[] columns = {"客户ID", "客户姓名", "联系电话", "账户余额"};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);

        // 添加到主面板
        add(formPanel, BorderLayout.NORTH);
        add(btnPanel, BorderLayout.CENTER);
        add(scrollPane, BorderLayout.SOUTH);

        // 初始化数据
        refreshTable();

        // 添加事件监听器
        addBtn.addActionListener(e -> addCustomer());
        updateBtn.addActionListener(e -> updateCustomer());
        deleteBtn.addActionListener(e -> deleteCustomer());
        refreshBtn.addActionListener(e -> refreshTable());
    }

    private void addCustomer() {
        try {
            String id = idField.getText();
            String name = nameField.getText();
            String phone = phoneField.getText();
            double balance = Double.parseDouble(balanceField.getText());

            Customer customer = new Customer(id, name, phone, balance);
            if (customerController.addCustomer(customer)) {
                JOptionPane.showMessageDialog(this, "添加成功");
                refreshTable();
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "添加失败，客户ID已存在");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "请输入有效的数字");
        }
    }

    private void updateCustomer() {
        try {
            String id = idField.getText();
            String name = nameField.getText();
            String phone = phoneField.getText();
            double balance = Double.parseDouble(balanceField.getText());

            Customer customer = new Customer(id, name, phone, balance);
            if (customerController.updateCustomer(customer)) {
                JOptionPane.showMessageDialog(this, "修改成功");
                refreshTable();
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "修改失败，客户不存在");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "请输入有效的数字");
        }
    }

    private void deleteCustomer() {
        String id = idField.getText();
        if (customerController.deleteCustomer(id)) {
            JOptionPane.showMessageDialog(this, "删除成功");
            refreshTable();
            clearFields();
        } else {
            JOptionPane.showMessageDialog(this, "删除失败，客户不存在");
        }
    }

    private void refreshTable() {
        model.setRowCount(0);
        List<Customer> customers = customerController.getAllCustomers();
        for (Customer customer : customers) {
            model.addRow(new Object[]{customer.getId(), customer.getName(), customer.getPhone(), customer.getBalance()});
        }
    }

    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        phoneField.setText("");
        balanceField.setText("");
    }
}
