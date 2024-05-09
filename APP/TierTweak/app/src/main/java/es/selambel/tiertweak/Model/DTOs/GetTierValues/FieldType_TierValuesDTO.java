package es.selambel.tiertweak.Model.DTOs.GetTierValues;


public class FieldType_TierValuesDTO {
    private String fieldtype;
    private String constraint;

    public FieldType_TierValuesDTO() {
    }

    public FieldType_TierValuesDTO(String fieldtype, String constraint) {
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
