package es.selambel.tiertweak.Model.DTOs.GetUsers;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

import es.selambel.tiertweak.Model.DTOs.GetTiersInfo.TemplateTInfoDTO;

public class TierGUserDTO implements Serializable {
    private List<TierValueGUserDTO> values;
    private String name;
    private LocalDateTime date_creation;

    public TierGUserDTO(List<TierValueGUserDTO> values, String name, LocalDateTime date_creation) {
        this.values = values;
        this.name = name;
        this.date_creation = date_creation;
    }

    public TierGUserDTO() {
    }

    public List<TierValueGUserDTO> getValues() {
        return values;
    }

    public void setValues(List<TierValueGUserDTO> values) {
        this.values = values;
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

}
