package com.saveetha.legalcasesummaryanalysis;

import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface ApiService {

    @FormUrlEncoded
    @POST("client_login")
    Call<LoginResponse> clientLogin(
            @Field("email") String email,
            @Field("password") String password
    );

    @FormUrlEncoded
    @POST("client_signup")
    Call<SignupResponse> clientSignup(
            @Field("name") String name,
            @Field("age") String age,
            @Field("email") String email,
            @Field("password") String password
    );
    @FormUrlEncoded
    @POST("lawyer_login")
    Call<LawyerLoginResponse> lawyerLogin(
            @Field("email") String email,
            @Field("password") String password
    );
    @GET("get_cases")
    Call<CaseResponse> getCases();

    @GET("get_lawyers")
    Call<LawyerResponse> getLawyers();
    @FormUrlEncoded
    @POST("book_appointment")
    Call<AppointmentResponse> bookAppointment(
            @Field("client_id") int client_id,
            @Field("lawyer_id") int lawyer_id,
            @Field("case_type") String case_type,
            @Field("evidence_summary") String evidence,
            @Field("fir_details") String fir,
            @Field("previous_history") String history
    );
    @GET("lawyer_appointments/{lawyer_id}")
    Call<AppointmentsResponse> getLawyerAppointments(@Path("lawyer_id") int id);

    @FormUrlEncoded
    @POST("update_appointment")
    Call<DefaultResponse> updateAppointment(@Field("id") int id,
                                            @Field("status") String status);

    @FormUrlEncoded
    @POST("win_probability")
    Call<ProbabilityResponse> getWinProbability(
            @Field("case_details") String caseDetails
    );
    @GET("lawyer_profile/{id}")
    Call<LawyerProfileResponse> getLawyerProfile(
            @Path("id") int id
    );
    @GET("client_profile/{id}")
    Call<ClientProfileResponse> getClientProfile(
            @Path("id") int id
    );








}
