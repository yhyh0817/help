package com.hnuc.club.model;

import java.util.ArrayList;
import java.util.List;

public class Activity {
    private String id;
    private String clubId;
    private String name;
    private String description;
    private String organizer;
    private String startTime;
    private String endTime;
    private String location;
    private int participantCount;
    private List<String> participantIds;
    private String status;
    private String createTime;
    private String category;

    public Activity() {
        this.participantIds = new ArrayList<>();
        this.status = "计划中";
    }

    public Activity(String id, String clubId, String name, String description, String organizer, String startTime, String endTime, String location, String category) {
        this.id = id;
        this.clubId = clubId;
        this.name = name;
        this.description = description;
        this.organizer = organizer;
        this.startTime = startTime;
        this.endTime = endTime;
        this.location = location;
        this.category = category;
        this.participantCount = 0;
        this.participantIds = new ArrayList<>();
        this.status = "计划中";
        this.createTime = java.time.LocalDateTime.now().toString();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getClubId() {
        return clubId;
    }

    public void setClubId(String clubId) {
        this.clubId = clubId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getOrganizer() {
        return organizer;
    }

    public void setOrganizer(String organizer) {
        this.organizer = organizer;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public int getParticipantCount() {
        return participantCount;
    }

    public void setParticipantCount(int participantCount) {
        this.participantCount = participantCount;
    }

    public List<String> getParticipantIds() {
        return participantIds;
    }

    public void setParticipantIds(List<String> participantIds) {
        this.participantIds = participantIds;
        this.participantCount = participantIds.size();
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void addParticipant(String participantId) {
        if (!participantIds.contains(participantId)) {
            participantIds.add(participantId);
            participantCount++;
        }
    }

    public void removeParticipant(String participantId) {
        if (participantIds.contains(participantId)) {
            participantIds.remove(participantId);
            participantCount--;
        }
    }

    public void updateStatus() {
        java.time.LocalDateTime now = java.time.LocalDateTime.now();
        java.time.LocalDateTime start = java.time.LocalDateTime.parse(startTime);
        java.time.LocalDateTime end = java.time.LocalDateTime.parse(endTime);

        if (now.isBefore(start)) {
            status = "计划中";
        } else if (now.isAfter(start) && now.isBefore(end)) {
            status = "进行中";
        } else {
            status = "已结束";
        }
    }
}