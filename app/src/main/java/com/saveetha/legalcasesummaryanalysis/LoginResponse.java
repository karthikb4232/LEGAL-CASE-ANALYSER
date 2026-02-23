package com.saveetha.legalcasesummaryanalysis;

public class LoginResponse {

    boolean success;
    String message;
    int user_id;

    public String getMessage() {
        return message;
    }

    public int getUser_id() {
        return user_id;
    }

    public boolean isSuccess() {
        return success;
    }

}
