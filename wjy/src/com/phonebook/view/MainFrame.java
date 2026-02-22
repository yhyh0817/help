package com.phonebook.view;

import com.phonebook.controller.ContactController;
import com.phonebook.model.Contact;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.List;

public class MainFrame extends JFrame {
    private ContactController contactController;
    private JTable contactTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private JLabel statusLabel;

    public MainFrame() {
        contactController = new ContactController();
        initUI();
        loadContacts();
    }

    private void initUI() {
        setTitle("电话本管理系统");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // 添加键盘快捷键
        addKeyboardShortcuts();

        // 创建菜单栏
        JMenuBar menuBar = createMenuBar();
        setJMenuBar(menuBar);

        // 创建工具栏
        JToolBar toolBar = createToolBar();
        add(toolBar, BorderLayout.NORTH);

        // 创建搜索面板
        JPanel searchPanel = createSearchPanel();
        add(searchPanel, BorderLayout.SOUTH);

        // 创建状态栏
        JPanel statusPanel = createStatusPanel();
        add(statusPanel, BorderLayout.PAGE_END);

        // 创建联系人列表
        JPanel contactPanel = createContactPanel();
        add(contactPanel, BorderLayout.CENTER);
    }

    private JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        // 文件菜单
        JMenu fileMenu = new JMenu("文件");
        JMenuItem exportItem = new JMenuItem("导出为CSV");
        exportItem.addActionListener(e -> exportToCsv());
        JMenuItem importItem = new JMenuItem("从CSV导入");
        importItem.addActionListener(e -> importFromCsv());
        JMenuItem exitItem = new JMenuItem("退出");
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(exportItem);
        fileMenu.add(importItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);
        menuBar.add(fileMenu);

        // 编辑菜单
        JMenu editMenu = new JMenu("编辑");
        JMenuItem addItem = new JMenuItem("添加联系人");
        addItem.addActionListener(e -> showAddContactDialog());
        JMenuItem editItem = new JMenuItem("编辑联系人");
        editItem.addActionListener(e -> showEditContactDialog());
        JMenuItem deleteItem = new JMenuItem("删除联系人");
        deleteItem.addActionListener(e -> deleteSelectedContact());
        editMenu.add(addItem);
        editMenu.add(editItem);
        editMenu.add(deleteItem);
        menuBar.add(editMenu);

        // 帮助菜单
        JMenu helpMenu = new JMenu("帮助");
        JMenuItem aboutItem = new JMenuItem("关于");
        aboutItem.addActionListener(e -> showAboutDialog());
        helpMenu.add(aboutItem);
        menuBar.add(helpMenu);

