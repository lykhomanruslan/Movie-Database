# Movie Database

**Java · Android · RecyclerView · Self-practice**

A pocket-sized movie catalog that reads a bundled JSON file and renders each film with a title, release year, genre, and poster. The project explores how to turn imperfect local data into a usable Android list.

| Explore | Source |
| --- | --- |
| The bundled movie catalog | [movies.json](src/main/assets/movies.json) |
| JSON parsing, validation, and placeholder values | [JsonUtils.java](src/main/java/com/example/moviedatabase/JsonUtils.java) |
| Movie rows and poster binding | [MovieAdapter.java](src/main/java/com/example/moviedatabase/MovieAdapter.java) |

## Run in Android Studio

Create a Java **Empty Views Activity** project with the package `com.example.moviedatabase`. Copy [src/main](src/main/) into the app module’s `src/main`, add AndroidX RecyclerView and ConstraintLayout to the generated module dependencies, and run the app on an emulator or device.
