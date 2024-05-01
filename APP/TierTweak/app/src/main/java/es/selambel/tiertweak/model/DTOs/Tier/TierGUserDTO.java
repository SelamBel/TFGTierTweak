package es.selambel.tiertweak.model.DTOs.Tier;

import java.io.Serializable;
import java.util.List;

import es.selambel.tiertweak.model.DTOs.TierValue.TierValueGUserDTO;

public class TierGUserDTO implements Serializable {
    private List<TierValueGUserDTO> values;
}