        return menuBar;
    }

    private JToolBar createToolBar() {
        JToolBar toolBar = new JToolBar();
        toolBar.setFloatable(false);

        JButton addButton = new JButton("添加");
        addButton.setMnemonic('A');
        addButton.setToolTipText("添加联系人 (Ctrl+A)");
        addButton.addActionListener(e -> showAddContactDialog());
        toolBar.add(addButton);

        JButton editButton = new JButton("编辑");
        editButton.setMnemonic('E');
        editButton.setToolTipText("编辑联系人 (Ctrl+E)");
        editButton.addActionListener(e -> showEditContactDialog());
        toolBar.add(editButton);

        JButton deleteButton = new JButton("删除");
        deleteButton.setMnemonic('D');
        deleteButton.setToolTipText("删除联系人 (Delete)");
        deleteButton.addActionListener(e -> deleteSelectedContact());
        toolBar.add(deleteButton);

        toolBar.addSeparator();

        JButton refreshButton = new JButton("刷新");
        refreshButton.setMnemonic('R');
        refreshButton.setToolTipText("刷新列表 (F5)");
        refreshButton.addActionListener(e -> loadContacts());
        toolBar.add(refreshButton);

        return toolBar;
    }

    private JPanel createSearchPanel() {
        JPanel searchPanel = new JPanel(new BorderLayout());
        searchField = new JTextField();
        JButton searchButton = new JButton("搜索");
        searchButton.addActionListener(e -> searchContacts());
        searchPanel.add(new JLabel("搜索: "), BorderLayout.WEST);
        searchPanel.add(searchField, BorderLayout.CENTER);
        searchPanel.add(searchButton, BorderLayout.EAST);
        return searchPanel;
    }

    private JPanel createStatusPanel() {
        JPanel statusPanel = new JPanel(new BorderLayout());
        statusLabel = new JLabel("就绪");
        statusPanel.add(statusLabel, BorderLayout.WEST);
        return statusPanel;
    }

    private JPanel createContactPanel() {
        JPanel contactPanel = new JPanel(new BorderLayout());
        
        String[] columnNames = {"ID", "姓名", "电话", "邮箱", "地址", "生日"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        contactTable = new JTable(tableModel);
        contactTable.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        contactTable.getColumnModel().getColumn(0).setPreferredWidth(50);
        contactTable.getColumnModel().getColumn(1).setPreferredWidth(100);
        contactTable.getColumnModel().getColumn(2).setPreferredWidth(120);
        contactTable.getColumnModel().getColumn(3).setPreferredWidth(150);
        contactTable.getColumnModel().getColumn(4).setPreferredWidth(200);
        contactTable.getColumnModel().getColumn(5).setPreferredWidth(100);
        
        JScrollPane scrollPane = new JScrollPane(contactTable);
        contactPanel.add(scrollPane, BorderLayout.CENTER);
        
        return contactPanel;
    }

    private void loadContacts() {
        List<Contact> contacts = contactController.getAllContacts();
        tableModel.setRowCount(0);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        for (Contact contact : contacts) {
            Object[] row = new Object[6];
            row[0] = contact.getId();
            row[1] = contact.getName();
            row[2] = contact.getPhone();
            row[3] = contact.getEmail();
            row[4] = contact.getAddress();
            row[5] = contact.getBirthday() != null ? sdf.format(contact.getBirthday()) : "";
            tableModel.addRow(row);
        }
        statusLabel.setText("共 " + contacts.size() + " 个联系人");
    }

    private void showAddContactDialog() {
        ContactDialog dialog = new ContactDialog(this, "添加联系人");
        dialog.setVisible(true);
        if (dialog.isConfirmed()) {
            Contact contact = dialog.getContact();
            contactController.addContact(contact);
            loadContacts();
            statusLabel.setText("联系人添加成功");
        }
    }

    private void showEditContactDialog() {
        int selectedRow = contactTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "请选择要编辑的联系人");
            return;
        }
        int id = (int) tableModel.getValueAt(selectedRow, 0);
        Contact contact = contactController.getContactById(id);
        if (contact != null) {
            ContactDialog dialog = new ContactDialog(this, "编辑联系人", contact);
            dialog.setVisible(true);
            if (dialog.isConfirmed()) {
                Contact updatedContact = dialog.getContact();
                contactController.updateContact(updatedContact);
                loadContacts();
                statusLabel.setText("联系人编辑成功");
            }
        }
    }

    private void deleteSelectedContact() {
        int[] selectedRows = contactTable.getSelectedRows();
        if (selectedRows.length == 0) {
            JOptionPane.showMessageDialog(this, "请选择要删除的联系人");
            return;
        }
        
        if (selectedRows.length == 1) {
            int id = (int) tableModel.getValueAt(selectedRows[0], 0);
            String name = (String) tableModel.getValueAt(selectedRows[0], 1);
            int confirm = JOptionPane.showConfirmDialog(this, "确定要删除联系人 " + name + " 吗？", "确认删除", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                contactController.deleteContact(id);
                loadContacts();
                statusLabel.setText("联系人删除成功");
            }
        } else {
            int confirm = JOptionPane.showConfirmDialog(this, "确定要删除选中的 " + selectedRows.length + " 个联系人吗？", "确认批量删除", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                java.util.List<Integer> ids = new java.util.ArrayList<>();
                for (int row : selectedRows) {
                    int id = (int) tableModel.getValueAt(row, 0);
                    ids.add(id);
                }
                contactController.deleteContacts(ids);
                loadContacts();
                statusLabel.setText("批量删除成功，共删除 " + selectedRows.length + " 个联系人");
            }
        }
    }

    private void searchContacts() {
        String keyword = searchField.getText().trim();
        if (keyword.isEmpty()) {
            loadContacts();
            return;
        }
        List<Contact> searchResults = contactController.searchContacts(keyword);
        tableModel.setRowCount(0);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        for (Contact contact : searchResults) {
            Object[] row = new Object[6];
            row[0] = contact.getId();
            row[1] = contact.getName();
            row[2] = contact.getPhone();
            row[3] = contact.getEmail();
            row[4] = contact.getAddress();
            row[5] = contact.getBirthday() != null ? sdf.format(contact.getBirthday()) : "";
            tableModel.addRow(row);
        }
        statusLabel.setText("找到 " + searchResults.size() + " 个匹配的联系人");
    }

    private void showAboutDialog() {
        JOptionPane.showMessageDialog(this, "电话本管理系统\n作者：wjy", "关于", JOptionPane.INFORMATION_MESSAGE);
    }

    private void exportToCsv() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("导出为CSV文件");
        fileChooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("CSV文件 (*.csv)", "csv"));
        int result = fileChooser.showSaveDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            String filePath = fileChooser.getSelectedFile().getAbsolutePath();
            if (!filePath.endsWith(".csv")) {
                filePath += ".csv";
            }
            contactController.exportToCsv(filePath);
            statusLabel.setText("导出成功：" + filePath);
        }
    }

    private void importFromCsv() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("从CSV文件导入");
        fileChooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("CSV文件 (*.csv)", "csv"));
        int result = fileChooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            String filePath = fileChooser.getSelectedFile().getAbsolutePath();
            contactController.importFromCsv(filePath);
            loadContacts();
            statusLabel.setText("导入成功：" + filePath);
        }
    }

    private void addKeyboardShortcuts() {
        // 添加联系人快捷键
        javax.swing.KeyStroke addStroke = javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_A, java.awt.event.InputEvent.CTRL_DOWN_MASK);
        getRootPane().getInputMap(javax.swing.JComponent.WHEN_IN_FOCUSED_WINDOW).put(addStroke, "addContact");
        getRootPane().getActionMap().put("addContact", new javax.swing.AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                showAddContactDialog();
            }
        });

        // 编辑联系人快捷键
        javax.swing.KeyStroke editStroke = javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_E, java.awt.event.InputEvent.CTRL_DOWN_MASK);
        getRootPane().getInputMap(javax.swing.JComponent.WHEN_IN_FOCUSED_WINDOW).put(editStroke, "editContact");
        getRootPane().getActionMap().put("editContact", new javax.swing.AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                showEditContactDialog();
            }
        });

        // 删除联系人快捷键
        javax.swing.KeyStroke deleteStroke = javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_DELETE, 0);
        getRootPane().getInputMap(javax.swing.JComponent.WHEN_IN_FOCUSED_WINDOW).put(deleteStroke, "deleteContact");
        getRootPane().getActionMap().put("deleteContact", new javax.swing.AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                deleteSelectedContact();
            }
        });

        // 刷新列表快捷键
        javax.swing.KeyStroke refreshStroke = javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_F5, 0);
        getRootPane().getInputMap(javax.swing.JComponent.WHEN_IN_FOCUSED_WINDOW).put(refreshStroke, "refreshContacts");
        getRootPane().getActionMap().put("refreshContacts", new javax.swing.AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                loadContacts();
            }
        });

        // 搜索快捷键
        javax.swing.KeyStroke searchStroke = javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_F, java.awt.event.InputEvent.CTRL_DOWN_MASK);
        getRootPane().getInputMap(javax.swing.JComponent.WHEN_IN_FOCUSED_WINDOW).put(searchStroke, "focusSearch");
        getRootPane().getActionMap().put("focusSearch", new javax.swing.AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                searchField.requestFocus();
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainFrame mainFrame = new MainFrame();
            mainFrame.setVisible(true);
        });
    }
}