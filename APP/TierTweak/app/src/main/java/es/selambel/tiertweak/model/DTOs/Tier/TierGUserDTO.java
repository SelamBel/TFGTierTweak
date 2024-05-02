package es.selambel.tiertweak.Model.DTOs.Tier;

import java.io.Serializable;
import java.util.List;

import es.selambel.tiertweak.Model.DTOs.TierValue.TierValueGUserDTO;

public class TierGUserDTO implements Serializable {
    private List<TierValueGUserDTO> values;

    public TierGUserDTO() {
    }

    public TierGUserDTO(List<TierValueGUserDTO> values) {
        this.values = values;
    }

    public List<TierValueGUserDTO> getValues() {
        return values;
    }

    public void setValues(List<TierValueGUserDTO> values) {
        this.values = values;
    }
}
