package es.selambel.tiertweak.model.dtos.getTiersInfo;



import java.io.Serializable;
import java.time.LocalDateTime;

public class TierTInfoDTO implements Serializable {
    private String name;
    private LocalDateTime date_creation;
    private UserTInfoDTO userCreator;
    private TemplateTInfoDTO madeWithTemplate;

    public TierTInfoDTO(String name, LocalDateTime date_creation, UserTInfoDTO userCreator, TemplateTInfoDTO madeWithTemplate) {
        this.name = name;
        this.date_creation = date_creation;
        this.userCreator = userCreator;
        this.madeWithTemplate = madeWithTemplate;
    }

    public TierTInfoDTO() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDateTime getDate_creation() {
        return date_creation;
    }

    public void setDate_creation(LocalDateTime date_creation) {
        this.date_creation = date_creation;
    }

    public UserTInfoDTO getUserCreator() {
        return userCreator;
    }

    public void setUserCreator(UserTInfoDTO userCreator) {
        this.userCreator = userCreator;
    }

    public TemplateTInfoDTO getMadeWithTemplate() {
        return madeWithTemplate;
    }

    public void setMadeWithTemplate(TemplateTInfoDTO madeWithTemplate) {
        this.madeWithTemplate = madeWithTemplate;
    }
}
