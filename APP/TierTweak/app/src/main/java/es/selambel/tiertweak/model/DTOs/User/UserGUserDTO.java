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
    private List<RoleGUserDTO> roles;
    private List<TemplateGUserDTO> templates;
    private List<TierGUserDTO> tiers;

    public UserGUserDTO() {
    }

    public UserGUserDTO(String name, String surname, String email, List<RoleGUserDTO> roles, List<TemplateGUserDTO> templates, List<TierGUserDTO> tiers) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.roles = roles;
        this.templates = templates;
        this.tiers = tiers;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<RoleGUserDTO> getRoles() {
        return roles;
    }

    public void setRoles(List<RoleGUserDTO> roles) {
        this.roles = roles;
    }

    public List<TemplateGUserDTO> getTemplates() {
        return templates;
    }

    public void setTemplates(List<TemplateGUserDTO> templates) {
        this.templates = templates;
    }

    public List<TierGUserDTO> getTiers() {
        return tiers;
    }

    public void setTiers(List<TierGUserDTO> tiers) {
        this.tiers = tiers;
    }
}
