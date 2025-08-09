package com.flag.expend.fragments;

import android.app.AlertDialog;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;

import com.flag.expend.R;
import com.flag.expend.adapters.AccountAdapter;
import com.flag.expend.database.DatabaseHelper;
import com.flag.expend.models.Account;

import java.util.List;

public class LendingsFragment extends Fragment {

    private View view;
    private ImageButton newAccountBtn;
    private DatabaseHelper databaseHelper;
    private String accountName;
    private RecyclerView accountsRecyclerView;
    private List<Account> accountList;
    private AccountAdapter accountAdapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_lendings, container, false);

        initializeThings();

        newAccountBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                openNewAccountDialog();
            }
        });

        return view;
    }

    private void initializeThings() {
        newAccountBtn = view.findViewById(R.id.new_account_btn);
        databaseHelper = new DatabaseHelper(getContext());
        accountsRecyclerView = view.findViewById(R.id.accounts_recycler_view);
        accountsRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        accountList = databaseHelper.getAccounts();
        accountAdapter = new AccountAdapter(accountList);
        accountsRecyclerView.setAdapter(accountAdapter);
    }

    private void openNewAccountDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        View view = LayoutInflater.from(getContext()).inflate(R.layout.layout_new_account, null);
        builder.setView(view);
        AlertDialog dialog = builder.create();
        dialog.getWindow().setBackgroundDrawableResource(R.drawable.rounded_rectangle);
        dialog.setCanceledOnTouchOutside(false);
        dialog.show();

        EditText name = view.findViewById(R.id.new_account_name);
        Button addAccountBtn = view.findViewById(R.id.add_account_btn);


        addAccountBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                accountName = name.getText().toString();

                if(accountName.isEmpty()){
                    name.setError("Name required");
                }
                else{
                    if(databaseHelper.createAccount(accountName)){
                        dialog.dismiss();
                    }
                    else{
                        Toast.makeText(getContext(), "There was a problem in creating the account", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });
    }
}