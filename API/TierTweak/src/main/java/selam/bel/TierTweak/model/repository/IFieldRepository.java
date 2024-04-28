package selam.bel.TierTweak.model.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import selam.bel.TierTweak.model.entity.Field;

@Repository
public interface IFieldRepository extends CrudRepository<Field, Long>{
}
