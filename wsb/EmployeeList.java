import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class EmployeeList extends JPanel {
    private EmployeeManagementSystem system;
    private EmployeeDataManager dataManager;
    private JList<Employee> employeeList;
    private DefaultListModel<Employee> listModel;
    private JButton editButton;
    private JButton deleteButton;
    
    public EmployeeList(EmployeeManagementSystem system, EmployeeDataManager dataManager) {
        this.system = system;
        this.dataManager = dataManager;
        initComponents();
        refreshList();
    }
    
    private void initComponents() {
        setLayout(new BorderLayout());
        
        // 列表模型
        listModel = new DefaultListModel<>();
        employeeList = new JList<>(listModel);
        employeeList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        // 滚动面板
        JScrollPane scrollPane = new JScrollPane(employeeList);
        add(scrollPane, BorderLayout.CENTER);
        
        // 按钮面板
        JPanel buttonPanel = new JPanel();
        editButton = new JButton("编辑");
        deleteButton = new JButton("删除");
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        add(buttonPanel, BorderLayout.SOUTH);
        
        // 事件监听
        editButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                editSelectedEmployee();
            }
        });
        
        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteSelectedEmployee();
            }
        });
        
        // 列表选择事件
        employeeList.addListSelectionListener(new javax.swing.event.ListSelectionListener() {
            public void valueChanged(javax.swing.event.ListSelectionEvent evt) {
                updateButtonState();
            }
        });
        
        // 初始按钮状态
        updateButtonState();
    }
    
    public void refreshList() {
        listModel.clear();
        List<Employee> employees = dataManager.getAllEmployees();
        for (Employee employee : employees) {
            listModel.addElement(employee);
        }
        updateButtonState();
    }
    
    private void editSelectedEmployee() {
        int selectedIndex = employeeList.getSelectedIndex();
        if (selectedIndex >= 0) {
            Employee employee = listModel.getElementAt(selectedIndex);
            system.editEmployee(selectedIndex, employee);
        }
    }
    
    private void deleteSelectedEmployee() {
        int selectedIndex = employeeList.getSelectedIndex();
        if (selectedIndex >= 0) {
            int confirm = JOptionPane.showConfirmDialog(this, "确定要删除选中的员工吗？", "确认删除", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                dataManager.deleteEmployee(selectedIndex);
                refreshList();
                JOptionPane.showMessageDialog(this, "员工删除成功！");
            }
        }
    }
    
    private void updateButtonState() {
        boolean hasSelection = employeeList.getSelectedIndex() >= 0;
        editButton.setEnabled(hasSelection);
        deleteButton.setEnabled(hasSelection);
    }
}