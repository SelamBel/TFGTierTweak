package selam.bel.TierTweak.model.service.TierValue;

import selam.bel.TierTweak.model.entity.TierValue;

import java.util.List;

public interface ITierValueService {
    List<TierValue> findAll();
    TierValue findById(Long id);
    TierValue save(TierValue tierValue);
    void delete(Long id);
    TierValue update(Long id, TierValue tierValue);
}
