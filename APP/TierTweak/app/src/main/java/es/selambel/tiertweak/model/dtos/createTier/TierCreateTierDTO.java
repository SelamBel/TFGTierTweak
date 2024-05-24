package es.selambel.tiertweak.model.dtos.createTier;

import es.selambel.tiertweak.model.dtos.getTiersInfo.TemplateTInfoDTO;
import es.selambel.tiertweak.model.dtos.getTiersInfo.UserTInfoDTO;

public class TierCreateTierDTO {
    private String name;
    private String userEmail;
    private String templateName;
    private String templateUserMail;

    public TierCreateTierDTO(String name, String userEmail, String templateName) {
        this.name = name;
        this.userEmail = userEmail;
        this.templateName = templateName;
    }

    public TierCreateTierDTO(String name, String userEmail, String templateName, String templateUserMail) {
        this.name = name;
        this.userEmail = userEmail;
        this.templateName = templateName;
        this.templateUserMail = templateUserMail;
    }

    public TierCreateTierDTO() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public String getTemplateName() {
        return templateName;
    }

    public void setTemplateName(String templateName) {
        this.templateName = templateName;
    }

    public String getTemplateUserMail() {
        return templateUserMail;
    }

    public void setTemplateUserMail(String templateUserMail) {
        this.templateUserMail = templateUserMail;
    }
}
