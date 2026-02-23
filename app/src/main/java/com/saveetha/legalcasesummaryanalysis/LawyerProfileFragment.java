package com.saveetha.legalcasesummaryanalysis;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

///**
// * A simple {@link Fragment} subclass.
// * Use the {@link LawyerProfileFragment#newInstance} factory method to
// * create an instance of this fragment.
// */
public class LawyerProfileFragment extends Fragment {

    TextView name, specialization, email, phone,
            cases, experience, success, address;

    @Override
    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_lawyer_profile,
                container,
                false);

        name = view.findViewById(R.id.txtName);
        specialization = view.findViewById(R.id.txtSpecialization);
        email = view.findViewById(R.id.txtEmail);
        phone = view.findViewById(R.id.txtPhone);
        cases = view.findViewById(R.id.txtCases);
        experience = view.findViewById(R.id.txtExperience);
        success = view.findViewById(R.id.txtSuccess);
        address = view.findViewById(R.id.txtAddress);

        loadProfile();

        return view;
    }

    private void loadProfile() {

        SharedPreferences pref =
                requireActivity().getSharedPreferences("app", Context.MODE_PRIVATE);

        int lawyerId = pref.getInt("lawyer_id", -1);

        ApiService api = ApiClient.getClient().create(ApiService.class);

        api.getLawyerProfile(lawyerId)
                .enqueue(new Callback<LawyerProfileResponse>() {

                    @Override
                    public void onResponse(Call<LawyerProfileResponse> call,
                                           Response<LawyerProfileResponse> response) {

                        if (response.body() != null && response.body().isSuccess()) {

                            LawyerProfileResponse data = response.body();

                            name.setText("Name: " + data.getName());
                            specialization.setText("Specialization: " + data.getSpecialization());
                            email.setText("Email: " + data.getEmail());
                            phone.setText("Phone: " + data.getPhone());
                            cases.setText("Cases Handled: " + data.getCases_handled());
                            experience.setText("Experience: " + data.getExperience() + " years");
                            success.setText("Success %: " + data.getSuccess_percentage() + "%");
                            address.setText("Address: " + data.getAddress());
                        }
                    }

                    @Override
                    public void onFailure(Call<LawyerProfileResponse> call, Throwable t) { }
                });
    }
}
