package ui;

import ui.panels.StudentPanel;
import ui.panels.CoursePanel;
import ui.panels.ScorePanel;
import ui.panels.UserPanel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;

public class MainFrame extends JFrame {
    private String currentUser;
    private CardLayout cardLayout;
    private JPanel contentPanel;
    private StudentPanel studentPanel;
    private CoursePanel coursePanel;
    private ScorePanel scorePanel;
    private UserPanel userPanel;

    public MainFrame(String username) {
        this.currentUser = username;
        initComponents();
    }

    private void initComponents() {
        setTitle("学生管理系统");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // 创建菜单栏
        JMenuBar menuBar = createMenuBar();
        setJMenuBar(menuBar);

        // 创建主面板
        JPanel mainPanel = new JPanel(new BorderLayout());

        // 创建左侧导航面板
        JPanel navPanel = createNavPanel();
        mainPanel.add(navPanel, BorderLayout.WEST);

        // 创建右侧内容面板
        contentPanel = new JPanel();
        cardLayout = new CardLayout();
        contentPanel.setLayout(cardLayout);

        // 创建各个功能面板
        studentPanel = new StudentPanel();
        coursePanel = new CoursePanel();
        scorePanel = new ScorePanel();
        userPanel = new UserPanel(currentUser);

        // 添加面板到内容面板
        contentPanel.add(studentPanel, "student");
        contentPanel.add(coursePanel, "course");
        contentPanel.add(scorePanel, "score");
        contentPanel.add(userPanel, "user");

        mainPanel.add(contentPanel, BorderLayout.CENTER);

        // 创建底部状态栏
        JPanel statusPanel = createStatusPanel();
        mainPanel.add(statusPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        // 文件菜单
        JMenu fileMenu = new JMenu("文件");
        JMenuItem exitItem = new JMenuItem("退出");
        exitItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        fileMenu.add(exitItem);

        // 系统菜单
        JMenu systemMenu = new JMenu("系统");
        JMenuItem backupItem = new JMenuItem("数据备份");
        JMenuItem restoreItem = new JMenuItem("数据恢复");
        JMenuItem settingsItem = new JMenuItem("系统设置");
        systemMenu.add(backupItem);
        systemMenu.add(restoreItem);
        systemMenu.add(settingsItem);

        // 帮助菜单
        JMenu helpMenu = new JMenu("帮助");
        JMenuItem aboutItem = new JMenuItem("关于");
        aboutItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(MainFrame.this, "学生管理系统\n作者：汤启杰", "关于", JOptionPane.INFORMATION_MESSAGE);
            }
        });
        helpMenu.add(aboutItem);

        menuBar.add(fileMenu);
        menuBar.add(systemMenu);
        menuBar.add(helpMenu);

        return menuBar;
    }

    private JPanel createNavPanel() {
        JPanel navPanel = new JPanel();
        navPanel.setLayout(new BoxLayout(navPanel, BoxLayout.Y_AXIS));
        navPanel.setPreferredSize(new Dimension(150, 0));
        navPanel.setBackground(new Color(230, 230, 230));

        // 添加标题
        JLabel navTitle = new JLabel("功能导航");
        navTitle.setFont(new Font("微软雅黑", Font.BOLD, 16));
        navTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        navTitle.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        navPanel.add(navTitle);

        // 创建导航按钮
        JButton studentButton = createNavButton("学生管理");
        studentButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(contentPanel, "student");
            }
        });

        JButton courseButton = createNavButton("课程管理");
        courseButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(contentPanel, "course");
            }
        });

        JButton scoreButton = createNavButton("成绩管理");
        scoreButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(contentPanel, "score");
            }
        });

        JButton userButton = createNavButton("用户管理");
        userButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(contentPanel, "user");
            }
        });

        // 添加按钮到导航面板
        navPanel.add(studentButton);
        navPanel.add(courseButton);
        navPanel.add(scoreButton);
        navPanel.add(userButton);

        return navPanel;
    }

    private JButton createNavButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        button.setPreferredSize(new Dimension(130, 40));
        button.setMaximumSize(new Dimension(130, 40));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        return button;
    }

    private JPanel createStatusPanel() {
        JPanel statusPanel = new JPanel();
        statusPanel.setLayout(new BorderLayout());
        statusPanel.setPreferredSize(new Dimension(0, 30));
        statusPanel.setBackground(new Color(220, 220, 220));

        // 左侧状态信息
        JLabel statusLabel = new JLabel("当前用户: " + currentUser);
        statusLabel.setFont(new Font("微软雅黑", Font.PLAIN, 12));
        statusLabel.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 0));
        statusPanel.add(statusLabel, BorderLayout.WEST);

        // 右侧版权信息
        JLabel copyrightLabel = new JLabel("© 2026 学生管理系统");
        copyrightLabel.setFont(new Font("微软雅黑", Font.PLAIN, 12));
        copyrightLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        copyrightLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 10));
        statusPanel.add(copyrightLabel, BorderLayout.EAST);

        return statusPanel;
    }
}
