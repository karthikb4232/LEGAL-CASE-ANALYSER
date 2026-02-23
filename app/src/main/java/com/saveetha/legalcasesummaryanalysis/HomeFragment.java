package com.saveetha.legalcasesummaryanalysis;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class HomeFragment extends Fragment {

    RecyclerView recyclerView;
    CaseAdapter adapter;

    public HomeFragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_home, container, false);

        recyclerView = view.findViewById(R.id.caseRecycler);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        loadCases();   // 🔥 Load from API

        return view;
    }

    private void loadCases() {

        ApiService apiService = ApiClient.getClient().create(ApiService.class);

        Call<CaseResponse> call = apiService.getCases();

        call.enqueue(new Callback<CaseResponse>() {
            @Override
            public void onResponse(Call<CaseResponse> call, Response<CaseResponse> response) {

                if (response.isSuccessful() && response.body() != null) {

                    List<CaseModel> list = response.body().getCases();
                    adapter = new CaseAdapter(getContext(), list);
                    recyclerView.setAdapter(adapter);

                }
            }

            @Override
            public void onFailure(Call<CaseResponse> call, Throwable t) {
                Toast.makeText(getContext(), "Failed: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
