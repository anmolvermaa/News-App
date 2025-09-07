package app.news;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.squareup.picasso.Picasso;

import java.util.ArrayList;

public class AdapterMainn extends RecyclerView.Adapter<AdapterMainn.ViewHolder>  {


    ArrayList<Articles> articles;
    Context context;

    public AdapterMainn(ArrayList<Articles> articles, Context context) {
        this.articles = articles;
        this.context = context;
    }

    @NonNull
    @Override
    public AdapterMainn.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.custom_main, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull AdapterMainn.ViewHolder holder, @SuppressLint("RecyclerView") int position) {

        holder.heading.setText(articles.get(position).getTitle());
        holder.content.setText(articles.get(position).getContent());
        Picasso.get().load(articles.get(position).getUrlToImage()).into(holder.img);

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(context, ActivityDescription.class);
                intent.putExtra("title", articles.get(position).getTitle());
                intent.putExtra("content", articles.get(position).getContent());
                intent.putExtra("desc", articles.get(position).getDescription());
                intent.putExtra("url", articles.get(position).getUrl());
                intent.putExtra("imgUrl", articles.get(position).getUrlToImage());


//                Log.d("urllll", "onClick: "+articles.get(position).getUrl());
//                Log.d("image_urllll", "onClick: "+articles.get(position).getUrlToImage());

                context.startActivity(intent);
            }
        });

    }

    @Override
    public int getItemCount() {
        return articles.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        TextView heading, content;
        ImageView img;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            img = itemView.findViewById(R.id.img);
            heading = itemView.findViewById(R.id.heading);
            content = itemView.findViewById(R.id.mainContent);

        }
    }
}
