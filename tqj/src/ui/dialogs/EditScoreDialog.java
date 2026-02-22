package ui.dialogs;

import model.Score;
import utils.ValidationUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class EditScoreDialog extends JDialog {
    private boolean confirmed;
    private Score score;
    private JTextField studentIdField;
    private JTextField courseIdField;
    private JTextField scoreField;
    private JTextField semesterField;
    private JTextField yearField;
    private JButton okButton;
    private JButton cancelButton;

    public EditScoreDialog(Score score) {
        this.score = score;
        setTitle("编辑成绩");
        setModal(true);
        setSize(400, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        initComponents();
        loadScoreData();
        confirmed = false;
    }

    private void initComponents() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        // 学生ID
        JLabel studentIdLabel = new JLabel("学生ID:");
        studentIdField = new JTextField(20);
        studentIdField.setEditable(false); // 学生ID不可编辑
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(studentIdLabel, gbc);
        gbc.gridx = 1;
        panel.add(studentIdField, gbc);

        // 课程ID
        JLabel courseIdLabel = new JLabel("课程ID:");
        courseIdField = new JTextField(20);
        courseIdField.setEditable(false); // 课程ID不可编辑
        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(courseIdLabel, gbc);
        gbc.gridx = 1;
        panel.add(courseIdField, gbc);

        // 成绩
        JLabel scoreLabel = new JLabel("成绩:");
        scoreField = new JTextField(20);
        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(scoreLabel, gbc);
        gbc.gridx = 1;
        panel.add(scoreField, gbc);

        // 学期
        JLabel semesterLabel = new JLabel("学期:");
        semesterField = new JTextField(20);
        gbc.gridx = 0;
        gbc.gridy = 3;
        panel.add(semesterLabel, gbc);
        gbc.gridx = 1;
        panel.add(semesterField, gbc);

        // 学年
        JLabel yearLabel = new JLabel("学年:");
        yearField = new JTextField(20);
        gbc.gridx = 0;
        gbc.gridy = 4;
        panel.add(yearLabel, gbc);
        gbc.gridx = 1;
        panel.add(yearField, gbc);

        // 按钮
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        okButton = new JButton("确定");
        cancelButton = new JButton("取消");
        buttonPanel.add(okButton);
        buttonPanel.add(cancelButton);

        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(buttonPanel, gbc);

        add(panel);

        // 添加事件监听器
        okButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (validateInput()) {
                    confirmed = true;
                    updateScore();
                    dispose();
                }
            }
        });

        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                confirmed = false;
                dispose();
            }
        });
    }

    private void loadScoreData() {
        studentIdField.setText(score.getStudentId());
        courseIdField.setText(score.getCourseId());
        scoreField.setText(String.valueOf(score.getScore()));
        semesterField.setText(score.getSemester());
        yearField.setText(String.valueOf(score.getYear()));
    }

    private boolean validateInput() {
        // 验证成绩
        try {
            double scoreValue = Double.parseDouble(scoreField.getText().trim());
            if (!ValidationUtils.isValidScore(scoreValue)) {
                JOptionPane.showMessageDialog(this, "成绩应在0-100之间", "错误", JOptionPane.ERROR_MESSAGE);
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "成绩为数字", "错误", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        // 验证学期
        String semester = semesterField.getText().trim();
        if (semester.isEmpty()) {
            JOptionPane.showMessageDialog(this, "学期不能为空", "错误", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        // 验证学年
        try {
            int year = Integer.parseInt(yearField.getText().trim());
            if (year < 2000 || year > 2100) {
                JOptionPane.showMessageDialog(this, "学年格式不正确", "错误", JOptionPane.ERROR_MESSAGE);
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "学年为数字", "错误", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        return true;
    }

    private void updateScore() {
        score.setScore(Double.parseDouble(scoreField.getText().trim()));
        score.setSemester(semesterField.getText().trim());
        score.setYear(Integer.parseInt(yearField.getText().trim()));
    }

    public boolean isConfirmed() {
        return confirmed;
    }

    public Score getScore() {
        return score;
    }
}
