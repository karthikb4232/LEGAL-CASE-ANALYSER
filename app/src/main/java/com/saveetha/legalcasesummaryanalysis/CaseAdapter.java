package com.saveetha.legalcasesummaryanalysis;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CaseAdapter extends RecyclerView.Adapter<CaseAdapter.ViewHolder> {

    Context context;
    List<CaseModel> list;

    public CaseAdapter(Context context, List<CaseModel> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context)
                .inflate(R.layout.case_item, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        CaseModel model = list.get(position);

        // Display Section + Issue
        holder.title.setText(model.section + " - " + model.issue);

        // Display Example case
        holder.description.setText(model.example_case);

        holder.itemView.setOnClickListener(v -> {

            Intent i = new Intent(context, CaseDetailActivity.class);

            i.putExtra("section", model.section);
            i.putExtra("issue", model.issue);
            i.putExtra("example_case", model.example_case);
            i.putExtra("punishment", model.punishment);
            i.putExtra("description", model.description);
            i.putExtra("court", model.court);
            i.putExtra("year", model.year);
            i.putExtra("severity", model.severity);

            context.startActivity(i);
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    class ViewHolder extends RecyclerView.ViewHolder {

        TextView title, description;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            title = itemView.findViewById(R.id.title);
            description = itemView.findViewById(R.id.description);
        }
    }
}
