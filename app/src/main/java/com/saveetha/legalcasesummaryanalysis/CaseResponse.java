package com.saveetha.legalcasesummaryanalysis;

import java.util.List;

public class CaseResponse {

    boolean success;
    List<CaseModel> cases;

    public List<CaseModel> getCases() {
        return cases;
    }
}
