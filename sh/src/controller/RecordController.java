package controller;

import model.Record;
import util.JsonUtils;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class RecordController {
    private static final String FILE_PATH = "records.json";
    private List<Record> records;

    public RecordController() {
        loadRecords();
    }

    // 加载记录数据
    private void loadRecords() {
        String json = JsonUtils.readJsonFromFile(FILE_PATH);
        if (json != null && !json.isEmpty()) {
            records = JsonUtils.fromJsonList(json, Record.class);
        } else {
            records = new ArrayList<>();
        }
    }

    // 保存记录数据
    private void saveRecords() {
        String json = JsonUtils.toJsonList(records);
        JsonUtils.writeJsonToFile(json, FILE_PATH);
    }

    // 添加记录
    public boolean addRecord(Record record) {
        // 检查记录ID是否已存在
        for (Record r : records) {
            if (r.getId().equals(record.getId())) {
                return false;
            }
        }
        records.add(record);
        saveRecords();
        return true;
    }

    // 修改记录
    public boolean updateRecord(Record record) {
        for (int i = 0; i < records.size(); i++) {
            if (records.get(i).getId().equals(record.getId())) {
                records.set(i, record);
                saveRecords();
                return true;
            }
        }
        return false;
    }

    // 删除记录
    public boolean deleteRecord(String id) {
        for (int i = 0; i < records.size(); i++) {
            if (records.get(i).getId().equals(id)) {
                records.remove(i);
                saveRecords();
                return true;
            }
        }
        return false;
    }

    // 查询记录
    public Record getRecord(String id) {
        for (Record r : records) {
            if (r.getId().equals(id)) {
                return r;
            }
        }
        return null;
    }

    // 获取所有记录
    public List<Record> getAllRecords() {
        return records;
    }

    // 获取未完成的记录
    public Record getUncompletedRecord(String computerId) {
        for (Record r : records) {
            if (r.getComputerId().equals(computerId) && !r.isCompleted()) {
                return r;
            }
        }
        return null;
    }

    // 开始上网
    public boolean startInternet(String id, String customerId, String computerId) {
        Record record = new Record();
        record.setId(id);
        record.setCustomerId(customerId);
        record.setComputerId(computerId);
        record.setStartTime(new Date());
        record.setCompleted(false);
        return addRecord(record);
    }

    // 结束上网
    public boolean endInternet(String id, double cost) {
        Record record = getRecord(id);
        if (record != null && !record.isCompleted()) {
            record.setEndTime(new Date());
            record.setCost(cost);
            record.setCompleted(true);
            return updateRecord(record);
        }
        return false;
    }

    // 根据客户ID查询记录
    public List<Record> getRecordsByCustomerId(String customerId) {
        List<Record> result = new ArrayList<>();
        for (Record r : records) {
            if (r.getCustomerId().equals(customerId)) {
                result.add(r);
            }
        }
        return result;
    }

    // 根据日期范围查询记录
    public List<Record> getRecordsByDateRange(Date startDate, Date endDate) {
        List<Record> result = new ArrayList<>();
        for (Record r : records) {
            if (r.getStartTime().after(startDate) && r.getStartTime().before(endDate)) {
                result.add(r);
            }
        }
        return result;
    }
}
