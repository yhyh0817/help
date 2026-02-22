import java.io.*;
import java.util.*;

public class EmployeeDataManager {
    private static final String FILE_PATH = "employees.json";
    private List<Employee> employees;
    
    public EmployeeDataManager() {
        employees = new ArrayList<>();
        loadEmployees();
    }
    
    public void addEmployee(Employee employee) {
        employees.add(employee);
        saveEmployees();
    }
    
    public void updateEmployee(int index, Employee employee) {
        if (index >= 0 && index < employees.size()) {
            employees.set(index, employee);
            saveEmployees();
        }
    }
    
    public void deleteEmployee(int index) {
        if (index >= 0 && index < employees.size()) {
            employees.remove(index);
            saveEmployees();
        }
    }
    
    public List<Employee> getAllEmployees() {
        return employees;
    }
    
    public Employee getEmployee(int index) {
        if (index >= 0 && index < employees.size()) {
            return employees.get(index);
        }
        return null;
    }
    
    private void loadEmployees() {
        File file = new File(FILE_PATH);
        if (file.exists()) {
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                StringBuilder sb = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    sb.append(line);
                }
                String json = sb.toString();
                if (!json.isEmpty()) {
                    // 简单的JSON解析
                    json = json.substring(1, json.length() - 1); // 移除[]
                    String[] employeeStrs = json.split("\\},\\{");
                    for (int i = 0; i < employeeStrs.length; i++) {
                        String empStr = employeeStrs[i];
                        if (i == 0) empStr = empStr.replaceFirst("^\\{", "");
                        if (i == employeeStrs.length - 1) empStr = empStr.replaceFirst("\\}$", "");
                        
                        String[] fields = empStr.split(",");
                        String id = "", name = "", department = "";
                        int age = 0;
                        double salary = 0;
                        
                        for (String field : fields) {
                            field = field.trim();
                            if (field.startsWith("\"id\"")) {
                                id = field.split(":")[1].trim().replaceAll("\"", "");
                            } else if (field.startsWith("\"name\"")) {
                                name = field.split(":")[1].trim().replaceAll("\"", "");
                            } else if (field.startsWith("\"age\"")) {
                                age = Integer.parseInt(field.split(":")[1].trim());
                            } else if (field.startsWith("\"department\"")) {
                                department = field.split(":")[1].trim().replaceAll("\"", "");
                            } else if (field.startsWith("\"salary\"")) {
                                salary = Double.parseDouble(field.split(":")[1].trim());
                            }
                        }
                        
                        if (!id.isEmpty()) {
                            employees.add(new Employee(id, name, age, department, salary));
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
    
    private void saveEmployees() {
        try (FileWriter writer = new FileWriter(FILE_PATH)) {
            StringBuilder sb = new StringBuilder();
            sb.append("[");
            for (int i = 0; i < employees.size(); i++) {
                Employee employee = employees.get(i);
                sb.append("{");
                sb.append("\"id\":\"").append(employee.getId()).append("\",");
                sb.append("\"name\":\"").append(employee.getName()).append("\",");
                sb.append("\"age\":").append(employee.getAge()).append(",");
                sb.append("\"department\":\"").append(employee.getDepartment()).append("\",");
                sb.append("\"salary\":").append(employee.getSalary());
                sb.append("}");
                if (i < employees.size() - 1) {
                    sb.append(",");
                }
            }
            sb.append("]");
            writer.write(sb.toString());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}