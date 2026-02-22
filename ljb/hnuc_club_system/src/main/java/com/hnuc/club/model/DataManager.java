package com.hnuc.club.model;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class DataManager {
    private static final String DATA_DIR = "data";
    private static final String CLUBS_FILE = DATA_DIR + "/clubs.json";
    private static final String MEMBERS_FILE = DATA_DIR + "/members.json";
    private static final String ACTIVITIES_FILE = DATA_DIR + "/activities.json";

    private Map<String, Club> clubs;
    private Map<String, Member> members;
    private Map<String, Activity> activities;

    public DataManager() {
        initDataDir();
        loadData();
    }

    private void initDataDir() {
        File dir = new File(DATA_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }

    private void loadData() {
        loadClubs();
        loadMembers();
        loadActivities();
    }

    private void loadClubs() {
        File file = new File(CLUBS_FILE);
        if (file.exists()) {
            String json = JsonUtil.readFromFile(CLUBS_FILE);
            Map<String, Object> data = JsonUtil.parseJson(json);
            clubs = new HashMap<>();
            for (Map.Entry<String, Object> entry : data.entrySet()) {
                if (entry.getValue() instanceof Map) {
                    Club club = JsonUtil.mapToClub((Map<String, Object>) entry.getValue());
                    clubs.put(entry.getKey(), club);
                }
            }
        } else {
            clubs = new HashMap<>();
        }
    }

    private void loadMembers() {
        File file = new File(MEMBERS_FILE);
        if (file.exists()) {
            String json = JsonUtil.readFromFile(MEMBERS_FILE);
            Map<String, Object> data = JsonUtil.parseJson(json);
            members = new HashMap<>();
            for (Map.Entry<String, Object> entry : data.entrySet()) {
                if (entry.getValue() instanceof Map) {
                    Member member = JsonUtil.mapToMember((Map<String, Object>) entry.getValue());
                    members.put(entry.getKey(), member);
                }
            }
        } else {
            members = new HashMap<>();
        }
    }

    private void loadActivities() {
        File file = new File(ACTIVITIES_FILE);
        if (file.exists()) {
            String json = JsonUtil.readFromFile(ACTIVITIES_FILE);
            Map<String, Object> data = JsonUtil.parseJson(json);
            activities = new HashMap<>();
            for (Map.Entry<String, Object> entry : data.entrySet()) {
                if (entry.getValue() instanceof Map) {
                    Activity activity = JsonUtil.mapToActivity((Map<String, Object>) entry.getValue());
                    activities.put(entry.getKey(), activity);
                }
            }
        } else {
            activities = new HashMap<>();
        }
    }

    public void saveData() {
        saveClubs();
        saveMembers();
        saveActivities();
    }

    private void saveClubs() {
        JsonUtil.saveToFile(CLUBS_FILE, clubs);
    }

    private void saveMembers() {
        JsonUtil.saveToFile(MEMBERS_FILE, members);
    }

    private void saveActivities() {
        JsonUtil.saveToFile(ACTIVITIES_FILE, activities);
    }

    // Club operations
    public String addClub(Club club) {
        String id = UUID.randomUUID().toString();
        club.setId(id);
        clubs.put(id, club);
        saveClubs();
        return id;
    }

    public void updateClub(Club club) {
        clubs.put(club.getId(), club);
        saveClubs();
    }

    public void deleteClub(String clubId) {
        clubs.remove(clubId);
        saveClubs();
    }

    public Club getClub(String clubId) {
        return clubs.get(clubId);
    }

    public List<Club> getAllClubs() {
        return new ArrayList<>(clubs.values());
    }

    public List<Club> getActiveClubs() {
        List<Club> activeClubs = new ArrayList<>();
        for (Club club : clubs.values()) {
            if (club.isActive()) {
                activeClubs.add(club);
            }
        }
        return activeClubs;
    }

    public List<Club> searchClubs(String keyword) {
        List<Club> result = new ArrayList<>();
        for (Club club : clubs.values()) {
            if (club.getName().contains(keyword) || club.getDescription().contains(keyword) || club.getCategory().contains(keyword)) {
                result.add(club);
            }
        }
        return result;
    }

    // Member operations
    public String addMember(Member member) {
        String id = UUID.randomUUID().toString();
        member.setId(id);
        members.put(id, member);
        saveMembers();
        return id;
    }

    public void updateMember(Member member) {
        members.put(member.getId(), member);
        saveMembers();
    }

    public void deleteMember(String memberId) {
        members.remove(memberId);
        saveMembers();
    }

    public Member getMember(String memberId) {
        return members.get(memberId);
    }

    public List<Member> getAllMembers() {
        return new ArrayList<>(members.values());
    }

    public List<Member> getActiveMembers() {
        List<Member> activeMembers = new ArrayList<>();
        for (Member member : members.values()) {
            if (member.isActive()) {
                activeMembers.add(member);
            }
        }
        return activeMembers;
    }

    public List<Member> searchMembers(String keyword) {
        List<Member> result = new ArrayList<>();
        for (Member member : members.values()) {
            if (member.getName().contains(keyword) || member.getStudentId().contains(keyword) || member.getDepartment().contains(keyword)) {
                result.add(member);
            }
        }
        return result;
    }

    public List<Member> getMembersByClub(String clubId) {
        List<Member> result = new ArrayList<>();
        for (Member member : members.values()) {
            if (member.getClubIds().contains(clubId)) {
                result.add(member);
            }
        }
        return result;
    }

    // Activity operations
    public String addActivity(Activity activity) {
        String id = UUID.randomUUID().toString();
        activity.setId(id);
        activities.put(id, activity);
        saveActivities();
        return id;
    }

    public void updateActivity(Activity activity) {
        activities.put(activity.getId(), activity);
        saveActivities();
    }

    public void deleteActivity(String activityId) {
        activities.remove(activityId);
        saveActivities();
    }

    public Activity getActivity(String activityId) {
        return activities.get(activityId);
    }

    public List<Activity> getAllActivities() {
        return new ArrayList<>(activities.values());
    }

    public List<Activity> getActivitiesByClub(String clubId) {
        List<Activity> result = new ArrayList<>();
        for (Activity activity : activities.values()) {
            if (activity.getClubId().equals(clubId)) {
                result.add(activity);
            }
        }
        return result;
    }

    public List<Activity> searchActivities(String keyword) {
        List<Activity> result = new ArrayList<>();
        for (Activity activity : activities.values()) {
            if (activity.getName().contains(keyword) || activity.getDescription().contains(keyword) || activity.getLocation().contains(keyword)) {
                result.add(activity);
            }
        }
        return result;
    }

    public List<Activity> getUpcomingActivities() {
        List<Activity> upcoming = new ArrayList<>();
        String now = java.time.LocalDateTime.now().toString();
        for (Activity activity : activities.values()) {
            if (activity.getStartTime().compareTo(now) > 0) {
                upcoming.add(activity);
            }
        }
        return upcoming;
    }

    public void updateActivityStatuses() {
        for (Activity activity : activities.values()) {
            activity.updateStatus();
            updateActivity(activity);
        }
    }

    public void addMemberToClub(String memberId, String clubId) {
        Member member = getMember(memberId);
        Club club = getClub(clubId);
        if (member != null && club != null) {
            member.addClub(clubId);
            club.addMember(memberId);
            updateMember(member);
            updateClub(club);
        }
    }

    public void removeMemberFromClub(String memberId, String clubId) {
        Member member = getMember(memberId);
        Club club = getClub(clubId);
        if (member != null && club != null) {
            member.removeClub(clubId);
            club.removeMember(memberId);
            updateMember(member);
            updateClub(club);
        }
    }

    public void addParticipantToActivity(String participantId, String activityId) {
        Member member = getMember(participantId);
        Activity activity = getActivity(activityId);
        if (member != null && activity != null) {
            member.addActivity(activityId);
            activity.addParticipant(participantId);
            updateMember(member);
            updateActivity(activity);
        }
    }

    public void removeParticipantFromActivity(String participantId, String activityId) {
        Member member = getMember(participantId);
        Activity activity = getActivity(activityId);
        if (member != null && activity != null) {
            member.removeActivity(activityId);
            activity.removeParticipant(participantId);
            updateMember(member);
            updateActivity(activity);
        }
    }

    public void addActivityToClub(String activityId, String clubId) {
        Club club = getClub(clubId);
        if (club != null) {
            club.addActivity(activityId);
            updateClub(club);
        }
    }

    public void removeActivityFromClub(String activityId, String clubId) {
        Club club = getClub(clubId);
        if (club != null) {
            club.removeActivity(activityId);
            updateClub(club);
        }
    }
}