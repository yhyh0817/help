package controller;

import model.Computer;
import util.JsonUtils;

import java.util.ArrayList;
import java.util.List;

public class ComputerController {
    private static final String FILE_PATH = "computers.json";
    private List<Computer> computers;

    public ComputerController() {
        loadComputers();
    }

    // 加载电脑数据
    private void loadComputers() {
        String json = JsonUtils.readJsonFromFile(FILE_PATH);
        if (json != null && !json.isEmpty()) {
            computers = JsonUtils.fromJsonList(json, Computer.class);
        } else {
            computers = new ArrayList<>();
        }
    }

    // 保存电脑数据
    private void saveComputers() {
        String json = JsonUtils.toJsonList(computers);
        JsonUtils.writeJsonToFile(json, FILE_PATH);
    }

    // 添加电脑
    public boolean addComputer(Computer computer) {
        // 检查电脑ID是否已存在
        for (Computer c : computers) {
            if (c.getId().equals(computer.getId())) {
                return false;
            }
        }
        computers.add(computer);
        saveComputers();
        return true;
    }

    // 修改电脑
    public boolean updateComputer(Computer computer) {
        for (int i = 0; i < computers.size(); i++) {
            if (computers.get(i).getId().equals(computer.getId())) {
                computers.set(i, computer);
                saveComputers();
                return true;
            }
        }
        return false;
    }

    // 删除电脑
    public boolean deleteComputer(String id) {
        for (int i = 0; i < computers.size(); i++) {
            if (computers.get(i).getId().equals(id)) {
                computers.remove(i);
                saveComputers();
                return true;
            }
        }
        return false;
    }

    // 查询电脑
    public Computer getComputer(String id) {
        for (Computer c : computers) {
            if (c.getId().equals(id)) {
                return c;
            }
        }
        return null;
    }

    // 获取所有电脑
    public List<Computer> getAllComputers() {
        return computers;
    }

    // 更新电脑状态
    public boolean updateStatus(String id, boolean status) {
        Computer computer = getComputer(id);
        if (computer != null) {
            computer.setStatus(status);
            saveComputers();
            return true;
        }
        return false;
    }
}
