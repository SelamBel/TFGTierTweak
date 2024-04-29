package selam.bel.TierTweak.exception.User;

public class UserNotFoundException extends RuntimeException{
    public UserNotFoundException(Long id) {
        super("No se ha encontrado el usuario con el id: " + id);
    }

    public UserNotFoundException(String username) {
        super("No se ha encontrado el usuario con el username: " + username);
    }
}
