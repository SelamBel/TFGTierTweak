package es.selambel.tiertweak.model.Service.ConnectionService;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.util.concurrent.ExecutionException;

public interface IConnectionService {
    public String getJSON(String ApiUrl) throws IOException, Exception;
    public String postJSON(String ApiUrl, String json) throws IOException, ExecutionException, InterruptedException;
}
