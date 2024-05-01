package es.selambel.tiertweak.model.DTOs.Template;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

import es.selambel.tiertweak.model.DTOs.Field.FieldGUserDTO;
import es.selambel.tiertweak.model.DTOs.Tier.TierGUserDTO;

public class TemplateGUserDTO implements Serializable {

    private String name;
    private LocalDateTime date_creation;
    private List<TierGUserDTO> tiersMadeWithTemplate;
    private List<FieldGUserDTO> fields;
}
