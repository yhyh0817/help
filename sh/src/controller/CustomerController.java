package controller;

import model.Customer;
import util.JsonUtils;

import java.util.ArrayList;
import java.util.List;

public class CustomerController {
    private static final String FILE_PATH = "customers.json";
    private List<Customer> customers;

    public CustomerController() {
        loadCustomers();
    }

    // 加载客户数据
    private void loadCustomers() {
        String json = JsonUtils.readJsonFromFile(FILE_PATH);
        if (json != null && !json.isEmpty()) {
            customers = JsonUtils.fromJsonList(json, Customer.class);
        } else {
            customers = new ArrayList<>();
        }
    }

    // 保存客户数据
    private void saveCustomers() {
        String json = JsonUtils.toJsonList(customers);
        JsonUtils.writeJsonToFile(json, FILE_PATH);
    }

    // 添加客户
    public boolean addCustomer(Customer customer) {
        // 检查客户ID是否已存在
        for (Customer c : customers) {
            if (c.getId().equals(customer.getId())) {
                return false;
            }
        }
        customers.add(customer);
        saveCustomers();
        return true;
    }

    // 修改客户
    public boolean updateCustomer(Customer customer) {
        for (int i = 0; i < customers.size(); i++) {
            if (customers.get(i).getId().equals(customer.getId())) {
                customers.set(i, customer);
                saveCustomers();
                return true;
            }
        }
        return false;
    }

    // 删除客户
    public boolean deleteCustomer(String id) {
        for (int i = 0; i < customers.size(); i++) {
            if (customers.get(i).getId().equals(id)) {
                customers.remove(i);
                saveCustomers();
                return true;
            }
        }
        return false;
    }

    // 查询客户
    public Customer getCustomer(String id) {
        for (Customer c : customers) {
            if (c.getId().equals(id)) {
                return c;
            }
        }
        return null;
    }

    // 获取所有客户
    public List<Customer> getAllCustomers() {
        return customers;
    }

    // 更新客户余额
    public boolean updateBalance(String id, double amount) {
        Customer customer = getCustomer(id);
        if (customer != null) {
            customer.setBalance(customer.getBalance() + amount);
            saveCustomers();
            return true;
        }
        return false;
    }
}
