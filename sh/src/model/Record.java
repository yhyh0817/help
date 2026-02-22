package model;

import java.util.Date;

public class Record {
    private String id;
    private String customerId;
    private String computerId;
    private Date startTime;
    private Date endTime;
    private double cost;
    private boolean completed;

    public Record() {
    }

    public Record(String id, String customerId, String computerId, Date startTime, Date endTime, double cost, boolean completed) {
        this.id = id;
        this.customerId = customerId;
        this.computerId = computerId;
        this.startTime = startTime;
        this.endTime = endTime;
        this.cost = cost;
        this.completed = completed;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getComputerId() {
        return computerId;
    }

    public void setComputerId(String computerId) {
        this.computerId = computerId;
    }

    public Date getStartTime() {
        return startTime;
    }

    public void setStartTime(Date startTime) {
        this.startTime = startTime;
    }

    public Date getEndTime() {
        return endTime;
    }

    public void setEndTime(Date endTime) {
        this.endTime = endTime;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    @Override
    public String toString() {
        return "Record{" +
                "id='" + id + '\'' +
                ", customerId='" + customerId + '\'' +
                ", computerId='" + computerId + '\'' +
                ", startTime=" + startTime +
                ", endTime=" + endTime +
                ", cost=" + cost +
                ", completed=" + completed +
                '}';
    }
}
