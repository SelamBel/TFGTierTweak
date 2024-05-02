package es.selambel.tiertweak.model.Service.ConverterService;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class ConverterJSON {
    private static ObjectMapper objectMapper = new ObjectMapper();

    public static <T> T fromJSON(String json, Class<T> clase) throws JsonProcessingException {
        return objectMapper.readValue(json, clase);
    }

    public static <T> String toJSON(T objeto) throws JsonProcessingException {
        return objectMapper.writeValueAsString(objeto);
    }

    public static String getMessage(String json) throws JsonProcessingException {
        return objectMapper.readTree(json).get("message").asText();
    }
}
