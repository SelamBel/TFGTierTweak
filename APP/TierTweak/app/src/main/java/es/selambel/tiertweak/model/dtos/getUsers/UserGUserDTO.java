package es.selambel.tiertweak.model.dtos.getUsers;

import java.io.Serializable;
import java.util.List;

public class UserGUserDTO implements Serializable {
    private String name;
    private String surname;
    private String email;
    private List<RoleGUserDTO> roles;

    public UserGUserDTO(String name, String surname, String email, List<RoleGUserDTO> roles) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.roles = roles;
    }

    public UserGUserDTO() {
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
}
