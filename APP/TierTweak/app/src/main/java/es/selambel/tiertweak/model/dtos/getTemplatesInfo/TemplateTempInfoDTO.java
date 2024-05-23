package es.selambel.tiertweak.model.dtos.getTemplatesInfo;


import java.time.LocalDateTime;
import java.util.List;

public class TemplateTempInfoDTO {
    private String name;
    private UserTempInfoDTO userCreator;
    private List<FieldTempInfoDTO> fields;

    private LocalDateTime date_creation;

    public TemplateTempInfoDTO() {
    }

    public TemplateTempInfoDTO(String name, UserTempInfoDTO userCreator, List<FieldTempInfoDTO> fields, LocalDateTime date_creation) {
        this.name = name;
        this.userCreator = userCreator;
        this.fields = fields;
        this.date_creation = date_creation;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public UserTempInfoDTO getUserCreator() {
        return userCreator;
    }

    public void setUserCreator(UserTempInfoDTO userCreator) {
        this.userCreator = userCreator;
    }

    public List<FieldTempInfoDTO> getFields() {
        return fields;
    }

    public void setFields(List<FieldTempInfoDTO> fields) {
        this.fields = fields;
    }

    public LocalDateTime getDate_creation() {
        return date_creation;
    }

    public void setDate_creation(LocalDateTime date_creation) {
        this.date_creation = date_creation;
    }
}
