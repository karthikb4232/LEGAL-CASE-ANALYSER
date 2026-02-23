package com.saveetha.legalcasesummaryanalysis;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.Glide;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class LawyerAdapter extends RecyclerView.Adapter<LawyerAdapter.ViewHolder>{

    Context context;
    List<LawyerModel> list;



    public LawyerAdapter(Context context, List<LawyerModel> list){
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context)
                .inflate(R.layout.lawyer_item,parent,false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        LawyerModel model = list.get(position);

        holder.name.setText(model.name);
        holder.specialization.setText(model.specialization);
        holder.rating.setText("⭐ " + model.rating);

        // 🔥 Load Image Dynamically
        Glide.with(context)
                .load(model.image_url)
                .placeholder(R.drawable.ic_profile)
                .into(holder.image);

        holder.itemView.setOnClickListener(v -> {

            Intent i = new Intent(context, LawyerDetailActivity.class);
            i.putExtra("id", model.id);
            i.putExtra("name", model.name);
            i.putExtra("specialization", model.specialization);
            i.putExtra("experience", model.experience);
            i.putExtra("location", model.location);
            i.putExtra("rating", model.rating);
            i.putExtra("image", model.image_url);

            context.startActivity(i);
        });

        holder.bookBtn.setOnClickListener(v -> {
            SharedPreferences pref = context.getSharedPreferences("app", Context.MODE_PRIVATE);
            int clientId = pref.getInt("id", -1);

            Intent i = new Intent(context, BookAppointmentActivity.class);
            i.putExtra("id", model.id);
            i.putExtra("client_id",clientId);
            i.putExtra("lawyer_name", model.name);
            context.startActivity(i);
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    class ViewHolder extends RecyclerView.ViewHolder{

        TextView name,specialization,rating;
        Button bookBtn;
        ImageView image;

        public ViewHolder(@NonNull View itemView){
            super(itemView);

            name = itemView.findViewById(R.id.lawyerName);
            specialization = itemView.findViewById(R.id.lawyerSpecialization);
            rating = itemView.findViewById(R.id.lawyerRating);
            bookBtn = itemView.findViewById(R.id.bookBtn);
            image = itemView.findViewById(R.id.lawyerImage);
        }
    }
}

