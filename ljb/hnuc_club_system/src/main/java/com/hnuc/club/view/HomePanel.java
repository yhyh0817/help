package com.hnuc.club.view;

import com.hnuc.club.model.DataManager;
import com.hnuc.club.model.Club;
import com.hnuc.club.model.Member;
import com.hnuc.club.model.Activity;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class HomePanel extends JPanel {
    private DataManager dataManager;
    private JLabel clubCountLabel;
    private JLabel memberCountLabel;
    private JLabel activityCountLabel;
    private JLabel upcomingActivityCountLabel;
    private JTextArea infoArea;

    public HomePanel(DataManager dataManager) {
        this.dataManager = dataManager;
        initComponents();
        updateInfo();
    }

    private void initComponents() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // 标题
        JLabel titleLabel = new JLabel("湖南工商大学社团管理系统", SwingConstants.CENTER);
        titleLabel.setFont(new Font("宋体", Font.BOLD, 24));
        add(titleLabel, BorderLayout.NORTH);

        // 统计信息面板
        JPanel statsPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        statsPanel.setBorder(BorderFactory.createTitledBorder("系统统计"));

        JPanel clubPanel = new JPanel(new BorderLayout());
        clubPanel.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        JLabel clubLabel = new JLabel("社团数量", SwingConstants.CENTER);
        clubCountLabel = new JLabel("0", SwingConstants.CENTER);
        clubCountLabel.setFont(new Font("宋体", Font.BOLD, 20));
        clubPanel.add(clubLabel, BorderLayout.NORTH);
        clubPanel.add(clubCountLabel, BorderLayout.CENTER);
        statsPanel.add(clubPanel);

        JPanel memberPanel = new JPanel(new BorderLayout());
        memberPanel.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        JLabel memberLabel = new JLabel("成员数量", SwingConstants.CENTER);
        memberCountLabel = new JLabel("0", SwingConstants.CENTER);
        memberCountLabel.setFont(new Font("宋体", Font.BOLD, 20));
        memberPanel.add(memberLabel, BorderLayout.NORTH);
        memberPanel.add(memberCountLabel, BorderLayout.CENTER);
        statsPanel.add(memberPanel);

        JPanel activityPanel = new JPanel(new BorderLayout());
        activityPanel.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        JLabel activityLabel = new JLabel("活动数量", SwingConstants.CENTER);
        activityCountLabel = new JLabel("0", SwingConstants.CENTER);
        activityCountLabel.setFont(new Font("宋体", Font.BOLD, 20));
        activityPanel.add(activityLabel, BorderLayout.NORTH);
        activityPanel.add(activityCountLabel, BorderLayout.CENTER);
        statsPanel.add(activityPanel);

        JPanel upcomingPanel = new JPanel(new BorderLayout());
        upcomingPanel.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        JLabel upcomingLabel = new JLabel("即将开始的活动", SwingConstants.CENTER);
        upcomingActivityCountLabel = new JLabel("0", SwingConstants.CENTER);
        upcomingActivityCountLabel.setFont(new Font("宋体", Font.BOLD, 20));
        upcomingPanel.add(upcomingLabel, BorderLayout.NORTH);
        upcomingPanel.add(upcomingActivityCountLabel, BorderLayout.CENTER);
        statsPanel.add(upcomingPanel);

        add(statsPanel, BorderLayout.CENTER);

        // 信息面板
        JPanel infoPanel = new JPanel(new BorderLayout());
        infoPanel.setBorder(BorderFactory.createTitledBorder("最新动态"));
        infoArea = new JTextArea();
        infoArea.setEditable(false);
        infoArea.setLineWrap(true);
        infoArea.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(infoArea);
        infoPanel.add(scrollPane, BorderLayout.CENTER);

        add(infoPanel, BorderLayout.SOUTH);
    }

    private void updateInfo() {
        // 更新统计信息
        List<Club> clubs = dataManager.getAllClubs();
        List<Member> members = dataManager.getAllMembers();
        List<Activity> activities = dataManager.getAllActivities();
        List<Activity> upcomingActivities = dataManager.getUpcomingActivities();

        clubCountLabel.setText(String.valueOf(clubs.size()));
        memberCountLabel.setText(String.valueOf(members.size()));
        activityCountLabel.setText(String.valueOf(activities.size()));
        upcomingActivityCountLabel.setText(String.valueOf(upcomingActivities.size()));

        // 更新最新动态
        StringBuilder infoBuilder = new StringBuilder();
        infoBuilder.append("系统概览\n");
        infoBuilder.append("===================================\n");
        infoBuilder.append("社团总数: " + clubs.size() + " 个\n");
        infoBuilder.append("成员总数: " + members.size() + " 人\n");
        infoBuilder.append("活动总数: " + activities.size() + " 个\n");
        infoBuilder.append("即将开始的活动: " + upcomingActivities.size() + " 个\n");
        infoBuilder.append("===================================\n\n");

        if (!upcomingActivities.isEmpty()) {
            infoBuilder.append("即将开始的活动\n");
            infoBuilder.append("===================================\n");
            for (int i = 0; i < Math.min(5, upcomingActivities.size()); i++) {
                Activity activity = upcomingActivities.get(i);
                Club club = dataManager.getClub(activity.getClubId());
                String clubName = club != null ? club.getName() : "未知社团";
                // 处理时间字符串，避免索引越界
                String startTime = activity.getStartTime();
                String endTime = activity.getEndTime();
                String dateStr = "";
                String timeRangeStr = "";
                
                if (startTime.length() >= 10) {
                    dateStr = startTime.substring(0, 10);
                }
                if (startTime.length() >= 16) {
                    timeRangeStr = startTime.substring(11, 16);
                    if (endTime.length() >= 16) {
                        timeRangeStr += "-" + endTime.substring(11, 16);
                    }
                }
                
                infoBuilder.append(i + 1).append(". ").append(activity.getName())
                        .append(" (").append(clubName).append(")\n")
                        .append("   时间: " + dateStr + " " + timeRangeStr + "\n")
                        .append("   地点: " + activity.getLocation() + "\n\n");
            }
        }

        if (!clubs.isEmpty()) {
            infoBuilder.append("社团列表\n");
            infoBuilder.append("===================================\n");
            for (int i = 0; i < Math.min(5, clubs.size()); i++) {
                Club club = clubs.get(i);
                infoBuilder.append(i + 1).append(". ").append(club.getName())
                        .append(" (").append(club.getCategory()).append(")\n")
                        .append("   负责人: " + club.getPresident() + "\n")
                        .append("   成员数: " + club.getMemberCount() + " 人\n\n");
            }
        }

        infoArea.setText(infoBuilder.toString());
    }

    public void refresh() {
        updateInfo();
    }
}