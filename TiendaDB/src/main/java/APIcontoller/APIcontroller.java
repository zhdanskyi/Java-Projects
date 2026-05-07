package APIcontoller;

import dto.productoDTO;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class APIcontroller {

    private productoDTO productodto;

    public APIcontroller() {
        this.productodto = new productoDTO();
    }

    public String accesoDatos(String url) throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url)).build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        return response.body();
    }

    public void getProductos() {
        boolean importado = productodto.importarSiVacio();

        if (importado) {
            System.out.println("Se han anandido los productos correctamnege.");
        } else {
            System.out.println("la tabla ya tiene productos.");
        }
    }
}