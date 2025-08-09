package com.flag.expend.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;

import com.flag.expend.R;
import com.flag.expend.models.Color;

import java.util.List;

public class DropdownColorAdapter extends BaseAdapter {

    private List<com.flag.expend.models.Color> colorList;
    private Context context;

    public DropdownColorAdapter(List<Color> colorList, Context context) {
        this.colorList = colorList;
        this.context = context;
    }

    @Override
    public int getCount() {
        return colorList.size();
    }

    @Override
    public Object getItem(int i) {
        return colorList.get(i);
    }

    @Override
    public long getItemId(int i) {
        return i;
    }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        View rootView = LayoutInflater.from(context).inflate(R.layout.drop_down_item_color, viewGroup, false);

        View colorView = rootView.findViewById(R.id.dropdown_color);
        Color color = colorList.get(i);

        colorView.setBackgroundColor(android.graphics.Color.parseColor(color.getColorCode()));

        return rootView;
    }
}

