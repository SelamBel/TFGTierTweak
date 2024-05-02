package es.selambel.tiertweak.Model.DTOs.Template;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

import es.selambel.tiertweak.Model.DTOs.Field.FieldGUserDTO;
import es.selambel.tiertweak.Model.DTOs.Tier.TierGUserDTO;

public class TemplateGUserDTO implements Serializable {

    private String name;
    private LocalDateTime date_creation;
    private List<TierGUserDTO> tiersMadeWithTemplate;
    private List<FieldGUserDTO> fields;

    public TemplateGUserDTO() {
    }

    public TemplateGUserDTO(String name, LocalDateTime date_creation, List<TierGUserDTO> tiersMadeWithTemplate, List<FieldGUserDTO> fields) {
        this.name = name;
        this.date_creation = date_creation;
        this.tiersMadeWithTemplate = tiersMadeWithTemplate;
        this.fields = fields;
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

    public List<TierGUserDTO> getTiersMadeWithTemplate() {
        return tiersMadeWithTemplate;
    }

    public void setTiersMadeWithTemplate(List<TierGUserDTO> tiersMadeWithTemplate) {
        this.tiersMadeWithTemplate = tiersMadeWithTemplate;
    }

    public List<FieldGUserDTO> getFields() {
        return fields;
    }

    public void setFields(List<FieldGUserDTO> fields) {
        this.fields = fields;
    }
}
