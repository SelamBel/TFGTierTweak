package selam.bel.TierTweak.model.service.User;

import selam.bel.TierTweak.model.entity.User;

import java.util.List;

public interface IUserService {

    List<User> findAll();
    User findById(Long id);
    User save(User user);
    void delete(Long id);
    User update(Long id, User user);

}
