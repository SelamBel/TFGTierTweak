package es.selambel.tiertweak.model.dtos.createTemplate;

public class FieldCreateTempDTO {
    private String fieldName;
    private Integer position;
    private Double weight;
    private String fieldType;
    private String constraint;

    public FieldCreateTempDTO(String fieldName, Double weight, String fieldType, String constraint) {
        this.fieldName = fieldName;
        this.weight = weight;
        this.fieldType = fieldType;
        this.constraint = constraint;
    }

    public FieldCreateTempDTO() {
    }

    @Override
    public String toString() {
        return "Field_CreateTempDTO{" +
                "fieldname='" + fieldName + '\'' +
                ", weight=" + weight +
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

    public Integer getPosition() {
        return position;
    }

    public void setPosition(Integer position) {
        this.position = position;
    }
}
