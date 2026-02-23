package com.saveetha.legalcasesummaryanalysis;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ClientAdapter extends RecyclerView.Adapter<ClientAdapter.MyViewHolder> {

    Context context;
    List<AppointmentModel> list;
    ApiService apiService;

    public ClientAdapter(Context context, List<AppointmentModel> list){
        this.context=context;
        this.list=list;
        apiService=ApiClient.getClient().create(ApiService.class);
    }

    public class MyViewHolder extends RecyclerView.ViewHolder{
        TextView txtClient;
        ImageView btnApprove,btnReject;

        public MyViewHolder(View v){
            super(v);
            txtClient=v.findViewById(R.id.txtClient);
            btnApprove=v.findViewById(R.id.btnApprove);
            btnReject=v.findViewById(R.id.btnReject);
        }
    }

    @Override
    public void onBindViewHolder(MyViewHolder holder,int position){

        AppointmentModel model=list.get(position);
        holder.txtClient.setText(model.getClientName());
        holder.itemView.setOnClickListener(v -> {

            Intent i = new Intent(context, ClientDetailActivity.class);
            i.putExtra("appointment_id", model.getId());
            i.putExtra("client_name", model.getClientName());
            i.putExtra("case_type", model.getCaseType());
            i.putExtra("evidence", model.getEvidenceSummary());
            i.putExtra("fir", model.getFirDetails());
            i.putExtra("history", model.getPreviousHistory());

            context.startActivity(i);
        });


        holder.btnApprove.setOnClickListener(v -> updateStatus(model.getId(),"Accepted",position));
        holder.btnReject.setOnClickListener(v -> updateStatus(model.getId(),"Declined",position));
    }

    private void updateStatus(int id,String status,int pos){
        apiService.updateAppointment(id,status).enqueue(new Callback<DefaultResponse>() {
            @Override
            public void onResponse(Call<DefaultResponse> call, Response<DefaultResponse> response) {
                list.remove(pos);
                notifyItemRemoved(pos);
            }
            @Override public void onFailure(Call<DefaultResponse> call, Throwable t){}
        });
    }

    @Override public int getItemCount(){ return list.size(); }
    @Override public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType){
        return new MyViewHolder(LayoutInflater.from(context).inflate(R.layout.item_client,parent,false));
    }
}
