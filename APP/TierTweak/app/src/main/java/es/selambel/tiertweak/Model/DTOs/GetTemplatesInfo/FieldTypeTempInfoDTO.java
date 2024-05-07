package es.selambel.tiertweak.Model.DTOs.GetTemplatesInfo;

public class FieldTypeTempInfoDTO {
    private String fieldtype;
    private String constraint;

    public FieldTypeTempInfoDTO() {
    }

    public FieldTypeTempInfoDTO(String fieldtype, String constraint) {
        this.fieldtype = fieldtype;
        this.constraint = constraint;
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
