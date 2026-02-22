package com.hnuc.club.view;

import com.hnuc.club.model.DataManager;
import com.hnuc.club.model.Club;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class ClubPanel extends JPanel {
    private DataManager dataManager;
    private JTable clubTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private JButton addButton;
    private JButton editButton;
    private JButton deleteButton;
    private JButton refreshButton;

    public ClubPanel(DataManager dataManager) {
        this.dataManager = dataManager;
        initComponents();
        loadClubs();
    }

    private void initComponents() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // 顶部搜索和操作面板
        JPanel topPanel = new JPanel(new BorderLayout(10, 10));

        // 搜索区域
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        JLabel searchLabel = new JLabel("搜索:");
        searchField = new JTextField(20);
        JButton searchButton = new JButton("搜索");
        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                searchClubs();
            }
        });
        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchPanel.add(searchButton);

        // 操作按钮区域
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        addButton = new JButton("添加社团");
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addClub();
            }
        });
        editButton = new JButton("修改社团");
        editButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                editClub();
            }
        });
        deleteButton = new JButton("删除社团");
        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteClub();
            }
        });
        refreshButton = new JButton("刷新");
        refreshButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadClubs();
            }
        });

        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(refreshButton);

        topPanel.add(searchPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.EAST);

        add(topPanel, BorderLayout.NORTH);

        // 表格区域
        String[] columnNames = {"ID", "社团名称", "负责人", "联系电话", "成员数", "状态", "类别", "创建时间"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        clubTable = new JTable(tableModel);
        clubTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        clubTable.getColumnModel().getColumn(0).setMinWidth(0);
        clubTable.getColumnModel().getColumn(0).setMaxWidth(0);
        clubTable.getColumnModel().getColumn(0).setPreferredWidth(0);
        JScrollPane scrollPane = new JScrollPane(clubTable);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void loadClubs() {
        tableModel.setRowCount(0);
        List<Club> clubs = dataManager.getAllClubs();
        for (Club club : clubs) {
            Object[] row = {
                    club.getId(),
                    club.getName(),
                    club.getPresident(),
                    club.getContact(),
                    club.getMemberCount(),
                    club.isActive() ? "活跃" : "非活跃",
                    club.getCategory(),
                    club.getCreateTime().substring(0, 10)
            };
            tableModel.addRow(row);
        }
    }

    private void searchClubs() {
        String keyword = searchField.getText().trim();
        if (keyword.isEmpty()) {
            loadClubs();
            return;
        }

        tableModel.setRowCount(0);
        List<Club> clubs = dataManager.searchClubs(keyword);
        for (Club club : clubs) {
            Object[] row = {
                    club.getId(),
                    club.getName(),
                    club.getPresident(),
                    club.getContact(),
                    club.getMemberCount(),
                    club.isActive() ? "活跃" : "非活跃",
                    club.getCategory(),
                    club.getCreateTime().substring(0, 10)
            };
            tableModel.addRow(row);
        }
    }

    private void addClub() {
        JDialog dialog = new JDialog((Frame) null, "添加社团", true);
        dialog.setLayout(new BorderLayout(10, 10));
        dialog.setSize(500, 400);
        dialog.setLocationRelativeTo(this);

        JPanel formPanel = new JPanel(new GridLayout(6, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel nameLabel = new JLabel("社团名称:");
        JTextField nameField = new JTextField();
        JLabel presidentLabel = new JLabel("负责人:");
        JTextField presidentField = new JTextField();
        JLabel contactLabel = new JLabel("联系电话:");
        JTextField contactField = new JTextField();
        JLabel categoryLabel = new JLabel("类别:");
        JTextField categoryField = new JTextField();
        JLabel descriptionLabel = new JLabel("描述:");
        JTextArea descriptionArea = new JTextArea(3, 20);
        descriptionArea.setLineWrap(true);
        JScrollPane descriptionScrollPane = new JScrollPane(descriptionArea);

        formPanel.add(nameLabel);
        formPanel.add(nameField);
        formPanel.add(presidentLabel);
        formPanel.add(presidentField);
        formPanel.add(contactLabel);
        formPanel.add(contactField);
        formPanel.add(categoryLabel);
        formPanel.add(categoryField);
        formPanel.add(descriptionLabel);
        formPanel.add(descriptionScrollPane);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        JButton saveButton = new JButton("保存");
        JButton cancelButton = new JButton("取消");

        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = nameField.getText().trim();
                String president = presidentField.getText().trim();
                String contact = contactField.getText().trim();
                String category = categoryField.getText().trim();
                String description = descriptionArea.getText().trim();

                if (name.isEmpty() || president.isEmpty() || contact.isEmpty() || category.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "请填写所有必填字段", "错误", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Club club = new Club(null, name, description, president, contact, category);
                dataManager.addClub(club);
                loadClubs();
                dialog.dispose();
            }
        });

        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dialog.dispose();
            }
        });

        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);

        dialog.add(formPanel, BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }

    private void editClub() {
        int selectedRow = clubTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "请选择要修改的社团", "提示", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        String clubId = (String) tableModel.getValueAt(selectedRow, 0);
        Club club = dataManager.getClub(clubId);
        if (club == null) {
            JOptionPane.showMessageDialog(this, "社团不存在", "错误", JOptionPane.ERROR_MESSAGE);
            return;
        }

        JDialog dialog = new JDialog((Frame) null, "修改社团", true);
        dialog.setLayout(new BorderLayout(10, 10));
        dialog.setSize(500, 400);
        dialog.setLocationRelativeTo(this);

        JPanel formPanel = new JPanel(new GridLayout(7, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel nameLabel = new JLabel("社团名称:");
        JTextField nameField = new JTextField(club.getName());
        JLabel presidentLabel = new JLabel("负责人:");
        JTextField presidentField = new JTextField(club.getPresident());
        JLabel contactLabel = new JLabel("联系电话:");
        JTextField contactField = new JTextField(club.getContact());
        JLabel categoryLabel = new JLabel("类别:");
        JTextField categoryField = new JTextField(club.getCategory());
        JLabel descriptionLabel = new JLabel("描述:");
        JTextArea descriptionArea = new JTextArea(club.getDescription(), 3, 20);
        descriptionArea.setLineWrap(true);
        JScrollPane descriptionScrollPane = new JScrollPane(descriptionArea);
        JLabel statusLabel = new JLabel("状态:");
        JComboBox<String> statusComboBox = new JComboBox<>(new String[]{"活跃", "非活跃"});
        statusComboBox.setSelectedItem(club.isActive() ? "活跃" : "非活跃");

        formPanel.add(nameLabel);
        formPanel.add(nameField);
        formPanel.add(presidentLabel);
        formPanel.add(presidentField);
        formPanel.add(contactLabel);
        formPanel.add(contactField);
        formPanel.add(categoryLabel);
        formPanel.add(categoryField);
        formPanel.add(descriptionLabel);
        formPanel.add(descriptionScrollPane);
        formPanel.add(statusLabel);
        formPanel.add(statusComboBox);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        JButton saveButton = new JButton("保存");
        JButton cancelButton = new JButton("取消");

        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = nameField.getText().trim();
                String president = presidentField.getText().trim();
                String contact = contactField.getText().trim();
                String category = categoryField.getText().trim();
                String description = descriptionArea.getText().trim();
                boolean isActive = statusComboBox.getSelectedItem().equals("活跃");

                if (name.isEmpty() || president.isEmpty() || contact.isEmpty() || category.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "请填写所有必填字段", "错误", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                club.setName(name);
                club.setPresident(president);
                club.setContact(contact);
                club.setCategory(category);
                club.setDescription(description);
                club.setActive(isActive);

                dataManager.updateClub(club);
                loadClubs();
                dialog.dispose();
            }
        });

        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dialog.dispose();
            }
        });

        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);

        dialog.add(formPanel, BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }

    private void deleteClub() {
        int selectedRow = clubTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "请选择要删除的社团", "提示", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "确定要删除该社团吗？", "确认", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        String clubId = (String) tableModel.getValueAt(selectedRow, 0);
        dataManager.deleteClub(clubId);
        loadClubs();
    }

    public void refresh() {
        loadClubs();
    }
}