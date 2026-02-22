package manager;

import model.Score;
import storage.JsonStorage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ScoreManager {
    private List<Score> scores;

    public ScoreManager() {
        try {
            scores = JsonStorage.loadScores();
        } catch (Exception e) {
            e.printStackTrace();
            scores = new ArrayList<>();
        }
    }

    // 添加成绩
    public void addScore(Score score) throws IOException {
        scores.add(score);
        saveData();
    }

    // 更新成绩信息
    public void updateScore(Score score) throws IOException {
        for (int i = 0; i < scores.size(); i++) {
            if (scores.get(i).getId().equals(score.getId())) {
                scores.set(i, score);
                saveData();
                return;
            }
        }
    }

    // 删除成绩
    public void deleteScore(String id) throws IOException {
        scores.removeIf(score -> score.getId().equals(id));
        saveData();
    }

    // 根据ID查找成绩
    public Score findScoreById(String id) {
        return scores.stream()
                .filter(score -> score.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    // 根据学生ID查找成绩
    public List<Score> findScoresByStudentId(String studentId) {
        return scores.stream()
                .filter(score -> score.getStudentId().equals(studentId))
                .collect(Collectors.toList());
    }

    // 根据课程ID查找成绩
    public List<Score> findScoresByCourseId(String courseId) {
        return scores.stream()
                .filter(score -> score.getCourseId().equals(courseId))
                .collect(Collectors.toList());
    }

    // 根据学年查找成绩
    public List<Score> findScoresByYear(int year) {
        return scores.stream()
                .filter(score -> score.getYear() == year)
                .collect(Collectors.toList());
    }

    // 根据学期查找成绩
    public List<Score> findScoresBySemester(String semester) {
        return scores.stream()
                .filter(score -> score.getSemester().equals(semester))
                .collect(Collectors.toList());
    }

    // 获取所有成绩
    public List<Score> getAllScores() {
        return scores;
    }

    // 保存数据
    private void saveData() throws IOException {
        JsonStorage.saveScores(scores);
    }

    // 计算课程平均分
    public double calculateAverageScore(String courseId) {
        List<Score> courseScores = findScoresByCourseId(courseId);
        if (courseScores.isEmpty()) {
            return 0;
        }
        return courseScores.stream()
                .mapToDouble(Score::getScore)
                .average()
                .orElse(0);
    }

    // 计算课程最高分
    public double calculateMaxScore(String courseId) {
        List<Score> courseScores = findScoresByCourseId(courseId);
        if (courseScores.isEmpty()) {
            return 0;
        }
        return courseScores.stream()
                .mapToDouble(Score::getScore)
                .max()
                .orElse(0);
    }

    // 计算课程最低分
    public double calculateMinScore(String courseId) {
        List<Score> courseScores = findScoresByCourseId(courseId);
        if (courseScores.isEmpty()) {
            return 0;
        }
        return courseScores.stream()
                .mapToDouble(Score::getScore)
                .min()
                .orElse(0);
    }

    // 获取所有学年
    public List<Integer> getAllYears() {
        return scores.stream()
                .map(Score::getYear)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
    }

    // 获取所有学期
    public List<String> getAllSemesters() {
        return scores.stream()
                .map(Score::getSemester)
                .distinct()
                .collect(Collectors.toList());
    }
}
