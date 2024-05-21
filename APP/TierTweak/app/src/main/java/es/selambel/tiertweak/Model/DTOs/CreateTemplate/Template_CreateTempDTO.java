package es.selambel.tiertweak.Model.DTOs.CreateTemplate;

import java.time.LocalDateTime;
import java.util.List;

public class Template_CreateTempDTO {
    private String name;
    private LocalDateTime date_creation;
    private List<Field_CreateTempDTO> fields;

    public Template_CreateTempDTO() {
    }

    public Template_CreateTempDTO(String name, LocalDateTime date_creation, List<Field_CreateTempDTO> fields) {
        this.name = name;
        this.date_creation = date_creation;
        this.fields = fields;
    }

    @Override
    public String toString() {
        return "Template_CreateTempDTO{" +
                "name='" + name + '\'' +
                ", date_creation=" + date_creation +
                '}';
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDateTime getDate_creation() {
        return date_creation;
    }

    public void setDate_creation(LocalDateTime date_creation) {
        this.date_creation = date_creation;
    }

    public List<Field_CreateTempDTO> getFields() {
        return fields;
    }

    public void setFields(List<Field_CreateTempDTO> fields) {
        this.fields = fields;
    }
}
