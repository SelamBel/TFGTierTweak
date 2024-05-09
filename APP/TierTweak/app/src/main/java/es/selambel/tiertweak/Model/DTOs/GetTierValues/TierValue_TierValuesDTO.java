package es.selambel.tiertweak.Model.DTOs.GetTierValues;


public class TierValue_TierValuesDTO {
    private String value;

    public TierValue_TierValuesDTO() {
    }

    public TierValue_TierValuesDTO(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }
}
