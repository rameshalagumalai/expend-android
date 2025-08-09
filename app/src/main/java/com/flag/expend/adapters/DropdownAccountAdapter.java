package com.flag.expend.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.flag.expend.R;
import com.flag.expend.models.DropDownAccount;

import java.util.List;

public class DropdownAccountAdapter extends BaseAdapter {

    private List<DropDownAccount> dropDownAccountList;
    private Context context;

    public DropdownAccountAdapter(List<DropDownAccount> dropDownAccountList, Context context) {
        this.dropDownAccountList = dropDownAccountList;
        this.context = context;
    }

    @Override
    public int getCount() {
        return dropDownAccountList.size();
    }

    @Override
    public Object getItem(int i) {
        return dropDownAccountList.get(i);
    }

    @Override
    public long getItemId(int i) {
        return i;
    }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        View rootView = LayoutInflater.from(context).inflate(R.layout.dropdown_text, viewGroup, false);

        TextView accountName = rootView.findViewById(R.id.dropdown_text);

        accountName.setText(dropDownAccountList.get(i).getName());

        return rootView;
    }
}
