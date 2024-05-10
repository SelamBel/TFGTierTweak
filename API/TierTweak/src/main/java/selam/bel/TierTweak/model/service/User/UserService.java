package selam.bel.TierTweak.model.service.User;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import selam.bel.TierTweak.exception.User.UserNotFoundException;
import selam.bel.TierTweak.exception.User.UserSaveException;
import selam.bel.TierTweak.model.entity.User;
import selam.bel.TierTweak.model.repository.IUserRepository;

import java.util.List;
import java.util.Optional;

@Service
public class UserService implements IUserService{

    @Autowired
    private IUserRepository userRepository;
    @Override
    public List<User> findAll() {
        return (List<User>)userRepository.findAll();
    }

    @Override
    public User findById(Long id) {
        return userRepository.findById(id).orElseThrow( () -> new UserNotFoundException(id));
    }

    @Override
    public User findByEmail(String email) {
        return userRepository.findUserByEmail(email).orElseThrow( () -> new UserNotFoundException(email));
    }

    @Override
    public User save(User user) {
        return userRepository.save(user);
    }

    @Override
    public void delete(Long id) {
        userRepository.deleteById(id);
    }

    @Override
    public User update(String email, User newUser) {
        User oldUser = userRepository.findUserByEmail(email).orElseThrow( () -> new UserNotFoundException(email));
        oldUser.setEmail(newUser.getEmail());
        oldUser.setName(newUser.getName());
        oldUser.setSurname(newUser.getSurname());
        oldUser.setTemplates(newUser.getTemplates());
        oldUser.setTiers(newUser.getTiers());

        try {
            return userRepository.save(oldUser);
        } catch (Exception e) {
            throw new UserSaveException("Error al actualizar el usuario");
        }
    }
}
