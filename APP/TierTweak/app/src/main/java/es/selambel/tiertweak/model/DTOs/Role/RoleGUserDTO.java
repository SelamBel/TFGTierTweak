package es.selambel.tiertweak.Model.DTOs.Role;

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


}
