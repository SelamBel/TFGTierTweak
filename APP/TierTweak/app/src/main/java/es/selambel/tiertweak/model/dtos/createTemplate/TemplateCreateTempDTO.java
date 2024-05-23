package es.selambel.tiertweak.model.dtos.createTemplate;

import java.time.LocalDateTime;
import java.util.List;

public class TemplateCreateTempDTO {
    private String name;
    private LocalDateTime date_creation;
    private List<FieldCreateTempDTO> fields;

    public TemplateCreateTempDTO() {
    }

    public TemplateCreateTempDTO(String name, LocalDateTime date_creation, List<FieldCreateTempDTO> fields) {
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

    public List<FieldCreateTempDTO> getFields() {
        return fields;
    }

    public void setFields(List<FieldCreateTempDTO> fields) {
        this.fields = fields;
    }
}
