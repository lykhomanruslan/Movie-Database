package com.example.moviedatabase;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import org.json.JSONException;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Main screen of the Movie Database app.
 * It loads movie data from a local JSON file and shows the data in a RecyclerView.
 */
public class MainActivity extends AppCompatActivity {

    private RecyclerView movieRecyclerView;
    private TextView statusTextView;
    private MovieAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        movieRecyclerView = findViewById(R.id.recycler_view_movies);
        statusTextView = findViewById(R.id.text_view_status);

        setupRecyclerView();
        loadMovieData();
    }

    private void setupRecyclerView() {
        adapter = new MovieAdapter(new ArrayList<>());
        movieRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        movieRecyclerView.setHasFixedSize(true);
        movieRecyclerView.setAdapter(adapter);
    }

    private void loadMovieData() {
        List<String> warnings = new ArrayList<>();

        try {
            List<Movie> movies = JsonUtils.loadMoviesFromJson(this, "movies.json", warnings);
            adapter.updateMovies(movies);

            if (movies.isEmpty()) {
                showMessage(getString(R.string.no_movies_found), true);
                return;
            }

            if (warnings.isEmpty()) {
                showMessage(getString(R.string.movies_loaded_successfully, movies.size()), false);
            } else {
                String message = getString(R.string.movies_loaded_with_warnings, movies.size(), warnings.size());
                showMessage(message, false);
                Toast.makeText(this, message, Toast.LENGTH_LONG).show();
            }
        } catch (IOException | JSONException exception) {
            adapter.updateMovies(new ArrayList<>());
            showMessage(JsonUtils.handleJsonException(exception), true);
        }
    }

    private void showMessage(String message, boolean isError) {
        statusTextView.setVisibility(View.VISIBLE);
        statusTextView.setText(message);
        statusTextView.setBackgroundResource(isError ? android.R.color.holo_red_light : android.R.color.darker_gray);
        if (isError) {
            Toast.makeText(this, message, Toast.LENGTH_LONG).show();
        }
    }
}
