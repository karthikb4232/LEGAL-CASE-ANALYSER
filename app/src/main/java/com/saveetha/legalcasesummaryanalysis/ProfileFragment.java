package com.saveetha.legalcasesummaryanalysis;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

///**
// * A simple {@link Fragment} subclass.
// * Use the {@link ProfileFragment#newInstance} factory method to
// * create an instance of this fragment.
// */
public class ProfileFragment extends Fragment {

    TextView name, age, email;
    Button btnLogout;

    @Override
    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_profile,
                container,
                false);

        name = view.findViewById(R.id.txtName);
        age = view.findViewById(R.id.txtAge);
        email = view.findViewById(R.id.txtEmail);
        btnLogout = view.findViewById(R.id.btnLogout);

        loadProfile();

        btnLogout.setOnClickListener(v -> logout());

        return view;
    }

    private void loadProfile() {

        SharedPreferences pref =
                requireActivity().getSharedPreferences("app", Context.MODE_PRIVATE);

        int clientId = pref.getInt("id", -1);

        ApiService api = ApiClient.getClient().create(ApiService.class);

        api.getClientProfile(clientId)
                .enqueue(new Callback<ClientProfileResponse>() {

                    @Override
                    public void onResponse(Call<ClientProfileResponse> call,
                                           Response<ClientProfileResponse> response) {

                        if (response.body() != null && response.body().isSuccess()) {

                            ClientProfileResponse data = response.body();

                            name.setText("Name: " + data.getName());
                            age.setText("Age: " + data.getAge());
                            email.setText("Email: " + data.getEmail());
                        }
                    }

                    @Override
                    public void onFailure(Call<ClientProfileResponse> call, Throwable t) { }
                });
    }

    private void logout() {

        SharedPreferences pref =
                requireActivity().getSharedPreferences("app", Context.MODE_PRIVATE);

        SharedPreferences.Editor editor = pref.edit();
        editor.clear();
        editor.apply();

        Intent i = new Intent(getActivity(), ClientLoginActivity.class);
        startActivity(i);
        requireActivity().finish();
    }
}
