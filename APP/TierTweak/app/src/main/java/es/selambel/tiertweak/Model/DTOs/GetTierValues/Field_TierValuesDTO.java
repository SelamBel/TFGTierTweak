package es.selambel.tiertweak.Model.DTOs.GetTierValues;


import java.util.List;

public class Field_TierValuesDTO {
    private String fieldname;
    private Double weight;
    private FieldType_TierValuesDTO fieldType;
    private List<TierValue_TierValuesDTO> fieldValues;

    public Field_TierValuesDTO() {
    }

    public Field_TierValuesDTO(String fieldname, Double weight, FieldType_TierValuesDTO fieldType, List<TierValue_TierValuesDTO> fieldValues) {
        this.fieldname = fieldname;
        this.weight = weight;
        this.fieldType = fieldType;
        this.fieldValues = fieldValues;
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

    public FieldType_TierValuesDTO getFieldType() {
        return fieldType;
    }

    public void setFieldType(FieldType_TierValuesDTO fieldType) {
        this.fieldType = fieldType;
    }

    public List<TierValue_TierValuesDTO> getFieldValues() {
        return fieldValues;
    }

    public void setFieldValues(List<TierValue_TierValuesDTO> fieldValues) {
        this.fieldValues = fieldValues;
    }
}
