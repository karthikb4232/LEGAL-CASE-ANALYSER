package com.saveetha.legalcasesummaryanalysis;

import com.google.gson.annotations.SerializedName;

public class AppointmentModel {

    @SerializedName("id")
    private int id;

    @SerializedName("client_id")
    private int clientId;

    @SerializedName("client_name")
    private String clientName;

    @SerializedName("case_type")
    private String caseType;

    @SerializedName("evidence_summary")
    private String evidenceSummary;

    @SerializedName("fir_details")
    private String firDetails;

    @SerializedName("previous_history")
    private String previousHistory;

    @SerializedName("status")
    private String status;

    public int getId() { return id; }
    public int getClientId() { return clientId; }
    public String getClientName() { return clientName; }
    public String getCaseType() { return caseType; }
    public String getEvidenceSummary() { return evidenceSummary; }
    public String getFirDetails() { return firDetails; }
    public String getPreviousHistory() { return previousHistory; }
    public String getStatus() { return status; }

}
