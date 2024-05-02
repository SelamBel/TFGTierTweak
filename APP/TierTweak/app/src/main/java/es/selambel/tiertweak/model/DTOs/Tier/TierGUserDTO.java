package es.selambel.tiertweak.Model.DTOs.Tier;

import java.io.Serializable;
import java.util.List;

import es.selambel.tiertweak.Model.DTOs.TierValue.TierValueGUserDTO;

public class TierGUserDTO implements Serializable {
    private List<TierValueGUserDTO> values;
}
