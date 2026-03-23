package com.example.moviedatabase;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

/**
 * RecyclerView adapter for showing movie cards.
 */
public class MovieAdapter extends RecyclerView.Adapter<MovieAdapter.MovieViewHolder> {

    private final List<Movie> movies;

    public MovieAdapter(List<Movie> movies) {
        this.movies = movies == null ? new ArrayList<>() : new ArrayList<>(movies);
    }

    @NonNull
    @Override
    public MovieViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_movie, parent, false);
        return new MovieViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MovieViewHolder holder, int position) {
        holder.bind(movies.get(position));
    }

    @Override
    public int getItemCount() {
        return movies.size();
    }

    public void updateMovies(List<Movie> newMovies) {
        movies.clear();
        if (newMovies != null) {
            movies.addAll(newMovies);
        }
        notifyDataSetChanged();
    }

    static class MovieViewHolder extends RecyclerView.ViewHolder {

        private final ImageView posterImageView;
        private final TextView titleTextView;
        private final TextView yearTextView;
        private final TextView genreTextView;

        MovieViewHolder(@NonNull View itemView) {
            super(itemView);
            posterImageView = itemView.findViewById(R.id.image_view_poster);
            titleTextView = itemView.findViewById(R.id.text_view_title);
            yearTextView = itemView.findViewById(R.id.text_view_year);
            genreTextView = itemView.findViewById(R.id.text_view_genre);
        }

        void bind(Movie movie) {
            if (movie == null) {
                titleTextView.setText(R.string.unknown_title);
                yearTextView.setText(R.string.unknown_year_label);
                genreTextView.setText(R.string.unknown_genre_label);
                posterImageView.setImageResource(android.R.drawable.ic_menu_report_image);
                return;
            }

            titleTextView.setText(movie.getTitle());

            if (movie.getYear() == null) {
                yearTextView.setText(R.string.unknown_year_label);
            } else {
                String yearText = itemView.getContext().getString(R.string.year_label, movie.getYear());
                yearTextView.setText(yearText);
            }

            String genreText = itemView.getContext().getString(R.string.genre_label, movie.getGenre());
            genreTextView.setText(genreText);
            posterImageView.setImageResource(movie.getPosterResourceId());
        }
    }
}
