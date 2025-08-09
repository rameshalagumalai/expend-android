package com.flag.expend.adapters;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.flag.expend.R;
import com.flag.expend.models.Category;

import java.util.List;

public class DropdownCategoryAdapter extends BaseAdapter {

    private List<Category> categoryList;
    private Context context;

    public DropdownCategoryAdapter(List<Category> categoryList, Context context) {
        this.categoryList = categoryList;
        this.context = context;
    }

    @Override
    public int getCount() {
        return categoryList.size();
    }

    @Override
    public Object getItem(int i) {
        return categoryList.get(i);
    }

    @Override
    public long getItemId(int i) {
        return i;
    }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        View rootView = LayoutInflater.from(context).inflate(R.layout.dropdown_item_category, viewGroup, false);

        TextView categoryName = rootView.findViewById(R.id.dropdown_category);
        View categoryColor = rootView.findViewById(R.id.dropdown_category_color);
        Category category = categoryList.get(i);

        categoryName.setText(category.getName());
        categoryColor.setBackgroundColor(Color.parseColor(category.getColorCode()));

        return rootView;
    }
}
