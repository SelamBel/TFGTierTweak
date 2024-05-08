package selam.bel.TierTweak.model.repository;

import io.swagger.v3.oas.annotations.Hidden;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import selam.bel.TierTweak.model.entity.Field;

import java.util.List;

@Hidden
@Repository
public interface IFieldRepository extends CrudRepository<Field, Long>{
    @Query("SELECT f FROM Field f join f.ofTemplate t join t.userCreator u join u.tiers tiers WHERE u.email = ?1 and tiers.name = ?2")
    List<Field> findByMail(String mail, String tierName);
}
