package es.selambel.tiertweak.Model.DTOs.Field;

import java.io.Serializable;

import es.selambel.tiertweak.Model.DTOs.FieldType.FieldTypeGUserDTO;

public class FieldGUserDTO implements Serializable {
    private String fieldname;
    private Double weight;
    private FieldTypeGUserDTO fieldType;

    public FieldGUserDTO() {
    }

    public FieldGUserDTO(String fieldname, Double weight, FieldTypeGUserDTO fieldType) {
        this.fieldname = fieldname;
        this.weight = weight;
        this.fieldType = fieldType;
    }

    public String getFieldname() {
        return fieldname;
    }

    public void setFieldname(String fieldname) {
        this.fieldname = fieldname;
    }

    public Double getWeight() {
        return weight;
    }

    public void setWeight(Double weight) {
        this.weight = weight;
    }

    public FieldTypeGUserDTO getFieldType() {
        return fieldType;
    }

    public void setFieldType(FieldTypeGUserDTO fieldType) {
        this.fieldType = fieldType;
    }
}
