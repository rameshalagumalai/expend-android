package com.flag.expend.fragments;

import android.app.AlertDialog;
import android.content.Context;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.flag.expend.R;
import com.flag.expend.adapters.DropdownAccountAdapter;
import com.flag.expend.adapters.DropdownCategoryAdapter;
import com.flag.expend.adapters.ExpenseAdapter;
import com.flag.expend.database.DatabaseHelper;
import com.flag.expend.models.DropDownAccount;
import com.flag.expend.models.Category;
import com.flag.expend.models.Expense;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


public class DailyFragment extends Fragment {

    private View view;
    public static RecyclerView expenseRecyclerView;
    public static ExpenseAdapter expenseAdapter;
    public static List<Expense> expenseList;
    private FloatingActionButton newExpenseBtn;
    public static DatabaseHelper databaseHelper;
    private TextView noExpenseNote;
    public static TextView dailyTotal;
    private boolean listEmpty;
    private String expenseName, expenseAmount;
    private int categoryId, accountId;
    public static Context context;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_daily, container, false);

        initializeThings();

        setTodayExpenses();
        if(expenseList.isEmpty()){
            noExpenseNote.setVisibility(View.VISIBLE);
            listEmpty = true;
        }

        newExpenseBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                openNewExpenseDialog();
            }
        });

        return view;
    }

    private void initializeThings() {
        expenseRecyclerView = view.findViewById(R.id.daily_recycler_view);
        expenseRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        expenseList = new ArrayList<>();
        expenseAdapter = new ExpenseAdapter(expenseList, getContext());
        expenseRecyclerView.setAdapter(expenseAdapter);
        newExpenseBtn = view.findViewById(R.id.new_expense_btn);
        databaseHelper = new DatabaseHelper(getContext());
        noExpenseNote = view.findViewById(R.id.no_expense_note);
        dailyTotal = view.findViewById(R.id.daily_total);
        context = getContext();
    }

    public static void setTodayExpenses(){
        expenseList = databaseHelper.getExpenses(LocalDate.now().toString());
        expenseAdapter = new ExpenseAdapter(expenseList, context);
        expenseRecyclerView.setAdapter(expenseAdapter);
        dailyTotal.setText(Double.toString(databaseHelper.getTotal(LocalDate.now().toString())));
    }

    private void openNewExpenseDialog(){
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        View view = LayoutInflater.from(getContext()).inflate(R.layout.layout_new_expense, null);
        builder.setView(view);
        AlertDialog dialog = builder.create();
        dialog.getWindow().setBackgroundDrawableResource(R.drawable.rounded_rectangle);
        dialog.show();

        EditText name = view.findViewById(R.id.new_expense_name),
                amount = view.findViewById(R.id.new_expense_money);
        Button addNewExpenseBtn = view.findViewById(R.id.add_expense_btn);

        Spinner categorySpinner = view.findViewById(R.id.category_selector);
        List<Category> categoryList = databaseHelper.getCategories();
        DropdownCategoryAdapter categoryAdapter = new DropdownCategoryAdapter(categoryList, getContext());
        categorySpinner.setAdapter(categoryAdapter);
        categorySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                categoryId = categoryList.get(i).getId();
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });

        Spinner accountSpinner = view.findViewById(R.id.account_selector);
        List<DropDownAccount> dropDownAccountList = databaseHelper.getDropDownAccounts();
        DropdownAccountAdapter accountAdapter = new DropdownAccountAdapter(dropDownAccountList, getContext());
        accountSpinner.setAdapter(accountAdapter);
        accountSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                accountId = dropDownAccountList.get(i).getId();
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });

        addNewExpenseBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                expenseName = name.getText().toString();
                expenseAmount = amount.getText().toString();

                if(expenseName.isEmpty()){
                    name.setError("Name required");
                }
                else{
                    if(expenseAmount.isEmpty()){
                        amount.setError("Amount required");
                    }
                    else if(Double.parseDouble(expenseAmount) <= 0){
                        Toast.makeText(getContext(), "Enter a valid amount", Toast.LENGTH_SHORT).show();
                    }
                    else{
                        if(databaseHelper.addNewExpense(expenseName, Double.parseDouble(expenseAmount), categoryId, accountId)){
                            if(listEmpty){
                                noExpenseNote.setVisibility(View.GONE);
                                listEmpty = false;
                            }
                            setTodayExpenses();
                            dialog.dismiss();
                        }
                        else{
                            Toast.makeText(getContext(), "There was a problem in adding the expense", Toast.LENGTH_SHORT).show();
                        }
                    }
                }
            }
        });

    }
}