package es.selambel.tiertweak.model.dtos.getTierValues;


public class TierValue_TierValuesDTO {
    private String value;


    private Tier_TierValuesDTO ofTier;

    public TierValue_TierValuesDTO() {
    }

    public TierValue_TierValuesDTO(String value, Tier_TierValuesDTO ofTier) {
        this.value = value;
        this.ofTier = ofTier;
    }

    public Tier_TierValuesDTO getOfTier() {
        return ofTier;
    }

    public void setOfTier(Tier_TierValuesDTO ofTier) {
        this.ofTier = ofTier;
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
