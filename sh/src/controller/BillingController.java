package controller;

import model.Record;

import java.util.Date;
import java.util.List;

public class BillingController {
    private RecordController recordController;
    private ComputerController computerController;
    private CustomerController customerController;

    public BillingController() {
        recordController = new RecordController();
        computerController = new ComputerController();
        customerController = new CustomerController();
    }

    // 计算费用
    public double calculateCost(Date startTime, Date endTime, double hourlyRate) {
        long duration = endTime.getTime() - startTime.getTime();
        double hours = duration / (1000.0 * 60 * 60);
        return Math.round(hours * hourlyRate * 100.0) / 100.0;
    }

    // 结束上网并计算费用
    public boolean endInternetAndCalculateCost(String recordId, String computerId) {
        // 获取记录
        Record record = recordController.getRecord(recordId);
        if (record == null || record.isCompleted()) {
            return false;
        }

        // 获取电脑信息
        model.Computer computer = computerController.getComputer(computerId);
        if (computer == null) {
            return false;
        }

        // 计算费用
        double cost = calculateCost(record.getStartTime(), new Date(), computer.getHourlyRate());

        // 更新记录
        record.setEndTime(new Date());
        record.setCost(cost);
        record.setCompleted(true);
        if (!recordController.updateRecord(record)) {
            return false;
        }

        // 更新客户余额
        if (!customerController.updateBalance(record.getCustomerId(), -cost)) {
            return false;
        }

        // 更新电脑状态
        return computerController.updateStatus(computerId, true);
    }

    // 统计总收入
    public double getTotalRevenue() {
        List<Record> records = recordController.getAllRecords();
        double total = 0.0;
        for (Record record : records) {
            if (record.isCompleted()) {
                total += record.getCost();
            }
        }
        return total;
    }

    // 统计指定日期范围内的收入
    public double getRevenueByDateRange(Date startDate, Date endDate) {
        List<Record> records = recordController.getAllRecords();
        double total = 0.0;
        for (Record record : records) {
            if (record.isCompleted() && record.getStartTime().after(startDate) && record.getStartTime().before(endDate)) {
                total += record.getCost();
            }
        }
        return total;
    }

    // 统计指定客户的消费
    public double getCustomerConsumption(String customerId) {
        List<Record> records = recordController.getRecordsByCustomerId(customerId);
        double total = 0.0;
        for (Record record : records) {
            if (record.isCompleted()) {
                total += record.getCost();
            }
        }
        return total;
    }
}
