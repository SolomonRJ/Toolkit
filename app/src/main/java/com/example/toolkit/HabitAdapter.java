package com.example.toolkit;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class HabitAdapter extends RecyclerView.Adapter<HabitAdapter.VH> {
    List<String> list;
    Set<Integer> checked = new HashSet<>();
    public HabitAdapter(List<String> list) { this.list = list; }
    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.habit_item, parent, false);
        return new VH(v);
    }
    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        holder.text.setText(list.get(position));
        holder.cb.setChecked(checked.contains(position));
        holder.cb.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) checked.add(holder.getAdapterPosition());
            else checked.remove(holder.getAdapterPosition());
        });
    }
    @Override
    public int getItemCount() { return list.size(); }
    static class VH extends RecyclerView.ViewHolder {
        TextView text;
        CheckBox cb;
        VH(@NonNull View itemView) {
            super(itemView);
            text = itemView.findViewById(R.id.habit_text);
            cb = itemView.findViewById(R.id.habit_cb);
        }
    }
}
