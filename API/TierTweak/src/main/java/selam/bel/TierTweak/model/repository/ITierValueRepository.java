package selam.bel.TierTweak.model.repository;

import io.swagger.v3.oas.annotations.Hidden;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import selam.bel.TierTweak.model.entity.TierValue;

import java.util.List;

@Hidden
@Repository
public interface ITierValueRepository extends CrudRepository<TierValue, Long>{
    @Query( "SELECT tv from TierValue tv join tv.ofField f where f.id = ?1" )
    List<TierValue> findByFieldId(Long fieldId);
}
