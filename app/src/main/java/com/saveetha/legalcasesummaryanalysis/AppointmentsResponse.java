package com.saveetha.legalcasesummaryanalysis;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class AppointmentsResponse {

    @SerializedName("success")
    private boolean success;

    @SerializedName("appointments")
    private List<AppointmentModel> appointments;

    public boolean isSuccess() {
        return success;
    }

    public List<AppointmentModel> getAppointments() {
        return appointments;
    }
}
