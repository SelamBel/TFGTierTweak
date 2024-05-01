package es.selambel.tiertweak.model.Service.ConnectionService;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ConnectionService implements IConnectionService {

    //region API URLs
    public static final String API_URL_BASE = "http://192.168.0.157:8080/";
    public static final String API_URL_LOGIN = API_URL_BASE + "auth/login";
    public static final String API_URL_REGISTER = API_URL_BASE + "auth/signup";
    public static final String API_URL_FORGOT_PASSWORD = API_URL_BASE + "auth/forgot-password";
    public static final String API_URL_ALL_USERS = API_URL_BASE + "users/all";
    //endregion
    public static String TOKEN;

    private final ExecutorService executorService = Executors.newFixedThreadPool(2);

    @Override
    public String getJSON(String ApiUrl) throws ExecutionException, InterruptedException {
        Future<String> future = executorService.submit(new Callable<String>() {
            @Override
            public String call() throws Exception {
                URL url = new URL(ApiUrl);
                HttpURLConnection con = (HttpURLConnection) url.openConnection();
                con.setRequestMethod("GET");

                int responseCode = con.getResponseCode();
                if (responseCode >= 400) {
                    throw new IOException("Error en la petición: " + responseCode);
                }

                return getResponse(con);
            }
        });

        return future.get();
    }

    @Override
    public String postJSON(String ApiUrl, String json) throws ExecutionException, InterruptedException {
        Future<String> future = executorService.submit(new Callable<String>() {
            @Override
            public String call() throws Exception {
                URL url = new URL(ApiUrl);
                HttpURLConnection con = (HttpURLConnection) url.openConnection();
                con.setRequestMethod("POST");
                con.setRequestProperty("Content-Type", "application/json");

                // Habilitar el envío de datos
                con.setDoOutput(true);

                // Escribir el cuerpo del JSON en la solicitud
                try (DataOutputStream wr = new DataOutputStream(con.getOutputStream())) {
                    byte[] jsonBytes = json.getBytes(StandardCharsets.UTF_8);
                    wr.write(jsonBytes);
                }

                int responseCode = con.getResponseCode();
                if (responseCode >= 400) {
                    throw new IOException("Error en la petición: " + responseCode);
                }

                return getResponse(con);
            }
        });

        return future.get();
    }

    private String getResponse(HttpURLConnection con) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
        String inputLine;
        StringBuilder response = new StringBuilder();
        while ((inputLine = in.readLine()) != null) {
            response.append(inputLine);
        }
        in.close();

        return response.toString();
    }
}