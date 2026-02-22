package com.hnuc.club.view;

import com.hnuc.club.model.DataManager;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainFrame extends JFrame {
    private DataManager dataManager;
    private JMenuBar menuBar;
    private JTabbedPane tabbedPane;
    private ClubPanel clubPanel;
    private MemberPanel memberPanel;
    private ActivityPanel activityPanel;
    private HomePanel homePanel;

    public MainFrame() {
        dataManager = new DataManager();
        initComponents();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setTitle("湖南工商大学社团管理系统");
        setVisible(true);
    }

    private void initComponents() {
        // 创建菜单栏
        menuBar = new JMenuBar();
        setJMenuBar(menuBar);

        // 创建文件菜单
        JMenu fileMenu = new JMenu("文件");
        menuBar.add(fileMenu);

        JMenuItem exitItem = new JMenuItem("退出");
        exitItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        fileMenu.add(exitItem);

        // 创建管理菜单
        JMenu manageMenu = new JMenu("管理");
        menuBar.add(manageMenu);

        JMenuItem clubManageItem = new JMenuItem("社团管理");
        clubManageItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                tabbedPane.setSelectedIndex(1);
            }
        });
        manageMenu.add(clubManageItem);

        JMenuItem memberManageItem = new JMenuItem("成员管理");
        memberManageItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                tabbedPane.setSelectedIndex(2);
            }
        });
        manageMenu.add(memberManageItem);

        JMenuItem activityManageItem = new JMenuItem("活动管理");
        activityManageItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                tabbedPane.setSelectedIndex(3);
            }
        });
        manageMenu.add(activityManageItem);

        // 创建帮助菜单
        JMenu helpMenu = new JMenu("帮助");
        menuBar.add(helpMenu);

        JMenuItem aboutItem = new JMenuItem("关于");
        aboutItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(MainFrame.this, "湖南工商大学社团管理系统\n作者：李俊彪", "关于", JOptionPane.INFORMATION_MESSAGE);
            }
        });
        helpMenu.add(aboutItem);

        // 创建标签面板
        tabbedPane = new JTabbedPane();
        add(tabbedPane, BorderLayout.CENTER);

        // 创建首页面板
        homePanel = new HomePanel(dataManager);
        tabbedPane.addTab("首页", homePanel);

        // 创建社团管理面板
        clubPanel = new ClubPanel(dataManager);
        tabbedPane.addTab("社团管理", clubPanel);

        // 创建成员管理面板
        memberPanel = new MemberPanel(dataManager);
        tabbedPane.addTab("成员管理", memberPanel);

        // 创建活动管理面板
        activityPanel = new ActivityPanel(dataManager);
        tabbedPane.addTab("活动管理", activityPanel);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new MainFrame();
            }
        });
    }
}