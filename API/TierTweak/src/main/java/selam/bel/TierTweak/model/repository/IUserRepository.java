package selam.bel.TierTweak.model.repository;

import io.swagger.v3.oas.annotations.Hidden;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import selam.bel.TierTweak.model.entity.User;

import java.util.Optional;
@Hidden
@Repository
public interface IUserRepository extends CrudRepository<User, Long>{
    Optional<User> findUserByEmail(String email);
}
