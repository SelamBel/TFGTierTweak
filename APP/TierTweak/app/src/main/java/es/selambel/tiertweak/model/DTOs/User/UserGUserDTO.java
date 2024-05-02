package es.selambel.tiertweak.Model.DTOs.User;

import java.io.Serializable;
import java.util.List;

import es.selambel.tiertweak.Model.DTOs.Role.RoleGUserDTO;
import es.selambel.tiertweak.Model.DTOs.Template.TemplateGUserDTO;
import es.selambel.tiertweak.Model.DTOs.Tier.TierGUserDTO;

public class UserGUserDTO implements Serializable {
    private String name;
    private String surname;
    private String email;
    private String password;
    private List<RoleGUserDTO> roles;
    private List<TemplateGUserDTO> templates;
    private List<TierGUserDTO> tiers;
}
