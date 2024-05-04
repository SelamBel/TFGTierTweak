package es.selambel.tiertweak.Model.DTOs.GetUsers;


import java.io.Serializable;

public class TierValueGUserDTO implements Serializable {
    private String value;
    private FieldGUserDTO ofField;

    public TierValueGUserDTO() {
    }

    public TierValueGUserDTO(String value, FieldGUserDTO ofField) {
        this.value = value;
        this.ofField = ofField;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public FieldGUserDTO getOfField() {
        return ofField;
    }

    public void setOfField(FieldGUserDTO ofField) {
        this.ofField = ofField;
    }
}
