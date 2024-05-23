package selam.bel.TierTweak.model.service.field;

import selam.bel.TierTweak.model.entity.Field;
import selam.bel.TierTweak.model.entity.Tier;

import java.util.List;

public interface IFieldService {
    List<Field> findByMailAndName(String mail, String name);
    void save(String mail, String name, List<Field> field, Tier tier);
    void save(Field field);
}
