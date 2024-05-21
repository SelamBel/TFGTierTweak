package es.selambel.tiertweak.Model.DTOs.GetUsers;


import java.io.Serializable;

public class FieldGUserDTO implements Serializable {
    private String fieldname;
    private Double weight;
    private String fieldType;
    private String constraint;

    public FieldGUserDTO(String fieldname, Double weight, String fieldType, String constraint) {
        this.fieldname = fieldname;
        this.weight = weight;
        this.fieldType = fieldType;
    }

    public FieldGUserDTO() {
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

    public String getFieldType() {
        return fieldType;
    }

    public void setFieldType(String fieldType) {
        this.fieldType = fieldType;
    }

    public String getConstraint() {
        return constraint;
    }

    public void setConstraint(String constraint) {
        this.constraint = constraint;
    }
}
