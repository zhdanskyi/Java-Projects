package controller;

import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class APIcontroller {
    HttpClient client;
    HttpRequest request;
    HttpResponse response;



    String api = "https://stephen-king-api.onrender.com/api/books";

    public void getAPI(){
        try{
            //client
            client  = HttpClient.newBuilder().build();
            request = HttpRequest.newBuilder().build();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }




