package com.ejobs.news.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.ejobs.news.R;
import com.ejobs.news.models.JobModel;

import java.util.List;

public class JobAdapter extends RecyclerView.Adapter<JobAdapter.ViewHolder> {

    List<JobModel> list;

    public JobAdapter(List<JobModel> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_job, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        JobModel model = list.get(position);

        holder.company.setText(model.getCompanyName());
        holder.position.setText(model.getPosition());
        holder.salary.setText(model.getSalary());
        holder.exp.setText(model.getExperience());
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView company, position, salary, exp;
        ImageView logo;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            company = itemView.findViewById(R.id.companyName);
            position = itemView.findViewById(R.id.position);
            salary = itemView.findViewById(R.id.salary);
            exp = itemView.findViewById(R.id.experience);
            logo = itemView.findViewById(R.id.logo);
        }
    }
}
