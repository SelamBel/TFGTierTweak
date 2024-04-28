package selam.bel.TierTweak.model.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import selam.bel.TierTweak.model.entity.Tier;

@Repository
public interface ITierRepository extends CrudRepository<Tier, Long>{
}
