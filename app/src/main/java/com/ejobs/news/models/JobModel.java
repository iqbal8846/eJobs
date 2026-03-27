package com.ejobs.news.models;

public class JobModel {
    private String companyName;
    private String position;
    private String salary;
    private String experience;
    private String location;
    private String jobType;
    private String daysLeft;

    // Constructor for basic data
    public JobModel(String companyName, String position, String salary, String experience) {
        this.companyName = companyName;
        this.position = position;
        this.salary = salary;
        this.experience = experience;
        this.location = "Dhaka";
        this.jobType = "Full-time";
        this.daysLeft = "16 days left";
    }

    // Constructor with all fields
    public JobModel(String companyName, String position, String salary, String experience,
                    String location, String jobType, String daysLeft) {
        this.companyName = companyName;
        this.position = position;
        this.salary = salary;
        this.experience = experience;
        this.location = location;
        this.jobType = jobType;
        this.daysLeft = daysLeft;
    }

    // Getters
    public String getCompanyName() { return companyName; }
    public String getPosition() { return position; }
    public String getSalary() { return salary; }
    public String getExperience() { return experience; }
    public String getLocation() { return location; }
    public String getJobType() { return jobType; }
    public String getDaysLeft() { return daysLeft; }
}