package com.saveetha.legalcasesummaryanalysis;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
//
///**
// * A simple {@link Fragment} subclass.
// * Use the {@link ClientsFragment#newInstance} factory method to
// * create an instance of this fragment.
// */
public class ClientsFragment extends Fragment {

    RecyclerView recycler;
    ApiService apiService;
    List<AppointmentModel> list=new ArrayList<AppointmentModel>();

    public View onCreateView(LayoutInflater inflater,ViewGroup container,Bundle b){
        View view=inflater.inflate(R.layout.fragment_clients,container,false);

        recycler=view.findViewById(R.id.recyclerClients);
        recycler.setLayoutManager(new LinearLayoutManager(getContext()));

        apiService=ApiClient.getClient().create(ApiService.class);

        loadClients();

        return view;
    }

    private void loadClients(){
        SharedPreferences pref = getActivity().getSharedPreferences("app", Context.MODE_PRIVATE);
        int lawyerId = pref.getInt("lawyer_id", -1);
        apiService.getLawyerAppointments(lawyerId).enqueue(new Callback<AppointmentsResponse>() {
            @Override
            public void onResponse(Call<AppointmentsResponse> call, Response<AppointmentsResponse> response) {
                list=response.body().getAppointments();
                recycler.setAdapter(new ClientAdapter(getContext(),list));
            }
            @Override public void onFailure(Call<AppointmentsResponse> call, Throwable t){}
        });
    }
}
