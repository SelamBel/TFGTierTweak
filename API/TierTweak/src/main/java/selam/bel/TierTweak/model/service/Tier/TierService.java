package selam.bel.TierTweak.model.service.Tier;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import selam.bel.TierTweak.model.entity.Field;
import selam.bel.TierTweak.model.entity.Tier;
import selam.bel.TierTweak.model.repository.IFieldRepository;
import selam.bel.TierTweak.model.repository.ITierRepository;

import java.util.List;

@Service
public class TierService implements ITierService {

    @Autowired
    private ITierRepository tierRepository;


    @Override
    public List<Tier> findAll() {
        return (List<Tier>)tierRepository.findAll();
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
    public void delete(Long id) {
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
}
