package view;

import controller.ComputerController;
import model.Computer;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ComputerPanel extends JPanel {
    private JTextField idField, nameField, hourlyRateField;
    private JCheckBox statusCheckBox;
    private JButton addBtn, updateBtn, deleteBtn, refreshBtn;
    private JTable table;
    private DefaultTableModel model;
    private ComputerController computerController;

    public ComputerPanel() {
        computerController = new ComputerController();
        setLayout(new BorderLayout());

        // 表单区域
        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        formPanel.add(new JLabel("电脑ID:"));
        idField = new JTextField();
        formPanel.add(idField);

        formPanel.add(new JLabel("电脑名称:"));
        nameField = new JTextField();
        formPanel.add(nameField);

        formPanel.add(new JLabel("是否可用:"));
        statusCheckBox = new JCheckBox();
        formPanel.add(statusCheckBox);

        formPanel.add(new JLabel("小时费率:"));
        hourlyRateField = new JTextField();
        formPanel.add(hourlyRateField);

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
        String[] columns = {"电脑ID", "电脑名称", "是否可用", "小时费率"};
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
        addBtn.addActionListener(e -> addComputer());
        updateBtn.addActionListener(e -> updateComputer());
        deleteBtn.addActionListener(e -> deleteComputer());
        refreshBtn.addActionListener(e -> refreshTable());
    }

    private void addComputer() {
        try {
            String id = idField.getText();
            String name = nameField.getText();
            boolean status = statusCheckBox.isSelected();
            double hourlyRate = Double.parseDouble(hourlyRateField.getText());

            Computer computer = new Computer(id, name, status, hourlyRate);
            if (computerController.addComputer(computer)) {
                JOptionPane.showMessageDialog(this, "添加成功");
                refreshTable();
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "添加失败，电脑ID已存在");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "请输入有效的数字");
        }
    }

    private void updateComputer() {
        try {
            String id = idField.getText();
            String name = nameField.getText();
            boolean status = statusCheckBox.isSelected();
            double hourlyRate = Double.parseDouble(hourlyRateField.getText());

            Computer computer = new Computer(id, name, status, hourlyRate);
            if (computerController.updateComputer(computer)) {
                JOptionPane.showMessageDialog(this, "修改成功");
                refreshTable();
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "修改失败，电脑不存在");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "请输入有效的数字");
        }
    }

    private void deleteComputer() {
        String id = idField.getText();
        if (computerController.deleteComputer(id)) {
            JOptionPane.showMessageDialog(this, "删除成功");
            refreshTable();
            clearFields();
        } else {
            JOptionPane.showMessageDialog(this, "删除失败，电脑不存在");
        }
    }

    private void refreshTable() {
        model.setRowCount(0);
        List<Computer> computers = computerController.getAllComputers();
        for (Computer computer : computers) {
            model.addRow(new Object[]{computer.getId(), computer.getName(), computer.isStatus() ? "可用" : "占用", computer.getHourlyRate()});
        }
    }

    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        statusCheckBox.setSelected(false);
        hourlyRateField.setText("");
    }
}
