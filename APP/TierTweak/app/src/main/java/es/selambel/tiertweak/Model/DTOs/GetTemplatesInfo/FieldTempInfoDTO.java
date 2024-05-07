package es.selambel.tiertweak.Model.DTOs.GetTemplatesInfo;

public class FieldTempInfoDTO {
    private String fieldname;
    private Double weight;
    private FieldTypeTempInfoDTO fieldType;

    public FieldTempInfoDTO() {
    }

    public FieldTempInfoDTO(String fieldname, Double weight, FieldTypeTempInfoDTO fieldType) {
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

    public FieldTypeTempInfoDTO getFieldType() {
        return fieldType;
    }

    public void setFieldType(FieldTypeTempInfoDTO fieldType) {
        this.fieldType = fieldType;
    }
}
