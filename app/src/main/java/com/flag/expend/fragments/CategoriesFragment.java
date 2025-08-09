package com.flag.expend.fragments;

import android.app.AlertDialog;
import android.os.Bundle;


import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import com.flag.expend.R;
import com.flag.expend.adapters.DropdownColorAdapter;
import com.flag.expend.database.DatabaseHelper;
import com.flag.expend.models.Color;

import java.util.List;

public class CategoriesFragment extends Fragment {

    private View view;
    private ImageButton newCategoryBtn;
    private DatabaseHelper databaseHelper;
    private String categoryName;
    private int colorId;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_categories, container, false);

        initializeThings();

        newCategoryBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                openNewCategoryDialog();
            }
        });

        return view;
    }

    private void initializeThings() {
        newCategoryBtn = view.findViewById(R.id.new_category_btn);
        databaseHelper = new DatabaseHelper(getContext());
    }

    private void openNewCategoryDialog(){
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        View view = LayoutInflater.from(getContext()).inflate(R.layout.layout_new_category, null);
        builder.setView(view);
        AlertDialog dialog = builder.create();
        dialog.getWindow().setBackgroundDrawableResource(R.drawable.rounded_rectangle);
        dialog.setCanceledOnTouchOutside(false);
        dialog.show();

        EditText name = view.findViewById(R.id.new_category_name);
        Spinner colorSpinner = view.findViewById(R.id.color_selector);
        Button addExpenseBtn = view.findViewById(R.id.add_category_btn);

        List<Color> colorList = databaseHelper.getUnusedColors();
        DropdownColorAdapter colorAdapter = new DropdownColorAdapter(colorList, getContext());
        colorSpinner.setAdapter(colorAdapter);
        colorSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                colorId = colorList.get(i).getId();
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });

        addExpenseBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                categoryName = name.getText().toString();

                if(categoryName.isEmpty()){
                    name.setError("Name required");
                }
                else{
                    if(databaseHelper.createCategory(categoryName, colorId)){
                        dialog.dismiss();
                    }
                    else{
                        Toast.makeText(getContext(), "There was a problem in creating the category", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });
    }

}