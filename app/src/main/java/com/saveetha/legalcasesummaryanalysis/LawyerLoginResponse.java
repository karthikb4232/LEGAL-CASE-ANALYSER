package com.saveetha.legalcasesummaryanalysis;

public class LawyerLoginResponse {

    boolean success;
    int id;
    String name;
    String message;

    public int getId(){
        return id;
    }
    public String getName(){
        return name;}

    public boolean isSuccess(){
        return success;
    }
}
