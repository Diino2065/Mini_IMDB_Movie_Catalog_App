package com.example.mini_imdb_movie_class_catalog;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Build;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.request.target.Target;

import java.io.Serializable;

public class MovieDetailActivity extends AppCompatActivity {
    public static final String EXTRA_MOVIE = "extra_movie";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_movie_detail);

        Movie movie = getMovieFromIntent();
        if (movie == null) {
            finish();
            return;
        }

        Glide.with(this)
                .load(movie.getPosterUrl())
                .placeholder(R.mipmap.ic_launcher)
                .error(R.mipmap.ic_launcher)
                .centerCrop()
                .into((android.widget.ImageView) findViewById(R.id.detailPoster));

        ((TextView) findViewById(R.id.detailTitle)).setText(movie.getTitle());
        ((TextView) findViewById(R.id.detailMeta)).setText(getString(R.string.movie_meta_format, movie.getYear(), movie.getGenre(), movie.getRating()));
        ((TextView) findViewById(R.id.detailDirector)).setText(getString(R.string.movie_director_format, movie.getDirector()));
        ((TextView) findViewById(R.id.detailAbout)).setText(movie.getAbout());



        RecyclerView actorsRecyclerView = findViewById(R.id.detailActorsRecyclerView);
        actorsRecyclerView.setLayoutManager(new GridLayoutManager(this, 3));
        ActorAdapter actorAdapter = new ActorAdapter(movie.getActors());
        actorsRecyclerView.setAdapter(actorAdapter);

        //glide se koristi ucitavanje postera filma u ImageView, a zatim se postavljaju tekstualni podaci o filmu TextView elemente.
    }

    private Movie getMovieFromIntent() {
        Serializable extra;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            extra = getIntent().getSerializableExtra(EXTRA_MOVIE, Movie.class);
        } else {
            extra = getIntent().getSerializableExtra(EXTRA_MOVIE);
        }
        return extra instanceof Movie ? (Movie) extra : null;
        //prosljednjeji movie preko inteta u seriazable  novijim verzijama, koristi se uvjetna logika za kompatibilnost s različitim verzijama Androida.
    }
}
