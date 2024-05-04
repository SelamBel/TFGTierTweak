package es.selambel.tiertweak.Model.DTOs.Authentication;

import java.io.Serializable;
import java.util.List;

public class UserCreateDTO implements Serializable {
    private String name;
    private String surname;
    private String email;
    private String password;
    private List<Long> roleIds;

    public UserCreateDTO(String name, String surname, String email, String password, List<Long> roleIds) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.password = password;
        this.roleIds = roleIds;
    }

    public UserCreateDTO() {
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

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public List<Long> getRoleIds() {
        return roleIds;
    }

    public void setRoleIds(List<Long> roleIds) {
        this.roleIds = roleIds;
    }
}