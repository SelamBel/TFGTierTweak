package es.selambel.tiertweak.model;
import es.selambel.tiertweak.model.dtos.getUsers.UserGUserDTO;

public class UserSingleton {
    private static UserSingleton instance = null;
    private UserGUserDTO user;

    private UserSingleton() {
    }

    public static UserSingleton getInstance() {
        if (instance == null) {
            instance = new UserSingleton();
        }
        return instance;
    }

    public void setUser(UserGUserDTO user) {
        this.user = user;
    }

    public UserGUserDTO getUser() {
        return this.user;
    }
}