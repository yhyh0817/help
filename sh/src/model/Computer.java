package model;

public class Computer {
    private String id;
    private String name;
    private boolean status; // true: 可用, false: 占用
    private double hourlyRate;

    public Computer() {
    }

    public Computer(String id, String name, boolean status, double hourlyRate) {
        this.id = id;
        this.name = name;
        this.status = status;
        this.hourlyRate = hourlyRate;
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

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(double hourlyRate) {
        this.hourlyRate = hourlyRate;
    }

    @Override
    public String toString() {
        return "Computer{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", status=" + (status ? "可用" : "占用") +
                ", hourlyRate=" + hourlyRate +
                '}';
    }
}
