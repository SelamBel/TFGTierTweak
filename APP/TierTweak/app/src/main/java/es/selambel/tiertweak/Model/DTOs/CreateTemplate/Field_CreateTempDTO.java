package es.selambel.tiertweak.Model.DTOs.CreateTemplate;

public class Field_CreateTempDTO {
    private String fieldName;
    private Double weight;
    private Template_CreateTempDTO ofTemplate;
    private String fieldType;

    private String constraint;

    public Field_CreateTempDTO(String fieldName, Double weight, Template_CreateTempDTO ofTemplate, String fieldType, String constraint) {
        this.fieldName = fieldName;
        this.weight = weight;
        this.ofTemplate = ofTemplate;
        this.fieldType = fieldType;
        this.constraint = constraint;
    }

    public Field_CreateTempDTO() {
    }

    @Override
    public String toString() {
        return "Field_CreateTempDTO{" +
                "fieldname='" + fieldName + '\'' +
                ", weight=" + weight +
                ", ofTemplate=" + ofTemplate +
                ", fieldType=" + fieldType +
                '}';
    }

    public String getFieldName() {
        return fieldName;
    }

    public void setFieldName(String fieldName) {
        this.fieldName = fieldName;
    }

    public Double getWeight() {
        return weight;
    }

    public void setWeight(Double weight) {
        this.weight = weight;
    }

    public Template_CreateTempDTO getOfTemplate() {
        return ofTemplate;
    }

    public void setOfTemplate(Template_CreateTempDTO ofTemplate) {
        this.ofTemplate = ofTemplate;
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
