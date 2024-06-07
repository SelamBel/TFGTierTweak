package es.selambel.tiertweak.model.repository;
import java.util.List;

import es.selambel.tiertweak.model.dtos.getUsers.RoleGUserDTO;
import es.selambel.tiertweak.model.dtos.getUsers.UserGUserDTO;

public class ConnectedUser {
    public static UserGUserDTO user;

    private ConnectedUser() {
    }

    public static void logOff() {
        user = null;
    }

    public static boolean isAdmin(){
        List<RoleGUserDTO> roles = user.getRoles();
        for (RoleGUserDTO role : roles) {
            if (role.getRoleName().equals("ADMIN")) {
                return true;
            }
        }
        return false;
    }
}