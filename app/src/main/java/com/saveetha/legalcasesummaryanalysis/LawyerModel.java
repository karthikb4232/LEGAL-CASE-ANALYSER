package com.saveetha.legalcasesummaryanalysis;

import com.google.gson.annotations.SerializedName;

public class LawyerModel {
    public int id;

    public String name;
    public int age;
    public int experience;
    public String location;
    public String address;
    public float rating;
    public int cases_handled;
    public float success_percentage;
    public String specialization;
    public String phone;
    public String email;
    @SerializedName("image_url")
    public String image_url;
}

