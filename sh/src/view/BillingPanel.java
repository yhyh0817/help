package view;

import controller.BillingController;
import controller.RecordController;
import model.Record;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class BillingPanel extends JPanel {
    private JTextField customerIdField, startDateField, endDateField;
    private JButton queryBtn, statisticsBtn, refreshBtn;
    private JTable table;
    private DefaultTableModel model;
    private JLabel totalRevenueLabel;
    private RecordController recordController;
    private BillingController billingController;

    public BillingPanel() {
        recordController = new RecordController();
        billingController = new BillingController();
        setLayout(new BorderLayout());

        // 表单区域
        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        formPanel.add(new JLabel("客户ID:"));
        customerIdField = new JTextField();
        formPanel.add(customerIdField);

        formPanel.add(new JLabel("开始日期:"));
        startDateField = new JTextField();
        formPanel.add(startDateField);

        formPanel.add(new JLabel("结束日期:"));
        endDateField = new JTextField();
        formPanel.add(endDateField);

        formPanel.add(new JLabel("总收入:"));
        totalRevenueLabel = new JLabel("0.0");
        formPanel.add(totalRevenueLabel);

        // 按钮区域
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        queryBtn = new JButton("查询记录");
        statisticsBtn = new JButton("统计收入");
        refreshBtn = new JButton("刷新");

        btnPanel.add(queryBtn);
        btnPanel.add(statisticsBtn);
        btnPanel.add(refreshBtn);

        // 表格区域
        String[] columns = {"记录ID", "客户ID", "电脑ID", "开始时间", "结束时间", "费用"};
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
        queryBtn.addActionListener(e -> queryRecords());
        statisticsBtn.addActionListener(e -> statisticsRevenue());
        refreshBtn.addActionListener(e -> refreshTable());
    }

    private void queryRecords() {
        try {
            String customerId = customerIdField.getText();
            String startDateStr = startDateField.getText();
            String endDateStr = endDateField.getText();

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date startDate = sdf.parse(startDateStr);
            Date endDate = sdf.parse(endDateStr);

            // 查询记录
            List<Record> records = recordController.getAllRecords();
            model.setRowCount(0);
            for (Record record : records) {
                if (record.isCompleted() && record.getStartTime().after(startDate) && record.getStartTime().before(endDate)) {
                    if (customerId.isEmpty() || record.getCustomerId().equals(customerId)) {
                        String startTime = sdf.format(record.getStartTime());
                        String endTime = sdf.format(record.getEndTime());
                        model.addRow(new Object[]{record.getId(), record.getCustomerId(), record.getComputerId(), startTime, endTime, record.getCost()});
                    }
                }
            }
        } catch (ParseException e) {
            JOptionPane.showMessageDialog(this, "请输入有效的日期格式 (yyyy-MM-dd)");
        }
    }

    private void statisticsRevenue() {
        try {
            String startDateStr = startDateField.getText();
            String endDateStr = endDateField.getText();

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date startDate = sdf.parse(startDateStr);
            Date endDate = sdf.parse(endDateStr);

            // 统计收入
            double revenue = billingController.getRevenueByDateRange(startDate, endDate);
            totalRevenueLabel.setText(String.valueOf(revenue));
            JOptionPane.showMessageDialog(this, "统计成功，总收入: " + revenue);
        } catch (ParseException e) {
            JOptionPane.showMessageDialog(this, "请输入有效的日期格式 (yyyy-MM-dd)");
        }
    }

    private void refreshTable() {
        model.setRowCount(0);
        List<Record> records = recordController.getAllRecords();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        double total = 0.0;
        for (Record record : records) {
            if (record.isCompleted()) {
                String startTime = sdf.format(record.getStartTime());
                String endTime = sdf.format(record.getEndTime());
                model.addRow(new Object[]{record.getId(), record.getCustomerId(), record.getComputerId(), startTime, endTime, record.getCost()});
                total += record.getCost();
            }
        }
        totalRevenueLabel.setText(String.valueOf(total));
    }
}
