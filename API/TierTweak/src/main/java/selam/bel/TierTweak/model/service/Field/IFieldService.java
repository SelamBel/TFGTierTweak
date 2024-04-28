package selam.bel.TierTweak.model.service.Field;

import selam.bel.TierTweak.model.entity.Field;

import java.util.List;

public interface IFieldService {
    List<Field> findAll();
    Field findById(Long id);
    Field save(Field field);
    void delete(Long id);
    Field update(Long id, Field field);
}
