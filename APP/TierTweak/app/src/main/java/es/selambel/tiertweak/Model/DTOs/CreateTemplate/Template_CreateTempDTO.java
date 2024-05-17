package es.selambel.tiertweak.Model.DTOs.CreateTemplate;

import java.time.LocalDateTime;

public class Template_CreateTempDTO {
    private String name;
    private LocalDateTime date_creation;
    private User_CreateTempDTO userCreator;

    public Template_CreateTempDTO() {
    }

    public Template_CreateTempDTO(String name, LocalDateTime date_creation, User_CreateTempDTO userCreator) {
        this.name = name;
        this.date_creation = date_creation;
        this.userCreator = userCreator;
    }

    @Override
    public String toString() {
        return "Template_CreateTempDTO{" +
                "name='" + name + '\'' +
                ", date_creation=" + date_creation +
                ", userCreator=" + userCreator +
                '}';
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

    public User_CreateTempDTO getUserCreator() {
        return userCreator;
    }

    public void setUserCreator(User_CreateTempDTO userCreator) {
        this.userCreator = userCreator;
    }
}
