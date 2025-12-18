package com.example.tareq_first;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.bitmap.RoundedCorners;
import com.bumptech.glide.request.RequestOptions;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class AppAdapter extends RecyclerView.Adapter<AppAdapter.ViewHolder> {

    List<AppModel> appList;

    public AppAdapter(List<AppModel> appList) {
        this.appList = appList;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView appIcon;
        TextView appName, appCategory, appRating, appSize;
        TextView appRank;

        public ViewHolder(View view) {
            super(view);
            appIcon = view.findViewById(R.id.appIcon);
            appName = view.findViewById(R.id.appName);
            appCategory = view.findViewById(R.id.appCategory);
            appRating = view.findViewById(R.id.appRating);
            appSize = view.findViewById(R.id.appSize);
            appRank = view.findViewById(R.id.appRank);

        }
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View item = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_app, parent, false);
        return new ViewHolder(item);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        AppModel app = appList.get(position);
       // holder.appIcon.setImageResource(app.iconResId);
        Glide.with(holder.itemView.getContext())
                .load(ContextCompat.getDrawable(holder.itemView.getContext(), app.iconResId))
                .apply(RequestOptions.bitmapTransform(new RoundedCorners(35)))
                .into(holder.appIcon);
        holder.appName.setText(app.name);
        holder.appCategory.setText(app.category);
        holder.appRating.setText(app.rating+"   "+app.size);
       // holder.appSize.setText(app.size);
        holder.appRank.setText(String.valueOf(position + 1));
    }

    @Override
    public int getItemCount() {
        return appList.size();
    }
}