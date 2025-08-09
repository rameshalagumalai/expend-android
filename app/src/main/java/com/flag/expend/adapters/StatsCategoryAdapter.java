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
import com.flag.expend.models.StatsCategory;

import java.util.List;

public class StatsCategoryAdapter extends RecyclerView.Adapter<StatsCategoryAdapter.StatsCategoryViewHolder> {

    private List<StatsCategory> statsCategoryList;

    public StatsCategoryAdapter(List<StatsCategory> statsCategoryList) {
        this.statsCategoryList = statsCategoryList;
    }

    @NonNull
    @Override
    public StatsCategoryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.recycler_item_stats_category, parent, false);
        return new StatsCategoryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull StatsCategoryViewHolder holder, int position) {
        StatsCategory statsCategory = statsCategoryList.get(position);
        holder.statsCategoryColor.setBackgroundColor(Color.parseColor(statsCategory.getColorCode()));
        holder.statsCategoryName.setText(statsCategory.getName());
        holder.statsCategoryExpenseCount.setText(statsCategory.getExpenseCount() + " expense(s)");
        holder.statsCategoryTotalExpense.setText(Double.toString(statsCategory.getTotalExpense()));
    }

    @Override
    public int getItemCount() {
        return statsCategoryList.size();
    }

    class StatsCategoryViewHolder extends RecyclerView.ViewHolder{
        public View statsCategoryColor;
        public TextView statsCategoryName, statsCategoryExpenseCount, statsCategoryTotalExpense;

        public StatsCategoryViewHolder(@NonNull View itemView) {
            super(itemView);
            statsCategoryColor = itemView. findViewById(R.id.stats_category_color);
            statsCategoryName = itemView.findViewById(R.id.stats_category_name);
            statsCategoryExpenseCount = itemView.findViewById(R.id.stats_category_expenses_count);
            statsCategoryTotalExpense = itemView.findViewById(R.id.stats_category_total_expense);
        }
    }
}
