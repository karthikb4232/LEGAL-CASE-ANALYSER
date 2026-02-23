package com.saveetha.legalcasesummaryanalysis;

public class LawyerProfileResponse {

    private boolean success;
    private String name;
    private String specialization;
    private String email;
    private String phone;
    private int cases_handled;
    private int experience;
    private float success_percentage;
    private String address;

    public boolean isSuccess() { return success; }
    public String getName() { return name; }
    public String getSpecialization() { return specialization; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public int getCases_handled() { return cases_handled; }
    public int getExperience() { return experience; }
    public float getSuccess_percentage() { return success_percentage; }
    public String getAddress() { return address; }
}
