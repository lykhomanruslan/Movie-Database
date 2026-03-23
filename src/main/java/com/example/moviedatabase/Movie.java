package com.example.moviedatabase;

/**
 * Model class for a movie item shown in the RecyclerView.
 * The class sanitizes values so the UI can safely show placeholder content.
 */
public class Movie {

    public static final String UNKNOWN_TITLE = "Unknown title";
    public static final String UNKNOWN_GENRE = "Unknown genre";

    private String title;
    private Integer year;
    private String genre;
    private int posterResourceId;

    public Movie(String title, Integer year, String genre, int posterResourceId) {
        setTitle(title);
        setYear(year);
        setGenre(genre);
        setPosterResourceId(posterResourceId);
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            this.title = UNKNOWN_TITLE;
        } else {
            this.title = title.trim();
        }
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        if (year == null || year < 1888) {
            this.year = null;
        } else {
            this.year = year;
        }
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        if (genre == null || genre.trim().isEmpty()) {
            this.genre = UNKNOWN_GENRE;
        } else {
            this.genre = genre.trim();
        }
    }

    public int getPosterResourceId() {
        return posterResourceId;
    }

    public void setPosterResourceId(int posterResourceId) {
        if (posterResourceId == 0) {
            this.posterResourceId = android.R.drawable.ic_menu_report_image;
        } else {
            this.posterResourceId = posterResourceId;
        }
    }
}
