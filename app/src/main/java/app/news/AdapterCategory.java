package app.news;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.squareup.picasso.Picasso;

import java.util.ArrayList;

public class AdapterCategory  extends RecyclerView.Adapter<AdapterCategory.ViewHolder> {

    ArrayList<ModelCategory> arrayList;
    Context context;
    itemClick itemClick;

    public AdapterCategory(ArrayList<ModelCategory> arrayList, Context context, AdapterCategory.itemClick itemClick) {
        this.arrayList = arrayList;
        this.context = context;
        this.itemClick = itemClick;
    }

    @NonNull
    @Override
    public AdapterCategory.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.custom_category, parent, false);

        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull AdapterCategory.ViewHolder holder, @SuppressLint("RecyclerView") int position) {

        holder.category.setText(arrayList.get(position).getCategory());
        Picasso.get().load(arrayList.get(position).getCategoryImgUrl()).into(holder.img);

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                itemClick.onCick(position);
            }
        });

    }

    @Override
    public int getItemCount() {
        return arrayList.size();
    }

    public interface itemClick{
        void onCick(int position);

    }
    public class ViewHolder extends RecyclerView.ViewHolder {

        TextView category;
        ImageView img;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            img = itemView.findViewById(R.id.cateImg);
            category = itemView.findViewById(R.id.cateText);
        }
    }
}
