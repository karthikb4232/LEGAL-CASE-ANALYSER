package com.saveetha.legalcasesummaryanalysis;

import java.util.List;

public class LawyerResponse {

    boolean success;
    List<LawyerModel> lawyers;

    public List<LawyerModel> getLawyers() {
        return lawyers;
    }
}
