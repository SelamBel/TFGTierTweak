package es.selambel.tiertweak.model.service.connectionService;

import androidx.annotation.NonNull;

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

    private static final int HTTP_SUCCESS_START = 200;
    private static final int HTTP_SUCCESS_END = 299;

    public static String TOKEN;
    private final ExecutorService executorService = Executors.newFixedThreadPool(2);
    private static ConnectionService instance = null;

    private ConnectionService() {
    }

    public static ConnectionService getInstance() {
        if (instance == null) {
            instance = new ConnectionService();
        }
        return instance;
    }

    public enum ApiEndpoint {
        BASE("http://54.89.140.86:8080"),
        //BASE("http://192.168.0.157:8080"),
        //BASE("http://10.0.2.2:8080"),
        LOGIN(BASE.url + "/auth/login"),
        REGISTER(BASE.url + "/auth/signup"),
        USERS(BASE.url + "/api/users"),
        TIERS(BASE.url + "/api/tiers"),
        TEMPLATES(BASE.url + "/api/templates"),
        FIELDS(BASE.url + "/api/fields"),

        UPDATE_TIER_NAME(BASE.url + "/api/tiers/updateName"),
        UPDATE_TEMPLATE_NAME(BASE.url + "/api/templates/updateName");

        public final String url;

        ApiEndpoint(String url) {
            this.url = url;
        }
    }

    @Override
    public String getJSON(ApiEndpoint endpoint) throws ExecutionException, InterruptedException {
        return executeRequest(endpoint.url, "GET", null);
    }

    @Override
    public String getJSON(ApiEndpoint endpoint, String pathVariable) throws ExecutionException, InterruptedException {
        return executeRequest(endpoint.url + "/" + pathVariable, "GET", null);
    }

    @Override
    public String postJSON(ApiEndpoint endpoint, String json) throws ExecutionException, InterruptedException {
        return executeRequest(endpoint.url, "POST", json);
    }

    @Override
    public String postJSON(ApiEndpoint endpoint, String pathVariable, String json) throws IOException, ExecutionException, InterruptedException {
        return executeRequest(endpoint.url + "/" + pathVariable, "POST", json);
    }

    @Override
    public String putJSON(ApiEndpoint endpoint, String pathVariable, String json) throws IOException, ExecutionException, InterruptedException {
        return executeRequest(endpoint.url + "/" + pathVariable, "PUT", json);
    }

    @Override
    public String putJSON(ApiEndpoint endpoint, String json) throws IOException, ExecutionException, InterruptedException {
        return executeRequest(endpoint.url, "PUT", json);
    }

    @Override
    public String delete(ApiEndpoint endpoint, String pathVariable) throws IOException, ExecutionException, InterruptedException {
        return executeRequest(endpoint.url + "/" + pathVariable, "DELETE", null);
    }

    private String executeRequest(String apiUrl, String method, String json) throws ExecutionException, InterruptedException {
        Future<String> future = executorService.submit(new Callable<String>() {
            @Override
            public String call() throws Exception {
                URL url = new URL(apiUrl);
                HttpURLConnection con = (HttpURLConnection) url.openConnection();
                con.setRequestMethod(method);
                con.setRequestProperty("Content-Type", "application/json");
                if (TOKEN != null)
                    con.setRequestProperty("Authorization", "Bearer " + TOKEN);

                if (json != null) {
                    con.setDoOutput(true);
                    try (DataOutputStream wr = new DataOutputStream(con.getOutputStream())) {
                        byte[] jsonBytes = json.getBytes(StandardCharsets.UTF_8);
                        wr.write(jsonBytes);
                    }
                }

                return getResponse(con);
            }
        });

        return future.get();
    }

    @NonNull
    private String getResponse(HttpURLConnection con) throws IOException {
        BufferedReader in;
        boolean success = con.getResponseCode() >= HTTP_SUCCESS_START && con.getResponseCode() <= HTTP_SUCCESS_END;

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