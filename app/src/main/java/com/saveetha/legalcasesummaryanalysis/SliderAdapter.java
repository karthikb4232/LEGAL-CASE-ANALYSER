package com.saveetha.legalcasesummaryanalysis;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import java.util.List;

public class SliderAdapter extends RecyclerView.Adapter<SliderAdapter.ViewHolder> {

    List<SliderModel> list;
    ViewPager2 viewPager;

    public SliderAdapter(List<SliderModel> list, ViewPager2 viewPager) {
        this.list = list;
        this.viewPager = viewPager;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.slider_item, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        SliderModel model = list.get(position);
        holder.image.setImageResource(model.image);
        holder.title.setText(model.title);

        holder.btnNext.setOnClickListener(v -> {
            if (position < list.size() - 1) {
                viewPager.setCurrentItem(position + 1);
            } else {
                v.getContext().startActivity(
                        new Intent(v.getContext(), RoleSelectionActivity.class));
            }
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    class ViewHolder extends RecyclerView.ViewHolder {
        ImageView image;
        TextView title;
        Button btnNext;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.image);
            title = itemView.findViewById(R.id.title);
            btnNext = itemView.findViewById(R.id.btnNext);
        }
    }
}
