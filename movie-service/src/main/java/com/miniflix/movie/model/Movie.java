package com.miniflix.movie.model;

public class Movie {

    private Long id;
    private String title;
    private String genre;
    private String posterUrl;

    public Movie(Long id, String title, String genre, String posterUrl) {
        this.id = id;
        this.title = title;
        this.genre = genre;
        this.posterUrl = posterUrl;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public String getPosterUrl() {
        return posterUrl;
    }
}
