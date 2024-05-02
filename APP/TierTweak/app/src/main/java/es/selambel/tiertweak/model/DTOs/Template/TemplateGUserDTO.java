package es.selambel.tiertweak.Model.DTOs.Template;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

import es.selambel.tiertweak.Model.DTOs.Field.FieldGUserDTO;
import es.selambel.tiertweak.Model.DTOs.Tier.TierGUserDTO;

public class TemplateGUserDTO implements Serializable {

    private String name;
    private LocalDateTime date_creation;
    private List<TierGUserDTO> tiersMadeWithTemplate;
    private List<FieldGUserDTO> fields;
}
