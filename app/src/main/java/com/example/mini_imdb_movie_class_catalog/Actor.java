package com.example.mini_imdb_movie_class_catalog;

import java.io.Serializable;

public class Actor implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String name;
    private final String role;
    private final String pictureUrl;

    public Actor(String name, String role) {
        this(name, role, "");
    }

    public Actor(String name, String role, String pictureUrl) {
        this.name = name;
        this.role = role;
        this.pictureUrl = pictureUrl;
    }

    public String getName() {
        return name;
    }

    public String getRole() {
        return role;
    }

    public String getPictureUrl() {
        return pictureUrl;
    }

    @Override
    public String toString() {
        return name + (role == null || role.isEmpty() ? "" : " as " + role);
    }
    //Implementira Serializable kako bi se mogla proslijediti i aktivnosti putem . Sadzii ime glumca i njegovu ulogu kao i metode za dohvatanje
}
