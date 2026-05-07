package APIcontroller;

import model.Producto;
import modelDTO.ProductoDTO;
import org.json.JSONArray;
import org.json.JSONObject;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class APIController {
    //1.LA URL
    private String url = "https://dummyjson.com/products";
    private HttpClient httpClient;
    HttpRequest request;
    private HttpResponse<String> response;




        public void getAllimportar(ProductoDTO productoDTO){

            if (!productoDTO.isVacia()) {
                System.out.println("LA tabla no esta vacia");
                return;
            }
            try{
                System.out.println("Conexion con la api");
                httpClient = httpClient.newHttpClient();
                request = HttpRequest.newBuilder().GET().uri(URI.create(url)).build();

                response = httpClient.send(request,HttpResponse.BodyHandlers.ofString());
                String productosStr = response.body();
                JSONObject productosJson = new JSONObject(productosStr);
                JSONArray productosArray = productosJson.getJSONArray("products");

                for (int i = 0; i < productosArray.length(); i++) {
                    JSONObject productJSON = productosArray.getJSONObject(i);
                    
                }
                Producto producto = new Producto(
                    productosJson.getInt("id"),
                    productosJson.getString("title"),
                    productosJson.getInt("price"),
                    productosJson.getString("description")
                );
                    //insert producto
                    productoDTO.addProducto(producto);


            }catch (Exception e ){
                System.out.println("error en la importacion de productos");
                e.printStackTrace();
            }

        }



}




