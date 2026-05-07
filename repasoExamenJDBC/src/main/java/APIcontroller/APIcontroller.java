package APIcontroller;

import model.Producto;
import modelDTO.productoDTO;
import org.json.JSONObject;
import org.json.JSONArray;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class APIcontroller {
    //creamos la url:
    private final String url = "https://dummyjson.com/products";
    HttpClient httpClient;
    HttpResponse response;



    public void importarProductosApi(productoDTO productodto){
        //revision si sesta vacia la tabla:
        if (!productodto.isVacia()){
            System.out.println("Error:hay datos en la tabla");
            return;
        }
        //Conexion a api
        try{
            System.out.println("Conexion a API . . .");
            //configurar y enviar GET
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();


            HttpResponse<String> response = client.send(request,HttpResponse.BodyHandlers.ofString());

            //EXTRAER el array de productos de la api
            JSONObject jsonObject = new JSONObject(response.body());
            JSONArray jsonArray = jsonObject.getJSONArray("products");

            //recorrer el array,mapear  e insertar en la base de datos

            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject jsonProducto = jsonArray.getJSONObject(i);

                //mapear los valores de la api

                Producto producto = new Producto(
                        jsonProducto.getInt("id"),
                        jsonProducto.getString("title"),
                        jsonProducto.getInt("price"),
                        jsonProducto.getString("description")
                );

                //insertar usando el dto
                productodto.addProducto(producto);
                
            }
            System.out.println("Los productos se anadieron correctamente");


        }catch (Exception e){
            System.out.println("Hubo un error en la exportacion de productos");
            e.printStackTrace();
        }



    }
}
