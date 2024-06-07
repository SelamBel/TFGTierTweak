package es.selambel.tiertweak.model.dtos.getUsers;


public class RoleGUserDTO {
    private Long id;
    private String roleName;

    public RoleGUserDTO(Long id, String roleName) {
        this.id = id;
        this.roleName = roleName;
    }

    public RoleGUserDTO() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRoleName() {
        return roleName;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }
}
