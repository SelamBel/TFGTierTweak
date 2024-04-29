package selam.bel.TierTweak.model.repository;

import io.swagger.v3.oas.annotations.Hidden;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import selam.bel.TierTweak.model.entity.Field;

@Hidden
@Repository
public interface IFieldRepository extends CrudRepository<Field, Long>{
}
