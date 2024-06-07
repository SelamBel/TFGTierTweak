package selam.bel.TierTweak.model.service.tier;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import selam.bel.TierTweak.model.entity.Tier;
import selam.bel.TierTweak.model.entity.TierValue;
import selam.bel.TierTweak.model.repository.ITierRepository;
import selam.bel.TierTweak.model.repository.ITierValueRepository;

import java.util.List;

@Service
public class TierService implements ITierService {

    @Autowired
    private ITierRepository tierRepository;

    @Autowired
    private ITierValueRepository tierValueRepository;

    @Override
    public List<Tier> findAll() {
        return (List<Tier>) tierRepository.findAll();
    }

    @Override
    public Tier findById(Long id) {
        return tierRepository.findById(id).orElse(null);
    }

    @Override
    public Tier save(Tier tier) {
        return tierRepository.save(tier);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Tier tier = findById(id);
        if (tier == null) {
            return;
        }
        List<TierValue> tierValues = tier.getValues();
        tierValues.forEach(tierValue -> tierValue.setOfTier(null));
        tier.setValues(null);
        tierRepository.save(tier);
        tierRepository.deleteById(id);
    }

    @Override
    public Tier update(Long id, Tier tier) {
        return tierRepository.save(tier);
    }

    @Override
    public List<Tier> findByMail(String mail) {
        return tierRepository.findByMail(mail);
    }

    @Override
    public void updateTierName(String newName, Tier tier) {
        tier.setName(newName);
        tierRepository.save(tier);
    }

    @Override
    public Tier findByName(String name) {
        return tierRepository.findByName(name);
    }

    @Override
    public Tier findByMailAndName(String mail, String name){
        return tierRepository.findByMailAndName(mail,name);
    }

}
