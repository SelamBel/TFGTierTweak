package selam.bel.TierTweak.exception.User;




public class UserAllDataException extends RuntimeException{
    public UserAllDataException(Long id) {
        super("Ha habido un error sacando todos los datos del usuario con el id: " + id);
    }

    public UserAllDataException(String username) {
        super("Ha habido un error sacando todos los datos del usuario con el username: " + username);
    }
}
