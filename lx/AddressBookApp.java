import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class AddressBookApp extends JFrame {
    private JTextField nameField, phoneField, emailField;
    private JTextArea addressArea;
    private JList<String> contactList;
    private DefaultListModel<String> listModel;
    private StorageManager storageManager;
    private List<Contact> contacts;
    private int selectedIndex = -1;

    public AddressBookApp() {
        storageManager = new StorageManager();
        contacts = storageManager.loadContacts();
        initUI();
        updateContactList();
    }

    private void initUI() {
        setTitle("通讯录管理系统");
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // 主面板
        JPanel mainPanel = new JPanel(new BorderLayout());

        // 左侧联系人列表
        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.setBorder(BorderFactory.createTitledBorder("联系人列表"));
        
        listModel = new DefaultListModel<>();
        contactList = new JList<>(listModel);
        contactList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        contactList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                selectedIndex = contactList.getSelectedIndex();
                if (selectedIndex >= 0) {
                    loadContactDetails(selectedIndex);
                }
            }
        });
        
        JScrollPane listScrollPane = new JScrollPane(contactList);
        leftPanel.add(listScrollPane, BorderLayout.CENTER);

        // 右侧联系人详情和操作
        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.setBorder(BorderFactory.createTitledBorder("联系人详情"));

        // 表单面板
        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        formPanel.add(new JLabel("姓名:"));
        nameField = new JTextField(15);
        nameField.setPreferredSize(new Dimension(150, 25));
        formPanel.add(nameField);

        formPanel.add(new JLabel("电话:"));
        phoneField = new JTextField(15);
        phoneField.setPreferredSize(new Dimension(150, 25));
        formPanel.add(phoneField);

        formPanel.add(new JLabel("邮箱:"));
        emailField = new JTextField(15);
        emailField.setPreferredSize(new Dimension(150, 25));
        formPanel.add(emailField);

        formPanel.add(new JLabel("地址:"));
        addressArea = new JTextArea(3, 15);
        addressArea.setLineWrap(true);
        addressArea.setPreferredSize(new Dimension(150, 75));
        JScrollPane addressScrollPane = new JScrollPane(addressArea);
        formPanel.add(addressScrollPane);

        // 按钮面板
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

        JButton addButton = new JButton("添加");
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addContact();
            }
        });

        JButton updateButton = new JButton("更新");
        updateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateContact();
            }
        });

        JButton deleteButton = new JButton("删除");
        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteContact();
            }
        });

        JButton clearButton = new JButton("清空");
        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearForm();
            }
        });

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);

        rightPanel.add(formPanel, BorderLayout.CENTER);
        rightPanel.add(buttonPanel, BorderLayout.SOUTH);

        // 分割面板
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, leftPanel, rightPanel);
        splitPane.setDividerLocation(200);
        splitPane.setResizeWeight(0.3);

        mainPanel.add(splitPane, BorderLayout.CENTER);

        add(mainPanel);
    }

    private void updateContactList() {
        listModel.clear();
        for (Contact contact : contacts) {
            listModel.addElement(contact.getName() + " - " + contact.getPhone());
        }
    }

    private void loadContactDetails(int index) {
        if (index >= 0 && index < contacts.size()) {
            Contact contact = contacts.get(index);
            nameField.setText(contact.getName());
            phoneField.setText(contact.getPhone());
            emailField.setText(contact.getEmail());
            addressArea.setText(contact.getAddress());
        }
    }

    private void addContact() {
        String name = nameField.getText().trim();
        String phone = phoneField.getText().trim();
        String email = emailField.getText().trim();
        String address = addressArea.getText().trim();

        if (name.isEmpty() || phone.isEmpty()) {
            JOptionPane.showMessageDialog(this, "姓名和电话不能为空", "错误", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Contact contact = new Contact(name, phone, email, address);
        contacts.add(contact);
        storageManager.saveContacts(contacts);
        updateContactList();
        clearForm();
        JOptionPane.showMessageDialog(this, "联系人添加成功", "成功", JOptionPane.INFORMATION_MESSAGE);
    }

    private void updateContact() {
        if (selectedIndex < 0) {
            JOptionPane.showMessageDialog(this, "请先选择要更新的联系人", "错误", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String name = nameField.getText().trim();
        String phone = phoneField.getText().trim();
        String email = emailField.getText().trim();
        String address = addressArea.getText().trim();

        if (name.isEmpty() || phone.isEmpty()) {
            JOptionPane.showMessageDialog(this, "姓名和电话不能为空", "错误", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Contact contact = contacts.get(selectedIndex);
        contact.setName(name);
        contact.setPhone(phone);
        contact.setEmail(email);
        contact.setAddress(address);

        storageManager.saveContacts(contacts);
        updateContactList();
        JOptionPane.showMessageDialog(this, "联系人更新成功", "成功", JOptionPane.INFORMATION_MESSAGE);
    }

    private void deleteContact() {
        if (selectedIndex < 0) {
            JOptionPane.showMessageDialog(this, "请先选择要删除的联系人", "错误", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "确定要删除此联系人吗？", "确认", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            contacts.remove(selectedIndex);
            storageManager.saveContacts(contacts);
            updateContactList();
            clearForm();
            selectedIndex = -1;
            JOptionPane.showMessageDialog(this, "联系人删除成功", "成功", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void clearForm() {
        nameField.setText("");
        phoneField.setText("");
        emailField.setText("");
        addressArea.setText("");
        contactList.clearSelection();
        selectedIndex = -1;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new AddressBookApp().setVisible(true);
            }
        });
    }
}