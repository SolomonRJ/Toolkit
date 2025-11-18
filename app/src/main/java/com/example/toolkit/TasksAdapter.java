package com.example.toolkit;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class TasksAdapter extends RecyclerView.Adapter<TasksAdapter.VH> {
    List<String> list;
    public TasksAdapter(List<String> list) { this.list = list; }
    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.tasks_item, parent, false);
        return new VH(v);
    }
    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        holder.text.setText(list.get(position));
        holder.del.setOnClickListener(v -> {
            int pos = holder.getAdapterPosition();
            if (pos >= 0) {
                list.remove(pos);
                notifyItemRemoved(pos);
            }
        });
    }
    @Override
    public int getItemCount() { return list.size(); }

    static class VH extends RecyclerView.ViewHolder {
        TextView text;
        ImageButton del;
        VH(@NonNull View itemView) {
            super(itemView);
            text = itemView.findViewById(R.id.task_text);
            del = itemView.findViewById(R.id.task_delete);
        }
    }
}
