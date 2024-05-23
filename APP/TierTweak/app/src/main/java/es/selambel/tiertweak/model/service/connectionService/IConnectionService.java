package es.selambel.tiertweak.model.service.connectionService;

import java.io.IOException;
import java.util.concurrent.ExecutionException;

public interface IConnectionService {
    public String getJSON(ConnectionService.ApiEndpoint endpoint) throws IOException, Exception;
    public String getJSON(ConnectionService.ApiEndpoint endpoint, String pathVariable) throws ExecutionException, InterruptedException;
    public String postJSON(ConnectionService.ApiEndpoint endpoint, String json) throws IOException, ExecutionException, InterruptedException;
    public String postJSON(ConnectionService.ApiEndpoint endpoint, String pathVariable, String json) throws IOException, ExecutionException, InterruptedException;
    public String putJSON(ConnectionService.ApiEndpoint endpoint, String pathVariable, String json) throws IOException, ExecutionException, InterruptedException;
    public String putJSON(ConnectionService.ApiEndpoint endpoint, String json) throws IOException, ExecutionException, InterruptedException;
    public String delete(ConnectionService.ApiEndpoint endpoint, String pathVariable) throws IOException, ExecutionException, InterruptedException;
}