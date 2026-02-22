package com.hnuc.club.view;

import com.hnuc.club.model.DataManager;
import com.hnuc.club.model.Activity;
import com.hnuc.club.model.Club;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class ActivityPanel extends JPanel {
    private DataManager dataManager;
    private JTable activityTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private JButton addButton;
    private JButton editButton;
    private JButton deleteButton;
    private JButton refreshButton;

    public ActivityPanel(DataManager dataManager) {
        this.dataManager = dataManager;
        initComponents();
        loadActivities();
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
                searchActivities();
            }
        });
        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchPanel.add(searchButton);

        // 操作按钮区域
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        addButton = new JButton("添加活动");
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addActivity();
            }
        });
        editButton = new JButton("修改活动");
        editButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                editActivity();
            }
        });
        deleteButton = new JButton("删除活动");
        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteActivity();
            }
        });
        refreshButton = new JButton("刷新");
        refreshButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadActivities();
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
        String[] columnNames = {"ID", "活动名称", "所属社团", "负责人", "开始时间", "结束时间", "地点", "参与人数", "状态", "类别"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        activityTable = new JTable(tableModel);
        activityTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        activityTable.getColumnModel().getColumn(0).setMinWidth(0);
        activityTable.getColumnModel().getColumn(0).setMaxWidth(0);
        activityTable.getColumnModel().getColumn(0).setPreferredWidth(0);
        JScrollPane scrollPane = new JScrollPane(activityTable);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void loadActivities() {
        tableModel.setRowCount(0);
        List<Activity> activities = dataManager.getAllActivities();
        for (Activity activity : activities) {
            Club club = dataManager.getClub(activity.getClubId());
            String clubName = club != null ? club.getName() : "未知社团";
            // 处理时间字符串，避免索引越界
            String startTimeStr = activity.getStartTime();
            if (startTimeStr.length() > 16) {
                startTimeStr = startTimeStr.substring(0, 16);
            }
            String endTimeStr = activity.getEndTime();
            if (endTimeStr.length() > 16) {
                endTimeStr = endTimeStr.substring(0, 16);
            }
            Object[] row = {
                    activity.getId(),
                    activity.getName(),
                    clubName,
                    activity.getOrganizer(),
                    startTimeStr,
                    endTimeStr,
                    activity.getLocation(),
                    activity.getParticipantCount(),
                    activity.getStatus(),
                    activity.getCategory()
            };
            tableModel.addRow(row);
        }
    }

    private void searchActivities() {
        String keyword = searchField.getText().trim();
        if (keyword.isEmpty()) {
            loadActivities();
            return;
        }

        tableModel.setRowCount(0);
        List<Activity> activities = dataManager.searchActivities(keyword);
        for (Activity activity : activities) {
            Club club = dataManager.getClub(activity.getClubId());
            String clubName = club != null ? club.getName() : "未知社团";
            // 处理时间字符串，避免索引越界
            String startTimeStr = activity.getStartTime();
            if (startTimeStr.length() > 16) {
                startTimeStr = startTimeStr.substring(0, 16);
            }
            String endTimeStr = activity.getEndTime();
            if (endTimeStr.length() > 16) {
                endTimeStr = endTimeStr.substring(0, 16);
            }
            Object[] row = {
                    activity.getId(),
                    activity.getName(),
                    clubName,
                    activity.getOrganizer(),
                    startTimeStr,
                    endTimeStr,
                    activity.getLocation(),
                    activity.getParticipantCount(),
                    activity.getStatus(),
                    activity.getCategory()
            };
            tableModel.addRow(row);
        }
    }

    private void addActivity() {
        JDialog dialog = new JDialog((Frame) null, "添加活动", true);
        dialog.setLayout(new BorderLayout(10, 10));
        dialog.setSize(600, 500);
        dialog.setLocationRelativeTo(this);

        JPanel formPanel = new JPanel(new GridLayout(10, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel clubLabel = new JLabel("所属社团:");
        List<Club> clubs = dataManager.getAllClubs();
        String[] clubNames = new String[clubs.size()];
        for (int i = 0; i < clubs.size(); i++) {
            clubNames[i] = clubs.get(i).getName();
        }
        JComboBox<String> clubComboBox = new JComboBox<>(clubNames);
        JLabel nameLabel = new JLabel("活动名称:");
        JTextField nameField = new JTextField();
        JLabel organizerLabel = new JLabel("负责人:");
        JTextField organizerField = new JTextField();
        JLabel startTimeLabel = new JLabel("开始时间 (yyyy-MM-dd HH:mm):");
        JTextField startTimeField = new JTextField();
        JLabel endTimeLabel = new JLabel("结束时间 (yyyy-MM-dd HH:mm):");
        JTextField endTimeField = new JTextField();
        JLabel locationLabel = new JLabel("地点:");
        JTextField locationField = new JTextField();
        JLabel categoryLabel = new JLabel("类别:");
        JTextField categoryField = new JTextField();
        JLabel descriptionLabel = new JLabel("描述:");
        JTextArea descriptionArea = new JTextArea(3, 20);
        descriptionArea.setLineWrap(true);
        JScrollPane descriptionScrollPane = new JScrollPane(descriptionArea);

        formPanel.add(clubLabel);
        formPanel.add(clubComboBox);
        formPanel.add(nameLabel);
        formPanel.add(nameField);
        formPanel.add(organizerLabel);
        formPanel.add(organizerField);
        formPanel.add(startTimeLabel);
        formPanel.add(startTimeField);
        formPanel.add(endTimeLabel);
        formPanel.add(endTimeField);
        formPanel.add(locationLabel);
        formPanel.add(locationField);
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
                int clubIndex = clubComboBox.getSelectedIndex();
                if (clubIndex == -1) {
                    JOptionPane.showMessageDialog(dialog, "请选择所属社团", "错误", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                String clubId = clubs.get(clubIndex).getId();
                String name = nameField.getText().trim();
                String organizer = organizerField.getText().trim();
                String startTime = startTimeField.getText().trim();
                String endTime = endTimeField.getText().trim();
                String location = locationField.getText().trim();
                String category = categoryField.getText().trim();
                String description = descriptionArea.getText().trim();

                if (name.isEmpty() || organizer.isEmpty() || startTime.isEmpty() || endTime.isEmpty() || location.isEmpty() || category.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "请填写所有必填字段", "错误", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // 格式化时间为LocalDateTime格式
                try {
                    startTime = startTime.replace(" ", "T") + ":00";
                    endTime = endTime.replace(" ", "T") + ":00";
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(dialog, "时间格式错误", "错误", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Activity activity = new Activity(null, clubId, name, description, organizer, startTime, endTime, location, category);
                dataManager.addActivity(activity);
                dataManager.addActivityToClub(activity.getId(), clubId);
                loadActivities();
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

    private void editActivity() {
        int selectedRow = activityTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "请选择要修改的活动", "提示", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        String activityId = (String) tableModel.getValueAt(selectedRow, 0);
        Activity activity = dataManager.getActivity(activityId);
        if (activity == null) {
            JOptionPane.showMessageDialog(this, "活动不存在", "错误", JOptionPane.ERROR_MESSAGE);
            return;
        }

        JDialog dialog = new JDialog((Frame) null, "修改活动", true);
        dialog.setLayout(new BorderLayout(10, 10));
        dialog.setSize(600, 500);
        dialog.setLocationRelativeTo(this);

        JPanel formPanel = new JPanel(new GridLayout(11, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel clubLabel = new JLabel("所属社团:");
        List<Club> clubs = dataManager.getAllClubs();
        String[] clubNames = new String[clubs.size()];
        int selectedClubIndex = 0;
        for (int i = 0; i < clubs.size(); i++) {
            clubNames[i] = clubs.get(i).getName();
            if (clubs.get(i).getId().equals(activity.getClubId())) {
                selectedClubIndex = i;
            }
        }
        JComboBox<String> clubComboBox = new JComboBox<>(clubNames);
        clubComboBox.setSelectedIndex(selectedClubIndex);
        JLabel nameLabel = new JLabel("活动名称:");
        JTextField nameField = new JTextField(activity.getName());
        JLabel organizerLabel = new JLabel("负责人:");
        JTextField organizerField = new JTextField(activity.getOrganizer());
        JLabel startTimeLabel = new JLabel("开始时间 (yyyy-MM-dd HH:mm):");
        String startTimeStr = activity.getStartTime().replace("T", " ");
        if (startTimeStr.length() > 16) {
            startTimeStr = startTimeStr.substring(0, 16);
        }
        JTextField startTimeField = new JTextField(startTimeStr);
        JLabel endTimeLabel = new JLabel("结束时间 (yyyy-MM-dd HH:mm):");
        String endTimeStr = activity.getEndTime().replace("T", " ");
        if (endTimeStr.length() > 16) {
            endTimeStr = endTimeStr.substring(0, 16);
        }
        JTextField endTimeField = new JTextField(endTimeStr);
        JLabel locationLabel = new JLabel("地点:");
        JTextField locationField = new JTextField(activity.getLocation());
        JLabel categoryLabel = new JLabel("类别:");
        JTextField categoryField = new JTextField(activity.getCategory());
        JLabel descriptionLabel = new JLabel("描述:");
        JTextArea descriptionArea = new JTextArea(activity.getDescription(), 3, 20);
        descriptionArea.setLineWrap(true);
        JScrollPane descriptionScrollPane = new JScrollPane(descriptionArea);
        JLabel statusLabel = new JLabel("状态:");
        JComboBox<String> statusComboBox = new JComboBox<>(new String[]{"计划中", "进行中", "已结束"});
        statusComboBox.setSelectedItem(activity.getStatus());

        formPanel.add(clubLabel);
        formPanel.add(clubComboBox);
        formPanel.add(nameLabel);
        formPanel.add(nameField);
        formPanel.add(organizerLabel);
        formPanel.add(organizerField);
        formPanel.add(startTimeLabel);
        formPanel.add(startTimeField);
        formPanel.add(endTimeLabel);
        formPanel.add(endTimeField);
        formPanel.add(locationLabel);
        formPanel.add(locationField);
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
                int clubIndex = clubComboBox.getSelectedIndex();
                if (clubIndex == -1) {
                    JOptionPane.showMessageDialog(dialog, "请选择所属社团", "错误", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                String clubId = clubs.get(clubIndex).getId();
                String name = nameField.getText().trim();
                String organizer = organizerField.getText().trim();
                String startTime = startTimeField.getText().trim();
                String endTime = endTimeField.getText().trim();
                String location = locationField.getText().trim();
                String category = categoryField.getText().trim();
                String description = descriptionArea.getText().trim();
                String status = (String) statusComboBox.getSelectedItem();

                if (name.isEmpty() || organizer.isEmpty() || startTime.isEmpty() || endTime.isEmpty() || location.isEmpty() || category.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "请填写所有必填字段", "错误", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // 格式化时间为LocalDateTime格式
                try {
                    startTime = startTime.replace(" ", "T") + ":00";
                    endTime = endTime.replace(" ", "T") + ":00";
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(dialog, "时间格式错误", "错误", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // 如果社团变更，需要更新社团的活动列表
                if (!activity.getClubId().equals(clubId)) {
                    dataManager.removeActivityFromClub(activity.getId(), activity.getClubId());
                    dataManager.addActivityToClub(activity.getId(), clubId);
                    activity.setClubId(clubId);
                }

                activity.setName(name);
                activity.setOrganizer(organizer);
                activity.setStartTime(startTime);
                activity.setEndTime(endTime);
                activity.setLocation(location);
                activity.setCategory(category);
                activity.setDescription(description);
                activity.setStatus(status);

                dataManager.updateActivity(activity);
                loadActivities();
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

    private void deleteActivity() {
        int selectedRow = activityTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "请选择要删除的活动", "提示", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "确定要删除该活动吗？", "确认", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        String activityId = (String) tableModel.getValueAt(selectedRow, 0);
        Activity activity = dataManager.getActivity(activityId);
        if (activity != null) {
            dataManager.removeActivityFromClub(activityId, activity.getClubId());
        }
        dataManager.deleteActivity(activityId);
        loadActivities();
    }

    public void refresh() {
        loadActivities();
    }
}