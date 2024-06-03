package es.selambel.tiertweak.model.service.converterService;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.util.List;

public class ConverterJSON {
    private static ObjectMapper objectMapper = new ObjectMapper().registerModule(new JavaTimeModule());


    public static <T> T fromJSON(String json, Class<T> clase) throws JsonProcessingException {
        if (json == null || json.isEmpty()) {
            throw new JsonProcessingException("JSON is empty") {};
        }
        return objectMapper.readValue(json, clase);
    }

    public static <T> List<T> fromListJSON(String json, Class<T> clase) throws JsonProcessingException {
        if (json == null || json.isEmpty()) {
            throw new JsonProcessingException("JSON is empty") {};
        }
        return objectMapper.readValue(json, objectMapper.getTypeFactory().constructCollectionType(List.class, clase));
    }

    public static <T> String toJSON(T objeto) throws JsonProcessingException {
        if (objeto == null) {
            throw new JsonProcessingException("Object is null") {};
        }
        return objectMapper.writeValueAsString(objeto);
    }

    public static String getMessage(String json) throws JsonProcessingException {
        return objectMapper.readTree(json).get("message").asText();
    }
}
