package selam.bel.TierTweak.model.service.tier;

import selam.bel.TierTweak.model.entity.Tier;

import java.util.List;

public interface ITierService {
    List<Tier> findAll();
    Tier findById(Long id);
    Tier save(Tier tier);
    void delete(Long id);
    Tier update(Long id, Tier tier);
    List<Tier> findByMail(String mail);
    void updateTierName(String newName, Tier tier);
    Tier findByName(String name);
    Tier findByMailAndName(String mail, String name);
}
