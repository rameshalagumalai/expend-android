package com.flag.expend.fragments;

import android.app.DatePickerDialog;
import android.os.Bundle;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;
import android.widget.ImageButton;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.flag.expend.R;
import com.flag.expend.adapters.ExpenseAdapter;
import com.flag.expend.adapters.StatsCategoryAdapter;
import com.flag.expend.adapters.StatsExpenseAdapter;
import com.flag.expend.database.DatabaseHelper;
import com.flag.expend.models.Expense;
import com.flag.expend.models.StatsCategory;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;


public class StatsFragment extends Fragment {

    private View view;
    private ScrollView scrollView;
    private RecyclerView statsCategoryRecyclerView, statsExpenseRecyclerView;
    private List<StatsCategory> statsCategoryList;
    private StatsCategoryAdapter statsCategoryAdapter;
    private List<Expense> statsExpenseList;
    private StatsExpenseAdapter statsExpenseAdapter;
    private TextView statsTotal, statsExpensesCount, statsExpensesAvg, statsDayExpenseLabel;
    private ImageButton chooseDateBtn;
    private DatabaseHelper db;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_stats, container, false);

        initializeViews();

        setUpStats(new Date());

        chooseDateBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Calendar calendar = Calendar.getInstance();
                DatePickerDialog.OnDateSetListener date = new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int month, int day) {
                        calendar.set(Calendar.YEAR, year);
                        calendar.set(Calendar.MONTH, month);
                        calendar.set(Calendar.DAY_OF_MONTH, day);
                        setUpStats(calendar.getTime());
                    }
                };
                new DatePickerDialog(getContext(), date, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH)).show();
            }
        });

        return view;
    }

    private void initializeViews() {
        scrollView = view.findViewById(R.id.scroll_view);
        scrollView.setNestedScrollingEnabled(false);
        statsCategoryRecyclerView = view.findViewById(R.id.stats_category_recycler_view);
        statsCategoryList = new ArrayList<>();
        statsCategoryRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        statsExpenseRecyclerView = view.findViewById(R.id.stats_expense_recycler_view);
        statsExpenseList = new ArrayList<>();
        statsExpenseRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        statsTotal = view.findViewById(R.id.stats_total);
        statsExpensesCount = view.findViewById(R.id.stats_expenses_count);
        statsExpensesAvg = view.findViewById(R.id.stats_expenses_avg);
        chooseDateBtn = view.findViewById(R.id.choose_date_btn);
        statsDayExpenseLabel = view.findViewById(R.id.stats_day_expense_label);
        db = new DatabaseHelper(getContext());
    }

    private void setUpStats(Date day){
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        String date = format.format(day);

        double total = db.getTotal(date);
        statsTotal.setText(Double.toString(total));

        format = new SimpleDateFormat("MMM dd, yyyy");
        statsDayExpenseLabel.setText("Expenses on: " + format.format(day));

        statsCategoryList = db.getStatsCategoryList(date);
        int sum = 0;
        for(StatsCategory statsCategory : statsCategoryList){
            sum += statsCategory.getExpenseCount();
        }
        statsExpensesCount.setText(Integer.toString(sum));
        statsExpensesAvg.setText(total/sum + "/expense");
        statsCategoryAdapter = new StatsCategoryAdapter(statsCategoryList);
        statsCategoryRecyclerView.setAdapter(statsCategoryAdapter);

        statsExpenseList = db.getExpenses(date);
        statsExpenseAdapter = new StatsExpenseAdapter(statsExpenseList);
        statsExpenseRecyclerView.setAdapter(statsExpenseAdapter);
    }
}
