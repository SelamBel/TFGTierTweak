package selam.bel.TierTweak.model.repository;

import io.swagger.v3.oas.annotations.Hidden;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import selam.bel.TierTweak.model.entity.Template;
import selam.bel.TierTweak.model.entity.Tier;

import java.util.List;

@Hidden
@Repository
public interface ITemplateRepository extends CrudRepository<Template, Long>{
    @Query("SELECT t FROM Template t WHERE t.userCreator.email = ?1")
    List<Template> findByMail(String mail);

    @Query("SELECT t FROM Template t WHERE t.userCreator.email = ?1 AND t.name = ?2")
    Template findByMailAndName(String mail, String name);
}
