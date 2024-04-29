package selam.bel.TierTweak.model.repository;

import io.swagger.v3.oas.annotations.Hidden;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import selam.bel.TierTweak.model.entity.Template;
@Hidden
@Repository
public interface ITemplateRepository extends CrudRepository<Template, Long>{
}
