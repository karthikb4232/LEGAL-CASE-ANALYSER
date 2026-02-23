package com.saveetha.legalcasesummaryanalysis;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

///**
// * A simple {@link Fragment} subclass.
// * Use the {@link LawyersFragment#newInstance} factory method to
// * create an instance of this fragment.
// */
public class LawyersFragment extends Fragment {

    RecyclerView recyclerView;
    LawyerAdapter adapter;

    public LawyersFragment(){}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_lawyers, container, false);

        recyclerView = view.findViewById(R.id.lawyerRecycler);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        loadLawyers();

        return view;
    }

    private void loadLawyers(){

        ApiService api = ApiClient.getClient().create(ApiService.class);

        api.getLawyers().enqueue(new Callback<LawyerResponse>() {
            @Override
            public void onResponse(Call<LawyerResponse> call,
                                   Response<LawyerResponse> response) {

                if(response.isSuccessful() && response.body()!=null){

                    adapter = new LawyerAdapter(getContext(),
                            response.body().getLawyers());

                    recyclerView.setAdapter(adapter);
                }
            }

            @Override
            public void onFailure(Call<LawyerResponse> call, Throwable t) {

            }
        });
    }
}
