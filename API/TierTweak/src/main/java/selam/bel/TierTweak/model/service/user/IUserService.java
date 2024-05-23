package selam.bel.TierTweak.model.service.user;

import selam.bel.TierTweak.model.entity.User;

import java.util.List;

public interface IUserService {

    List<User> findAll();
    User findById(Long id);
    User findByEmail(String email);
    User save(User user);
    void delete(Long id);
    User update(String email, User user);

}
