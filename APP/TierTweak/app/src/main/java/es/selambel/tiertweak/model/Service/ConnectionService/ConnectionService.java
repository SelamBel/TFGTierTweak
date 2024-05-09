package es.selambel.tiertweak.Model.Service.ConnectionService;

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
    public static final String BASE = "http://192.168.0.157:8080";
    public static final String LOGIN = BASE + "/auth/login";
    public static final String REGISTER = BASE + "/auth/signup";

    public static final String ALL = BASE + "/all";
    public static final String USERS = BASE + "/api/users";
    public static final String TIERS = BASE + "/api/tiers";
    public static final String TEMPLATES = BASE + "/api/templates";
    public static final String FIELDS = BASE + "/api/fields";




    //endregion
    public static String TOKEN;

    private final ExecutorService executorService = Executors.newFixedThreadPool(2);

    // Singleton instance
    private static ConnectionService instance = null;

    // Private constructor
    private ConnectionService() {
    }

    // Method to get the singleton instance
    public static ConnectionService getInstance() {
        if (instance == null) {
            instance = new ConnectionService();
        }
        return instance;
    }

    @Override
    public String getJSON(String ApiUrl) throws ExecutionException, InterruptedException {
        Future<String> future = executorService.submit(new Callable<String>() {
            @Override
            public String call() throws Exception {
                URL url = new URL(ApiUrl);
                HttpURLConnection con = (HttpURLConnection) url.openConnection();
                con.setRequestMethod("GET");
                con.setRequestProperty("Authorization", "Bearer " + TOKEN);

                return reformatResponse(con);
            }
        });

        return future.get();
    }

    @Override
    public String getJSON(String ApiUrl, String pathVariable) throws ExecutionException, InterruptedException {
        Future<String> future = executorService.submit(new Callable<String>() {
            @Override
            public String call() throws Exception {
                URL url = new URL(ApiUrl + "/" + pathVariable);
                HttpURLConnection con = (HttpURLConnection) url.openConnection();
                con.setRequestMethod("GET");
                con.setRequestProperty("Authorization", "Bearer " + TOKEN);

                return reformatResponse(con);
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

                return reformatResponse(con);
            }
        });

        return future.get();
    }

    private String reformatResponse(HttpURLConnection con) throws IOException {
        BufferedReader in;
        boolean success = con.getResponseCode() < 400;

        if (success) {
            in = new BufferedReader(new InputStreamReader(con.getInputStream()));
        } else {
            in = new BufferedReader(new InputStreamReader(con.getErrorStream()));
        }

        String inputLine;
        StringBuilder response = new StringBuilder();
        while ((inputLine = in.readLine()) != null) {
            response.append(inputLine);
        }
        in.close();

        if (!success) {
            throw new IOException(response.toString());
        }

        return response.toString();
    }
}