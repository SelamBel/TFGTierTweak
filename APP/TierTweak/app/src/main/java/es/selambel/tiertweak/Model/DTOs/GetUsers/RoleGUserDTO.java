package es.selambel.tiertweak.Model.DTOs.GetUsers;

import java.io.Serializable;

public class RoleGUserDTO implements Serializable {
    private String roleName;

    public RoleGUserDTO() {
    }

    public RoleGUserDTO(String roleName) {
        this.roleName = roleName;
    }

    public String getRoleName() {
        return roleName;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }
}
