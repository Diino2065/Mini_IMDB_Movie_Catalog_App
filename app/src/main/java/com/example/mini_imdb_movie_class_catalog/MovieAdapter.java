package com.example.mini_imdb_movie_class_catalog;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.List;

public class MovieAdapter extends RecyclerView.Adapter<MovieAdapter.MovieViewHolder> {
    private final List<Movie> movies;

    public MovieAdapter(List<Movie> movies) {
        this.movies = movies;
    }

    @NonNull
    @Override
    public MovieViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_movie, parent, false);
        return new MovieViewHolder(view);

        //inflater za item_movie layout koji predstavlja pojedinačni element u RecyclerView-u zatim se stvara i novi MovieViewHolder koji drzi reference na UI elemente  tog layouta
    }

    @Override
    public void onBindViewHolder(@NonNull MovieViewHolder holder, int position) {
        Movie movie = movies.get(position);
        Glide.with(holder.poster)
                .load(movie.getPosterUrl())
                .placeholder(R.mipmap.ic_launcher)
                .error(R.mipmap.ic_launcher)
                .centerCrop()
                .into(holder.poster);
        holder.title.setText(movie.getTitle());
        holder.meta.setText(holder.itemView.getContext().getString(R.string.movie_meta_format, movie.getYear(), movie.getGenre(), movie.getRating()));
        holder.about.setText(movie.getAbout());
        holder.actors.setText(buildActorsText(movie));
        holder.itemView.setOnClickListener(v -> {
            Context context = v.getContext();
            Intent intent = new Intent(context, MovieDetailActivity.class);
            intent.putExtra(MovieDetailActivity.EXTRA_MOVIE, movie);
            context.startActivity(intent);
        });
        //OnClickListener na cijeli itemView koji pokrece MovieDetailActivity i prosljedjuje odabrani film kao ekstra podatak u intentu.
    }

    @Override
    public int getItemCount() {
        return movies.size();
    }

    private String buildActorsText(Movie movie) {
        StringBuilder builder = new StringBuilder("Actors: ");
        List<Actor> actors = movie.getActors();
        for (int i = 0; i < actors.size(); i++) {
            builder.append(actors.get(i).toString());
            if (i < actors.size() - 1) {
                builder.append(", ");
            }
        }
        return builder.toString();
    }

    public static class MovieViewHolder extends RecyclerView.ViewHolder {
        final ImageView poster;
        final TextView title;
        final TextView meta;
        final TextView about;
        final TextView actors;

        MovieViewHolder(@NonNull View itemView) {
            super(itemView);
            poster = itemView.findViewById(R.id.moviePoster);
            title = itemView.findViewById(R.id.movieTitle);
            meta = itemView.findViewById(R.id.movieMeta);
            about = itemView.findViewById(R.id.movieAbout);
            actors = itemView.findViewById(R.id.movieActors);
        }
    }
}
