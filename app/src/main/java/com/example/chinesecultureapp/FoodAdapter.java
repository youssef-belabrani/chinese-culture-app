package com.example.chinesecultureapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.List;

public class FoodAdapter extends BaseAdapter {

    private final Context context;
    private final List<FoodItem> items;

    public FoodAdapter(Context context, List<FoodItem> items) {
        this.context = context;
        this.items = items;
    }

    @Override
    public int getCount() { return items.size(); }

    @Override
    public FoodItem getItem(int position) { return items.get(position); }

    @Override
    public long getItemId(int position) { return position; }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_food, parent, false);
            holder = new ViewHolder();
            holder.thumbnail = convertView.findViewById(R.id.imgThumb);
            holder.title     = convertView.findViewById(R.id.tvTitle);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        FoodItem item = items.get(position);
        holder.thumbnail.setImageResource(item.getThumbResId());
        holder.title.setText(context.getString(item.getNameResId()));
        return convertView;
    }

    static class ViewHolder {
        ImageView thumbnail;
        TextView title;
    }
}
