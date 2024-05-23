package es.selambel.tiertweak.model.dtos.getTiersInfo;

import java.io.Serializable;

public class UserTInfoDTO implements Serializable {
    private String name;
    private String surname;
    private String email;

    public UserTInfoDTO(String name, String surname, String email) {
        this.name = name;
        this.surname = surname;
        this.email = email;
    }

    public UserTInfoDTO() {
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
}
