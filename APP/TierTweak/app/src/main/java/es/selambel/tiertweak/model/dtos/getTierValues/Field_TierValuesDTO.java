package es.selambel.tiertweak.model.dtos.getTierValues;


import java.util.List;

public class Field_TierValuesDTO {
    private String fieldname;
    private Integer position;
    private Double weight;
    private String fieldType;
    private String constraint;
    private List<TierValue_TierValuesDTO> fieldValues;

    public Field_TierValuesDTO() {
    }

    public Field_TierValuesDTO(String fieldname, Double weight, String fieldType, List<TierValue_TierValuesDTO> fieldValues, String constraint) {
        this.fieldname = fieldname;
        this.weight = weight;
        this.fieldType = fieldType;
        this.fieldValues = fieldValues;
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

    public List<TierValue_TierValuesDTO> getFieldValues() {
        return fieldValues;
    }

    public void setFieldValues(List<TierValue_TierValuesDTO> fieldValues) {
        this.fieldValues = fieldValues;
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
