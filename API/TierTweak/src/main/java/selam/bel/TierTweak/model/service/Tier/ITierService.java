package selam.bel.TierTweak.model.service.Tier;

import selam.bel.TierTweak.model.entity.Field;
import selam.bel.TierTweak.model.entity.Tier;

import java.util.List;

public interface ITierService {
    List<Tier> findAll();
    Tier findById(Long id);
    Tier save(Tier tier);
    void delete(Long id);
    Tier update(Long id, Tier tier);
    List<Tier> findByMail(String mail);
}
