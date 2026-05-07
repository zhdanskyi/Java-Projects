package model;

import lombok.Data;

@Data
public class Movie {
    private String title;
    private String year;
    private String imdbID;
    private String imdbURL;
    private String actors;

    @Override
    public String toString() {
        return String.format("Titulo: %s (%s) | ID: %s | URL: %s",
                title, year, imdbID, imdbURL);
    }
}