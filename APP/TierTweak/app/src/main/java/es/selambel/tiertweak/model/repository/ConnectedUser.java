package es.selambel.tiertweak.model.repository;
import es.selambel.tiertweak.model.dtos.getUsers.UserGUserDTO;

public class ConnectedUser {
    public static UserGUserDTO user;

    private ConnectedUser() {
    }

    public static void logOff() {
        user = null;
    }

}