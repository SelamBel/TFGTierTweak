package es.selambel.tiertweak.Model.Service.ConverterService;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.util.List;

public class ConverterJSON {
    private static ObjectMapper objectMapper = new ObjectMapper().registerModule(new JavaTimeModule());


    public static <T> T fromJSON(String json, Class<T> clase) throws JsonProcessingException {
        return objectMapper.readValue(json, clase);

    }

    public static <T> List<T> fromListJSON(String json, Class<T> clase) throws JsonProcessingException {
        return objectMapper.readValue(json, objectMapper.getTypeFactory().constructCollectionType(List.class, clase.getClass()));
    }

    public static <T> String toJSON(T objeto) throws JsonProcessingException {
        return objectMapper.writeValueAsString(objeto);
    }

    public static String getMessage(String json) throws JsonProcessingException {
        return objectMapper.readTree(json).get("message").asText();
    }
}
