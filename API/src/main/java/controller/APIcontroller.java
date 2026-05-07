package controller;

import model.Movie;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;

public class APIcontroller {
    private final HttpClient client = HttpClient.newHttpClient();

    //url
    private String baseUrl = "https://imdb.iamidiotareyoutoo.com/search";

    //obtencion url

    public String getBaseUrl() {
        return baseUrl;
    }

    //modificar url
    public void setBaseUrl(String newUrl) {
        this.baseUrl = newUrl;
    }

   //creacion de urls
    private String buildUrl(String query) {
        return this.baseUrl + "?q=" + query.replace(" ", "%20");
    }

    public List<Movie> searchMovies(String query) throws IOException, InterruptedException {
        List<Movie> movieList = new ArrayList<>();

        // ursl dinamico
        String urlFinal = buildUrl(query);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(urlFinal))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        JSONObject jsonResponse = new JSONObject(response.body());

        if (jsonResponse.has("description")) {
            JSONArray description = jsonResponse.getJSONArray("description");
            for (int i = 0; i < description.length(); i++) {
                JSONObject item = description.getJSONObject(i);
                Movie m = new Movie();



                m.setTitle(item.optString("#TITLE", "Sin titulo"));
                m.setYear(String.valueOf(item.optInt("#YEAR", 0)));
                m.setImdbID(item.optString("#IMDB_ID", "N/A"));
                m.setImdbURL(item.optString("#IMDB_URL", "N/A"));

                movieList.add(m);
            }
        }
        return movieList;
    }

    public void exportToCSV(List<Movie> movies, String filename) throws IOException {
        //export a ficheros src/main/java

        String folderPath = "src/main/java/ficheros/";

        File folder = new File(folderPath);

        if (!folder.exists()) {
            folder.mkdirs(); // Crea la carpeta si no existe
        }

        try (FileWriter writer = new FileWriter(folderPath + filename)) {
            writer.write("Title;Year;IMDB_ID;URL\n");
            for (Movie m : movies) {

                // Limpiamos el título de puntos y coma para no romper el CSV
                String title = m.getTitle().replace(";", ",");

                writer.write(String.format("%s;%s;%s;%s\n",
                        title, m.getYear(), m.getImdbID(), m.getImdbURL()));
            }
        }
    }
}