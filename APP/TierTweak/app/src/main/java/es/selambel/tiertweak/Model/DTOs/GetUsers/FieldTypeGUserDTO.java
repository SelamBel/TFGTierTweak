package es.selambel.tiertweak.Model.DTOs.GetUsers;

import java.io.Serializable;

public class FieldTypeGUserDTO implements Serializable {
    private String fieldtype;
    private String constraint;

    public FieldTypeGUserDTO(String fieldtype, String constraint) {
        this.fieldtype = fieldtype;
        this.constraint = constraint;
    }

    public FieldTypeGUserDTO() {
    }

    public String getFieldtype() {
        return fieldtype;
    }

    public void setFieldtype(String fieldtype) {
        this.fieldtype = fieldtype;
    }

    public String getConstraint() {
        return constraint;
    }

    public void setConstraint(String constraint) {
        this.constraint = constraint;
    }
}
