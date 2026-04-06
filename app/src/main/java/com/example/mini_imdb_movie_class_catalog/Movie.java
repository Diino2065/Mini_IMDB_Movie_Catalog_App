package com.example.mini_imdb_movie_class_catalog;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Movie implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String title;
    private final String year;
    private final String genre;
    private final String about;
    private final String director;
    private final String rating;
    private final String posterUrl;
    private final List<Actor> actors;

    public Movie(String title, String year, String genre, String about, String director, String rating, String posterUrl, List<Actor> actors) {
        this.title = title;
        this.year = year;
        this.genre = genre;
        this.about = about;
        this.director = director;
        this.rating = rating;
        this.posterUrl = posterUrl;
        this.actors = new ArrayList<>(actors);
    }

    public String getTitle() { return title; }
    public String getYear() { return year; }
    public String getGenre() { return genre; }
    public String getAbout() { return about; }
    public String getDirector() { return director; }
    public String getRating() { return rating; }
    public String getPosterUrl() { return posterUrl; }
    public List<Actor> getActors() { return new ArrayList<>(actors); }
}
