package com.saveetha.legalcasesummaryanalysis;

import com.google.gson.annotations.SerializedName;

public class ProbabilityResponse {

    @SerializedName("success")
    boolean success;

    @SerializedName("probability")
    int probability;

    public boolean isSuccess(){ return success; }
    public int getProbability(){ return probability; }
}
