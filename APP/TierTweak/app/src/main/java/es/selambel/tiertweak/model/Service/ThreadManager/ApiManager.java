//package es.selambel.tiertweak.model.Service.ThreadManager;
//
//import java.io.BufferedReader;
//import java.io.IOException;
//import java.io.InputStreamReader;
//import java.net.HttpURLConnection;
//import java.net.URL;
//import java.util.concurrent.ExecutorService;
//import java.util.concurrent.Executors;
//
//public class ApiManager {
//
//    // ExecutorService para manejar las llamadas de la API de forma asíncrona
//    private static final ExecutorService executor = Executors.newFixedThreadPool(5);
//
//    // Método para realizar una solicitud GET a la API
//    public static void get(String endpoint, ApiCallback callback) {
//        String urlString = BASE_URL + endpoint;
//
//        executor.submit(() -> {
//            try {
//                URL url = new URL(urlString);
//                HttpURLConnection connection = (HttpURLConnection) url.openConnection();
//                connection.setRequestMethod("GET");
//
//                int responseCode = connection.getResponseCode();
//
//                if (responseCode == HttpURLConnection.HTTP_OK) {
//                    BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
//                    StringBuilder response = new StringBuilder();
//                    String line;
//
//                    while ((line = reader.readLine()) != null) {
//                        response.append(line);
//                    }
//
//                    reader.close();
//
//                    // Llama al método de callback con la respuesta exitosa
//                    callback.onSuccess(response.toString());
//                } else {
//                    // Llama al método de callback con el error
//                    callback.onError("Error: " + responseCode);
//                }
//            } catch (IOException e) {
//                // Llama al método de callback con el error de excepción
//                callback.onError(e.getMessage());
//            }
//        });
//    }
//
//    // Interfaz para el callback de la API
//    public interface ApiCallback {
//        void onSuccess(String response);
//        void onError(String error);
//    }
//}