import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpRequest.BodyPublishers;
import java.util.Scanner;

public class EstudioApp {

    // 1. PEGA AQUÍ TU **NUEVA** CLAVE (No la compartas en el chat)
    private static final String API_KEY = "AIzaSyDFRPNVeekPYKpXu7IP6Drr5k_0OOX7q0c";

    // 2. CORREGIDO: Usamos el modelo que apareció en tu lista (Gemini 2.0 Flash)
    private static final String API_URL = "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.0-flash:generateContent?key=" + API_KEY;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Cliente HTTP configurado
        HttpClient client = HttpClient.newBuilder()
                .version(HttpClient.Version.HTTP_2)
                .build();

        System.out.println("==========================================");
        System.out.println("   APP DE ESTUDIO (Gemini 2.0 Flash)   ");
        System.out.println("==========================================");
        System.out.println("Escribe 'salir' para cerrar la app.");

        while (true) {
            System.out.print("\nPregunta al profesor: ");
            String pregunta = scanner.nextLine();

            if (pregunta.equalsIgnoreCase("salir")) {
                break;
            }

            if (pregunta.trim().isEmpty()) continue;

            System.out.print("(Pensando...)\r"); // Efecto visual simple

            // Construimos el JSON (Payload)
            String jsonInput = "{"
                    + "\"contents\": [{"
                    + "\"parts\":[{\"text\": \"" + escapeJson(pregunta) + "\"}]"
                    + "}]"
                    + "}";

            try {
                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create(API_URL))
                        .header("Content-Type", "application/json")
                        .POST(BodyPublishers.ofString(jsonInput))
                        .build();

                HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

                if (response.statusCode() == 200) {
                    String respuesta = extraerTexto(response.body());
                    System.out.println("\n------------------------------------------");
                    System.out.println("Gemini: " + respuesta);
                    System.out.println("------------------------------------------");
                } else {
                    System.out.println("\n❌ Error (" + response.statusCode() + "):");
                    System.out.println(response.body());
                }

            } catch (Exception e) {
                System.out.println("\n❌ Error de conexión: " + e.getMessage());
            }
        }
        scanner.close();
        System.out.println("¡Buen estudio!");
    }

    // -- UTILIDADES (No tocar) --

    // Evita que las comillas en tu pregunta rompan el código
    private static String escapeJson(String texto) {
        if (texto == null) return "";
        return texto.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", " ")
                .replace("\r", " ");
    }

    // Saca el texto limpio de la respuesta de Google
    private static String extraerTexto(String jsonResponse) {
        try {
            String marcador = "\"text\": \"";
            int inicio = jsonResponse.indexOf(marcador);

            if (inicio == -1) return "No pude leer la respuesta. Raw: " + jsonResponse;

            inicio += marcador.length();

            StringBuilder resultado = new StringBuilder();
            boolean escapado = false;

            // Leemos carácter a carácter hasta encontrar la comilla de cierre
            for (int i = inicio; i < jsonResponse.length(); i++) {
                char c = jsonResponse.charAt(i);

                if (escapado) {
                    resultado.append(c);
                    escapado = false;
                } else {
                    if (c == '\\') {
                        escapado = true;
                    } else if (c == '"') {
                        break; // Fin del texto
                    } else {
                        resultado.append(c);
                    }
                }
            }

            return resultado.toString().replace("\\n", "\n").replace("\\t", "\t");

        } catch (Exception e) {
            return "Error al procesar texto.";
        }
    }
}