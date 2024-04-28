package selam.bel.TierTweak.model.service.TierValue;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import selam.bel.TierTweak.model.entity.TierValue;
import selam.bel.TierTweak.model.repository.ITierValueRepository;

import java.util.List;

@Service
public class TierValueService implements ITierValueService{

    @Autowired
    private ITierValueRepository tierValueRepository;

    @Override
    public List<TierValue> findAll() {
        return (List<TierValue>)tierValueRepository.findAll();
    }

    @Override
    public TierValue findById(Long id) {
        return tierValueRepository.findById(id).orElse(null);
    }

    @Override
    public TierValue save(TierValue tierValue) {
        return tierValueRepository.save(tierValue);
    }

    @Override
    public void delete(Long id) {
        tierValueRepository.deleteById(id);
    }

    @Override
    public TierValue update(Long id, TierValue tierValue) {
        tierValueRepository.findById(id).orElse(null);
        tierValue.setId(id);
        return tierValueRepository.save(tierValue);
    }
}
