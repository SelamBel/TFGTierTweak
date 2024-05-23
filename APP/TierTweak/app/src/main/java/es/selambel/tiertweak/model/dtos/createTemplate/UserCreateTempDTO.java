package es.selambel.tiertweak.model.dtos.createTemplate;

public class UserCreateTempDTO {
    private String email;
    private TemplateCreateTempDTO template;

    public UserCreateTempDTO() {
    }

    public UserCreateTempDTO(String email, TemplateCreateTempDTO templates) {
        this.email = email;
        this.template = templates;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public TemplateCreateTempDTO getTemplate() {
        return template;
    }

    public void setTemplates(TemplateCreateTempDTO template) {
        this.template = template;
    }
}
