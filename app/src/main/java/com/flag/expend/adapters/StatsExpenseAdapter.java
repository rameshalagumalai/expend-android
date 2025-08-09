package com.flag.expend.adapters;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.flag.expend.R;
import com.flag.expend.models.Expense;

import java.util.List;

public class StatsExpenseAdapter extends RecyclerView.Adapter<StatsExpenseAdapter.StatsExpenseViewHolder> {

    private List<Expense> expenseList;

    public StatsExpenseAdapter(List<Expense> expenseList) {
        this.expenseList = expenseList;
    }

    @NonNull
    @Override
    public StatsExpenseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.recycler_item_stats_expense, parent, false);
        return new StatsExpenseViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull StatsExpenseViewHolder holder, int position) {
        Expense expense = expenseList.get(position);
        holder.expenseName.setText(expense.getName());
        holder.expenseMoney.setText(Double.toString(expense.getAmount()));
        holder.expenseCategory.setText(expense.getCategory());
        holder.expenseCategoryColor.setBackgroundResource(R.drawable.rounded_rectangle);
        holder.expenseCategoryColor.setBackgroundColor(Color.parseColor(expense.getColorCode()));
    }

    @Override
    public int getItemCount() {
        return expenseList.size();
    }

    class StatsExpenseViewHolder extends RecyclerView.ViewHolder{
        public TextView expenseName, expenseMoney, expenseCategory;
        public View expenseCategoryColor;

        public StatsExpenseViewHolder(@NonNull View itemView) {
            super(itemView);
            expenseName = itemView.findViewById(R.id.stats_expense_item_name);
            expenseMoney = itemView.findViewById(R.id.stats_expense_item_money);
            expenseCategory = itemView.findViewById(R.id.stats_expense_item_category);
            expenseCategoryColor = itemView.findViewById(R.id.stats_expense_item_category_color);
        }
    }
}

