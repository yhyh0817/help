package view;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private JTabbedPane tabbedPane;

    public MainFrame() {
        setTitle("网吧管理系统");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        tabbedPane = new JTabbedPane();
        tabbedPane.addTab("客户管理", new CustomerPanel());
        tabbedPane.addTab("电脑管理", new ComputerPanel());
        tabbedPane.addTab("上网记录", new RecordPanel());
        tabbedPane.addTab("计费管理", new BillingPanel());

        add(tabbedPane);
        setVisible(true);
    }
}
