package es.selambel.tiertweak.Model.DTOs.CreateTemplate;

import java.util.List;

public class User_CreateTempDTO {
    private String email;
    private Template_CreateTempDTO template;

    public User_CreateTempDTO() {
    }

    public User_CreateTempDTO(String email, Template_CreateTempDTO templates) {
        this.email = email;
        this.template = templates;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Template_CreateTempDTO getTemplate() {
        return template;
    }

    public void setTemplates(Template_CreateTempDTO template) {
        this.template = template;
    }
}
