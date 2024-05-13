package selam.bel.TierTweak.model.repository;

import io.swagger.v3.oas.annotations.Hidden;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import selam.bel.TierTweak.model.entity.Tier;

import java.util.List;

@Hidden
@Repository
public interface ITierRepository extends CrudRepository<Tier, Long>{
    @Query("SELECT t FROM Tier t WHERE t.userCreator.email = ?1")
    List<Tier> findByMail(String mail);

    @Query("SELECT t FROM Tier t WHERE t.userCreator.email = ?1 AND t.name = ?2")
    Tier findByMailAndName(String mail, String name);

    Tier findByName(String name);
}
