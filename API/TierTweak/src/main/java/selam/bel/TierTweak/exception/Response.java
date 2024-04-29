package selam.bel.TierTweak.exception;

import lombok.Data;
import org.springframework.http.HttpStatus;

import java.util.HashMap;
import java.util.Map;

@Data
public class Response {
    private int code;
    private String message;
    private Map<String, String> errors;


    public Response(int code, String message) {
        this.code = code;
        this.message = message;
        errors = new HashMap<>();
    }

    public Response(int code, String message, Map<String, String> errors) {
        this.code = code;
        this.message = message;
        this.errors = errors;
    }

    public static Response noErrorResponse(String message) {
        return new Response(HttpStatus.OK.value(), message);
    }

    public static Response generalError(int errorCode, String errorMessage) {
        return new Response(errorCode, errorMessage);
    }

    public static Response validationError(Map<String, String> errors) {
        return new Response(HttpStatus.BAD_REQUEST.value(), "Validation error", errors);
    }

    public static Response notFoundError(String message) {
        return new Response(HttpStatus.NOT_FOUND.value(), "NOT_FOUND_ERROR: " + message);
    }


}
