package com.flag.expend.adapters;

import android.app.AlertDialog;
import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.flag.expend.R;
import com.flag.expend.database.DatabaseHelper;
import com.flag.expend.fragments.DailyFragment;
import com.flag.expend.models.Category;
import com.flag.expend.models.DropDownAccount;
import com.flag.expend.models.Expense;

import java.util.List;

public class ExpenseAdapter extends RecyclerView.Adapter<ExpenseAdapter.ExpenseViewHolder> {

    private List<Expense> expenseList;
    private Context context;
    private DatabaseHelper databaseHelper;

    String expenseName, expenseAmount;
    int categoryId, accountId;

    public ExpenseAdapter(List<Expense> expenseList, Context context) {
        this.expenseList = expenseList;
        this.context = context;
        databaseHelper = new DatabaseHelper(context);
    }

    @NonNull
    @Override
    public ExpenseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.recycler_item_expense, parent, false);
        return new ExpenseViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ExpenseViewHolder holder, int position) {
        Expense expense = expenseList.get(position);
        holder.expenseName.setText(expense.getName());
        holder.expenseMoney.setText(Double.toString(expense.getAmount()));
        holder.expenseCategory.setText(expense.getCategory());
        holder.expenseCategoryColor.setBackgroundResource(R.drawable.rounded_rectangle);
        holder.expenseCategoryColor.setBackgroundColor(Color.parseColor(expense.getColorCode()));
        holder.itemView.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View view) {
                AlertDialog.Builder builder = new AlertDialog.Builder(context);
                View optionsView = LayoutInflater.from(context).inflate(R.layout.layout_expense_options, null);
                builder.setView(optionsView);
                AlertDialog dialog = builder.create();
                dialog.getWindow().setBackgroundDrawableResource(R.drawable.rounded_rectangle);
                dialog.show();
                Button editBtn = optionsView.findViewById(R.id.edit_expense_btn), deleteBtn = optionsView.findViewById(R.id.delete_expense_btn);
                deleteBtn.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        if(databaseHelper.deleteExpense(expense.getId())){
                            DailyFragment.setTodayExpenses();
                            dialog.dismiss();
                        }
                        else{
                            Toast.makeText(context, "There was a problem in deleting the expense", Toast.LENGTH_SHORT).show();
                        }
                    }
                });
                editBtn.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        View editView = LayoutInflater.from(context).inflate(R.layout.layout_new_expense, null);
                        builder.setView(editView);
                        AlertDialog editDialog = builder.create();
                        editDialog.getWindow().setBackgroundDrawableResource(R.drawable.rounded_rectangle);
                        editDialog.show();
                        TextView title = editView.findViewById(R.id.new_expense_note);
                        title.setText("Edit expense");
                        EditText name = editView.findViewById(R.id.new_expense_name), amount = editView.findViewById(R.id.new_expense_money);
                        Button button = editView.findViewById(R.id.add_expense_btn);
                        button.setText("Save changes");
                        name.setText(expense.getName());
                        amount.setText(Double.toString(expense.getAmount()));

                        Spinner categorySpinner = editView.findViewById(R.id.category_selector);
                        List<Category> categoryList = databaseHelper.getCategories();
                        DropdownCategoryAdapter categoryAdapter = new DropdownCategoryAdapter(categoryList, context);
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

                        Spinner accountSpinner = editView.findViewById(R.id.account_selector);
                        List<DropDownAccount> dropDownAccountList = databaseHelper.getDropDownAccounts();
                        DropdownAccountAdapter accountAdapter = new DropdownAccountAdapter(dropDownAccountList, context);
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

                        button.setOnClickListener(new View.OnClickListener() {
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
                                        Toast.makeText(context, "Enter a valid amount", Toast.LENGTH_SHORT).show();
                                    }
                                    else{
                                        if(databaseHelper.updateExpense(expense.getId(), expenseName, Double.parseDouble(expenseAmount), categoryId, accountId)){
                                            DailyFragment.setTodayExpenses();
                                            editDialog.dismiss();
                                            dialog.dismiss();
                                        }
                                        else{
                                            Toast.makeText(context, "There was a problem in updating the expense", Toast.LENGTH_SHORT).show();
                                        }
                                    }
                                }
                            }
                        });
                    }
                });
                return true;
            }
        });
    }

    @Override
    public int getItemCount() {
        return expenseList.size();
    }

    class ExpenseViewHolder extends RecyclerView.ViewHolder{
        public TextView expenseName, expenseMoney, expenseCategory;
        public View expenseCategoryColor;

        public ExpenseViewHolder(@NonNull View itemView) {
            super(itemView);
            expenseName = itemView.findViewById(R.id.expense_item_name);
            expenseMoney = itemView.findViewById(R.id.expense_item_money);
            expenseCategory = itemView.findViewById(R.id.expense_item_category);
            expenseCategoryColor = itemView.findViewById(R.id.expense_item_category_color);
        }
    }
}
