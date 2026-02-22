package com.hnuc.club.model;

import java.util.ArrayList;
import java.util.List;

public class Member {
    private String id;
    private String name;
    private String studentId;
    private String gender;
    private String department;
    private String major;
    private String grade;
    private String contact;
    private List<String> clubIds;
    private List<String> activityIds;
    private boolean isActive;
    private String joinTime;

    public Member() {
        this.clubIds = new ArrayList<>();
        this.activityIds = new ArrayList<>();
        this.isActive = true;
    }

    public Member(String id, String name, String studentId, String gender, String department, String major, String grade, String contact) {
        this.id = id;
        this.name = name;
        this.studentId = studentId;
        this.gender = gender;
        this.department = department;
        this.major = major;
        this.grade = grade;
        this.contact = contact;
        this.clubIds = new ArrayList<>();
        this.activityIds = new ArrayList<>();
        this.isActive = true;
        this.joinTime = java.time.LocalDateTime.now().toString();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public List<String> getClubIds() {
        return clubIds;
    }

    public void setClubIds(List<String> clubIds) {
        this.clubIds = clubIds;
    }

    public List<String> getActivityIds() {
        return activityIds;
    }

    public void setActivityIds(List<String> activityIds) {
        this.activityIds = activityIds;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public String getJoinTime() {
        return joinTime;
    }

    public void setJoinTime(String joinTime) {
        this.joinTime = joinTime;
    }

    public void addClub(String clubId) {
        if (!clubIds.contains(clubId)) {
            clubIds.add(clubId);
        }
    }

    public void removeClub(String clubId) {
        clubIds.remove(clubId);
    }

    public void addActivity(String activityId) {
        if (!activityIds.contains(activityId)) {
            activityIds.add(activityId);
        }
    }

    public void removeActivity(String activityId) {
        activityIds.remove(activityId);
    }
}