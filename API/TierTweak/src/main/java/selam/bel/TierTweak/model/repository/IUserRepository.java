package selam.bel.TierTweak.model.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import selam.bel.TierTweak.model.entity.User;

@Repository
public interface IUserRepository extends CrudRepository<User, Long>{
}
