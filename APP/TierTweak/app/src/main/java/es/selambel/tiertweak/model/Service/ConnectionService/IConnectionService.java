package es.selambel.tiertweak.Model.Service.ConnectionService;

import java.io.IOException;
import java.util.concurrent.ExecutionException;

public interface IConnectionService {
    public String getJSON(String ApiUrl) throws IOException, Exception;
    public String getJSON(String ApiUrl, String pathVariable) throws ExecutionException, InterruptedException;
    public String postJSON(String ApiUrl, String json) throws IOException, ExecutionException, InterruptedException;
}
