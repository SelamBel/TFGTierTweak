package selam.bel.TierTweak.model.service.User;

import selam.bel.TierTweak.model.entity.User;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

public interface IUserService {

    List<User> findAll();
    User findById(Long id);
    Optional<User> findByEmail(String email);
    User save(User user);
    void delete(Long id);
    User update(Long id, User user);

}
