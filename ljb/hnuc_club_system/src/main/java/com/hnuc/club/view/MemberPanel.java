package com.hnuc.club.view;

import com.hnuc.club.model.DataManager;
import com.hnuc.club.model.Member;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class MemberPanel extends JPanel {
    private DataManager dataManager;
    private JTable memberTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private JButton addButton;
    private JButton editButton;
    private JButton deleteButton;
    private JButton refreshButton;

    public MemberPanel(DataManager dataManager) {
        this.dataManager = dataManager;
        initComponents();
        loadMembers();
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
                searchMembers();
            }
        });
        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchPanel.add(searchButton);

        // 操作按钮区域
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        addButton = new JButton("添加成员");
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addMember();
            }
        });
        editButton = new JButton("修改成员");
        editButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                editMember();
            }
        });
        deleteButton = new JButton("删除成员");
        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteMember();
            }
        });
        refreshButton = new JButton("刷新");
        refreshButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadMembers();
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
        String[] columnNames = {"ID", "姓名", "学号", "性别", "院系", "专业", "年级", "联系电话", "状态", "加入时间"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        memberTable = new JTable(tableModel);
        memberTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        memberTable.getColumnModel().getColumn(0).setMinWidth(0);
        memberTable.getColumnModel().getColumn(0).setMaxWidth(0);
        memberTable.getColumnModel().getColumn(0).setPreferredWidth(0);
        JScrollPane scrollPane = new JScrollPane(memberTable);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void loadMembers() {
        tableModel.setRowCount(0);
        List<Member> members = dataManager.getAllMembers();
        for (Member member : members) {
            Object[] row = {
                    member.getId(),
                    member.getName(),
                    member.getStudentId(),
                    member.getGender(),
                    member.getDepartment(),
                    member.getMajor(),
                    member.getGrade(),
                    member.getContact(),
                    member.isActive() ? "活跃" : "非活跃",
                    member.getJoinTime().substring(0, 10)
            };
            tableModel.addRow(row);
        }
    }

    private void searchMembers() {
        String keyword = searchField.getText().trim();
        if (keyword.isEmpty()) {
            loadMembers();
            return;
        }

        tableModel.setRowCount(0);
        List<Member> members = dataManager.searchMembers(keyword);
        for (Member member : members) {
            Object[] row = {
                    member.getId(),
                    member.getName(),
                    member.getStudentId(),
                    member.getGender(),
                    member.getDepartment(),
                    member.getMajor(),
                    member.getGrade(),
                    member.getContact(),
                    member.isActive() ? "活跃" : "非活跃",
                    member.getJoinTime().substring(0, 10)
            };
            tableModel.addRow(row);
        }
    }

    private void addMember() {
        JDialog dialog = new JDialog((Frame) null, "添加成员", true);
        dialog.setLayout(new BorderLayout(10, 10));
        dialog.setSize(500, 400);
        dialog.setLocationRelativeTo(this);

        JPanel formPanel = new JPanel(new GridLayout(8, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel nameLabel = new JLabel("姓名:");
        JTextField nameField = new JTextField();
        JLabel studentIdLabel = new JLabel("学号:");
        JTextField studentIdField = new JTextField();
        JLabel genderLabel = new JLabel("性别:");
        JComboBox<String> genderComboBox = new JComboBox<>(new String[]{"男", "女"});
        JLabel departmentLabel = new JLabel("院系:");
        JTextField departmentField = new JTextField();
        JLabel majorLabel = new JLabel("专业:");
        JTextField majorField = new JTextField();
        JLabel gradeLabel = new JLabel("年级:");
        JTextField gradeField = new JTextField();
        JLabel contactLabel = new JLabel("联系电话:");
        JTextField contactField = new JTextField();

        formPanel.add(nameLabel);
        formPanel.add(nameField);
        formPanel.add(studentIdLabel);
        formPanel.add(studentIdField);
        formPanel.add(genderLabel);
        formPanel.add(genderComboBox);
        formPanel.add(departmentLabel);
        formPanel.add(departmentField);
        formPanel.add(majorLabel);
        formPanel.add(majorField);
        formPanel.add(gradeLabel);
        formPanel.add(gradeField);
        formPanel.add(contactLabel);
        formPanel.add(contactField);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        JButton saveButton = new JButton("保存");
        JButton cancelButton = new JButton("取消");

        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = nameField.getText().trim();
                String studentId = studentIdField.getText().trim();
                String gender = (String) genderComboBox.getSelectedItem();
                String department = departmentField.getText().trim();
                String major = majorField.getText().trim();
                String grade = gradeField.getText().trim();
                String contact = contactField.getText().trim();

                if (name.isEmpty() || studentId.isEmpty() || department.isEmpty() || major.isEmpty() || grade.isEmpty() || contact.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "请填写所有必填字段", "错误", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Member member = new Member(null, name, studentId, gender, department, major, grade, contact);
                dataManager.addMember(member);
                loadMembers();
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

    private void editMember() {
        int selectedRow = memberTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "请选择要修改的成员", "提示", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        String memberId = (String) tableModel.getValueAt(selectedRow, 0);
        Member member = dataManager.getMember(memberId);
        if (member == null) {
            JOptionPane.showMessageDialog(this, "成员不存在", "错误", JOptionPane.ERROR_MESSAGE);
            return;
        }

        JDialog dialog = new JDialog((Frame) null, "修改成员", true);
        dialog.setLayout(new BorderLayout(10, 10));
        dialog.setSize(500, 400);
        dialog.setLocationRelativeTo(this);

        JPanel formPanel = new JPanel(new GridLayout(9, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel nameLabel = new JLabel("姓名:");
        JTextField nameField = new JTextField(member.getName());
        JLabel studentIdLabel = new JLabel("学号:");
        JTextField studentIdField = new JTextField(member.getStudentId());
        JLabel genderLabel = new JLabel("性别:");
        JComboBox<String> genderComboBox = new JComboBox<>(new String[]{"男", "女"});
        genderComboBox.setSelectedItem(member.getGender());
        JLabel departmentLabel = new JLabel("院系:");
        JTextField departmentField = new JTextField(member.getDepartment());
        JLabel majorLabel = new JLabel("专业:");
        JTextField majorField = new JTextField(member.getMajor());
        JLabel gradeLabel = new JLabel("年级:");
        JTextField gradeField = new JTextField(member.getGrade());
        JLabel contactLabel = new JLabel("联系电话:");
        JTextField contactField = new JTextField(member.getContact());
        JLabel statusLabel = new JLabel("状态:");
        JComboBox<String> statusComboBox = new JComboBox<>(new String[]{"活跃", "非活跃"});
        statusComboBox.setSelectedItem(member.isActive() ? "活跃" : "非活跃");

        formPanel.add(nameLabel);
        formPanel.add(nameField);
        formPanel.add(studentIdLabel);
        formPanel.add(studentIdField);
        formPanel.add(genderLabel);
        formPanel.add(genderComboBox);
        formPanel.add(departmentLabel);
        formPanel.add(departmentField);
        formPanel.add(majorLabel);
        formPanel.add(majorField);
        formPanel.add(gradeLabel);
        formPanel.add(gradeField);
        formPanel.add(contactLabel);
        formPanel.add(contactField);
        formPanel.add(statusLabel);
        formPanel.add(statusComboBox);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        JButton saveButton = new JButton("保存");
        JButton cancelButton = new JButton("取消");

        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = nameField.getText().trim();
                String studentId = studentIdField.getText().trim();
                String gender = (String) genderComboBox.getSelectedItem();
                String department = departmentField.getText().trim();
                String major = majorField.getText().trim();
                String grade = gradeField.getText().trim();
                String contact = contactField.getText().trim();
                boolean isActive = statusComboBox.getSelectedItem().equals("活跃");

                if (name.isEmpty() || studentId.isEmpty() || department.isEmpty() || major.isEmpty() || grade.isEmpty() || contact.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "请填写所有必填字段", "错误", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                member.setName(name);
                member.setStudentId(studentId);
                member.setGender(gender);
                member.setDepartment(department);
                member.setMajor(major);
                member.setGrade(grade);
                member.setContact(contact);
                member.setActive(isActive);

                dataManager.updateMember(member);
                loadMembers();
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

    private void deleteMember() {
        int selectedRow = memberTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "请选择要删除的成员", "提示", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "确定要删除该成员吗？", "确认", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        String memberId = (String) tableModel.getValueAt(selectedRow, 0);
        dataManager.deleteMember(memberId);
        loadMembers();
    }

    public void refresh() {
        loadMembers();
    }
}