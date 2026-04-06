package com.example.mini_imdb_movie_class_catalog;

import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.List;

public class ActorAdapter extends RecyclerView.Adapter<ActorAdapter.ActorViewHolder> {
    private final List<Actor> actors;

    public ActorAdapter(List<Actor> actors) {
        this.actors = actors;
    }

    @NonNull
    @Override
    public ActorViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_actor, parent, false);
        return new ActorViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ActorViewHolder holder, int position) {
        Actor actor = actors.get(position);

        holder.actorName.setText(actor.getName());

        if (actor.getRole() != null && !actor.getRole().isEmpty()) {
            holder.actorRole.setText(actor.getRole());
            holder.actorRole.setVisibility(View.VISIBLE);
        } else {
            holder.actorRole.setText(null);
            holder.actorRole.setVisibility(View.GONE);
        }

        holder.actorImage.setImageResource(R.mipmap.ic_launcher);
        String imageUrl = normalizeImageUrl(actor.getPictureUrl());
        if (!imageUrl.isEmpty()) {
            Glide.with(holder.actorImage)
                    .load(Uri.parse(imageUrl))
                    .placeholder(R.mipmap.ic_launcher)
                    .error(R.mipmap.ic_launcher)
                    .centerCrop()
                    .into(holder.actorImage);
        }
    }

    @Override
    public int getItemCount() {
        return actors.size();
    }

    private String normalizeImageUrl(String url) {
        if (url == null) return "";

        String trimmed = url.trim();
        if (trimmed.isEmpty()) return "";

        if (trimmed.startsWith("//")) {
            return "https:" + trimmed;
        }

        if (trimmed.startsWith("http://")) {
            return "https://" + trimmed.substring("http://".length());
        }

        if (!trimmed.startsWith("http://") && !trimmed.startsWith("https://")) {
            return "https://" + trimmed;
        }

        return trimmed;
    }

    public static class ActorViewHolder extends RecyclerView.ViewHolder {
        final ImageView actorImage;
        final TextView actorName;
        final TextView actorRole;

        ActorViewHolder(@NonNull View itemView) {
            super(itemView);
            actorImage = itemView.findViewById(R.id.actorImage);
            actorName = itemView.findViewById(R.id.actorName);
            actorRole = itemView.findViewById(R.id.actorRole);
        }
    }
}
