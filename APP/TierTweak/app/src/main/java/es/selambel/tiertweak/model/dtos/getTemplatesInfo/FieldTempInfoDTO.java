package es.selambel.tiertweak.model.dtos.getTemplatesInfo;

public class FieldTempInfoDTO {
    private String fieldname;
    private Integer position;
    private Double weight;
    private String fieldType;
    private String constraint;

    public FieldTempInfoDTO() {
    }

    public FieldTempInfoDTO(String fieldname, Double weight, String fieldType, String constraint) {
        this.fieldname = fieldname;
        this.weight = weight;
        this.fieldType = fieldType;
        this.constraint = constraint;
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

    public Integer getPosition() {
        return position;
    }

    public void setPosition(Integer position) {
        this.position = position;
    }
}
