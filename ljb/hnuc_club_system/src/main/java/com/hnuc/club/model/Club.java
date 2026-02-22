package com.hnuc.club.model;

import java.util.ArrayList;
import java.util.List;

public class Club {
    private String id;
    private String name;
    private String description;
    private String president;
    private String contact;
    private int memberCount;
    private List<String> memberIds;
    private List<String> activityIds;
    private boolean isActive;
    private String createTime;
    private String category;

    public Club() {
        this.memberIds = new ArrayList<>();
        this.activityIds = new ArrayList<>();
        this.isActive = true;
    }

    public Club(String id, String name, String description, String president, String contact, String category) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.president = president;
        this.contact = contact;
        this.category = category;
        this.memberCount = 0;
        this.memberIds = new ArrayList<>();
        this.activityIds = new ArrayList<>();
        this.isActive = true;
        this.createTime = java.time.LocalDateTime.now().toString();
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPresident() {
        return president;
    }

    public void setPresident(String president) {
        this.president = president;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public int getMemberCount() {
        return memberCount;
    }

    public void setMemberCount(int memberCount) {
        this.memberCount = memberCount;
    }

    public List<String> getMemberIds() {
        return memberIds;
    }

    public void setMemberIds(List<String> memberIds) {
        this.memberIds = memberIds;
        this.memberCount = memberIds.size();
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

    public void addMember(String memberId) {
        if (!memberIds.contains(memberId)) {
            memberIds.add(memberId);
            memberCount++;
        }
    }

    public void removeMember(String memberId) {
        if (memberIds.contains(memberId)) {
            memberIds.remove(memberId);
            memberCount--;
        }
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