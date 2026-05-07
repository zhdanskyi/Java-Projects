package controller;

import com.google.gson.Gson;
import model.Product;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;

public class APIcontroller {

    private String url = "https://dummyjson.com/products";

    private HttpClient client;
    private HttpRequest request;
    private HttpResponse<String> response;

    public List<Product> getAll() {
        List<Product> productList = new ArrayList<>();
        Gson gson = new Gson();

        try {
            client = HttpClient.newHttpClient();
            request = HttpRequest.newBuilder().GET().uri(URI.create(url)).build();
            response = client.send(request, HttpResponse.BodyHandlers.ofString());

            String productsSTR = response.body();
            JSONObject productsJSON = new JSONObject(productsSTR);
            JSONArray productsArray = productsJSON.getJSONArray("products");

            for (int i = 0; i < productsArray.length(); i++) {
                JSONObject productJson = productsArray.getJSONObject(i);
                Product product = gson.fromJson(productJson.toString(), Product.class);
                productList.add(product);
            }
        } catch (Exception e) {
            System.out.println("Error en la peticion de https: " + e.getMessage());
        } finally {
            try {
                client.close();
            } catch (Exception e) {
            }
        }
        return productList;
    }

    public void getAPI() {
        try {
            URL url = new URL(this.url);
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            BufferedReader reader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}