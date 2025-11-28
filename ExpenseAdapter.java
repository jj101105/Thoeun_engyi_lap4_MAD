package com.engyi.new_expend_tracker_lap4;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ExpenseAdapter extends RecyclerView.Adapter<ExpenseAdapter.ViewHolder> {

    List<Expense> expenses;
    Context context;

    public ExpenseAdapter(List<Expense> expenses, Context context){
        this.expenses = expenses;
        this.context = context;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType){
        View view = LayoutInflater.from(context).inflate(R.layout.item_expense, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position){
        Expense e = expenses.get(position);
        holder.tvAmount.setText(e.amount + " " + e.currency);
        holder.tvCategory.setText(e.category);
        holder.tvRemark.setText(e.remark);

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, ExpenseDetailActivity.class);
            intent.putExtra("position", position);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount(){
        return expenses.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvAmount, tvCategory, tvRemark;
        public ViewHolder(View itemView){
            super(itemView);
            tvAmount = itemView.findViewById(R.id.itemAmount);
            tvCategory = itemView.findViewById(R.id.itemCategory);
            tvRemark = itemView.findViewById(R.id.itemRemark);
        }
    }
}
