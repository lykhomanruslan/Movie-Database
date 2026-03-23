package com.example.moviedatabase;

import android.content.Context;
import android.text.TextUtils;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * Utility class for reading movie data from a local JSON file.
 * It handles file errors, JSON parsing problems, and invalid field values.
 */
public final class JsonUtils {

    private JsonUtils() {
        // Utility class.
    }

    public static List<Movie> loadMoviesFromJson(Context context, String fileName, List<String> warnings)
            throws IOException, JSONException {
        if (context == null) {
            throw new IllegalArgumentException("Context cannot be null.");
        }
        if (warnings == null) {
            throw new IllegalArgumentException("Warnings list cannot be null.");
        }

        String jsonText = readAssetFile(context, fileName);
        if (TextUtils.isEmpty(jsonText)) {
            throw new JSONException("JSON file is empty.");
        }

        JSONArray jsonArray = new JSONArray(jsonText);
        List<Movie> movies = new ArrayList<>();

        for (int i = 0; i < jsonArray.length(); i++) {
            JSONObject jsonMovie = jsonArray.optJSONObject(i);
            if (jsonMovie == null) {
                warnings.add("Item " + (i + 1) + " is not a valid JSON object. Placeholder data was used.");
                movies.add(new Movie(null, null, null, 0));
                continue;
            }

            String title = parseTitle(jsonMovie, i, warnings);
            Integer year = parseYear(jsonMovie, i, warnings);
            String genre = parseGenre(jsonMovie, i, warnings);
            int posterResId = parsePoster(context, jsonMovie, i, warnings);

            movies.add(new Movie(title, year, genre, posterResId));
        }

        return movies;
    }

    public static String handleJsonException(Exception exception) {
        if (exception == null) {
            return "Unknown error while loading movies.";
        }

        if (exception instanceof JSONException) {
            return "The JSON file format is invalid. Please check movies.json.";
        }

        if (exception instanceof IOException) {
            return "The movie file could not be found or read.";
        }

        return "Something went wrong while loading the movie data.";
    }

    private static String readAssetFile(Context context, String fileName) throws IOException {
        if (fileName == null || fileName.trim().isEmpty()) {
            throw new IOException("File name is empty.");
        }

        StringBuilder builder = new StringBuilder();
        try (InputStream inputStream = context.getAssets().open(fileName);
             BufferedReader reader = new BufferedReader(
                     new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {

            String line;
            while ((line = reader.readLine()) != null) {
                builder.append(line);
            }
        }
        return builder.toString();
    }

    private static String parseTitle(JSONObject jsonMovie, int index, List<String> warnings) {
        if (!jsonMovie.has("title") || jsonMovie.isNull("title")) {
            warnings.add("Movie " + (index + 1) + " is missing a title. Placeholder title was used.");
            return null;
        }

        String title = jsonMovie.optString("title", "").trim();
        if (title.isEmpty()) {
            warnings.add("Movie " + (index + 1) + " has an empty title. Placeholder title was used.");
            return null;
        }

        return title;
    }

    private static Integer parseYear(JSONObject jsonMovie, int index, List<String> warnings) {
        if (!jsonMovie.has("year") || jsonMovie.isNull("year")) {
            warnings.add("Movie " + (index + 1) + " is missing a year. Placeholder year was used.");
            return null;
        }

        Object yearObject = jsonMovie.opt("year");

        if (yearObject instanceof Integer) {
            int year = (Integer) yearObject;
            if (year >= 1888) {
                return year;
            }
            warnings.add("Movie " + (index + 1) + " has an invalid year. Placeholder year was used.");
            return null;
        }

        if (yearObject instanceof Long) {
            long year = (Long) yearObject;
            if (year >= 1888 && year <= Integer.MAX_VALUE) {
                return (int) year;
            }
            warnings.add("Movie " + (index + 1) + " has an invalid year. Placeholder year was used.");
            return null;
        }

        if (yearObject instanceof Double) {
            double year = (Double) yearObject;
            if (year % 1 == 0 && year >= 1888 && year <= Integer.MAX_VALUE) {
                return (int) year;
            }
            warnings.add("Movie " + (index + 1) + " has a non-integer year. Placeholder year was used.");
            return null;
        }

        if (yearObject instanceof String) {
            try {
                int year = Integer.parseInt(((String) yearObject).trim());
                if (year >= 1888) {
                    return year;
                }
            } catch (NumberFormatException ignored) {
                // Handled below.
            }
            warnings.add("Movie " + (index + 1) + " has an invalid year format. Placeholder year was used.");
            return null;
        }

        warnings.add("Movie " + (index + 1) + " has an unsupported year format. Placeholder year was used.");
        return null;
    }

    private static String parseGenre(JSONObject jsonMovie, int index, List<String> warnings) {
        if (!jsonMovie.has("genre") || jsonMovie.isNull("genre")) {
            warnings.add("Movie " + (index + 1) + " is missing a genre. Placeholder genre was used.");
            return null;
        }

        String genre = jsonMovie.optString("genre", "").trim();
        if (genre.isEmpty()) {
            warnings.add("Movie " + (index + 1) + " has an empty genre. Placeholder genre was used.");
            return null;
        }

        return genre;
    }

    private static int parsePoster(Context context, JSONObject jsonMovie, int index, List<String> warnings) {
        if (!jsonMovie.has("poster") || jsonMovie.isNull("poster")) {
            warnings.add("Movie " + (index + 1) + " is missing a poster. Placeholder image was used.");
            return 0;
        }

        String posterName = jsonMovie.optString("poster", "").trim();
        if (posterName.isEmpty()) {
            warnings.add("Movie " + (index + 1) + " has an empty poster field. Placeholder image was used.");
            return 0;
        }

        int resourceId = context.getResources().getIdentifier(
                posterName,
                "drawable",
                context.getPackageName()
        );

        if (resourceId == 0) {
            warnings.add("Movie " + (index + 1) + " references a poster resource that does not exist. Placeholder image was used.");
        }

        return resourceId;
    }
}
