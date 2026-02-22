package view;

import controller.BillingController;
import controller.ComputerController;
import controller.CustomerController;
import controller.RecordController;
import model.Computer;
import model.Record;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class RecordPanel extends JPanel {
    private JTextField idField, customerIdField, computerIdField;
    private JButton startBtn, endBtn, refreshBtn;
    private JTable table;
    private DefaultTableModel model;
    private RecordController recordController;
    private CustomerController customerController;
    private ComputerController computerController;
    private BillingController billingController;

    public RecordPanel() {
        recordController = new RecordController();
        customerController = new CustomerController();
        computerController = new ComputerController();
        billingController = new BillingController();
        setLayout(new BorderLayout());

        // 表单区域
        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        formPanel.add(new JLabel("记录ID:"));
        idField = new JTextField();
        formPanel.add(idField);

        formPanel.add(new JLabel("客户ID:"));
        customerIdField = new JTextField();
        formPanel.add(customerIdField);

        formPanel.add(new JLabel("电脑ID:"));
        computerIdField = new JTextField();
        formPanel.add(computerIdField);

        // 按钮区域
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        startBtn = new JButton("开始上网");
        endBtn = new JButton("结束上网");
        refreshBtn = new JButton("刷新");

        btnPanel.add(startBtn);
        btnPanel.add(endBtn);
        btnPanel.add(refreshBtn);

        // 表格区域
        String[] columns = {"记录ID", "客户ID", "电脑ID", "开始时间", "结束时间", "费用", "是否完成"};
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
        startBtn.addActionListener(e -> startInternet());
        endBtn.addActionListener(e -> endInternet());
        refreshBtn.addActionListener(e -> refreshTable());
    }

    private void startInternet() {
        String id = idField.getText();
        String customerId = customerIdField.getText();
        String computerId = computerIdField.getText();

        // 检查客户是否存在
        if (customerController.getCustomer(customerId) == null) {
            JOptionPane.showMessageDialog(this, "客户不存在");
            return;
        }

        // 检查电脑是否存在
        Computer computer = computerController.getComputer(computerId);
        if (computer == null) {
            JOptionPane.showMessageDialog(this, "电脑不存在");
            return;
        }

        // 检查电脑是否可用
        if (!computer.isStatus()) {
            JOptionPane.showMessageDialog(this, "电脑不可用");
            return;
        }

        // 开始上网
        if (recordController.startInternet(id, customerId, computerId)) {
            // 更新电脑状态
            computerController.updateStatus(computerId, false);
            JOptionPane.showMessageDialog(this, "开始上网成功");
            refreshTable();
            clearFields();
        } else {
            JOptionPane.showMessageDialog(this, "开始上网失败，记录ID已存在");
        }
    }

    private void endInternet() {
        String recordId = idField.getText();
        String computerId = computerIdField.getText();

        // 结束上网并计算费用
        if (billingController.endInternetAndCalculateCost(recordId, computerId)) {
            JOptionPane.showMessageDialog(this, "结束上网成功");
            refreshTable();
            clearFields();
        } else {
            JOptionPane.showMessageDialog(this, "结束上网失败，记录不存在或已完成");
        }
    }

    private void refreshTable() {
        model.setRowCount(0);
        List<Record> records = recordController.getAllRecords();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        for (Record record : records) {
            String startTime = sdf.format(record.getStartTime());
            String endTime = record.getEndTime() != null ? sdf.format(record.getEndTime()) : "";
            model.addRow(new Object[]{record.getId(), record.getCustomerId(), record.getComputerId(), startTime, endTime, record.getCost(), record.isCompleted() ? "是" : "否"});
        }
    }

    private void clearFields() {
        idField.setText("");
        customerIdField.setText("");
        computerIdField.setText("");
    }
}
